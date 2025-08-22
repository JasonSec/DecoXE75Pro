package io.netty.util.concurrent;

import androidx.camera.view.o;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class NonStickyEventExecutorGroup implements EventExecutorGroup {
    private final EventExecutorGroup group;
    private final int maxTaskExecutePerRun;

    private static final class NonStickyOrderedEventExecutor extends AbstractEventExecutor implements Runnable, b {
        private static final int NONE = 0;
        private static final int RUNNING = 2;
        private static final int SUBMITTED = 1;
        private final AtomicReference<Thread> executingThread = new AtomicReference<>();
        private final EventExecutor executor;
        private final int maxTaskExecutePerRun;
        private final AtomicInteger state = new AtomicInteger();
        private final Queue<Runnable> tasks = PlatformDependent.newMpscQueue();

        NonStickyOrderedEventExecutor(EventExecutor eventExecutor, int i10) {
            super(eventExecutor);
            this.executor = eventExecutor;
            this.maxTaskExecutePerRun = i10;
        }

        public boolean awaitTermination(long j10, TimeUnit timeUnit) throws InterruptedException {
            return this.executor.awaitTermination(j10, timeUnit);
        }

        public void execute(Runnable runnable) {
            if (!this.tasks.offer(runnable)) {
                throw new RejectedExecutionException();
            } else if (this.state.compareAndSet(0, 1)) {
                this.executor.execute(this);
            }
        }

        public boolean inEventLoop(Thread thread) {
            return this.executingThread.get() == thread;
        }

        public boolean isShutdown() {
            return this.executor.isShutdown();
        }

        public boolean isShuttingDown() {
            return this.executor.isShutdown();
        }

        public boolean isTerminated() {
            return this.executor.isTerminated();
        }

        public void run() {
            if (this.state.compareAndSet(1, 2)) {
                Thread currentThread = Thread.currentThread();
                this.executingThread.set(currentThread);
                while (true) {
                    int i10 = 0;
                    while (true) {
                        try {
                            if (i10 >= this.maxTaskExecutePerRun) {
                                break;
                            }
                            Runnable poll = this.tasks.poll();
                            if (poll == null) {
                                break;
                            }
                            AbstractEventExecutor.safeExecute(poll);
                            i10++;
                        } catch (Throwable unused) {
                            this.state.set(2);
                            throw th;
                        }
                    }
                    if (i10 == this.maxTaskExecutePerRun) {
                        try {
                            this.state.set(1);
                            o.a(this.executingThread, currentThread, (Object) null);
                            this.executor.execute(this);
                            return;
                        } catch (Throwable unused2) {
                            this.state.set(2);
                        }
                    } else {
                        this.state.set(0);
                        if (this.tasks.isEmpty() || !this.state.compareAndSet(0, 2)) {
                            o.a(this.executingThread, currentThread, (Object) null);
                        }
                    }
                }
                o.a(this.executingThread, currentThread, (Object) null);
            }
        }

        public void shutdown() {
            this.executor.shutdown();
        }

        public Future<?> shutdownGracefully(long j10, long j11, TimeUnit timeUnit) {
            return this.executor.shutdownGracefully(j10, j11, timeUnit);
        }

        public Future<?> terminationFuture() {
            return this.executor.terminationFuture();
        }
    }

    public NonStickyEventExecutorGroup(EventExecutorGroup eventExecutorGroup) {
        this(eventExecutorGroup, 1024);
    }

    public NonStickyEventExecutorGroup(EventExecutorGroup eventExecutorGroup, int i10) {
        this.group = verify(eventExecutorGroup);
        this.maxTaskExecutePerRun = ObjectUtil.checkPositive(i10, "maxTaskExecutePerRun");
    }

    /* access modifiers changed from: private */
    public NonStickyOrderedEventExecutor newExecutor(EventExecutor eventExecutor) {
        return new NonStickyOrderedEventExecutor(eventExecutor, this.maxTaskExecutePerRun);
    }

    private static EventExecutorGroup verify(EventExecutorGroup eventExecutorGroup) {
        for (EventExecutor next : (EventExecutorGroup) ObjectUtil.checkNotNull(eventExecutorGroup, "group")) {
            if (next instanceof b) {
                throw new IllegalArgumentException("EventExecutorGroup " + eventExecutorGroup + " contains OrderedEventExecutors: " + next);
            }
        }
        return eventExecutorGroup;
    }

    public boolean awaitTermination(long j10, TimeUnit timeUnit) throws InterruptedException {
        return this.group.awaitTermination(j10, timeUnit);
    }

    public void execute(Runnable runnable) {
        this.group.execute(runnable);
    }

    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.group.invokeAll(collection);
    }

    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) throws InterruptedException {
        return this.group.invokeAll(collection, j10, timeUnit);
    }

    public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws InterruptedException, ExecutionException {
        return this.group.invokeAny(collection);
    }

    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return this.group.invokeAny(collection, j10, timeUnit);
    }

    public boolean isShutdown() {
        return this.group.isShutdown();
    }

    public boolean isShuttingDown() {
        return this.group.isShuttingDown();
    }

    public boolean isTerminated() {
        return this.group.isTerminated();
    }

    public Iterator<EventExecutor> iterator() {
        final Iterator<EventExecutor> it2 = this.group.iterator();
        return new Iterator<EventExecutor>() {
            public boolean hasNext() {
                return it2.hasNext();
            }

            public EventExecutor next() {
                return NonStickyEventExecutorGroup.this.newExecutor((EventExecutor) it2.next());
            }

            public void remove() {
                it2.remove();
            }
        };
    }

    public EventExecutor next() {
        return newExecutor(this.group.next());
    }

    public c<?> schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        return this.group.schedule(runnable, j10, timeUnit);
    }

    public <V> c<V> schedule(Callable<V> callable, long j10, TimeUnit timeUnit) {
        return this.group.schedule(callable, j10, timeUnit);
    }

    public c<?> scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        return this.group.scheduleAtFixedRate(runnable, j10, j11, timeUnit);
    }

    public c<?> scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        return this.group.scheduleWithFixedDelay(runnable, j10, j11, timeUnit);
    }

    public void shutdown() {
        this.group.shutdown();
    }

    public Future<?> shutdownGracefully() {
        return this.group.shutdownGracefully();
    }

    public Future<?> shutdownGracefully(long j10, long j11, TimeUnit timeUnit) {
        return this.group.shutdownGracefully(j10, j11, timeUnit);
    }

    public List<Runnable> shutdownNow() {
        return this.group.shutdownNow();
    }

    public Future<?> submit(Runnable runnable) {
        return this.group.submit(runnable);
    }

    public <T> Future<T> submit(Runnable runnable, T t10) {
        return this.group.submit(runnable, t10);
    }

    public <T> Future<T> submit(Callable<T> callable) {
        return this.group.submit(callable);
    }

    public Future<?> terminationFuture() {
        return this.group.terminationFuture();
    }
}
