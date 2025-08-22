package io.netty.channel.socket.nio;

import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.ServerChannelRecvByteBufAllocator;
import io.netty.channel.b;
import io.netty.channel.nio.AbstractNioMessageChannel;
import io.netty.util.NetUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SocketUtils;
import io.netty.util.internal.SuppressJava6Requirement;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.SocketAddress;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.nio.channels.spi.SelectorProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class NioServerDomainSocketChannel extends AbstractNioMessageChannel implements b {
    private static final SelectorProvider DEFAULT_SELECTOR_PROVIDER = SelectorProvider.provider();
    private static final ChannelMetadata METADATA = new ChannelMetadata(false, 16);
    private static final Method OPEN_SERVER_SOCKET_CHANNEL_WITH_FAMILY = SelectorProviderUtil.findOpenMethod("openServerSocketChannel");
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) NioServerDomainSocketChannel.class);
    private volatile boolean bound;
    private final NioDomainServerSocketChannelConfig config;

    private final class NioDomainServerSocketChannelConfig extends DefaultChannelConfig {
        private volatile int backlog;

        private NioDomainServerSocketChannelConfig(NioServerDomainSocketChannel nioServerDomainSocketChannel) {
            super(nioServerDomainSocketChannel, new ServerChannelRecvByteBufAllocator());
            this.backlog = NetUtil.SOMAXCONN;
        }

        /* access modifiers changed from: private */
        public int getBacklog() {
            return this.backlog;
        }

        private ServerSocketChannel jdkChannel() {
            return ((NioServerDomainSocketChannel) this.channel).javaChannel();
        }

        private NioDomainServerSocketChannelConfig setBacklog(int i10) {
            ObjectUtil.checkPositiveOrZero(i10, "backlog");
            this.backlog = i10;
            return this;
        }

        /* access modifiers changed from: protected */
        public void autoReadCleared() {
            NioServerDomainSocketChannel.this.clearReadPending();
        }

        public <T> T getOption(ChannelOption<T> channelOption) {
            return channelOption == ChannelOption.SO_BACKLOG ? Integer.valueOf(getBacklog()) : channelOption instanceof NioChannelOption ? NioChannelOption.getOption(jdkChannel(), (NioChannelOption) channelOption) : super.getOption(channelOption);
        }

        public Map<ChannelOption<?>, Object> getOptions() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(ChannelOption.SO_BACKLOG);
            for (ChannelOption add : NioChannelOption.getOptions(jdkChannel())) {
                arrayList.add(add);
            }
            return getOptions(super.getOptions(), (ChannelOption[]) arrayList.toArray(new ChannelOption[0]));
        }

        public <T> boolean setOption(ChannelOption<T> channelOption, T t10) {
            if (channelOption != ChannelOption.SO_BACKLOG) {
                return channelOption instanceof NioChannelOption ? NioChannelOption.setOption(jdkChannel(), (NioChannelOption) channelOption, t10) : super.setOption(channelOption, t10);
            }
            validate(channelOption, t10);
            setBacklog(((Integer) t10).intValue());
            return true;
        }
    }

    public NioServerDomainSocketChannel() {
        this(DEFAULT_SELECTOR_PROVIDER);
    }

    @SuppressJava6Requirement(reason = "Usage guarded by java version check")
    public NioServerDomainSocketChannel(ServerSocketChannel serverSocketChannel) {
        super((Channel) null, serverSocketChannel, 16);
        if (PlatformDependent.javaVersion() >= 16) {
            this.config = new NioDomainServerSocketChannelConfig(this);
            try {
                this.bound = serverSocketChannel.getLocalAddress() != null;
            } catch (IOException e10) {
                throw new ChannelException((Throwable) e10);
            }
        } else {
            throw new UnsupportedOperationException("Only supported with Java 16+");
        }
    }

    public NioServerDomainSocketChannel(SelectorProvider selectorProvider) {
        this(newChannel(selectorProvider));
    }

    static ServerSocketChannel newChannel(SelectorProvider selectorProvider) {
        if (PlatformDependent.javaVersion() >= 16) {
            try {
                ServerSocketChannel serverSocketChannel = (ServerSocketChannel) SelectorProviderUtil.newDomainSocketChannel(OPEN_SERVER_SOCKET_CHANNEL_WITH_FAMILY, selectorProvider);
                if (serverSocketChannel != null) {
                    return serverSocketChannel;
                }
                throw new ChannelException("Failed to open a socket.");
            } catch (IOException e10) {
                throw new ChannelException("Failed to open a socket.", e10);
            }
        } else {
            throw new UnsupportedOperationException("Only supported with Java 16+");
        }
    }

    /* access modifiers changed from: protected */
    public boolean closeOnReadError(Throwable th2) {
        return super.closeOnReadError(th2);
    }

    public ChannelConfig config() {
        return this.config;
    }

    /* access modifiers changed from: protected */
    @SuppressJava6Requirement(reason = "Usage guarded by java version check")
    public void doBind(SocketAddress socketAddress) throws Exception {
        javaChannel().bind(socketAddress, this.config.getBacklog());
        this.bound = true;
    }

    /* access modifiers changed from: protected */
    public void doClose() throws Exception {
        javaChannel().close();
        SocketAddress localAddress = localAddress();
        if (localAddress != null) {
            NioDomainSocketUtil.deleteSocketFile(localAddress);
        }
    }

    /* access modifiers changed from: protected */
    public boolean doConnect(SocketAddress socketAddress, SocketAddress socketAddress2) throws Exception {
        throw new UnsupportedOperationException();
    }

    /* access modifiers changed from: protected */
    public void doDisconnect() throws Exception {
        throw new UnsupportedOperationException();
    }

    /* access modifiers changed from: protected */
    public void doFinishConnect() throws Exception {
        throw new UnsupportedOperationException();
    }

    /* access modifiers changed from: protected */
    public int doReadMessages(List<Object> list) throws Exception {
        SocketChannel accept = SocketUtils.accept(javaChannel());
        if (accept == null) {
            return 0;
        }
        try {
            list.add(new NioDomainSocketChannel(this, accept));
            return 1;
        } catch (Throwable th2) {
            logger.warn("Failed to close a socket.", th2);
            return 0;
        }
    }

    /* access modifiers changed from: protected */
    public boolean doWriteMessage(Object obj, ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        throw new UnsupportedOperationException();
    }

    public boolean isActive() {
        return isOpen() && this.bound;
    }

    /* access modifiers changed from: protected */
    public ServerSocketChannel javaChannel() {
        return (ServerSocketChannel) super.javaChannel();
    }

    /* access modifiers changed from: protected */
    @SuppressJava6Requirement(reason = "Usage guarded by java version check")
    public SocketAddress localAddress0() {
        try {
            return javaChannel().getLocalAddress();
        } catch (Exception unused) {
            return null;
        }
    }

    public ChannelMetadata metadata() {
        return METADATA;
    }

    /* access modifiers changed from: protected */
    public SocketAddress remoteAddress0() {
        return null;
    }
}
