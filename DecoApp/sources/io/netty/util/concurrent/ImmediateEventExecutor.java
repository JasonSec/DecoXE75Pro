package io.netty.util.concurrent;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

public final class ImmediateEventExecutor extends AbstractEventExecutor {
    private static final FastThreadLocal<Queue<Runnable>> DELAYED_RUNNABLES = new FastThreadLocal<Queue<Runnable>>() {
        /* access modifiers changed from: protected */
        public Queue<Runnable> initialValue() throws Exception {
            return new ArrayDeque();
        }
    };
    public static final ImmediateEventExecutor INSTANCE = new ImmediateEventExecutor();
    private static final FastThreadLocal<Boolean> RUNNING = new FastThreadLocal<Boolean>() {
        /* access modifiers changed from: protected */
        public Boolean initialValue() throws Exception {
            return Boolean.FALSE;
        }
    };
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) ImmediateEventExecutor.class);
    private final Future<?> terminationFuture = new FailedFuture(GlobalEventExecutor.INSTANCE, new UnsupportedOperationException());

    static class ImmediateProgressivePromise<V> extends DefaultProgressivePromise<V> {
        ImmediateProgressivePromise(EventExecutor eventExecutor) {
            super(eventExecutor);
        }

        /* access modifiers changed from: protected */
        public void checkDeadLock() {
        }
    }

    static class ImmediatePromise<V> extends DefaultPromise<V> {
        ImmediatePromise(EventExecutor eventExecutor) {
            super(eventExecutor);
        }

        /* access modifiers changed from: protected */
        public void checkDeadLock() {
        }
    }

    private ImmediateEventExecutor() {
    }

    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        return false;
    }

    /*  JADX ERROR: StackOverflow in pass: MarkFinallyVisitor
        jadx.core.utils.exceptions.JadxOverflowException: 
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    public void execute(java.lang.Runnable r6) {
        /*
            r5 = this;
            java.lang.String r0 = "Throwable caught while executing Runnable {}"
            java.lang.String r1 = "command"
            io.netty.util.internal.ObjectUtil.checkNotNull(r6, r1)
            io.netty.util.concurrent.FastThreadLocal<java.lang.Boolean> r1 = RUNNING
            java.lang.Object r2 = r1.get()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L_0x0085
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.set(r2)
            r6.run()     // Catch:{ all -> 0x0040 }
            io.netty.util.concurrent.FastThreadLocal<java.util.Queue<java.lang.Runnable>> r6 = DELAYED_RUNNABLES
            java.lang.Object r6 = r6.get()
            java.util.Queue r6 = (java.util.Queue) r6
        L_0x0025:
            java.lang.Object r1 = r6.poll()
            java.lang.Runnable r1 = (java.lang.Runnable) r1
            if (r1 == 0) goto L_0x0038
            r1.run()     // Catch:{ all -> 0x0031 }
            goto L_0x0025
        L_0x0031:
            r2 = move-exception
            io.netty.util.internal.logging.InternalLogger r3 = logger
            r3.info(r0, r1, r2)
            goto L_0x0025
        L_0x0038:
            io.netty.util.concurrent.FastThreadLocal<java.lang.Boolean> r6 = RUNNING
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r6.set(r0)
            goto L_0x0090
        L_0x0040:
            r1 = move-exception
            io.netty.util.internal.logging.InternalLogger r2 = logger     // Catch:{ all -> 0x0061 }
            r2.info(r0, r6, r1)     // Catch:{ all -> 0x0061 }
            io.netty.util.concurrent.FastThreadLocal<java.util.Queue<java.lang.Runnable>> r6 = DELAYED_RUNNABLES
            java.lang.Object r6 = r6.get()
            java.util.Queue r6 = (java.util.Queue) r6
        L_0x004e:
            java.lang.Object r1 = r6.poll()
            java.lang.Runnable r1 = (java.lang.Runnable) r1
            if (r1 == 0) goto L_0x0038
            r1.run()     // Catch:{ all -> 0x005a }
            goto L_0x004e
        L_0x005a:
            r2 = move-exception
            io.netty.util.internal.logging.InternalLogger r3 = logger
            r3.info(r0, r1, r2)
            goto L_0x004e
        L_0x0061:
            r6 = move-exception
            io.netty.util.concurrent.FastThreadLocal<java.util.Queue<java.lang.Runnable>> r1 = DELAYED_RUNNABLES
            java.lang.Object r1 = r1.get()
            java.util.Queue r1 = (java.util.Queue) r1
        L_0x006a:
            java.lang.Object r2 = r1.poll()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            if (r2 == 0) goto L_0x007d
            r2.run()     // Catch:{ all -> 0x0076 }
            goto L_0x006a
        L_0x0076:
            r3 = move-exception
            io.netty.util.internal.logging.InternalLogger r4 = logger
            r4.info(r0, r2, r3)
            goto L_0x006a
        L_0x007d:
            io.netty.util.concurrent.FastThreadLocal<java.lang.Boolean> r0 = RUNNING
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.set(r1)
            throw r6
        L_0x0085:
            io.netty.util.concurrent.FastThreadLocal<java.util.Queue<java.lang.Runnable>> r0 = DELAYED_RUNNABLES
            java.lang.Object r0 = r0.get()
            java.util.Queue r0 = (java.util.Queue) r0
            r0.add(r6)
        L_0x0090:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.concurrent.ImmediateEventExecutor.execute(java.lang.Runnable):void");
    }

    public boolean inEventLoop() {
        return true;
    }

    public boolean inEventLoop(Thread thread) {
        return true;
    }

    public boolean isShutdown() {
        return false;
    }

    public boolean isShuttingDown() {
        return false;
    }

    public boolean isTerminated() {
        return false;
    }

    public <V> ProgressivePromise<V> newProgressivePromise() {
        return new ImmediateProgressivePromise(this);
    }

    public <V> Promise<V> newPromise() {
        return new ImmediatePromise(this);
    }

    @Deprecated
    public void shutdown() {
    }

    public Future<?> shutdownGracefully(long j10, long j11, TimeUnit timeUnit) {
        return terminationFuture();
    }

    public Future<?> terminationFuture() {
        return this.terminationFuture;
    }
}
