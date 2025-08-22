package io.netty.channel;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;

public class DefaultEventLoopGroup extends MultithreadEventLoopGroup {
    public DefaultEventLoopGroup() {
        this(0);
    }

    public DefaultEventLoopGroup(int i10) {
        this(i10, (ThreadFactory) null);
    }

    public DefaultEventLoopGroup(int i10, Executor executor) {
        super(i10, executor, new Object[0]);
    }

    public DefaultEventLoopGroup(int i10, ThreadFactory threadFactory) {
        super(i10, threadFactory, new Object[0]);
    }

    public DefaultEventLoopGroup(ThreadFactory threadFactory) {
        this(0, threadFactory);
    }

    /* access modifiers changed from: protected */
    public EventLoop newChild(Executor executor, Object... objArr) throws Exception {
        return new DefaultEventLoop((EventLoopGroup) this, executor);
    }
}
