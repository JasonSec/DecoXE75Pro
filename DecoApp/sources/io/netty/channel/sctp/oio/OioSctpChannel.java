package io.netty.channel.sctp.oio;

import com.sun.nio.sctp.Association;
import com.sun.nio.sctp.MessageInfo;
import com.sun.nio.sctp.NotificationHandler;
import com.tplink.apps.network.kasa.base.devices.light.AbstractLight;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerPermissionType;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPromise;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.oio.AbstractOioMessageChannel;
import io.netty.channel.sctp.DefaultSctpChannelConfig;
import io.netty.channel.sctp.SctpChannel;
import io.netty.channel.sctp.SctpChannelConfig;
import io.netty.channel.sctp.SctpMessage;
import io.netty.channel.sctp.SctpNotificationHandler;
import io.netty.channel.sctp.SctpServerChannel;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Deprecated
public class OioSctpChannel extends AbstractOioMessageChannel implements SctpChannel {
    private static final String EXPECTED_TYPE = (" (expected: " + StringUtil.simpleClassName((Class<?>) SctpMessage.class) + ')');
    private static final ChannelMetadata METADATA = new ChannelMetadata(false);
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) OioSctpChannel.class);

    /* renamed from: ch  reason: collision with root package name */
    private final com.sun.nio.sctp.SctpChannel f33216ch;
    private final SctpChannelConfig config;
    private final Selector connectSelector;
    private final NotificationHandler<?> notificationHandler;
    private final Selector readSelector;
    private final Selector writeSelector;

    private final class OioSctpChannelConfig extends DefaultSctpChannelConfig {
        private OioSctpChannelConfig(OioSctpChannel oioSctpChannel, com.sun.nio.sctp.SctpChannel sctpChannel) {
            super(oioSctpChannel, sctpChannel);
        }

        /* access modifiers changed from: protected */
        public void autoReadCleared() {
            OioSctpChannel.this.clearReadPending();
        }
    }

    public OioSctpChannel() {
        this(openChannel());
    }

    public OioSctpChannel(com.sun.nio.sctp.SctpChannel sctpChannel) {
        this((Channel) null, sctpChannel);
    }

    public OioSctpChannel(Channel channel, com.sun.nio.sctp.SctpChannel sctpChannel) {
        super(channel);
        this.f33216ch = sctpChannel;
        try {
            sctpChannel.configureBlocking(false);
            Selector open = Selector.open();
            this.readSelector = open;
            Selector open2 = Selector.open();
            this.writeSelector = open2;
            Selector open3 = Selector.open();
            this.connectSelector = open3;
            sctpChannel.register(open, 1);
            sctpChannel.register(open2, 4);
            sctpChannel.register(open3, 8);
            this.config = new OioSctpChannelConfig(this, sctpChannel);
            this.notificationHandler = new SctpNotificationHandler(this);
        } catch (Exception e10) {
            throw new ChannelException("failed to initialize a sctp channel", e10);
        } catch (Throwable th2) {
            try {
                sctpChannel.close();
            } catch (IOException e11) {
                logger.warn("Failed to close a sctp channel.", (Throwable) e11);
            }
            throw th2;
        }
    }

    private static void closeSelector(String str, Selector selector) {
        try {
            selector.close();
        } catch (IOException e10) {
            if (logger.isWarnEnabled()) {
                InternalLogger internalLogger = logger;
                internalLogger.warn("Failed to close a " + str + " selector.", (Throwable) e10);
            }
        }
    }

    private static com.sun.nio.sctp.SctpChannel openChannel() {
        try {
            return com.sun.nio.sctp.SctpChannel.open();
        } catch (IOException e10) {
            throw new ChannelException("Failed to open a sctp channel.", e10);
        }
    }

    public Set<InetSocketAddress> allLocalAddresses() {
        try {
            Set<SocketAddress> allLocalAddresses = this.f33216ch.getAllLocalAddresses();
            LinkedHashSet linkedHashSet = new LinkedHashSet(allLocalAddresses.size());
            for (SocketAddress socketAddress : allLocalAddresses) {
                linkedHashSet.add((InetSocketAddress) socketAddress);
            }
            return linkedHashSet;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    public Set<InetSocketAddress> allRemoteAddresses() {
        try {
            Set<SocketAddress> remoteAddresses = this.f33216ch.getRemoteAddresses();
            LinkedHashSet linkedHashSet = new LinkedHashSet(remoteAddresses.size());
            for (SocketAddress socketAddress : remoteAddresses) {
                linkedHashSet.add((InetSocketAddress) socketAddress);
            }
            return linkedHashSet;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    public Association association() {
        try {
            return this.f33216ch.association();
        } catch (IOException unused) {
            return null;
        }
    }

    public ChannelFuture bindAddress(InetAddress inetAddress) {
        return bindAddress(inetAddress, newPromise());
    }

    public ChannelFuture bindAddress(final InetAddress inetAddress, final ChannelPromise channelPromise) {
        if (eventLoop().inEventLoop()) {
            try {
                this.f33216ch.bindAddress(inetAddress);
                channelPromise.setSuccess();
            } catch (Throwable th2) {
                channelPromise.setFailure(th2);
            }
        } else {
            eventLoop().execute(new Runnable() {
                public void run() {
                    OioSctpChannel.this.bindAddress(inetAddress, channelPromise);
                }
            });
        }
        return channelPromise;
    }

    public SctpChannelConfig config() {
        return this.config;
    }

    /* access modifiers changed from: protected */
    public void doBind(SocketAddress socketAddress) throws Exception {
        this.f33216ch.bind(socketAddress);
    }

    /* access modifiers changed from: protected */
    public void doClose() throws Exception {
        closeSelector("read", this.readSelector);
        closeSelector(ManagerPermissionType.EDIT, this.writeSelector);
        closeSelector(AbstractLight.CONNECT, this.connectSelector);
        this.f33216ch.close();
    }

    /* access modifiers changed from: protected */
    public void doConnect(SocketAddress socketAddress, SocketAddress socketAddress2) throws Exception {
        if (socketAddress2 != null) {
            this.f33216ch.bind(socketAddress2);
        }
        try {
            this.f33216ch.connect(socketAddress);
            boolean z10 = false;
            while (!z10) {
                if (this.connectSelector.select(1000) >= 0) {
                    Set<SelectionKey> selectedKeys = this.connectSelector.selectedKeys();
                    Iterator<SelectionKey> it2 = selectedKeys.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (it2.next().isConnectable()) {
                                selectedKeys.clear();
                                z10 = true;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    selectedKeys.clear();
                }
            }
            if (this.f33216ch.finishConnect()) {
            }
        } finally {
            doClose();
        }
    }

    /* access modifiers changed from: protected */
    public void doDisconnect() throws Exception {
        doClose();
    }

    /* access modifiers changed from: protected */
    public int doReadMessages(List<Object> list) throws Exception {
        if (!this.readSelector.isOpen()) {
            return 0;
        }
        if (!(this.readSelector.select(1000) > 0)) {
            return 0;
        }
        this.readSelector.selectedKeys().clear();
        RecvByteBufAllocator.Handle recvBufAllocHandle = unsafe().recvBufAllocHandle();
        ByteBuf allocate = recvBufAllocHandle.allocate(config().getAllocator());
        try {
            ByteBuffer nioBuffer = allocate.nioBuffer(allocate.writerIndex(), allocate.writableBytes());
            MessageInfo receive = this.f33216ch.receive(nioBuffer, (Object) null, this.notificationHandler);
            if (receive == null) {
                return 0;
            }
            nioBuffer.flip();
            recvBufAllocHandle.lastBytesRead(nioBuffer.remaining());
            list.add(new SctpMessage(receive, allocate.writerIndex(allocate.writerIndex() + recvBufAllocHandle.lastBytesRead())));
            return 1;
        } catch (Throwable th2) {
            PlatformDependent.throwException(th2);
            return 0;
        } finally {
            allocate.release();
        }
    }

    /* access modifiers changed from: protected */
    public void doWrite(ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        ByteBuffer byteBuffer;
        if (this.writeSelector.isOpen()) {
            int size = channelOutboundBuffer.size();
            if (this.writeSelector.select(1000) > 0) {
                Set<SelectionKey> selectedKeys = this.writeSelector.selectedKeys();
                if (!selectedKeys.isEmpty()) {
                    Iterator<SelectionKey> it2 = selectedKeys.iterator();
                    int i10 = 0;
                    while (i10 != size) {
                        it2.next();
                        it2.remove();
                        SctpMessage sctpMessage = (SctpMessage) channelOutboundBuffer.current();
                        if (sctpMessage != null) {
                            ByteBuf content = sctpMessage.content();
                            int readableBytes = content.readableBytes();
                            if (content.nioBufferCount() != -1) {
                                byteBuffer = content.nioBuffer();
                            } else {
                                ByteBuffer allocate = ByteBuffer.allocate(readableBytes);
                                content.getBytes(content.readerIndex(), allocate);
                                allocate.flip();
                                byteBuffer = allocate;
                            }
                            MessageInfo createOutgoing = MessageInfo.createOutgoing(association(), (SocketAddress) null, sctpMessage.streamIdentifier());
                            createOutgoing.payloadProtocolID(sctpMessage.protocolIdentifier());
                            createOutgoing.streamNumber(sctpMessage.streamIdentifier());
                            createOutgoing.unordered(sctpMessage.isUnordered());
                            this.f33216ch.send(byteBuffer, createOutgoing);
                            i10++;
                            channelOutboundBuffer.remove();
                            if (!it2.hasNext()) {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public Object filterOutboundMessage(Object obj) throws Exception {
        if (obj instanceof SctpMessage) {
            return obj;
        }
        throw new UnsupportedOperationException("unsupported message type: " + StringUtil.simpleClassName(obj) + EXPECTED_TYPE);
    }

    public boolean isActive() {
        return isOpen() && association() != null;
    }

    public boolean isOpen() {
        return this.f33216ch.isOpen();
    }

    public InetSocketAddress localAddress() {
        return (InetSocketAddress) super.localAddress();
    }

    /* access modifiers changed from: protected */
    public SocketAddress localAddress0() {
        try {
            Iterator it2 = this.f33216ch.getAllLocalAddresses().iterator();
            if (it2.hasNext()) {
                return (SocketAddress) it2.next();
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    public ChannelMetadata metadata() {
        return METADATA;
    }

    public SctpServerChannel parent() {
        return (SctpServerChannel) super.parent();
    }

    public InetSocketAddress remoteAddress() {
        return (InetSocketAddress) super.remoteAddress();
    }

    /* access modifiers changed from: protected */
    public SocketAddress remoteAddress0() {
        try {
            Iterator it2 = this.f33216ch.getRemoteAddresses().iterator();
            if (it2.hasNext()) {
                return (SocketAddress) it2.next();
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    public ChannelFuture unbindAddress(InetAddress inetAddress) {
        return unbindAddress(inetAddress, newPromise());
    }

    public ChannelFuture unbindAddress(final InetAddress inetAddress, final ChannelPromise channelPromise) {
        if (eventLoop().inEventLoop()) {
            try {
                this.f33216ch.unbindAddress(inetAddress);
                channelPromise.setSuccess();
            } catch (Throwable th2) {
                channelPromise.setFailure(th2);
            }
        } else {
            eventLoop().execute(new Runnable() {
                public void run() {
                    OioSctpChannel.this.unbindAddress(inetAddress, channelPromise);
                }
            });
        }
        return channelPromise;
    }
}
