package io.netty.channel;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelInboundHandler;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;

public class CombinedChannelDuplexHandler<I extends ChannelInboundHandler, O extends ChannelOutboundHandler> extends ChannelDuplexHandler {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    /* access modifiers changed from: private */
    public static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) CombinedChannelDuplexHandler.class);
    private volatile boolean handlerAdded;
    private DelegatingChannelHandlerContext inboundCtx;
    private I inboundHandler;
    /* access modifiers changed from: private */
    public DelegatingChannelHandlerContext outboundCtx;
    /* access modifiers changed from: private */
    public O outboundHandler;

    private static class DelegatingChannelHandlerContext implements ChannelHandlerContext {
        /* access modifiers changed from: private */
        public final ChannelHandlerContext ctx;
        private final ChannelHandler handler;
        boolean removed;

        DelegatingChannelHandlerContext(ChannelHandlerContext channelHandlerContext, ChannelHandler channelHandler) {
            this.ctx = channelHandlerContext;
            this.handler = channelHandler;
        }

        /* access modifiers changed from: private */
        public void remove0() {
            if (!this.removed) {
                this.removed = true;
                try {
                    this.handler.handlerRemoved(this);
                } catch (Throwable th2) {
                    fireExceptionCaught((Throwable) new ChannelPipelineException(this.handler.getClass().getName() + ".handlerRemoved() has thrown an exception.", th2));
                }
            }
        }

        public ByteBufAllocator alloc() {
            return this.ctx.alloc();
        }

        public <T> Attribute<T> attr(AttributeKey<T> attributeKey) {
            return this.ctx.channel().attr(attributeKey);
        }

        public ChannelFuture bind(SocketAddress socketAddress) {
            return this.ctx.bind(socketAddress);
        }

        public ChannelFuture bind(SocketAddress socketAddress, ChannelPromise channelPromise) {
            return this.ctx.bind(socketAddress, channelPromise);
        }

        public Channel channel() {
            return this.ctx.channel();
        }

        public ChannelFuture close() {
            return this.ctx.close();
        }

        public ChannelFuture close(ChannelPromise channelPromise) {
            return this.ctx.close(channelPromise);
        }

        public ChannelFuture connect(SocketAddress socketAddress) {
            return this.ctx.connect(socketAddress);
        }

        public ChannelFuture connect(SocketAddress socketAddress, ChannelPromise channelPromise) {
            return this.ctx.connect(socketAddress, channelPromise);
        }

        public ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2) {
            return this.ctx.connect(socketAddress, socketAddress2);
        }

        public ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
            return this.ctx.connect(socketAddress, socketAddress2, channelPromise);
        }

        public ChannelFuture deregister() {
            return this.ctx.deregister();
        }

        public ChannelFuture deregister(ChannelPromise channelPromise) {
            return this.ctx.deregister(channelPromise);
        }

        public ChannelFuture disconnect() {
            return this.ctx.disconnect();
        }

        public ChannelFuture disconnect(ChannelPromise channelPromise) {
            return this.ctx.disconnect(channelPromise);
        }

        public EventExecutor executor() {
            return this.ctx.executor();
        }

        public ChannelHandlerContext fireChannelActive() {
            this.ctx.fireChannelActive();
            return this;
        }

        public ChannelHandlerContext fireChannelInactive() {
            this.ctx.fireChannelInactive();
            return this;
        }

        public ChannelHandlerContext fireChannelRead(Object obj) {
            this.ctx.fireChannelRead(obj);
            return this;
        }

        public ChannelHandlerContext fireChannelReadComplete() {
            this.ctx.fireChannelReadComplete();
            return this;
        }

        public ChannelHandlerContext fireChannelRegistered() {
            this.ctx.fireChannelRegistered();
            return this;
        }

        public ChannelHandlerContext fireChannelUnregistered() {
            this.ctx.fireChannelUnregistered();
            return this;
        }

        public ChannelHandlerContext fireChannelWritabilityChanged() {
            this.ctx.fireChannelWritabilityChanged();
            return this;
        }

        public ChannelHandlerContext fireExceptionCaught(Throwable th2) {
            this.ctx.fireExceptionCaught(th2);
            return this;
        }

        public ChannelHandlerContext fireUserEventTriggered(Object obj) {
            this.ctx.fireUserEventTriggered(obj);
            return this;
        }

        public ChannelHandlerContext flush() {
            this.ctx.flush();
            return this;
        }

        public ChannelHandler handler() {
            return this.ctx.handler();
        }

        public <T> boolean hasAttr(AttributeKey<T> attributeKey) {
            return this.ctx.channel().hasAttr(attributeKey);
        }

        public boolean isRemoved() {
            return this.removed || this.ctx.isRemoved();
        }

        public String name() {
            return this.ctx.name();
        }

        public ChannelFuture newFailedFuture(Throwable th2) {
            return this.ctx.newFailedFuture(th2);
        }

        public ChannelProgressivePromise newProgressivePromise() {
            return this.ctx.newProgressivePromise();
        }

        public ChannelPromise newPromise() {
            return this.ctx.newPromise();
        }

        public ChannelFuture newSucceededFuture() {
            return this.ctx.newSucceededFuture();
        }

        public ChannelPipeline pipeline() {
            return this.ctx.pipeline();
        }

        public ChannelHandlerContext read() {
            this.ctx.read();
            return this;
        }

        /* access modifiers changed from: package-private */
        public final void remove() {
            EventExecutor executor = executor();
            if (executor.inEventLoop()) {
                remove0();
            } else {
                executor.execute(new Runnable() {
                    public void run() {
                        DelegatingChannelHandlerContext.this.remove0();
                    }
                });
            }
        }

        public ChannelPromise voidPromise() {
            return this.ctx.voidPromise();
        }

        public ChannelFuture write(Object obj) {
            return this.ctx.write(obj);
        }

        public ChannelFuture write(Object obj, ChannelPromise channelPromise) {
            return this.ctx.write(obj, channelPromise);
        }

        public ChannelFuture writeAndFlush(Object obj) {
            return this.ctx.writeAndFlush(obj);
        }

        public ChannelFuture writeAndFlush(Object obj, ChannelPromise channelPromise) {
            return this.ctx.writeAndFlush(obj, channelPromise);
        }
    }

    protected CombinedChannelDuplexHandler() {
        ensureNotSharable();
    }

    public CombinedChannelDuplexHandler(I i10, O o10) {
        ensureNotSharable();
        init(i10, o10);
    }

    private void checkAdded() {
        if (!this.handlerAdded) {
            throw new IllegalStateException("handler not added to pipeline yet");
        }
    }

    private void validate(I i10, O o10) {
        if (this.inboundHandler == null) {
            ObjectUtil.checkNotNull(i10, "inboundHandler");
            ObjectUtil.checkNotNull(o10, "outboundHandler");
            if (i10 instanceof ChannelOutboundHandler) {
                throw new IllegalArgumentException("inboundHandler must not implement " + ChannelOutboundHandler.class.getSimpleName() + " to get combined.");
            } else if (o10 instanceof ChannelInboundHandler) {
                throw new IllegalArgumentException("outboundHandler must not implement " + ChannelInboundHandler.class.getSimpleName() + " to get combined.");
            }
        } else {
            throw new IllegalStateException("init() can not be invoked if " + CombinedChannelDuplexHandler.class.getSimpleName() + " was constructed with non-default constructor.");
        }
    }

    public void bind(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, ChannelPromise channelPromise) throws Exception {
        DelegatingChannelHandlerContext delegatingChannelHandlerContext = this.outboundCtx;
        if (!delegatingChannelHandlerContext.removed) {
            this.outboundHandler.bind(delegatingChannelHandlerContext, socketAddress, channelPromise);
        } else {
            delegatingChannelHandlerContext.bind(socketAddress, channelPromise);
        }
    }

    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        DelegatingChannelHandlerContext delegatingChannelHandlerContext = this.inboundCtx;
        if (!delegatingChannelHandlerContext.removed) {
            this.inboundHandler.channelActive(delegatingChannelHandlerContext);
        } else {
            delegatingChannelHandlerContext.fireChannelActive();
        }
    }

    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        DelegatingChannelHandlerContext delegatingChannelHandlerContext = this.inboundCtx;
        if (!delegatingChannelHandlerContext.removed) {
            this.inboundHandler.channelInactive(delegatingChannelHandlerContext);
        } else {
            delegatingChannelHandlerContext.fireChannelInactive();
        }
    }

    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        DelegatingChannelHandlerContext delegatingChannelHandlerContext = this.inboundCtx;
        if (!delegatingChannelHandlerContext.removed) {
            this.inboundHandler.channelRead(delegatingChannelHandlerContext, obj);
        } else {
            delegatingChannelHandlerContext.fireChannelRead(obj);
        }
    }

    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        DelegatingChannelHandlerContext delegatingChannelHandlerContext = this.inboundCtx;
        if (!delegatingChannelHandlerContext.removed) {
            this.inboundHandler.channelReadComplete(delegatingChannelHandlerContext);
        } else {
            delegatingChannelHandlerContext.fireChannelReadComplete();
        }
    }

    public void channelRegistered(ChannelHandlerContext channelHandlerContext) throws Exception {
        DelegatingChannelHandlerContext delegatingChannelHandlerContext = this.inboundCtx;
        if (!delegatingChannelHandlerContext.removed) {
            this.inboundHandler.channelRegistered(delegatingChannelHandlerContext);
        } else {
            delegatingChannelHandlerContext.fireChannelRegistered();
        }
    }

    public void channelUnregistered(ChannelHandlerContext channelHandlerContext) throws Exception {
        DelegatingChannelHandlerContext delegatingChannelHandlerContext = this.inboundCtx;
        if (!delegatingChannelHandlerContext.removed) {
            this.inboundHandler.channelUnregistered(delegatingChannelHandlerContext);
        } else {
            delegatingChannelHandlerContext.fireChannelUnregistered();
        }
    }

    public void channelWritabilityChanged(ChannelHandlerContext channelHandlerContext) throws Exception {
        DelegatingChannelHandlerContext delegatingChannelHandlerContext = this.inboundCtx;
        if (!delegatingChannelHandlerContext.removed) {
            this.inboundHandler.channelWritabilityChanged(delegatingChannelHandlerContext);
        } else {
            delegatingChannelHandlerContext.fireChannelWritabilityChanged();
        }
    }

    public void close(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        DelegatingChannelHandlerContext delegatingChannelHandlerContext = this.outboundCtx;
        if (!delegatingChannelHandlerContext.removed) {
            this.outboundHandler.close(delegatingChannelHandlerContext, channelPromise);
        } else {
            delegatingChannelHandlerContext.close(channelPromise);
        }
    }

    public void connect(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) throws Exception {
        DelegatingChannelHandlerContext delegatingChannelHandlerContext = this.outboundCtx;
        if (!delegatingChannelHandlerContext.removed) {
            this.outboundHandler.connect(delegatingChannelHandlerContext, socketAddress, socketAddress2, channelPromise);
        } else {
            delegatingChannelHandlerContext.connect(socketAddress, socketAddress2, channelPromise);
        }
    }

    public void deregister(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        DelegatingChannelHandlerContext delegatingChannelHandlerContext = this.outboundCtx;
        if (!delegatingChannelHandlerContext.removed) {
            this.outboundHandler.deregister(delegatingChannelHandlerContext, channelPromise);
        } else {
            delegatingChannelHandlerContext.deregister(channelPromise);
        }
    }

    public void disconnect(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        DelegatingChannelHandlerContext delegatingChannelHandlerContext = this.outboundCtx;
        if (!delegatingChannelHandlerContext.removed) {
            this.outboundHandler.disconnect(delegatingChannelHandlerContext, channelPromise);
        } else {
            delegatingChannelHandlerContext.disconnect(channelPromise);
        }
    }

    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th2) throws Exception {
        DelegatingChannelHandlerContext delegatingChannelHandlerContext = this.inboundCtx;
        if (!delegatingChannelHandlerContext.removed) {
            this.inboundHandler.exceptionCaught(delegatingChannelHandlerContext, th2);
        } else {
            delegatingChannelHandlerContext.fireExceptionCaught(th2);
        }
    }

    public void flush(ChannelHandlerContext channelHandlerContext) throws Exception {
        DelegatingChannelHandlerContext delegatingChannelHandlerContext = this.outboundCtx;
        if (!delegatingChannelHandlerContext.removed) {
            this.outboundHandler.flush(delegatingChannelHandlerContext);
        } else {
            delegatingChannelHandlerContext.flush();
        }
    }

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.inboundHandler != null) {
            this.outboundCtx = new DelegatingChannelHandlerContext(channelHandlerContext, this.outboundHandler);
            this.inboundCtx = new DelegatingChannelHandlerContext(channelHandlerContext, this.inboundHandler) {
                public ChannelHandlerContext fireExceptionCaught(Throwable th2) {
                    if (!CombinedChannelDuplexHandler.this.outboundCtx.removed) {
                        try {
                            CombinedChannelDuplexHandler.this.outboundHandler.exceptionCaught(CombinedChannelDuplexHandler.this.outboundCtx, th2);
                        } catch (Throwable th3) {
                            if (CombinedChannelDuplexHandler.logger.isDebugEnabled()) {
                                CombinedChannelDuplexHandler.logger.debug("An exception {}was thrown by a user handler's exceptionCaught() method while handling the following exception:", ThrowableUtil.stackTraceToString(th3), th2);
                            } else if (CombinedChannelDuplexHandler.logger.isWarnEnabled()) {
                                CombinedChannelDuplexHandler.logger.warn("An exception '{}' [enable DEBUG level for full stacktrace] was thrown by a user handler's exceptionCaught() method while handling the following exception:", th3, th2);
                            }
                        }
                    } else {
                        super.fireExceptionCaught(th2);
                    }
                    return this;
                }
            };
            this.handlerAdded = true;
            try {
                this.inboundHandler.handlerAdded(this.inboundCtx);
            } finally {
                this.outboundHandler.handlerAdded(this.outboundCtx);
            }
        } else {
            throw new IllegalStateException("init() must be invoked before being added to a " + ChannelPipeline.class.getSimpleName() + " if " + CombinedChannelDuplexHandler.class.getSimpleName() + " was constructed with the default constructor.");
        }
    }

    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        try {
            this.inboundCtx.remove();
        } finally {
            this.outboundCtx.remove();
        }
    }

    /* access modifiers changed from: protected */
    public final I inboundHandler() {
        return this.inboundHandler;
    }

    /* access modifiers changed from: protected */
    public final void init(I i10, O o10) {
        validate(i10, o10);
        this.inboundHandler = i10;
        this.outboundHandler = o10;
    }

    /* access modifiers changed from: protected */
    public final O outboundHandler() {
        return this.outboundHandler;
    }

    public void read(ChannelHandlerContext channelHandlerContext) throws Exception {
        DelegatingChannelHandlerContext delegatingChannelHandlerContext = this.outboundCtx;
        if (!delegatingChannelHandlerContext.removed) {
            this.outboundHandler.read(delegatingChannelHandlerContext);
        } else {
            delegatingChannelHandlerContext.read();
        }
    }

    public final void removeInboundHandler() {
        checkAdded();
        this.inboundCtx.remove();
    }

    public final void removeOutboundHandler() {
        checkAdded();
        this.outboundCtx.remove();
    }

    public void userEventTriggered(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        DelegatingChannelHandlerContext delegatingChannelHandlerContext = this.inboundCtx;
        if (!delegatingChannelHandlerContext.removed) {
            this.inboundHandler.userEventTriggered(delegatingChannelHandlerContext, obj);
        } else {
            delegatingChannelHandlerContext.fireUserEventTriggered(obj);
        }
    }

    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        DelegatingChannelHandlerContext delegatingChannelHandlerContext = this.outboundCtx;
        if (!delegatingChannelHandlerContext.removed) {
            this.outboundHandler.write(delegatingChannelHandlerContext, obj, channelPromise);
        } else {
            delegatingChannelHandlerContext.write(obj, channelPromise);
        }
    }
}
