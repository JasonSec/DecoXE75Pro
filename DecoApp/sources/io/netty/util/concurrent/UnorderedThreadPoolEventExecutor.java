package io.netty.util.concurrent;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

public final class UnorderedThreadPoolEventExecutor extends ScheduledThreadPoolExecutor implements EventExecutor {
    /* access modifiers changed from: private */
    public static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) UnorderedThreadPoolEventExecutor.class);
    private final Set<EventExecutor> executorSet;
    private final Promise<?> terminationFuture;

    private static final class NonNotifyRunnable implements Runnable {
        private final Runnable task;

        NonNotifyRunnable(Runnable runnable) {
            this.task = runnable;
        }

        public void run() {
            this.task.run();
        }
    }

    private static final class RunnableScheduledFutureTask<V> extends PromiseTask<V> implements RunnableScheduledFuture<V>, c<V> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final RunnableScheduledFuture<V> future;
        private final boolean wasCallable;

        RunnableScheduledFutureTask(EventExecutor eventExecutor, RunnableScheduledFuture<V> runnableScheduledFuture, boolean z10) {
            super(eventExecutor, (Runnable) runnableScheduledFuture);
            this.future = runnableScheduledFuture;
            this.wasCallable = z10;
        }

        public int compareTo(Delayed delayed) {
            return this.future.compareTo(delayed);
        }

        public long getDelay(TimeUnit timeUnit) {
            return this.future.getDelay(timeUnit);
        }

        public boolean isPeriodic() {
            return this.future.isPeriodic();
        }

        public void run() {
            if (!isPeriodic()) {
                super.run();
            } else if (!isDone()) {
                try {
                    runTask();
                } catch (Throwable th2) {
                    if (!tryFailureInternal(th2)) {
                        UnorderedThreadPoolEventExecutor.logger.warn("Failure during execution of task", th2);
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public V runTask() throws Throwable {
            V runTask = super.runTask();
            if (runTask != null || !this.wasCallable) {
                return runTask;
            }
            try {
                return this.future.get();
            } catch (ExecutionException e10) {
                throw e10.getCause();
            }
        }
    }

    public UnorderedThreadPoolEventExecutor(int i10) {
        this(i10, (ThreadFactory) new DefaultThreadFactory((Class<?>) UnorderedThreadPoolEventExecutor.class));
    }

    public UnorderedThreadPoolEventExecutor(int i10, RejectedExecutionHandler rejectedExecutionHandler) {
        this(i10, new DefaultThreadFactory((Class<?>) UnorderedThreadPoolEventExecutor.class), rejectedExecutionHandler);
    }

    public UnorderedThreadPoolEventExecutor(int i10, ThreadFactory threadFactory) {
        super(i10, threadFactory);
        this.terminationFuture = GlobalEventExecutor.INSTANCE.newPromise();
        this.executorSet = Collections.singleton(this);
    }

    public UnorderedThreadPoolEventExecutor(int i10, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i10, threadFactory, rejectedExecutionHandler);
        this.terminationFuture = GlobalEventExecutor.INSTANCE.newPromise();
        this.executorSet = Collections.singleton(this);
    }

    /* access modifiers changed from: protected */
    public <V> RunnableScheduledFuture<V> decorateTask(Runnable runnable, RunnableScheduledFuture<V> runnableScheduledFuture) {
        return runnable instanceof NonNotifyRunnable ? runnableScheduledFuture : new RunnableScheduledFutureTask(this, runnableScheduledFuture, false);
    }

    /* access modifiers changed from: protected */
    public <V> RunnableScheduledFuture<V> decorateTask(Callable<V> callable, RunnableScheduledFuture<V> runnableScheduledFuture) {
        return new RunnableScheduledFutureTask(this, runnableScheduledFuture, true);
    }

    public void execute(Runnable runnable) {
        super.schedule(new NonNotifyRunnable(runnable), 0, TimeUnit.NANOSECONDS);
    }

    public boolean inEventLoop() {
        return false;
    }

    public boolean inEventLoop(Thread thread) {
        return false;
    }

    public boolean isShuttingDown() {
        return isShutdown();
    }

    public Iterator<EventExecutor> iterator() {
        return this.executorSet.iterator();
    }

    public <V> Future<V> newFailedFuture(Throwable th2) {
        return new FailedFuture(this, th2);
    }

    public <V> ProgressivePromise<V> newProgressivePromise() {
        return new DefaultProgressivePromise(this);
    }

    public <V> Promise<V> newPromise() {
        return new DefaultPromise(this);
    }

    public <V> Future<V> newSucceededFuture(V v10) {
        return new SucceededFuture(this, v10);
    }

    public EventExecutor next() {
        return this;
    }

    public EventExecutorGroup parent() {
        return this;
    }

    public c<?> schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        return (c) super.schedule(runnable, j10, timeUnit);
    }

    public <V> c<V> schedule(Callable<V> callable, long j10, TimeUnit timeUnit) {
        return (c) super.schedule(callable, j10, timeUnit);
    }

    public c<?> scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        return (c) super.scheduleAtFixedRate(runnable, j10, j11, timeUnit);
    }

    public c<?> scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        return (c) super.scheduleWithFixedDelay(runnable, j10, j11, timeUnit);
    }

    public void shutdown() {
        super.shutdown();
        this.terminationFuture.trySuccess(null);
    }

    public Future<?> shutdownGracefully() {
        return shutdownGracefully(2, 15, TimeUnit.SECONDS);
    }

    public Future<?> shutdownGracefully(long j10, long j11, TimeUnit timeUnit) {
        shutdown();
        return terminationFuture();
    }

    public List<Runnable> shutdownNow() {
        List<Runnable> shutdownNow = super.shutdownNow();
        this.terminationFuture.trySuccess(null);
        return shutdownNow;
    }

    public Future<?> submit(Runnable runnable) {
        return (Future) super.submit(runnable);
    }

    public <T> Future<T> submit(Runnable runnable, T t10) {
        return (Future) super.submit(runnable, t10);
    }

    public <T> Future<T> submit(Callable<T> callable) {
        return (Future) super.submit(callable);
    }

    public Future<?> terminationFuture() {
        return this.terminationFuture;
    }
}
