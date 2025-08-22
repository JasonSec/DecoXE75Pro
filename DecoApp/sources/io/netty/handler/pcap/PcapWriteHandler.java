package io.netty.handler.pcap;

import androidx.camera.view.o;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.Channel;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.pcap.TCPPacket;
import io.netty.util.NetUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.concurrent.atomic.AtomicReference;

public final class PcapWriteHandler extends ChannelDuplexHandler implements Closeable {
    private final boolean captureZeroByte;
    private ChannelType channelType;
    private InetSocketAddress handlerAddr;
    private InetSocketAddress initiatorAddr;
    private boolean isServerPipeline;
    private final InternalLogger logger;
    private final OutputStream outputStream;
    private PcapWriter pCapWriter;
    private int receiveSegmentNumber;
    private int sendSegmentNumber;
    private final boolean sharedOutputStream;
    private final AtomicReference<State> state;
    private final boolean writePcapGlobalHeader;

    public static final class Builder {
        /* access modifiers changed from: private */
        public boolean captureZeroByte;
        /* access modifiers changed from: private */
        public ChannelType channelType;
        /* access modifiers changed from: private */
        public InetSocketAddress handlerAddr;
        /* access modifiers changed from: private */
        public InetSocketAddress initiatorAddr;
        /* access modifiers changed from: private */
        public boolean isServerPipeline;
        /* access modifiers changed from: private */
        public boolean sharedOutputStream;
        /* access modifiers changed from: private */
        public boolean writePcapGlobalHeader;

        private Builder() {
            this.writePcapGlobalHeader = true;
        }

        public PcapWriteHandler build(OutputStream outputStream) {
            ObjectUtil.checkNotNull(outputStream, "outputStream");
            return new PcapWriteHandler(this, outputStream);
        }

        public Builder captureZeroByte(boolean z10) {
            this.captureZeroByte = z10;
            return this;
        }

        public Builder forceTcpChannel(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, boolean z10) {
            this.channelType = ChannelType.TCP;
            this.handlerAddr = (InetSocketAddress) ObjectUtil.checkNotNull(inetSocketAddress, "serverAddress");
            this.initiatorAddr = (InetSocketAddress) ObjectUtil.checkNotNull(inetSocketAddress2, "clientAddress");
            this.isServerPipeline = z10;
            return this;
        }

        public Builder forceUdpChannel(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2) {
            this.channelType = ChannelType.UDP;
            this.handlerAddr = (InetSocketAddress) ObjectUtil.checkNotNull(inetSocketAddress2, "remoteAddress");
            this.initiatorAddr = (InetSocketAddress) ObjectUtil.checkNotNull(inetSocketAddress, "localAddress");
            return this;
        }

        public Builder sharedOutputStream(boolean z10) {
            this.sharedOutputStream = z10;
            return this;
        }

        public Builder writePcapGlobalHeader(boolean z10) {
            this.writePcapGlobalHeader = z10;
            return this;
        }
    }

    private enum ChannelType {
        TCP,
        UDP
    }

    private static final class WildcardAddressHolder {
        static final InetAddress wildcard4;
        static final InetAddress wildcard6;

        static {
            try {
                wildcard4 = InetAddress.getByAddress(new byte[4]);
                wildcard6 = InetAddress.getByAddress(new byte[16]);
            } catch (UnknownHostException e10) {
                throw new AssertionError(e10);
            }
        }

        private WildcardAddressHolder() {
        }
    }

    private PcapWriteHandler(Builder builder, OutputStream outputStream2) {
        this.logger = InternalLoggerFactory.getInstance((Class<?>) PcapWriteHandler.class);
        this.sendSegmentNumber = 1;
        this.receiveSegmentNumber = 1;
        this.state = new AtomicReference<>(State.INIT);
        this.outputStream = outputStream2;
        this.captureZeroByte = builder.captureZeroByte;
        this.sharedOutputStream = builder.sharedOutputStream;
        this.writePcapGlobalHeader = builder.writePcapGlobalHeader;
        this.channelType = builder.channelType;
        this.handlerAddr = builder.handlerAddr;
        this.initiatorAddr = builder.initiatorAddr;
        this.isServerPipeline = builder.isServerPipeline;
    }

    @Deprecated
    public PcapWriteHandler(OutputStream outputStream2) {
        this(outputStream2, false, true);
    }

    @Deprecated
    public PcapWriteHandler(OutputStream outputStream2, boolean z10, boolean z11) {
        this.logger = InternalLoggerFactory.getInstance((Class<?>) PcapWriteHandler.class);
        this.sendSegmentNumber = 1;
        this.receiveSegmentNumber = 1;
        this.state = new AtomicReference<>(State.INIT);
        this.outputStream = (OutputStream) ObjectUtil.checkNotNull(outputStream2, "OutputStream");
        this.captureZeroByte = z10;
        this.writePcapGlobalHeader = z11;
        this.sharedOutputStream = false;
    }

    public static Builder builder() {
        return new Builder();
    }

    private void completeTCPWrite(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, ByteBuf byteBuf, ByteBufAllocator byteBufAllocator, ChannelHandlerContext channelHandlerContext) {
        ByteBuf buffer = byteBufAllocator.buffer();
        ByteBuf buffer2 = byteBufAllocator.buffer();
        ByteBuf buffer3 = byteBufAllocator.buffer();
        try {
            if ((inetSocketAddress.getAddress() instanceof Inet4Address) && (inetSocketAddress2.getAddress() instanceof Inet4Address)) {
                IPPacket.writeTCPv4(buffer, byteBuf, NetUtil.ipv4AddressToInt((Inet4Address) inetSocketAddress.getAddress()), NetUtil.ipv4AddressToInt((Inet4Address) inetSocketAddress2.getAddress()));
                EthernetPacket.writeIPv4(buffer2, buffer);
            } else if (!(inetSocketAddress.getAddress() instanceof Inet6Address) || !(inetSocketAddress2.getAddress() instanceof Inet6Address)) {
                this.logger.error("Source and Destination IP Address versions are not same. Source Address: {}, Destination Address: {}", inetSocketAddress.getAddress(), inetSocketAddress2.getAddress());
                buffer.release();
                buffer2.release();
                buffer3.release();
                return;
            } else {
                IPPacket.writeTCPv6(buffer, byteBuf, inetSocketAddress.getAddress().getAddress(), inetSocketAddress2.getAddress().getAddress());
                EthernetPacket.writeIPv6(buffer2, buffer);
            }
            this.pCapWriter.writePacket(buffer3, buffer2);
        } catch (IOException e10) {
            this.logger.error("Caught Exception While Writing Packet into Pcap", (Throwable) e10);
            channelHandlerContext.fireExceptionCaught(e10);
        } catch (Throwable th2) {
            buffer.release();
            buffer2.release();
            buffer3.release();
            throw th2;
        }
        buffer.release();
        buffer2.release();
        buffer3.release();
    }

    private void completeUDPWrite(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, ByteBuf byteBuf, ByteBufAllocator byteBufAllocator, ChannelHandlerContext channelHandlerContext) {
        ByteBuf buffer = byteBufAllocator.buffer();
        ByteBuf buffer2 = byteBufAllocator.buffer();
        ByteBuf buffer3 = byteBufAllocator.buffer();
        try {
            if ((inetSocketAddress.getAddress() instanceof Inet4Address) && (inetSocketAddress2.getAddress() instanceof Inet4Address)) {
                IPPacket.writeUDPv4(buffer, byteBuf, NetUtil.ipv4AddressToInt((Inet4Address) inetSocketAddress.getAddress()), NetUtil.ipv4AddressToInt((Inet4Address) inetSocketAddress2.getAddress()));
                EthernetPacket.writeIPv4(buffer2, buffer);
            } else if (!(inetSocketAddress.getAddress() instanceof Inet6Address) || !(inetSocketAddress2.getAddress() instanceof Inet6Address)) {
                this.logger.error("Source and Destination IP Address versions are not same. Source Address: {}, Destination Address: {}", inetSocketAddress.getAddress(), inetSocketAddress2.getAddress());
                buffer.release();
                buffer2.release();
                buffer3.release();
                return;
            } else {
                IPPacket.writeUDPv6(buffer, byteBuf, inetSocketAddress.getAddress().getAddress(), inetSocketAddress2.getAddress().getAddress());
                EthernetPacket.writeIPv6(buffer2, buffer);
            }
            this.pCapWriter.writePacket(buffer3, buffer2);
        } catch (IOException e10) {
            this.logger.error("Caught Exception While Writing Packet into Pcap", (Throwable) e10);
            channelHandlerContext.fireExceptionCaught(e10);
        } catch (Throwable th2) {
            buffer.release();
            buffer2.release();
            buffer3.release();
            throw th2;
        }
        buffer.release();
        buffer2.release();
        buffer3.release();
    }

    private static InetSocketAddress getLocalAddress(Channel channel, InetSocketAddress inetSocketAddress) {
        InetSocketAddress inetSocketAddress2 = (InetSocketAddress) channel.localAddress();
        if (inetSocketAddress != null && inetSocketAddress2.getAddress().isAnyLocalAddress()) {
            if ((inetSocketAddress2.getAddress() instanceof Inet4Address) && (inetSocketAddress.getAddress() instanceof Inet6Address)) {
                return new InetSocketAddress(WildcardAddressHolder.wildcard6, inetSocketAddress2.getPort());
            }
            if ((inetSocketAddress2.getAddress() instanceof Inet6Address) && (inetSocketAddress.getAddress() instanceof Inet4Address)) {
                return new InetSocketAddress(WildcardAddressHolder.wildcard4, inetSocketAddress2.getPort());
            }
        }
        return inetSocketAddress2;
    }

    private void handleTCP(ChannelHandlerContext channelHandlerContext, Object obj, boolean z10) {
        InetSocketAddress inetSocketAddress;
        InetSocketAddress inetSocketAddress2;
        InetSocketAddress inetSocketAddress3;
        InetSocketAddress inetSocketAddress4;
        boolean z11;
        int i10;
        int i11;
        InetSocketAddress inetSocketAddress5;
        InetSocketAddress inetSocketAddress6;
        Object obj2 = obj;
        if (obj2 instanceof ByteBuf) {
            ByteBuf byteBuf = (ByteBuf) obj2;
            if (byteBuf.readableBytes() != 0 || this.captureZeroByte) {
                ByteBufAllocator alloc = channelHandlerContext.alloc();
                ByteBuf duplicate = byteBuf.duplicate();
                ByteBuf buffer = alloc.buffer();
                int readableBytes = duplicate.readableBytes();
                if (z10) {
                    try {
                        if (this.isServerPipeline) {
                            inetSocketAddress6 = this.handlerAddr;
                            inetSocketAddress5 = this.initiatorAddr;
                        } else {
                            inetSocketAddress6 = this.initiatorAddr;
                            inetSocketAddress5 = this.handlerAddr;
                        }
                        inetSocketAddress3 = inetSocketAddress6;
                        inetSocketAddress4 = inetSocketAddress5;
                        int i12 = this.sendSegmentNumber;
                        int i13 = this.receiveSegmentNumber;
                        int port = inetSocketAddress3.getPort();
                        int port2 = inetSocketAddress4.getPort();
                        TCPPacket.TCPFlag tCPFlag = TCPPacket.TCPFlag.ACK;
                        TCPPacket.writePacket(buffer, duplicate, i12, i13, port, port2, tCPFlag);
                        completeTCPWrite(inetSocketAddress3, inetSocketAddress4, buffer, alloc, channelHandlerContext);
                        logTCP(true, readableBytes, this.sendSegmentNumber, this.receiveSegmentNumber, inetSocketAddress3, inetSocketAddress4, false);
                        int i14 = this.sendSegmentNumber + readableBytes;
                        this.sendSegmentNumber = i14;
                        TCPPacket.writePacket(buffer, (ByteBuf) null, this.receiveSegmentNumber, i14, inetSocketAddress4.getPort(), inetSocketAddress3.getPort(), tCPFlag);
                        completeTCPWrite(inetSocketAddress4, inetSocketAddress3, buffer, alloc, channelHandlerContext);
                        z11 = true;
                        i10 = this.sendSegmentNumber;
                        i11 = this.receiveSegmentNumber;
                    } catch (Throwable th2) {
                        buffer.release();
                        throw th2;
                    }
                } else {
                    if (this.isServerPipeline) {
                        inetSocketAddress2 = this.initiatorAddr;
                        inetSocketAddress = this.handlerAddr;
                    } else {
                        inetSocketAddress2 = this.handlerAddr;
                        inetSocketAddress = this.initiatorAddr;
                    }
                    inetSocketAddress3 = inetSocketAddress2;
                    inetSocketAddress4 = inetSocketAddress;
                    int i15 = this.receiveSegmentNumber;
                    int i16 = this.sendSegmentNumber;
                    int port3 = inetSocketAddress3.getPort();
                    int port4 = inetSocketAddress4.getPort();
                    TCPPacket.TCPFlag tCPFlag2 = TCPPacket.TCPFlag.ACK;
                    TCPPacket.writePacket(buffer, duplicate, i15, i16, port3, port4, tCPFlag2);
                    completeTCPWrite(inetSocketAddress3, inetSocketAddress4, buffer, alloc, channelHandlerContext);
                    logTCP(false, readableBytes, this.receiveSegmentNumber, this.sendSegmentNumber, inetSocketAddress3, inetSocketAddress4, false);
                    int i17 = this.receiveSegmentNumber + readableBytes;
                    this.receiveSegmentNumber = i17;
                    TCPPacket.writePacket(buffer, (ByteBuf) null, this.sendSegmentNumber, i17, inetSocketAddress4.getPort(), inetSocketAddress3.getPort(), tCPFlag2);
                    completeTCPWrite(inetSocketAddress4, inetSocketAddress3, buffer, alloc, channelHandlerContext);
                    z11 = false;
                    i10 = this.sendSegmentNumber;
                    i11 = this.receiveSegmentNumber;
                }
                logTCP(z11, readableBytes, i10, i11, inetSocketAddress4, inetSocketAddress3, true);
                buffer.release();
                return;
            }
            this.logger.debug("Discarding Zero Byte TCP Packet. isWriteOperation {}", (Object) Boolean.valueOf(z10));
            return;
        }
        this.logger.debug("Discarding Pcap Write for TCP Object: {}", obj2);
    }

    /* JADX WARNING: Unknown top exception splitter block from list: {B:14:0x0030=Splitter:B:14:0x0030, B:32:0x00b5=Splitter:B:32:0x00b5} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void handleUDP(io.netty.channel.ChannelHandlerContext r11, java.lang.Object r12) {
        /*
            r10 = this;
            io.netty.buffer.ByteBufAllocator r0 = r11.alloc()
            io.netty.buffer.ByteBuf r0 = r0.buffer()
            boolean r1 = r12 instanceof io.netty.channel.socket.DatagramPacket     // Catch:{ all -> 0x00fd }
            r2 = 2
            r3 = 1
            r4 = 0
            r5 = 3
            java.lang.String r6 = "Writing UDP Data of {} Bytes, Src Addr {}, Dst Addr {}"
            java.lang.String r7 = "Discarding Zero Byte UDP Packet"
            if (r1 == 0) goto L_0x0087
            r1 = r12
            io.netty.channel.socket.DatagramPacket r1 = (io.netty.channel.socket.DatagramPacket) r1     // Catch:{ all -> 0x00fd }
            java.lang.Object r1 = r1.content()     // Catch:{ all -> 0x00fd }
            io.netty.buffer.ByteBuf r1 = (io.netty.buffer.ByteBuf) r1     // Catch:{ all -> 0x00fd }
            int r1 = r1.readableBytes()     // Catch:{ all -> 0x00fd }
            if (r1 != 0) goto L_0x0030
            boolean r1 = r10.captureZeroByte     // Catch:{ all -> 0x00fd }
            if (r1 != 0) goto L_0x0030
            io.netty.util.internal.logging.InternalLogger r11 = r10.logger     // Catch:{ all -> 0x00fd }
            r11.debug((java.lang.String) r7)     // Catch:{ all -> 0x00fd }
            r0.release()
            return
        L_0x0030:
            io.netty.channel.socket.DatagramPacket r12 = (io.netty.channel.socket.DatagramPacket) r12     // Catch:{ all -> 0x00fd }
            io.netty.channel.socket.DatagramPacket r12 = r12.duplicate()     // Catch:{ all -> 0x00fd }
            java.net.SocketAddress r1 = r12.sender()     // Catch:{ all -> 0x00fd }
            java.net.InetSocketAddress r1 = (java.net.InetSocketAddress) r1     // Catch:{ all -> 0x00fd }
            java.net.SocketAddress r7 = r12.recipient()     // Catch:{ all -> 0x00fd }
            java.net.InetSocketAddress r7 = (java.net.InetSocketAddress) r7     // Catch:{ all -> 0x00fd }
            if (r1 != 0) goto L_0x004c
            io.netty.channel.Channel r1 = r11.channel()     // Catch:{ all -> 0x00fd }
            java.net.InetSocketAddress r1 = getLocalAddress(r1, r7)     // Catch:{ all -> 0x00fd }
        L_0x004c:
            r8 = r1
            io.netty.util.internal.logging.InternalLogger r1 = r10.logger     // Catch:{ all -> 0x00fd }
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch:{ all -> 0x00fd }
            java.lang.Object r9 = r12.content()     // Catch:{ all -> 0x00fd }
            io.netty.buffer.ByteBuf r9 = (io.netty.buffer.ByteBuf) r9     // Catch:{ all -> 0x00fd }
            int r9 = r9.readableBytes()     // Catch:{ all -> 0x00fd }
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x00fd }
            r5[r4] = r9     // Catch:{ all -> 0x00fd }
            r5[r3] = r8     // Catch:{ all -> 0x00fd }
            r5[r2] = r7     // Catch:{ all -> 0x00fd }
            r1.debug((java.lang.String) r6, (java.lang.Object[]) r5)     // Catch:{ all -> 0x00fd }
            java.lang.Object r12 = r12.content()     // Catch:{ all -> 0x00fd }
            io.netty.buffer.ByteBuf r12 = (io.netty.buffer.ByteBuf) r12     // Catch:{ all -> 0x00fd }
            int r1 = r8.getPort()     // Catch:{ all -> 0x00fd }
            int r2 = r7.getPort()     // Catch:{ all -> 0x00fd }
            io.netty.handler.pcap.UDPPacket.writePacket(r0, r12, r1, r2)     // Catch:{ all -> 0x00fd }
            io.netty.buffer.ByteBufAllocator r5 = r11.alloc()     // Catch:{ all -> 0x00fd }
            r1 = r10
            r2 = r8
            r3 = r7
            r4 = r0
            r6 = r11
            r1.completeUDPWrite(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x00fd }
            goto L_0x00f9
        L_0x0087:
            boolean r1 = r12 instanceof io.netty.buffer.ByteBuf     // Catch:{ all -> 0x00fd }
            if (r1 == 0) goto L_0x00f2
            io.netty.channel.Channel r1 = r11.channel()     // Catch:{ all -> 0x00fd }
            boolean r1 = r1 instanceof io.netty.channel.socket.DatagramChannel     // Catch:{ all -> 0x00fd }
            if (r1 == 0) goto L_0x009f
            io.netty.channel.Channel r1 = r11.channel()     // Catch:{ all -> 0x00fd }
            io.netty.channel.socket.DatagramChannel r1 = (io.netty.channel.socket.DatagramChannel) r1     // Catch:{ all -> 0x00fd }
            boolean r1 = r1.isConnected()     // Catch:{ all -> 0x00fd }
            if (r1 == 0) goto L_0x00f2
        L_0x009f:
            r1 = r12
            io.netty.buffer.ByteBuf r1 = (io.netty.buffer.ByteBuf) r1     // Catch:{ all -> 0x00fd }
            int r1 = r1.readableBytes()     // Catch:{ all -> 0x00fd }
            if (r1 != 0) goto L_0x00b5
            boolean r1 = r10.captureZeroByte     // Catch:{ all -> 0x00fd }
            if (r1 != 0) goto L_0x00b5
            io.netty.util.internal.logging.InternalLogger r11 = r10.logger     // Catch:{ all -> 0x00fd }
            r11.debug((java.lang.String) r7)     // Catch:{ all -> 0x00fd }
            r0.release()
            return
        L_0x00b5:
            io.netty.buffer.ByteBuf r12 = (io.netty.buffer.ByteBuf) r12     // Catch:{ all -> 0x00fd }
            io.netty.buffer.ByteBuf r12 = r12.duplicate()     // Catch:{ all -> 0x00fd }
            io.netty.util.internal.logging.InternalLogger r1 = r10.logger     // Catch:{ all -> 0x00fd }
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch:{ all -> 0x00fd }
            int r7 = r12.readableBytes()     // Catch:{ all -> 0x00fd }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x00fd }
            r5[r4] = r7     // Catch:{ all -> 0x00fd }
            java.net.InetSocketAddress r4 = r10.initiatorAddr     // Catch:{ all -> 0x00fd }
            r5[r3] = r4     // Catch:{ all -> 0x00fd }
            java.net.InetSocketAddress r3 = r10.handlerAddr     // Catch:{ all -> 0x00fd }
            r5[r2] = r3     // Catch:{ all -> 0x00fd }
            r1.debug((java.lang.String) r6, (java.lang.Object[]) r5)     // Catch:{ all -> 0x00fd }
            java.net.InetSocketAddress r1 = r10.initiatorAddr     // Catch:{ all -> 0x00fd }
            int r1 = r1.getPort()     // Catch:{ all -> 0x00fd }
            java.net.InetSocketAddress r2 = r10.handlerAddr     // Catch:{ all -> 0x00fd }
            int r2 = r2.getPort()     // Catch:{ all -> 0x00fd }
            io.netty.handler.pcap.UDPPacket.writePacket(r0, r12, r1, r2)     // Catch:{ all -> 0x00fd }
            java.net.InetSocketAddress r2 = r10.initiatorAddr     // Catch:{ all -> 0x00fd }
            java.net.InetSocketAddress r3 = r10.handlerAddr     // Catch:{ all -> 0x00fd }
            io.netty.buffer.ByteBufAllocator r5 = r11.alloc()     // Catch:{ all -> 0x00fd }
            r1 = r10
            r4 = r0
            r6 = r11
            r1.completeUDPWrite(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x00fd }
            goto L_0x00f9
        L_0x00f2:
            io.netty.util.internal.logging.InternalLogger r11 = r10.logger     // Catch:{ all -> 0x00fd }
            java.lang.String r1 = "Discarding Pcap Write for UDP Object: {}"
            r11.debug((java.lang.String) r1, (java.lang.Object) r12)     // Catch:{ all -> 0x00fd }
        L_0x00f9:
            r0.release()
            return
        L_0x00fd:
            r11 = move-exception
            r0.release()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.pcap.PcapWriteHandler.handleUDP(io.netty.channel.ChannelHandlerContext, java.lang.Object):void");
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x007c, code lost:
        if (((io.netty.channel.socket.DatagramChannel) r12.channel()).isConnected() != false) goto L_0x004d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void initializeIfNecessary(io.netty.channel.ChannelHandlerContext r12) throws java.lang.Exception {
        /*
            r11 = this;
            java.util.concurrent.atomic.AtomicReference<io.netty.handler.pcap.State> r0 = r11.state
            java.lang.Object r0 = r0.get()
            io.netty.handler.pcap.State r1 = io.netty.handler.pcap.State.INIT
            if (r0 == r1) goto L_0x000b
            return
        L_0x000b:
            io.netty.handler.pcap.PcapWriter r0 = new io.netty.handler.pcap.PcapWriter
            r0.<init>(r11)
            r11.pCapWriter = r0
            io.netty.handler.pcap.PcapWriteHandler$ChannelType r0 = r11.channelType
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x007f
            io.netty.channel.Channel r0 = r12.channel()
            boolean r0 = r0 instanceof io.netty.channel.socket.SocketChannel
            if (r0 == 0) goto L_0x0066
            io.netty.handler.pcap.PcapWriteHandler$ChannelType r0 = io.netty.handler.pcap.PcapWriteHandler.ChannelType.TCP
            r11.channelType = r0
            io.netty.channel.Channel r0 = r12.channel()
            io.netty.channel.Channel r0 = r0.parent()
            boolean r0 = r0 instanceof io.netty.channel.socket.ServerSocketChannel
            if (r0 == 0) goto L_0x004b
            r11.isServerPipeline = r1
            io.netty.channel.Channel r0 = r12.channel()
            java.net.SocketAddress r0 = r0.remoteAddress()
            java.net.InetSocketAddress r0 = (java.net.InetSocketAddress) r0
            r11.initiatorAddr = r0
            io.netty.channel.Channel r0 = r12.channel()
            java.net.InetSocketAddress r3 = r11.initiatorAddr
            java.net.InetSocketAddress r0 = getLocalAddress(r0, r3)
            r11.handlerAddr = r0
            goto L_0x007f
        L_0x004b:
            r11.isServerPipeline = r2
        L_0x004d:
            io.netty.channel.Channel r0 = r12.channel()
            java.net.SocketAddress r0 = r0.remoteAddress()
            java.net.InetSocketAddress r0 = (java.net.InetSocketAddress) r0
            r11.handlerAddr = r0
            io.netty.channel.Channel r0 = r12.channel()
            java.net.InetSocketAddress r3 = r11.handlerAddr
            java.net.InetSocketAddress r0 = getLocalAddress(r0, r3)
            r11.initiatorAddr = r0
            goto L_0x007f
        L_0x0066:
            io.netty.channel.Channel r0 = r12.channel()
            boolean r0 = r0 instanceof io.netty.channel.socket.DatagramChannel
            if (r0 == 0) goto L_0x007f
            io.netty.handler.pcap.PcapWriteHandler$ChannelType r0 = io.netty.handler.pcap.PcapWriteHandler.ChannelType.UDP
            r11.channelType = r0
            io.netty.channel.Channel r0 = r12.channel()
            io.netty.channel.socket.DatagramChannel r0 = (io.netty.channel.socket.DatagramChannel) r0
            boolean r0 = r0.isConnected()
            if (r0 == 0) goto L_0x007f
            goto L_0x004d
        L_0x007f:
            io.netty.handler.pcap.PcapWriteHandler$ChannelType r0 = r11.channelType
            io.netty.handler.pcap.PcapWriteHandler$ChannelType r3 = io.netty.handler.pcap.PcapWriteHandler.ChannelType.TCP
            if (r0 != r3) goto L_0x011a
            io.netty.util.internal.logging.InternalLogger r0 = r11.logger
            java.lang.String r3 = "Initiating Fake TCP 3-Way Handshake"
            r0.debug((java.lang.String) r3)
            io.netty.buffer.ByteBufAllocator r0 = r12.alloc()
            io.netty.buffer.ByteBuf r0 = r0.buffer()
            r4 = 0
            r5 = 0
            r6 = 0
            java.net.InetSocketAddress r3 = r11.initiatorAddr     // Catch:{ all -> 0x0115 }
            int r7 = r3.getPort()     // Catch:{ all -> 0x0115 }
            java.net.InetSocketAddress r3 = r11.handlerAddr     // Catch:{ all -> 0x0115 }
            int r8 = r3.getPort()     // Catch:{ all -> 0x0115 }
            io.netty.handler.pcap.TCPPacket$TCPFlag[] r9 = new io.netty.handler.pcap.TCPPacket.TCPFlag[r1]     // Catch:{ all -> 0x0115 }
            io.netty.handler.pcap.TCPPacket$TCPFlag r10 = io.netty.handler.pcap.TCPPacket.TCPFlag.SYN     // Catch:{ all -> 0x0115 }
            r9[r2] = r10     // Catch:{ all -> 0x0115 }
            r3 = r0
            io.netty.handler.pcap.TCPPacket.writePacket(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0115 }
            java.net.InetSocketAddress r4 = r11.initiatorAddr     // Catch:{ all -> 0x0115 }
            java.net.InetSocketAddress r5 = r11.handlerAddr     // Catch:{ all -> 0x0115 }
            io.netty.buffer.ByteBufAllocator r7 = r12.alloc()     // Catch:{ all -> 0x0115 }
            r3 = r11
            r6 = r0
            r8 = r12
            r3.completeTCPWrite(r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0115 }
            r4 = 0
            r5 = 0
            r6 = 1
            java.net.InetSocketAddress r3 = r11.handlerAddr     // Catch:{ all -> 0x0115 }
            int r7 = r3.getPort()     // Catch:{ all -> 0x0115 }
            java.net.InetSocketAddress r3 = r11.initiatorAddr     // Catch:{ all -> 0x0115 }
            int r8 = r3.getPort()     // Catch:{ all -> 0x0115 }
            r3 = 2
            io.netty.handler.pcap.TCPPacket$TCPFlag[] r9 = new io.netty.handler.pcap.TCPPacket.TCPFlag[r3]     // Catch:{ all -> 0x0115 }
            r9[r2] = r10     // Catch:{ all -> 0x0115 }
            io.netty.handler.pcap.TCPPacket$TCPFlag r10 = io.netty.handler.pcap.TCPPacket.TCPFlag.ACK     // Catch:{ all -> 0x0115 }
            r9[r1] = r10     // Catch:{ all -> 0x0115 }
            r3 = r0
            io.netty.handler.pcap.TCPPacket.writePacket(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0115 }
            java.net.InetSocketAddress r4 = r11.handlerAddr     // Catch:{ all -> 0x0115 }
            java.net.InetSocketAddress r5 = r11.initiatorAddr     // Catch:{ all -> 0x0115 }
            io.netty.buffer.ByteBufAllocator r7 = r12.alloc()     // Catch:{ all -> 0x0115 }
            r3 = r11
            r6 = r0
            r8 = r12
            r3.completeTCPWrite(r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0115 }
            r4 = 0
            r5 = 1
            r6 = 1
            java.net.InetSocketAddress r3 = r11.initiatorAddr     // Catch:{ all -> 0x0115 }
            int r7 = r3.getPort()     // Catch:{ all -> 0x0115 }
            java.net.InetSocketAddress r3 = r11.handlerAddr     // Catch:{ all -> 0x0115 }
            int r8 = r3.getPort()     // Catch:{ all -> 0x0115 }
            io.netty.handler.pcap.TCPPacket$TCPFlag[] r9 = new io.netty.handler.pcap.TCPPacket.TCPFlag[r1]     // Catch:{ all -> 0x0115 }
            r9[r2] = r10     // Catch:{ all -> 0x0115 }
            r3 = r0
            io.netty.handler.pcap.TCPPacket.writePacket(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0115 }
            java.net.InetSocketAddress r4 = r11.initiatorAddr     // Catch:{ all -> 0x0115 }
            java.net.InetSocketAddress r5 = r11.handlerAddr     // Catch:{ all -> 0x0115 }
            io.netty.buffer.ByteBufAllocator r7 = r12.alloc()     // Catch:{ all -> 0x0115 }
            r3 = r11
            r6 = r0
            r8 = r12
            r3.completeTCPWrite(r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0115 }
            r0.release()
            io.netty.util.internal.logging.InternalLogger r12 = r11.logger
            java.lang.String r0 = "Finished Fake TCP 3-Way Handshake"
            r12.debug((java.lang.String) r0)
            goto L_0x011a
        L_0x0115:
            r12 = move-exception
            r0.release()
            throw r12
        L_0x011a:
            java.util.concurrent.atomic.AtomicReference<io.netty.handler.pcap.State> r12 = r11.state
            io.netty.handler.pcap.State r0 = io.netty.handler.pcap.State.WRITING
            r12.set(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.pcap.PcapWriteHandler.initializeIfNecessary(io.netty.channel.ChannelHandlerContext):void");
    }

    private void logDiscard() {
        this.logger.warn("Discarding pcap write because channel type is unknown. The channel this handler is registered on is not a SocketChannel or DatagramChannel, so the inference does not work. Please call forceTcpChannel or forceUdpChannel before registering the handler.");
    }

    private void logTCP(boolean z10, int i10, int i11, int i12, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, boolean z11) {
        if (!this.logger.isDebugEnabled()) {
            return;
        }
        if (z11) {
            this.logger.debug("Writing TCP ACK, isWriteOperation {}, Segment Number {}, Ack Number {}, Src Addr {}, Dst Addr {}", Boolean.valueOf(z10), Integer.valueOf(i11), Integer.valueOf(i12), inetSocketAddress2, inetSocketAddress);
            return;
        }
        this.logger.debug("Writing TCP Data of {} Bytes, isWriteOperation {}, Segment Number {}, Ack Number {}, Src Addr {}, Dst Addr {}", Integer.valueOf(i10), Boolean.valueOf(z10), Integer.valueOf(i11), Integer.valueOf(i12), inetSocketAddress, inetSocketAddress2);
    }

    public static void writeGlobalHeader(OutputStream outputStream2) throws IOException {
        PcapHeaders.writeGlobalHeader(outputStream2);
    }

    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        initializeIfNecessary(channelHandlerContext);
        super.channelActive(channelHandlerContext);
    }

    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        if (this.state.get() == State.INIT) {
            initializeIfNecessary(channelHandlerContext);
        }
        if (this.state.get() == State.WRITING) {
            ChannelType channelType2 = this.channelType;
            if (channelType2 == ChannelType.TCP) {
                handleTCP(channelHandlerContext, obj, false);
            } else if (channelType2 == ChannelType.UDP) {
                handleUDP(channelHandlerContext, obj);
            } else {
                logDiscard();
            }
        }
        super.channelRead(channelHandlerContext, obj);
    }

    public void close() throws IOException {
        String str;
        InternalLogger internalLogger;
        if (this.state.get() == State.CLOSED) {
            internalLogger = this.logger;
            str = "PcapWriterHandler is already closed";
        } else {
            this.pCapWriter.close();
            markClosed();
            internalLogger = this.logger;
            str = "PcapWriterHandler is now closed";
        }
        internalLogger.debug(str);
    }

    /* JADX INFO: finally extract failed */
    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th2) throws Exception {
        if (this.channelType == ChannelType.TCP) {
            ByteBuf buffer = channelHandlerContext.alloc().buffer();
            try {
                TCPPacket.writePacket(buffer, (ByteBuf) null, this.sendSegmentNumber, this.receiveSegmentNumber, this.initiatorAddr.getPort(), this.handlerAddr.getPort(), TCPPacket.TCPFlag.RST, TCPPacket.TCPFlag.ACK);
                completeTCPWrite(this.initiatorAddr, this.handlerAddr, buffer, channelHandlerContext.alloc(), channelHandlerContext);
                buffer.release();
                this.logger.debug("Sent Fake TCP RST to close connection");
            } catch (Throwable th3) {
                buffer.release();
                throw th3;
            }
        }
        close();
        channelHandlerContext.fireExceptionCaught(th2);
    }

    /* JADX INFO: finally extract failed */
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.channelType == ChannelType.TCP) {
            this.logger.debug("Starting Fake TCP FIN+ACK Flow to close connection");
            ByteBufAllocator alloc = channelHandlerContext.alloc();
            ByteBuf buffer = alloc.buffer();
            try {
                int i10 = this.sendSegmentNumber;
                int i11 = this.receiveSegmentNumber;
                int port = this.initiatorAddr.getPort();
                int port2 = this.handlerAddr.getPort();
                TCPPacket.TCPFlag tCPFlag = TCPPacket.TCPFlag.FIN;
                TCPPacket.TCPFlag tCPFlag2 = TCPPacket.TCPFlag.ACK;
                TCPPacket.writePacket(buffer, (ByteBuf) null, i10, i11, port, port2, tCPFlag, tCPFlag2);
                completeTCPWrite(this.initiatorAddr, this.handlerAddr, buffer, alloc, channelHandlerContext);
                TCPPacket.writePacket(buffer, (ByteBuf) null, this.receiveSegmentNumber, this.sendSegmentNumber, this.handlerAddr.getPort(), this.initiatorAddr.getPort(), tCPFlag, tCPFlag2);
                completeTCPWrite(this.handlerAddr, this.initiatorAddr, buffer, alloc, channelHandlerContext);
                TCPPacket.writePacket(buffer, (ByteBuf) null, this.sendSegmentNumber + 1, this.receiveSegmentNumber + 1, this.initiatorAddr.getPort(), this.handlerAddr.getPort(), tCPFlag2);
                completeTCPWrite(this.initiatorAddr, this.handlerAddr, buffer, alloc, channelHandlerContext);
                buffer.release();
                this.logger.debug("Finished Fake TCP FIN+ACK Flow to close connection");
            } catch (Throwable th2) {
                buffer.release();
                throw th2;
            }
        }
        close();
        super.handlerRemoved(channelHandlerContext);
    }

    public boolean isWriting() {
        return this.state.get() == State.WRITING;
    }

    /* access modifiers changed from: package-private */
    public void markClosed() {
        State state2 = this.state.get();
        State state3 = State.CLOSED;
        if (state2 != state3) {
            this.state.set(state3);
        }
    }

    /* access modifiers changed from: package-private */
    public OutputStream outputStream() {
        return this.outputStream;
    }

    /* access modifiers changed from: package-private */
    public PcapWriter pCapWriter() {
        return this.pCapWriter;
    }

    public void pause() {
        if (!o.a(this.state, State.WRITING, State.PAUSED)) {
            throw new IllegalStateException("State must be 'STARTED' to pause but current state is: " + this.state);
        }
    }

    public void resume() {
        if (!o.a(this.state, State.PAUSED, State.WRITING)) {
            throw new IllegalStateException("State must be 'PAUSED' to resume but current state is: " + this.state);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean sharedOutputStream() {
        return this.sharedOutputStream;
    }

    /* access modifiers changed from: package-private */
    public State state() {
        return this.state.get();
    }

    public String toString() {
        return "PcapWriteHandler{captureZeroByte=" + this.captureZeroByte + ", writePcapGlobalHeader=" + this.writePcapGlobalHeader + ", sharedOutputStream=" + this.sharedOutputStream + ", sendSegmentNumber=" + this.sendSegmentNumber + ", receiveSegmentNumber=" + this.receiveSegmentNumber + ", channelType=" + this.channelType + ", initiatorAddr=" + this.initiatorAddr + ", handlerAddr=" + this.handlerAddr + ", isServerPipeline=" + this.isServerPipeline + ", state=" + this.state + '}';
    }

    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        if (this.state.get() == State.INIT) {
            initializeIfNecessary(channelHandlerContext);
        }
        if (this.state.get() == State.WRITING) {
            ChannelType channelType2 = this.channelType;
            if (channelType2 == ChannelType.TCP) {
                handleTCP(channelHandlerContext, obj, true);
            } else if (channelType2 == ChannelType.UDP) {
                handleUDP(channelHandlerContext, obj);
            } else {
                logDiscard();
            }
        }
        super.write(channelHandlerContext, obj, channelPromise);
    }
}
