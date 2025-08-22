package io.netty.util.concurrent;

import io.netty.util.concurrent.EventExecutorChooserFactory;
import io.netty.util.internal.ObjectUtil;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.xbill.DNS.TTL;

public abstract class MultithreadEventExecutorGroup extends AbstractEventExecutorGroup {
    /* access modifiers changed from: private */
    public final EventExecutor[] children;
    private final EventExecutorChooserFactory.EventExecutorChooser chooser;
    private final Set<EventExecutor> readonlyChildren;
    /* access modifiers changed from: private */
    public final AtomicInteger terminatedChildren;
    /* access modifiers changed from: private */
    public final Promise<?> terminationFuture;

    protected MultithreadEventExecutorGroup(int i10, Executor executor, EventExecutorChooserFactory eventExecutorChooserFactory, Object... objArr) {
        this.terminatedChildren = new AtomicInteger();
        this.terminationFuture = new DefaultPromise(GlobalEventExecutor.INSTANCE);
        ObjectUtil.checkPositive(i10, "nThreads");
        executor = executor == null ? new ThreadPerTaskExecutor(newDefaultThreadFactory()) : executor;
        this.children = new EventExecutor[i10];
        int i11 = 0;
        int i12 = 0;
        while (i12 < i10) {
            try {
                this.children[i12] = newChild(executor, objArr);
                i12++;
            } catch (Exception e10) {
                throw new IllegalStateException("failed to create a child event loop", e10);
            } catch (Throwable th2) {
                for (int i13 = 0; i13 < i12; i13++) {
                    this.children[i13].shutdownGracefully();
                }
                while (i11 < i12) {
                    EventExecutor eventExecutor = this.children[i11];
                    while (!eventExecutor.isTerminated()) {
                        try {
                            eventExecutor.awaitTermination(TTL.MAX_VALUE, TimeUnit.SECONDS);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw th2;
                        }
                    }
                    i11++;
                }
                throw th2;
            }
        }
        this.chooser = eventExecutorChooserFactory.newChooser(this.children);
        AnonymousClass1 r52 = new a<Object>() {
            public void operationComplete(Future<Object> future) throws Exception {
                if (MultithreadEventExecutorGroup.this.terminatedChildren.incrementAndGet() == MultithreadEventExecutorGroup.this.children.length) {
                    MultithreadEventExecutorGroup.this.terminationFuture.setSuccess(null);
                }
            }
        };
        EventExecutor[] eventExecutorArr = this.children;
        int length = eventExecutorArr.length;
        while (i11 < length) {
            eventExecutorArr[i11].terminationFuture().addListener(r52);
            i11++;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(this.children.length);
        Collections.addAll(linkedHashSet, this.children);
        this.readonlyChildren = Collections.unmodifiableSet(linkedHashSet);
    }

    protected MultithreadEventExecutorGroup(int i10, Executor executor, Object... objArr) {
        this(i10, executor, DefaultEventExecutorChooserFactory.INSTANCE, objArr);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    protected MultithreadEventExecutorGroup(int i10, ThreadFactory threadFactory, Object... objArr) {
        this(i10, (Executor) threadFactory == null ? null : new ThreadPerTaskExecutor(threadFactory), objArr);
    }

    public boolean awaitTermination(long j10, TimeUnit timeUnit) throws InterruptedException {
        long nanoTime;
        long nanoTime2 = System.nanoTime() + timeUnit.toNanos(j10);
        loop0:
        for (EventExecutor eventExecutor : this.children) {
            do {
                nanoTime = nanoTime2 - System.nanoTime();
                if (nanoTime <= 0) {
                    break loop0;
                }
            } while (!eventExecutor.awaitTermination(nanoTime, TimeUnit.NANOSECONDS));
        }
        return isTerminated();
    }

    public final int executorCount() {
        return this.children.length;
    }

    public boolean isShutdown() {
        for (EventExecutor isShutdown : this.children) {
            if (!isShutdown.isShutdown()) {
                return false;
            }
        }
        return true;
    }

    public boolean isShuttingDown() {
        for (EventExecutor isShuttingDown : this.children) {
            if (!isShuttingDown.isShuttingDown()) {
                return false;
            }
        }
        return true;
    }

    public boolean isTerminated() {
        for (EventExecutor isTerminated : this.children) {
            if (!isTerminated.isTerminated()) {
                return false;
            }
        }
        return true;
    }

    public Iterator<EventExecutor> iterator() {
        return this.readonlyChildren.iterator();
    }

    /* access modifiers changed from: protected */
    public abstract EventExecutor newChild(Executor executor, Object... objArr) throws Exception;

    /* access modifiers changed from: protected */
    public ThreadFactory newDefaultThreadFactory() {
        return new DefaultThreadFactory(getClass());
    }

    public EventExecutor next() {
        return this.chooser.next();
    }

    @Deprecated
    public void shutdown() {
        for (EventExecutor shutdown : this.children) {
            shutdown.shutdown();
        }
    }

    public Future<?> shutdownGracefully(long j10, long j11, TimeUnit timeUnit) {
        for (EventExecutor shutdownGracefully : this.children) {
            shutdownGracefully.shutdownGracefully(j10, j11, timeUnit);
        }
        return terminationFuture();
    }

    public Future<?> terminationFuture() {
        return this.terminationFuture;
    }
}
