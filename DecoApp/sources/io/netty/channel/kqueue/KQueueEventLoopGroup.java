package io.netty.channel.kqueue;

import io.netty.channel.DefaultSelectStrategyFactory;
import io.netty.channel.EventLoop;
import io.netty.channel.EventLoopTaskQueueFactory;
import io.netty.channel.MultithreadEventLoopGroup;
import io.netty.channel.SelectStrategyFactory;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.EventExecutorChooserFactory;
import io.netty.util.concurrent.RejectedExecutionHandler;
import io.netty.util.concurrent.RejectedExecutionHandlers;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;

public final class KQueueEventLoopGroup extends MultithreadEventLoopGroup {
    public KQueueEventLoopGroup() {
        this(0);
    }

    public KQueueEventLoopGroup(int i10) {
        this(i10, (ThreadFactory) null);
    }

    public KQueueEventLoopGroup(int i10, SelectStrategyFactory selectStrategyFactory) {
        this(i10, (ThreadFactory) null, selectStrategyFactory);
    }

    public KQueueEventLoopGroup(int i10, Executor executor) {
        this(i10, executor, DefaultSelectStrategyFactory.INSTANCE);
    }

    public KQueueEventLoopGroup(int i10, Executor executor, SelectStrategyFactory selectStrategyFactory) {
        super(i10, executor, 0, selectStrategyFactory, RejectedExecutionHandlers.reject());
        KQueue.ensureAvailability();
    }

    public KQueueEventLoopGroup(int i10, Executor executor, EventExecutorChooserFactory eventExecutorChooserFactory, SelectStrategyFactory selectStrategyFactory) {
        super(i10, executor, eventExecutorChooserFactory, 0, selectStrategyFactory, RejectedExecutionHandlers.reject());
        KQueue.ensureAvailability();
    }

    public KQueueEventLoopGroup(int i10, Executor executor, EventExecutorChooserFactory eventExecutorChooserFactory, SelectStrategyFactory selectStrategyFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i10, executor, eventExecutorChooserFactory, 0, selectStrategyFactory, rejectedExecutionHandler);
        KQueue.ensureAvailability();
    }

    public KQueueEventLoopGroup(int i10, Executor executor, EventExecutorChooserFactory eventExecutorChooserFactory, SelectStrategyFactory selectStrategyFactory, RejectedExecutionHandler rejectedExecutionHandler, EventLoopTaskQueueFactory eventLoopTaskQueueFactory) {
        super(i10, executor, eventExecutorChooserFactory, 0, selectStrategyFactory, rejectedExecutionHandler, eventLoopTaskQueueFactory);
        KQueue.ensureAvailability();
    }

    public KQueueEventLoopGroup(int i10, Executor executor, EventExecutorChooserFactory eventExecutorChooserFactory, SelectStrategyFactory selectStrategyFactory, RejectedExecutionHandler rejectedExecutionHandler, EventLoopTaskQueueFactory eventLoopTaskQueueFactory, EventLoopTaskQueueFactory eventLoopTaskQueueFactory2) {
        super(i10, executor, eventExecutorChooserFactory, 0, selectStrategyFactory, rejectedExecutionHandler, eventLoopTaskQueueFactory, eventLoopTaskQueueFactory2);
        KQueue.ensureAvailability();
    }

    public KQueueEventLoopGroup(int i10, ThreadFactory threadFactory) {
        this(i10, threadFactory, 0);
    }

    @Deprecated
    public KQueueEventLoopGroup(int i10, ThreadFactory threadFactory, int i11) {
        this(i10, threadFactory, i11, DefaultSelectStrategyFactory.INSTANCE);
    }

    @Deprecated
    public KQueueEventLoopGroup(int i10, ThreadFactory threadFactory, int i11, SelectStrategyFactory selectStrategyFactory) {
        super(i10, threadFactory, Integer.valueOf(i11), selectStrategyFactory, RejectedExecutionHandlers.reject());
        KQueue.ensureAvailability();
    }

    public KQueueEventLoopGroup(int i10, ThreadFactory threadFactory, SelectStrategyFactory selectStrategyFactory) {
        this(i10, threadFactory, 0, selectStrategyFactory);
    }

    public KQueueEventLoopGroup(ThreadFactory threadFactory) {
        this(0, threadFactory, 0);
    }

    /* access modifiers changed from: protected */
    public EventLoop newChild(Executor executor, Object... objArr) throws Exception {
        Integer num = objArr[0];
        SelectStrategyFactory selectStrategyFactory = objArr[1];
        RejectedExecutionHandler rejectedExecutionHandler = objArr[2];
        int length = objArr.length;
        return new KQueueEventLoop(this, executor, num.intValue(), selectStrategyFactory.newSelectStrategy(), rejectedExecutionHandler, length > 3 ? objArr[3] : null, length > 4 ? objArr[4] : null);
    }

    public void setIoRatio(int i10) {
        Iterator<EventExecutor> it2 = iterator();
        while (it2.hasNext()) {
            ((KQueueEventLoop) it2.next()).setIoRatio(i10);
        }
    }
}
