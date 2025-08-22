package io.netty.channel.epoll;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.channel.AddressedEnvelope;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultAddressedEnvelope;
import io.netty.channel.epoll.AbstractEpollChannel;
import io.netty.channel.epoll.NativeDatagramPacketArray;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.socket.DatagramPacket;
import io.netty.channel.socket.InternetProtocolFamily;
import io.netty.channel.unix.Errors;
import io.netty.channel.unix.SegmentedDatagramPacket;
import io.netty.channel.unix.UnixChannelUtil;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.UncheckedBooleanSupplier;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.RecyclableArrayList;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.PortUnreachableException;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.UnresolvedAddressException;
import kotlin.text.y;

public final class EpollDatagramChannel extends AbstractEpollChannel implements DatagramChannel {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String EXPECTED_TYPES;
    private static final ChannelMetadata METADATA = new ChannelMetadata(true, 16);
    private final EpollDatagramChannelConfig config;
    private volatile boolean connected;

    final class EpollDatagramChannelUnsafe extends AbstractEpollChannel.AbstractEpollUnsafe {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        EpollDatagramChannelUnsafe() {
            super();
        }

        /* access modifiers changed from: package-private */
        public void epollInReady() {
            boolean isConnected;
            boolean z10;
            EpollDatagramChannelConfig config = EpollDatagramChannel.this.config();
            if (EpollDatagramChannel.this.shouldBreakEpollInReady(config)) {
                clearEpollIn0();
                return;
            }
            EpollRecvByteAllocatorHandle recvBufAllocHandle = recvBufAllocHandle();
            recvBufAllocHandle.edgeTriggered(EpollDatagramChannel.this.isFlagSet(Native.EPOLLET));
            ChannelPipeline pipeline = EpollDatagramChannel.this.pipeline();
            ByteBufAllocator allocator = config.getAllocator();
            recvBufAllocHandle.reset(config);
            epollInBefore();
            try {
                isConnected = EpollDatagramChannel.this.isConnected();
                do {
                    int maxDatagramPayloadSize = EpollDatagramChannel.this.config().getMaxDatagramPayloadSize();
                    ByteBuf allocate = recvBufAllocHandle.allocate(allocator);
                    int writableBytes = Native.IS_SUPPORTING_RECVMMSG ? maxDatagramPayloadSize == 0 ? 1 : allocate.writableBytes() / maxDatagramPayloadSize : 0;
                    if (writableBytes <= 1) {
                        if (isConnected) {
                            if (!config.isUdpGro()) {
                                z10 = EpollDatagramChannel.this.connectedRead(recvBufAllocHandle, allocate, maxDatagramPayloadSize);
                            }
                        }
                        EpollDatagramChannel epollDatagramChannel = EpollDatagramChannel.this;
                        z10 = epollDatagramChannel.recvmsg(recvBufAllocHandle, epollDatagramChannel.cleanDatagramPacketArray(), allocate);
                    } else {
                        EpollDatagramChannel epollDatagramChannel2 = EpollDatagramChannel.this;
                        z10 = epollDatagramChannel2.scatteringRead(recvBufAllocHandle, epollDatagramChannel2.cleanDatagramPacketArray(), allocate, maxDatagramPayloadSize, writableBytes);
                    }
                    if (!z10) {
                        break;
                    }
                    this.readPending = false;
                } while (recvBufAllocHandle.continueReading(UncheckedBooleanSupplier.TRUE_SUPPLIER));
                th = null;
            } catch (Errors.NativeIoException e10) {
                if (isConnected) {
                    throw EpollDatagramChannel.this.translateForConnected(e10);
                }
                throw e10;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                recvBufAllocHandle.readComplete();
                pipeline.fireChannelReadComplete();
                if (th != null) {
                    pipeline.fireExceptionCaught(th);
                }
            } finally {
                epollInFinally(config);
            }
        }
    }

    static {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" (expected: ");
        sb2.append(StringUtil.simpleClassName((Class<?>) DatagramPacket.class));
        sb2.append(", ");
        sb2.append(StringUtil.simpleClassName((Class<?>) AddressedEnvelope.class));
        sb2.append(y.f92898e);
        Class<ByteBuf> cls = ByteBuf.class;
        sb2.append(StringUtil.simpleClassName((Class<?>) cls));
        sb2.append(", ");
        sb2.append(StringUtil.simpleClassName((Class<?>) InetSocketAddress.class));
        sb2.append(">, ");
        sb2.append(StringUtil.simpleClassName((Class<?>) cls));
        sb2.append(')');
        EXPECTED_TYPES = sb2.toString();
    }

    public EpollDatagramChannel() {
        this((InternetProtocolFamily) null);
    }

    public EpollDatagramChannel(int i10) {
        this(new LinuxSocket(i10), true);
    }

    private EpollDatagramChannel(LinuxSocket linuxSocket, boolean z10) {
        super((Channel) null, linuxSocket, z10);
        this.config = new EpollDatagramChannelConfig(this);
    }

    public EpollDatagramChannel(InternetProtocolFamily internetProtocolFamily) {
        this(LinuxSocket.newSocketDgram(internetProtocolFamily), false);
    }

    private static void addDatagramPacketToOut(DatagramPacket datagramPacket, RecyclableArrayList recyclableArrayList) {
        if (datagramPacket instanceof SegmentedDatagramPacket) {
            SegmentedDatagramPacket segmentedDatagramPacket = (SegmentedDatagramPacket) datagramPacket;
            ByteBuf byteBuf = (ByteBuf) segmentedDatagramPacket.content();
            InetSocketAddress inetSocketAddress = (InetSocketAddress) segmentedDatagramPacket.recipient();
            InetSocketAddress inetSocketAddress2 = (InetSocketAddress) segmentedDatagramPacket.sender();
            int segmentSize = segmentedDatagramPacket.segmentSize();
            do {
                recyclableArrayList.add(new DatagramPacket(byteBuf.readRetainedSlice(Math.min(byteBuf.readableBytes(), segmentSize)), inetSocketAddress, inetSocketAddress2));
            } while (byteBuf.isReadable());
            segmentedDatagramPacket.release();
            return;
        }
        recyclableArrayList.add(datagramPacket);
    }

    private static void checkUnresolved(AddressedEnvelope<?, ?> addressedEnvelope) {
        if ((addressedEnvelope.recipient() instanceof InetSocketAddress) && ((InetSocketAddress) addressedEnvelope.recipient()).isUnresolved()) {
            throw new UnresolvedAddressException();
        }
    }

    /* access modifiers changed from: private */
    public NativeDatagramPacketArray cleanDatagramPacketArray() {
        return ((EpollEventLoop) eventLoop()).cleanDatagramPacketArray();
    }

    /* access modifiers changed from: private */
    public boolean connectedRead(EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandle, ByteBuf byteBuf, int i10) throws Exception {
        int i11;
        int i12;
        if (i10 != 0) {
            try {
                i11 = Math.min(byteBuf.writableBytes(), i10);
            } catch (Throwable th2) {
                if (byteBuf != null) {
                    byteBuf.release();
                }
                throw th2;
            }
        } else {
            i11 = byteBuf.writableBytes();
        }
        epollRecvByteAllocatorHandle.attemptedBytesRead(i11);
        int writerIndex = byteBuf.writerIndex();
        if (byteBuf.hasMemoryAddress()) {
            i12 = this.socket.recvAddress(byteBuf.memoryAddress(), writerIndex, writerIndex + i11);
        } else {
            ByteBuffer internalNioBuffer = byteBuf.internalNioBuffer(writerIndex, i11);
            i12 = this.socket.recv(internalNioBuffer, internalNioBuffer.position(), internalNioBuffer.limit());
        }
        if (i12 <= 0) {
            epollRecvByteAllocatorHandle.lastBytesRead(i12);
            byteBuf.release();
            return false;
        }
        byteBuf.writerIndex(writerIndex + i12);
        if (i10 <= 0) {
            i11 = i12;
        }
        epollRecvByteAllocatorHandle.lastBytesRead(i11);
        DatagramPacket datagramPacket = new DatagramPacket(byteBuf, localAddress(), remoteAddress());
        epollRecvByteAllocatorHandle.incMessagesRead(1);
        pipeline().fireChannelRead(datagramPacket);
        return true;
    }

    private boolean doWriteMessage(Object obj) throws Exception {
        InetSocketAddress inetSocketAddress;
        ByteBuf byteBuf;
        if (obj instanceof AddressedEnvelope) {
            AddressedEnvelope addressedEnvelope = (AddressedEnvelope) obj;
            byteBuf = (ByteBuf) addressedEnvelope.content();
            inetSocketAddress = (InetSocketAddress) addressedEnvelope.recipient();
        } else {
            byteBuf = (ByteBuf) obj;
            inetSocketAddress = null;
        }
        return byteBuf.readableBytes() == 0 || doWriteOrSendBytes(byteBuf, inetSocketAddress, false) > 0;
    }

    public static boolean isSegmentedDatagramPacketSupported() {
        return Epoll.isAvailable() && Native.IS_SUPPORTING_SENDMMSG && Native.IS_SUPPORTING_UDP_SEGMENT;
    }

    /* access modifiers changed from: private */
    public void joinGroup0(InetAddress inetAddress, NetworkInterface networkInterface, InetAddress inetAddress2, ChannelPromise channelPromise) {
        try {
            this.socket.joinGroup(inetAddress, networkInterface, inetAddress2);
            channelPromise.setSuccess();
        } catch (IOException e10) {
            channelPromise.setFailure(e10);
        }
    }

    /* access modifiers changed from: private */
    public void leaveGroup0(InetAddress inetAddress, NetworkInterface networkInterface, InetAddress inetAddress2, ChannelPromise channelPromise) {
        try {
            this.socket.leaveGroup(inetAddress, networkInterface, inetAddress2);
            channelPromise.setSuccess();
        } catch (IOException e10) {
            channelPromise.setFailure(e10);
        }
    }

    private static void processPacket(ChannelPipeline channelPipeline, EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandle, int i10, DatagramPacket datagramPacket) {
        epollRecvByteAllocatorHandle.lastBytesRead(Math.max(1, i10));
        epollRecvByteAllocatorHandle.incMessagesRead(1);
        channelPipeline.fireChannelRead(datagramPacket);
    }

    private static void processPacketList(ChannelPipeline channelPipeline, EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandle, int i10, RecyclableArrayList recyclableArrayList) {
        int size = recyclableArrayList.size();
        epollRecvByteAllocatorHandle.lastBytesRead(Math.max(1, i10));
        epollRecvByteAllocatorHandle.incMessagesRead(size);
        for (int i11 = 0; i11 < size; i11++) {
            channelPipeline.fireChannelRead(recyclableArrayList.set(i11, Unpooled.EMPTY_BUFFER));
        }
    }

    /* access modifiers changed from: private */
    public boolean recvmsg(EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandle, NativeDatagramPacketArray nativeDatagramPacketArray, ByteBuf byteBuf) throws IOException {
        RecyclableArrayList recyclableArrayList = null;
        try {
            int writableBytes = byteBuf.writableBytes();
            nativeDatagramPacketArray.addWritable(byteBuf, byteBuf.writerIndex(), writableBytes);
            epollRecvByteAllocatorHandle.attemptedBytesRead(writableBytes);
            NativeDatagramPacketArray.NativeDatagramPacket nativeDatagramPacket = nativeDatagramPacketArray.packets()[0];
            int recvmsg = this.socket.recvmsg(nativeDatagramPacket);
            if (!nativeDatagramPacket.hasSender()) {
                epollRecvByteAllocatorHandle.lastBytesRead(-1);
                releaseAndRecycle(byteBuf, (RecyclableArrayList) null);
                return false;
            }
            byteBuf.writerIndex(recvmsg);
            DatagramPacket newDatagramPacket = nativeDatagramPacket.newDatagramPacket(byteBuf, localAddress());
            if (!(newDatagramPacket instanceof SegmentedDatagramPacket)) {
                processPacket(pipeline(), epollRecvByteAllocatorHandle, recvmsg, newDatagramPacket);
            } else {
                RecyclableArrayList newInstance = RecyclableArrayList.newInstance();
                try {
                    addDatagramPacketToOut(newDatagramPacket, newInstance);
                    processPacketList(pipeline(), epollRecvByteAllocatorHandle, recvmsg, newInstance);
                    newInstance.recycle();
                } catch (Throwable th2) {
                    th = th2;
                    recyclableArrayList = newInstance;
                    releaseAndRecycle(byteBuf, recyclableArrayList);
                    throw th;
                }
            }
            releaseAndRecycle(byteBuf, (RecyclableArrayList) null);
            return true;
        } catch (Throwable th3) {
            th = th3;
            releaseAndRecycle(byteBuf, recyclableArrayList);
            throw th;
        }
    }

    private static void releaseAndRecycle(ByteBuf byteBuf, RecyclableArrayList recyclableArrayList) {
        if (byteBuf != null) {
            byteBuf.release();
        }
        if (recyclableArrayList != null) {
            for (int i10 = 0; i10 < recyclableArrayList.size(); i10++) {
                ReferenceCountUtil.release(recyclableArrayList.get(i10));
            }
            recyclableArrayList.recycle();
        }
    }

    /* access modifiers changed from: private */
    public boolean scatteringRead(EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandle, NativeDatagramPacketArray nativeDatagramPacketArray, ByteBuf byteBuf, int i10, int i11) throws IOException {
        RecyclableArrayList recyclableArrayList = null;
        try {
            int writerIndex = byteBuf.writerIndex();
            int i12 = 0;
            int i13 = 0;
            while (true) {
                if (i13 >= i11) {
                    break;
                } else if (!nativeDatagramPacketArray.addWritable(byteBuf, writerIndex, i10)) {
                    break;
                } else {
                    i13++;
                    writerIndex += i10;
                }
            }
            epollRecvByteAllocatorHandle.attemptedBytesRead(writerIndex - byteBuf.writerIndex());
            NativeDatagramPacketArray.NativeDatagramPacket[] packets = nativeDatagramPacketArray.packets();
            int recvmmsg = this.socket.recvmmsg(packets, 0, nativeDatagramPacketArray.count());
            if (recvmmsg == 0) {
                epollRecvByteAllocatorHandle.lastBytesRead(-1);
                releaseAndRecycle(byteBuf, (RecyclableArrayList) null);
                return false;
            }
            InetSocketAddress localAddress = localAddress();
            int i14 = recvmmsg * i10;
            byteBuf.writerIndex(byteBuf.writerIndex() + i14);
            if (recvmmsg == 1) {
                DatagramPacket newDatagramPacket = packets[0].newDatagramPacket(byteBuf, localAddress);
                if (!(newDatagramPacket instanceof SegmentedDatagramPacket)) {
                    processPacket(pipeline(), epollRecvByteAllocatorHandle, i10, newDatagramPacket);
                    releaseAndRecycle(byteBuf, (RecyclableArrayList) null);
                    return true;
                }
            }
            RecyclableArrayList newInstance = RecyclableArrayList.newInstance();
            while (i12 < recvmmsg) {
                try {
                    DatagramPacket newDatagramPacket2 = packets[i12].newDatagramPacket(byteBuf, localAddress);
                    byteBuf.skipBytes(i10);
                    addDatagramPacketToOut(newDatagramPacket2, newInstance);
                    i12++;
                } catch (Throwable th2) {
                    th = th2;
                    recyclableArrayList = newInstance;
                    releaseAndRecycle(byteBuf, recyclableArrayList);
                    throw th;
                }
            }
            byteBuf.release();
            try {
                processPacketList(pipeline(), epollRecvByteAllocatorHandle, i14, newInstance);
                newInstance.recycle();
                releaseAndRecycle((ByteBuf) null, (RecyclableArrayList) null);
                return true;
            } catch (Throwable th3) {
                th = th3;
                byteBuf = null;
                recyclableArrayList = newInstance;
                releaseAndRecycle(byteBuf, recyclableArrayList);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            releaseAndRecycle(byteBuf, recyclableArrayList);
            throw th;
        }
    }

    /* access modifiers changed from: private */
    public IOException translateForConnected(Errors.NativeIoException nativeIoException) {
        if (nativeIoException.expectedErr() != Errors.ERROR_ECONNREFUSED_NEGATIVE) {
            return nativeIoException;
        }
        PortUnreachableException portUnreachableException = new PortUnreachableException(nativeIoException.getMessage());
        portUnreachableException.initCause(nativeIoException);
        return portUnreachableException;
    }

    public ChannelFuture block(InetAddress inetAddress, InetAddress inetAddress2) {
        return block(inetAddress, inetAddress2, newPromise());
    }

    public ChannelFuture block(InetAddress inetAddress, InetAddress inetAddress2, ChannelPromise channelPromise) {
        try {
            return block(inetAddress, NetworkInterface.getByInetAddress(localAddress().getAddress()), inetAddress2, channelPromise);
        } catch (Throwable th2) {
            channelPromise.setFailure(th2);
            return channelPromise;
        }
    }

    public ChannelFuture block(InetAddress inetAddress, NetworkInterface networkInterface, InetAddress inetAddress2) {
        return block(inetAddress, networkInterface, inetAddress2, newPromise());
    }

    public ChannelFuture block(InetAddress inetAddress, NetworkInterface networkInterface, InetAddress inetAddress2, ChannelPromise channelPromise) {
        ObjectUtil.checkNotNull(inetAddress, "multicastAddress");
        ObjectUtil.checkNotNull(inetAddress2, "sourceToBlock");
        ObjectUtil.checkNotNull(networkInterface, "networkInterface");
        channelPromise.setFailure(new UnsupportedOperationException("Multicast block not supported"));
        return channelPromise;
    }

    public EpollDatagramChannelConfig config() {
        return this.config;
    }

    /* access modifiers changed from: protected */
    public void doBind(SocketAddress socketAddress) throws Exception {
        if (socketAddress instanceof InetSocketAddress) {
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddress;
            if (inetSocketAddress.getAddress().isAnyLocalAddress() && (inetSocketAddress.getAddress() instanceof Inet4Address) && this.socket.family() == InternetProtocolFamily.IPv6) {
                socketAddress = new InetSocketAddress(Native.INET6_ANY, inetSocketAddress.getPort());
            }
        }
        super.doBind(socketAddress);
        this.active = true;
    }

    /* access modifiers changed from: protected */
    public void doClose() throws Exception {
        super.doClose();
        this.connected = false;
    }

    /* access modifiers changed from: protected */
    public boolean doConnect(SocketAddress socketAddress, SocketAddress socketAddress2) throws Exception {
        if (!super.doConnect(socketAddress, socketAddress2)) {
            return false;
        }
        this.connected = true;
        return true;
    }

    /* access modifiers changed from: protected */
    public void doDisconnect() throws Exception {
        this.socket.disconnect();
        this.active = false;
        this.connected = false;
        resetCachedAddresses();
    }

    /* access modifiers changed from: protected */
    public void doWrite(ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        int maxMessagesPerWrite = maxMessagesPerWrite();
        while (true) {
            if (maxMessagesPerWrite <= 0) {
                break;
            }
            Object current = channelOutboundBuffer.current();
            if (current == null) {
                break;
            }
            try {
                int i10 = 0;
                if ((Native.IS_SUPPORTING_SENDMMSG && channelOutboundBuffer.size() > 1) || (channelOutboundBuffer.current() instanceof SegmentedDatagramPacket)) {
                    NativeDatagramPacketArray cleanDatagramPacketArray = cleanDatagramPacketArray();
                    cleanDatagramPacketArray.add(channelOutboundBuffer, isConnected(), maxMessagesPerWrite);
                    int count = cleanDatagramPacketArray.count();
                    if (count >= 1) {
                        int sendmmsg = this.socket.sendmmsg(cleanDatagramPacketArray.packets(), 0, count);
                        if (sendmmsg == 0) {
                            break;
                        }
                        while (i10 < sendmmsg) {
                            channelOutboundBuffer.remove();
                            i10++;
                        }
                        maxMessagesPerWrite -= sendmmsg;
                    }
                }
                int writeSpinCount = config().getWriteSpinCount();
                while (true) {
                    if (writeSpinCount <= 0) {
                        break;
                    } else if (doWriteMessage(current)) {
                        i10 = 1;
                        break;
                    } else {
                        writeSpinCount--;
                    }
                }
                if (i10 == 0) {
                    break;
                }
                channelOutboundBuffer.remove();
                maxMessagesPerWrite--;
            } catch (IOException e10) {
                maxMessagesPerWrite--;
                channelOutboundBuffer.remove(e10);
            }
        }
        if (channelOutboundBuffer.isEmpty()) {
            clearFlag(Native.EPOLLOUT);
        } else {
            setFlag(Native.EPOLLOUT);
        }
    }

    /* access modifiers changed from: protected */
    public Object filterOutboundMessage(Object obj) {
        if (obj instanceof SegmentedDatagramPacket) {
            if (Native.IS_SUPPORTING_UDP_SEGMENT) {
                SegmentedDatagramPacket segmentedDatagramPacket = (SegmentedDatagramPacket) obj;
                checkUnresolved(segmentedDatagramPacket);
                ByteBuf byteBuf = (ByteBuf) segmentedDatagramPacket.content();
                return UnixChannelUtil.isBufferCopyNeededForWrite(byteBuf) ? segmentedDatagramPacket.replace(newDirectBuffer(segmentedDatagramPacket, byteBuf)) : obj;
            }
            throw new UnsupportedOperationException("unsupported message type: " + StringUtil.simpleClassName(obj) + EXPECTED_TYPES);
        } else if (obj instanceof DatagramPacket) {
            DatagramPacket datagramPacket = (DatagramPacket) obj;
            checkUnresolved(datagramPacket);
            ByteBuf byteBuf2 = (ByteBuf) datagramPacket.content();
            return UnixChannelUtil.isBufferCopyNeededForWrite(byteBuf2) ? new DatagramPacket(newDirectBuffer(datagramPacket, byteBuf2), (InetSocketAddress) datagramPacket.recipient()) : obj;
        } else if (obj instanceof ByteBuf) {
            ByteBuf byteBuf3 = (ByteBuf) obj;
            return UnixChannelUtil.isBufferCopyNeededForWrite(byteBuf3) ? newDirectBuffer(byteBuf3) : byteBuf3;
        } else {
            if (obj instanceof AddressedEnvelope) {
                AddressedEnvelope addressedEnvelope = (AddressedEnvelope) obj;
                checkUnresolved(addressedEnvelope);
                if ((addressedEnvelope.content() instanceof ByteBuf) && (addressedEnvelope.recipient() == null || (addressedEnvelope.recipient() instanceof InetSocketAddress))) {
                    ByteBuf byteBuf4 = (ByteBuf) addressedEnvelope.content();
                    return UnixChannelUtil.isBufferCopyNeededForWrite(byteBuf4) ? new DefaultAddressedEnvelope(newDirectBuffer(addressedEnvelope, byteBuf4), (InetSocketAddress) addressedEnvelope.recipient()) : addressedEnvelope;
                }
            }
            throw new UnsupportedOperationException("unsupported message type: " + StringUtil.simpleClassName(obj) + EXPECTED_TYPES);
        }
    }

    public boolean isActive() {
        return this.socket.isOpen() && ((this.config.getActiveOnOpen() && isRegistered()) || this.active);
    }

    public boolean isConnected() {
        return this.connected;
    }

    public /* bridge */ /* synthetic */ boolean isOpen() {
        return super.isOpen();
    }

    public ChannelFuture joinGroup(InetAddress inetAddress) {
        return joinGroup(inetAddress, newPromise());
    }

    public ChannelFuture joinGroup(InetAddress inetAddress, ChannelPromise channelPromise) {
        try {
            NetworkInterface networkInterface = config().getNetworkInterface();
            if (networkInterface == null) {
                networkInterface = NetworkInterface.getByInetAddress(localAddress().getAddress());
            }
            return joinGroup(inetAddress, networkInterface, (InetAddress) null, channelPromise);
        } catch (IOException e10) {
            channelPromise.setFailure(e10);
            return channelPromise;
        }
    }

    public ChannelFuture joinGroup(InetAddress inetAddress, NetworkInterface networkInterface, InetAddress inetAddress2) {
        return joinGroup(inetAddress, networkInterface, inetAddress2, newPromise());
    }

    public ChannelFuture joinGroup(InetAddress inetAddress, NetworkInterface networkInterface, InetAddress inetAddress2, ChannelPromise channelPromise) {
        ObjectUtil.checkNotNull(inetAddress, "multicastAddress");
        ObjectUtil.checkNotNull(networkInterface, "networkInterface");
        if (eventLoop().inEventLoop()) {
            joinGroup0(inetAddress, networkInterface, inetAddress2, channelPromise);
        } else {
            final InetAddress inetAddress3 = inetAddress;
            final NetworkInterface networkInterface2 = networkInterface;
            final InetAddress inetAddress4 = inetAddress2;
            final ChannelPromise channelPromise2 = channelPromise;
            eventLoop().execute(new Runnable() {
                public void run() {
                    EpollDatagramChannel.this.joinGroup0(inetAddress3, networkInterface2, inetAddress4, channelPromise2);
                }
            });
        }
        return channelPromise;
    }

    public ChannelFuture joinGroup(InetSocketAddress inetSocketAddress, NetworkInterface networkInterface) {
        return joinGroup(inetSocketAddress, networkInterface, newPromise());
    }

    public ChannelFuture joinGroup(InetSocketAddress inetSocketAddress, NetworkInterface networkInterface, ChannelPromise channelPromise) {
        return joinGroup(inetSocketAddress.getAddress(), networkInterface, (InetAddress) null, channelPromise);
    }

    public ChannelFuture leaveGroup(InetAddress inetAddress) {
        return leaveGroup(inetAddress, newPromise());
    }

    public ChannelFuture leaveGroup(InetAddress inetAddress, ChannelPromise channelPromise) {
        try {
            return leaveGroup(inetAddress, NetworkInterface.getByInetAddress(localAddress().getAddress()), (InetAddress) null, channelPromise);
        } catch (IOException e10) {
            channelPromise.setFailure(e10);
            return channelPromise;
        }
    }

    public ChannelFuture leaveGroup(InetAddress inetAddress, NetworkInterface networkInterface, InetAddress inetAddress2) {
        return leaveGroup(inetAddress, networkInterface, inetAddress2, newPromise());
    }

    public ChannelFuture leaveGroup(InetAddress inetAddress, NetworkInterface networkInterface, InetAddress inetAddress2, ChannelPromise channelPromise) {
        ObjectUtil.checkNotNull(inetAddress, "multicastAddress");
        ObjectUtil.checkNotNull(networkInterface, "networkInterface");
        if (eventLoop().inEventLoop()) {
            leaveGroup0(inetAddress, networkInterface, inetAddress2, channelPromise);
        } else {
            final InetAddress inetAddress3 = inetAddress;
            final NetworkInterface networkInterface2 = networkInterface;
            final InetAddress inetAddress4 = inetAddress2;
            final ChannelPromise channelPromise2 = channelPromise;
            eventLoop().execute(new Runnable() {
                public void run() {
                    EpollDatagramChannel.this.leaveGroup0(inetAddress3, networkInterface2, inetAddress4, channelPromise2);
                }
            });
        }
        return channelPromise;
    }

    public ChannelFuture leaveGroup(InetSocketAddress inetSocketAddress, NetworkInterface networkInterface) {
        return leaveGroup(inetSocketAddress, networkInterface, newPromise());
    }

    public ChannelFuture leaveGroup(InetSocketAddress inetSocketAddress, NetworkInterface networkInterface, ChannelPromise channelPromise) {
        return leaveGroup(inetSocketAddress.getAddress(), networkInterface, (InetAddress) null, channelPromise);
    }

    public InetSocketAddress localAddress() {
        return (InetSocketAddress) super.localAddress();
    }

    public ChannelMetadata metadata() {
        return METADATA;
    }

    /* access modifiers changed from: protected */
    public AbstractEpollChannel.AbstractEpollUnsafe newUnsafe() {
        return new EpollDatagramChannelUnsafe();
    }

    public InetSocketAddress remoteAddress() {
        return (InetSocketAddress) super.remoteAddress();
    }
}
