package io.netty.channel.socket.nio;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.AbstractChannel;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.FileRegion;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;
import io.netty.channel.nio.AbstractNioByteChannel;
import io.netty.channel.nio.AbstractNioChannel;
import io.netty.channel.nio.NioEventLoop;
import io.netty.channel.socket.DuplexChannel;
import io.netty.channel.socket.DuplexChannelConfig;
import io.netty.channel.socket.ServerSocketChannel;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SocketUtils;
import io.netty.util.internal.SuppressJava6Requirement;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.SocketAddress;
import java.net.StandardSocketOptions;
import java.nio.ByteBuffer;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.channels.SocketChannel;
import java.nio.channels.spi.SelectorProvider;
import java.util.ArrayList;
import java.util.Map;

public final class NioDomainSocketChannel extends AbstractNioByteChannel implements DuplexChannel {
    private static final SelectorProvider DEFAULT_SELECTOR_PROVIDER = SelectorProvider.provider();
    private static final Method OPEN_SOCKET_CHANNEL_WITH_FAMILY = SelectorProviderUtil.findOpenMethod("openSocketChannel");
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) NioDomainSocketChannel.class);
    private final ChannelConfig config;
    private volatile boolean isInputShutdown;
    private volatile boolean isOutputShutdown;

    private final class NioDomainSocketChannelConfig extends DefaultChannelConfig implements DuplexChannelConfig {
        private volatile boolean allowHalfClosure;
        private final SocketChannel javaChannel;
        private volatile int maxBytesPerGatheringWrite;

        private NioDomainSocketChannelConfig(NioDomainSocketChannel nioDomainSocketChannel, SocketChannel socketChannel) {
            super(nioDomainSocketChannel);
            this.maxBytesPerGatheringWrite = Integer.MAX_VALUE;
            this.javaChannel = socketChannel;
            calculateMaxBytesPerGatheringWrite();
        }

        private void calculateMaxBytesPerGatheringWrite() {
            int sendBufferSize = getSendBufferSize() << 1;
            if (sendBufferSize > 0) {
                setMaxBytesPerGatheringWrite(sendBufferSize);
            }
        }

        @SuppressJava6Requirement(reason = "Usage guarded by java version check")
        private int getReceiveBufferSize() {
            try {
                return ((Integer) this.javaChannel.getOption(StandardSocketOptions.SO_RCVBUF)).intValue();
            } catch (IOException e10) {
                throw new ChannelException((Throwable) e10);
            }
        }

        @SuppressJava6Requirement(reason = "Usage guarded by java version check")
        private int getSendBufferSize() {
            try {
                return ((Integer) this.javaChannel.getOption(StandardSocketOptions.SO_SNDBUF)).intValue();
            } catch (IOException e10) {
                throw new ChannelException((Throwable) e10);
            }
        }

        private SocketChannel jdkChannel() {
            return this.javaChannel;
        }

        @SuppressJava6Requirement(reason = "Usage guarded by java version check")
        private NioDomainSocketChannelConfig setReceiveBufferSize(int i10) {
            try {
                this.javaChannel.setOption(StandardSocketOptions.SO_RCVBUF, Integer.valueOf(i10));
                return this;
            } catch (IOException e10) {
                throw new ChannelException((Throwable) e10);
            }
        }

        @SuppressJava6Requirement(reason = "Usage guarded by java version check")
        private NioDomainSocketChannelConfig setSendBufferSize(int i10) {
            try {
                this.javaChannel.setOption(StandardSocketOptions.SO_SNDBUF, Integer.valueOf(i10));
                return this;
            } catch (IOException e10) {
                throw new ChannelException((Throwable) e10);
            }
        }

        /* access modifiers changed from: protected */
        public void autoReadCleared() {
            NioDomainSocketChannel.this.clearReadPending();
        }

        /* access modifiers changed from: package-private */
        public int getMaxBytesPerGatheringWrite() {
            return this.maxBytesPerGatheringWrite;
        }

        public <T> T getOption(ChannelOption<T> channelOption) {
            return channelOption == ChannelOption.SO_RCVBUF ? Integer.valueOf(getReceiveBufferSize()) : channelOption == ChannelOption.SO_SNDBUF ? Integer.valueOf(getSendBufferSize()) : channelOption instanceof NioChannelOption ? NioChannelOption.getOption(jdkChannel(), (NioChannelOption) channelOption) : super.getOption(channelOption);
        }

        public Map<ChannelOption<?>, Object> getOptions() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(ChannelOption.SO_RCVBUF);
            arrayList.add(ChannelOption.SO_SNDBUF);
            for (ChannelOption add : NioChannelOption.getOptions(jdkChannel())) {
                arrayList.add(add);
            }
            return getOptions(super.getOptions(), (ChannelOption[]) arrayList.toArray(new ChannelOption[0]));
        }

        public boolean isAllowHalfClosure() {
            return this.allowHalfClosure;
        }

        public NioDomainSocketChannelConfig setAllocator(ByteBufAllocator byteBufAllocator) {
            super.setAllocator(byteBufAllocator);
            return this;
        }

        public NioDomainSocketChannelConfig setAllowHalfClosure(boolean z10) {
            this.allowHalfClosure = z10;
            return this;
        }

        public NioDomainSocketChannelConfig setAutoClose(boolean z10) {
            super.setAutoClose(z10);
            return this;
        }

        public NioDomainSocketChannelConfig setAutoRead(boolean z10) {
            super.setAutoRead(z10);
            return this;
        }

        public NioDomainSocketChannelConfig setConnectTimeoutMillis(int i10) {
            super.setConnectTimeoutMillis(i10);
            return this;
        }

        /* access modifiers changed from: package-private */
        public void setMaxBytesPerGatheringWrite(int i10) {
            this.maxBytesPerGatheringWrite = i10;
        }

        @Deprecated
        public NioDomainSocketChannelConfig setMaxMessagesPerRead(int i10) {
            super.setMaxMessagesPerRead(i10);
            return this;
        }

        public NioDomainSocketChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator) {
            super.setMessageSizeEstimator(messageSizeEstimator);
            return this;
        }

        public <T> boolean setOption(ChannelOption<T> channelOption, T t10) {
            if (channelOption == ChannelOption.SO_RCVBUF) {
                validate(channelOption, t10);
                setReceiveBufferSize(((Integer) t10).intValue());
                return true;
            } else if (channelOption != ChannelOption.SO_SNDBUF) {
                return channelOption instanceof NioChannelOption ? NioChannelOption.setOption(jdkChannel(), (NioChannelOption) channelOption, t10) : super.setOption(channelOption, t10);
            } else {
                validate(channelOption, t10);
                setSendBufferSize(((Integer) t10).intValue());
                return true;
            }
        }

        public NioDomainSocketChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator) {
            super.setRecvByteBufAllocator(recvByteBufAllocator);
            return this;
        }

        public NioDomainSocketChannelConfig setWriteBufferHighWaterMark(int i10) {
            super.setWriteBufferHighWaterMark(i10);
            return this;
        }

        public NioDomainSocketChannelConfig setWriteBufferLowWaterMark(int i10) {
            super.setWriteBufferLowWaterMark(i10);
            return this;
        }

        public NioDomainSocketChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark) {
            super.setWriteBufferWaterMark(writeBufferWaterMark);
            return this;
        }

        public NioDomainSocketChannelConfig setWriteSpinCount(int i10) {
            super.setWriteSpinCount(i10);
            return this;
        }
    }

    private final class NioSocketChannelUnsafe extends AbstractNioByteChannel.NioByteUnsafe {
        private NioSocketChannelUnsafe() {
            super();
        }
    }

    public NioDomainSocketChannel() {
        this(DEFAULT_SELECTOR_PROVIDER);
    }

    public NioDomainSocketChannel(Channel channel, SocketChannel socketChannel) {
        super(channel, socketChannel);
        if (PlatformDependent.javaVersion() >= 16) {
            this.config = new NioDomainSocketChannelConfig(this, socketChannel);
            return;
        }
        throw new UnsupportedOperationException("Only supported on java 16+");
    }

    public NioDomainSocketChannel(SocketChannel socketChannel) {
        this((Channel) null, socketChannel);
    }

    public NioDomainSocketChannel(SelectorProvider selectorProvider) {
        this(newChannel(selectorProvider));
    }

    private void adjustMaxBytesPerGatheringWrite(int i10, int i11, int i12) {
        int i13;
        if (i10 == i11) {
            i13 = i10 << 1;
            if (i13 <= i12) {
                return;
            }
        } else if (i10 <= 4096 || i11 >= (i13 = i10 >>> 1)) {
            return;
        }
        ((NioDomainSocketChannelConfig) this.config).setMaxBytesPerGatheringWrite(i13);
    }

    private static SocketChannel newChannel(SelectorProvider selectorProvider) {
        if (PlatformDependent.javaVersion() >= 16) {
            try {
                SocketChannel socketChannel = (SocketChannel) SelectorProviderUtil.newDomainSocketChannel(OPEN_SOCKET_CHANNEL_WITH_FAMILY, selectorProvider);
                if (socketChannel != null) {
                    return socketChannel;
                }
                throw new ChannelException("Failed to open a socket.");
            } catch (IOException e10) {
                throw new ChannelException("Failed to open a socket.", e10);
            }
        } else {
            throw new UnsupportedOperationException("Only supported on java 16+");
        }
    }

    /* access modifiers changed from: private */
    public static void shutdownDone(ChannelFuture channelFuture, ChannelFuture channelFuture2, ChannelPromise channelPromise) {
        Throwable cause = channelFuture.cause();
        Throwable cause2 = channelFuture2.cause();
        if (cause != null) {
            if (cause2 != null) {
                logger.debug("Exception suppressed because a previous exception occurred.", cause2);
            }
            channelPromise.setFailure(cause);
        } else if (cause2 != null) {
            channelPromise.setFailure(cause2);
        } else {
            channelPromise.setSuccess();
        }
    }

    @SuppressJava6Requirement(reason = "Usage guarded by java version check")
    private void shutdownInput0() throws Exception {
        javaChannel().shutdownInput();
        this.isInputShutdown = true;
    }

    /* access modifiers changed from: private */
    public void shutdownInput0(ChannelPromise channelPromise) {
        try {
            shutdownInput0();
            channelPromise.setSuccess();
        } catch (Throwable th2) {
            channelPromise.setFailure(th2);
        }
    }

    /* access modifiers changed from: private */
    public void shutdownOutputDone(final ChannelFuture channelFuture, final ChannelPromise channelPromise) {
        ChannelFuture shutdownInput = shutdownInput();
        if (shutdownInput.isDone()) {
            shutdownDone(channelFuture, shutdownInput, channelPromise);
        } else {
            shutdownInput.addListener(new ChannelFutureListener() {
                public void operationComplete(ChannelFuture channelFuture) throws Exception {
                    NioDomainSocketChannel.shutdownDone(channelFuture, channelFuture, channelPromise);
                }
            });
        }
    }

    public ChannelConfig config() {
        return this.config;
    }

    /* access modifiers changed from: protected */
    public void doBind(SocketAddress socketAddress) throws Exception {
        SocketUtils.bind(javaChannel(), socketAddress);
    }

    /* access modifiers changed from: protected */
    public void doClose() throws Exception {
        super.doClose();
        javaChannel().close();
        SocketAddress localAddress = localAddress();
        if (localAddress != null) {
            NioDomainSocketUtil.deleteSocketFile(localAddress);
        }
    }

    /* access modifiers changed from: protected */
    public boolean doConnect(SocketAddress socketAddress, SocketAddress socketAddress2) throws Exception {
        if (socketAddress2 != null) {
            doBind(socketAddress2);
        }
        try {
            boolean connect = SocketUtils.connect(javaChannel(), socketAddress);
            if (!connect) {
                selectionKey().interestOps(8);
            }
            return connect;
        } catch (Throwable th2) {
            doClose();
            throw th2;
        }
    }

    /* access modifiers changed from: protected */
    public void doDisconnect() throws Exception {
        doClose();
    }

    /* access modifiers changed from: protected */
    public void doFinishConnect() throws Exception {
        if (!javaChannel().finishConnect()) {
            throw new Error();
        }
    }

    /* access modifiers changed from: protected */
    public int doReadBytes(ByteBuf byteBuf) throws Exception {
        RecvByteBufAllocator.Handle recvBufAllocHandle = unsafe().recvBufAllocHandle();
        recvBufAllocHandle.attemptedBytesRead(byteBuf.writableBytes());
        return byteBuf.writeBytes((ScatteringByteChannel) javaChannel(), recvBufAllocHandle.attemptedBytesRead());
    }

    /* access modifiers changed from: protected */
    @SuppressJava6Requirement(reason = "guarded by version check")
    public void doShutdownOutput() throws Exception {
        javaChannel().shutdownOutput();
        this.isOutputShutdown = true;
    }

    /* access modifiers changed from: protected */
    public void doWrite(ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        SocketChannel javaChannel = javaChannel();
        int writeSpinCount = config().getWriteSpinCount();
        while (!channelOutboundBuffer.isEmpty()) {
            int maxBytesPerGatheringWrite = ((NioDomainSocketChannelConfig) this.config).getMaxBytesPerGatheringWrite();
            ByteBuffer[] nioBuffers = channelOutboundBuffer.nioBuffers(1024, (long) maxBytesPerGatheringWrite);
            int nioBufferCount = channelOutboundBuffer.nioBufferCount();
            boolean z10 = false;
            if (nioBufferCount != 0) {
                if (nioBufferCount != 1) {
                    long nioBufferSize = channelOutboundBuffer.nioBufferSize();
                    long write = javaChannel.write(nioBuffers, 0, nioBufferCount);
                    if (write <= 0) {
                        incompleteWrite(true);
                        return;
                    } else {
                        adjustMaxBytesPerGatheringWrite((int) nioBufferSize, (int) write, maxBytesPerGatheringWrite);
                        channelOutboundBuffer.removeBytes(write);
                    }
                } else {
                    ByteBuffer byteBuffer = nioBuffers[0];
                    int remaining = byteBuffer.remaining();
                    int write2 = javaChannel.write(byteBuffer);
                    if (write2 <= 0) {
                        incompleteWrite(true);
                        return;
                    } else {
                        adjustMaxBytesPerGatheringWrite(remaining, write2, maxBytesPerGatheringWrite);
                        channelOutboundBuffer.removeBytes((long) write2);
                    }
                }
                writeSpinCount--;
                continue;
            } else {
                writeSpinCount -= doWrite0(channelOutboundBuffer);
                continue;
            }
            if (writeSpinCount <= 0) {
                if (writeSpinCount < 0) {
                    z10 = true;
                }
                incompleteWrite(z10);
                return;
            }
        }
        clearOpWrite();
    }

    /* access modifiers changed from: protected */
    public int doWriteBytes(ByteBuf byteBuf) throws Exception {
        return byteBuf.readBytes((GatheringByteChannel) javaChannel(), byteBuf.readableBytes());
    }

    /* access modifiers changed from: protected */
    public long doWriteFileRegion(FileRegion fileRegion) throws Exception {
        return fileRegion.transferTo(javaChannel(), fileRegion.transferred());
    }

    public boolean isActive() {
        SocketChannel javaChannel = javaChannel();
        return javaChannel.isOpen() && javaChannel.isConnected();
    }

    public boolean isInputShutdown() {
        return this.isInputShutdown || !isActive();
    }

    /* access modifiers changed from: protected */
    public boolean isInputShutdown0() {
        return isInputShutdown();
    }

    public boolean isOutputShutdown() {
        return this.isOutputShutdown || !isActive();
    }

    public boolean isShutdown() {
        return (isInputShutdown() && isOutputShutdown()) || !isActive();
    }

    /* access modifiers changed from: protected */
    public SocketChannel javaChannel() {
        return (SocketChannel) super.javaChannel();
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

    /* access modifiers changed from: protected */
    public AbstractNioChannel.AbstractNioUnsafe newUnsafe() {
        return new NioSocketChannelUnsafe();
    }

    public ServerSocketChannel parent() {
        return (ServerSocketChannel) super.parent();
    }

    /* access modifiers changed from: protected */
    @SuppressJava6Requirement(reason = "Usage guarded by java version check")
    public SocketAddress remoteAddress0() {
        try {
            return javaChannel().getRemoteAddress();
        } catch (Exception unused) {
            return null;
        }
    }

    public ChannelFuture shutdown() {
        return shutdown(newPromise());
    }

    public ChannelFuture shutdown(final ChannelPromise channelPromise) {
        ChannelFuture shutdownOutput = shutdownOutput();
        if (shutdownOutput.isDone()) {
            shutdownOutputDone(shutdownOutput, channelPromise);
        } else {
            shutdownOutput.addListener(new ChannelFutureListener() {
                public void operationComplete(ChannelFuture channelFuture) throws Exception {
                    NioDomainSocketChannel.this.shutdownOutputDone(channelFuture, channelPromise);
                }
            });
        }
        return channelPromise;
    }

    public ChannelFuture shutdownInput() {
        return shutdownInput(newPromise());
    }

    public ChannelFuture shutdownInput(final ChannelPromise channelPromise) {
        NioEventLoop eventLoop = eventLoop();
        if (eventLoop.inEventLoop()) {
            shutdownInput0(channelPromise);
        } else {
            eventLoop.execute(new Runnable() {
                public void run() {
                    NioDomainSocketChannel.this.shutdownInput0(channelPromise);
                }
            });
        }
        return channelPromise;
    }

    public ChannelFuture shutdownOutput() {
        return shutdownOutput(newPromise());
    }

    public ChannelFuture shutdownOutput(final ChannelPromise channelPromise) {
        NioEventLoop eventLoop = eventLoop();
        if (eventLoop.inEventLoop()) {
            ((AbstractChannel.AbstractUnsafe) unsafe()).shutdownOutput(channelPromise);
        } else {
            eventLoop.execute(new Runnable() {
                public void run() {
                    ((AbstractChannel.AbstractUnsafe) NioDomainSocketChannel.this.unsafe()).shutdownOutput(channelPromise);
                }
            });
        }
        return channelPromise;
    }
}
