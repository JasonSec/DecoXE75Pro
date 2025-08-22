package io.netty.channel;

import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.TypeParameterMatcher;

public abstract class SimpleUserEventChannelHandler<I> extends ChannelInboundHandlerAdapter {
    private final boolean autoRelease;
    private final TypeParameterMatcher matcher;

    protected SimpleUserEventChannelHandler() {
        this(true);
    }

    protected SimpleUserEventChannelHandler(Class<? extends I> cls) {
        this(cls, true);
    }

    protected SimpleUserEventChannelHandler(Class<? extends I> cls, boolean z10) {
        this.matcher = TypeParameterMatcher.get(cls);
        this.autoRelease = z10;
    }

    protected SimpleUserEventChannelHandler(boolean z10) {
        this.matcher = TypeParameterMatcher.find(this, SimpleUserEventChannelHandler.class, "I");
        this.autoRelease = z10;
    }

    /* access modifiers changed from: protected */
    public boolean acceptEvent(Object obj) throws Exception {
        return this.matcher.match(obj);
    }

    /* access modifiers changed from: protected */
    public abstract void eventReceived(ChannelHandlerContext channelHandlerContext, I i10) throws Exception;

    public final void userEventTriggered(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        boolean z10 = true;
        try {
            if (acceptEvent(obj)) {
                eventReceived(channelHandlerContext, obj);
            } else {
                z10 = false;
                channelHandlerContext.fireUserEventTriggered(obj);
            }
        } finally {
            if (this.autoRelease && z10) {
                ReferenceCountUtil.release(obj);
            }
        }
    }
}
