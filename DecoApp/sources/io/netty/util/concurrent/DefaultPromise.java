package io.netty.util.concurrent;

import androidx.concurrent.futures.a;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public class DefaultPromise<V> extends AbstractFuture<V> implements Promise<V> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final CauseHolder CANCELLATION_CAUSE_HOLDER;
    /* access modifiers changed from: private */
    public static final StackTraceElement[] CANCELLATION_STACK;
    private static final int MAX_LISTENER_STACK_DEPTH = Math.min(8, SystemPropertyUtil.getInt("io.netty.defaultPromise.maxListenerStackDepth", 8));
    private static final AtomicReferenceFieldUpdater<DefaultPromise, Object> RESULT_UPDATER;
    private static final Object SUCCESS = new Object();
    private static final Object UNCANCELLABLE = new Object();
    private static final InternalLogger logger;
    private static final InternalLogger rejectedExecutionLogger;
    private final EventExecutor executor;
    private GenericFutureListener<? extends Future<?>> listener;
    private DefaultFutureListeners listeners;
    private boolean notifyingListeners;
    private volatile Object result;
    private short waiters;

    private static final class CauseHolder {
        final Throwable cause;

        CauseHolder(Throwable th2) {
            this.cause = th2;
        }
    }

    private static final class LeanCancellationException extends CancellationException {
        private static final long serialVersionUID = 2794674970981187807L;

        private LeanCancellationException() {
        }

        public Throwable fillInStackTrace() {
            setStackTrace(DefaultPromise.CANCELLATION_STACK);
            return this;
        }

        public String toString() {
            return CancellationException.class.getName();
        }
    }

    private static final class StacklessCancellationException extends CancellationException {
        private static final long serialVersionUID = -2974906711413716191L;

        private StacklessCancellationException() {
        }

        static StacklessCancellationException newInstance(Class<?> cls, String str) {
            return (StacklessCancellationException) ThrowableUtil.unknownStackTrace(new StacklessCancellationException(), cls, str);
        }

        public Throwable fillInStackTrace() {
            return this;
        }
    }

    static {
        Class<DefaultPromise> cls = DefaultPromise.class;
        logger = InternalLoggerFactory.getInstance((Class<?>) cls);
        rejectedExecutionLogger = InternalLoggerFactory.getInstance(cls.getName() + ".rejectedExecution");
        RESULT_UPDATER = AtomicReferenceFieldUpdater.newUpdater(cls, Object.class, "result");
        CauseHolder causeHolder = new CauseHolder(StacklessCancellationException.newInstance(cls, "cancel(...)"));
        CANCELLATION_CAUSE_HOLDER = causeHolder;
        CANCELLATION_STACK = causeHolder.cause.getStackTrace();
    }

    protected DefaultPromise() {
        this.executor = null;
    }

    public DefaultPromise(EventExecutor eventExecutor) {
        this.executor = (EventExecutor) ObjectUtil.checkNotNull(eventExecutor, "executor");
    }

    private void addListener0(GenericFutureListener<? extends Future<? super V>> genericFutureListener) {
        GenericFutureListener<? extends Future<?>> genericFutureListener2 = this.listener;
        if (genericFutureListener2 == null) {
            DefaultFutureListeners defaultFutureListeners = this.listeners;
            if (defaultFutureListeners != null) {
                defaultFutureListeners.add(genericFutureListener);
                return;
            }
        } else {
            this.listeners = new DefaultFutureListeners(genericFutureListener2, genericFutureListener);
            genericFutureListener = null;
        }
        this.listener = genericFutureListener;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0064, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0082, code lost:
        return r13;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean await0(long r13, boolean r15) throws java.lang.InterruptedException {
        /*
            r12 = this;
            boolean r0 = r12.isDone()
            r1 = 1
            if (r0 == 0) goto L_0x0008
            return r1
        L_0x0008:
            r2 = 0
            int r0 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r0 > 0) goto L_0x0013
            boolean r13 = r12.isDone()
            return r13
        L_0x0013:
            if (r15 == 0) goto L_0x0026
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L_0x001c
            goto L_0x0026
        L_0x001c:
            java.lang.InterruptedException r13 = new java.lang.InterruptedException
            java.lang.String r14 = r12.toString()
            r13.<init>(r14)
            throw r13
        L_0x0026:
            r12.checkDeadLock()
            long r4 = java.lang.System.nanoTime()
            monitor-enter(r12)
            r0 = 0
            r6 = r13
        L_0x0030:
            boolean r8 = r12.isDone()     // Catch:{ all -> 0x0083 }
            if (r8 != 0) goto L_0x0074
            int r8 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r8 <= 0) goto L_0x0074
            r12.incWaiters()     // Catch:{ all -> 0x0083 }
            r8 = 1000000(0xf4240, double:4.940656E-318)
            long r10 = r6 / r8
            long r6 = r6 % r8
            int r6 = (int) r6     // Catch:{ InterruptedException -> 0x004d }
            r12.wait(r10, r6)     // Catch:{ InterruptedException -> 0x004d }
            r12.decWaiters()     // Catch:{ all -> 0x0083 }
            goto L_0x0054
        L_0x004b:
            r13 = move-exception
            goto L_0x0070
        L_0x004d:
            r6 = move-exception
            if (r15 != 0) goto L_0x006f
            r12.decWaiters()     // Catch:{ all -> 0x006d }
            r0 = r1
        L_0x0054:
            boolean r6 = r12.isDone()     // Catch:{ all -> 0x0083 }
            if (r6 == 0) goto L_0x0065
            if (r0 == 0) goto L_0x0063
            java.lang.Thread r13 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x008f }
            r13.interrupt()     // Catch:{ all -> 0x008f }
        L_0x0063:
            monitor-exit(r12)     // Catch:{ all -> 0x008f }
            return r1
        L_0x0065:
            long r6 = java.lang.System.nanoTime()     // Catch:{ all -> 0x0083 }
            long r6 = r6 - r4
            long r6 = r13 - r6
            goto L_0x0030
        L_0x006d:
            r13 = move-exception
            goto L_0x0085
        L_0x006f:
            throw r6     // Catch:{ all -> 0x004b }
        L_0x0070:
            r12.decWaiters()     // Catch:{ all -> 0x0083 }
            throw r13     // Catch:{ all -> 0x0083 }
        L_0x0074:
            boolean r13 = r12.isDone()     // Catch:{ all -> 0x0083 }
            if (r0 == 0) goto L_0x0081
            java.lang.Thread r14 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x008f }
            r14.interrupt()     // Catch:{ all -> 0x008f }
        L_0x0081:
            monitor-exit(r12)     // Catch:{ all -> 0x008f }
            return r13
        L_0x0083:
            r13 = move-exception
            r1 = r0
        L_0x0085:
            if (r1 == 0) goto L_0x008e
            java.lang.Thread r14 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x008f }
            r14.interrupt()     // Catch:{ all -> 0x008f }
        L_0x008e:
            throw r13     // Catch:{ all -> 0x008f }
        L_0x008f:
            r13 = move-exception
            monitor-exit(r12)     // Catch:{ all -> 0x008f }
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.concurrent.DefaultPromise.await0(long, boolean):boolean");
    }

    private Throwable cause0(Object obj) {
        if (!(obj instanceof CauseHolder)) {
            return null;
        }
        CauseHolder causeHolder = CANCELLATION_CAUSE_HOLDER;
        if (obj == causeHolder) {
            LeanCancellationException leanCancellationException = new LeanCancellationException();
            if (a.a(RESULT_UPDATER, this, causeHolder, new CauseHolder(leanCancellationException))) {
                return leanCancellationException;
            }
            obj = this.result;
        }
        return ((CauseHolder) obj).cause;
    }

    private synchronized boolean checkNotifyWaiters() {
        if (this.waiters > 0) {
            notifyAll();
        }
        return (this.listener == null && this.listeners == null) ? false : true;
    }

    private void decWaiters() {
        this.waiters = (short) (this.waiters - 1);
    }

    private void incWaiters() {
        short s10 = this.waiters;
        if (s10 != Short.MAX_VALUE) {
            this.waiters = (short) (s10 + 1);
            return;
        }
        throw new IllegalStateException("too many waiters: " + this);
    }

    private static boolean isCancelled0(Object obj) {
        return (obj instanceof CauseHolder) && (((CauseHolder) obj).cause instanceof CancellationException);
    }

    private static boolean isDone0(Object obj) {
        return (obj == null || obj == UNCANCELLABLE) ? false : true;
    }

    protected static void notifyListener(EventExecutor eventExecutor, Future<?> future, GenericFutureListener<?> genericFutureListener) {
        notifyListenerWithStackOverFlowProtection((EventExecutor) ObjectUtil.checkNotNull(eventExecutor, "eventExecutor"), (Future) ObjectUtil.checkNotNull(future, "future"), (GenericFutureListener) ObjectUtil.checkNotNull(genericFutureListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER));
    }

    /* access modifiers changed from: private */
    public static void notifyListener0(Future future, GenericFutureListener genericFutureListener) {
        try {
            genericFutureListener.operationComplete(future);
        } catch (Throwable th2) {
            if (logger.isWarnEnabled()) {
                InternalLogger internalLogger = logger;
                internalLogger.warn("An exception was thrown by " + genericFutureListener.getClass().getName() + ".operationComplete()", th2);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = io.netty.util.internal.InternalThreadLocalMap.get();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void notifyListenerWithStackOverFlowProtection(io.netty.util.concurrent.EventExecutor r3, final io.netty.util.concurrent.Future<?> r4, final io.netty.util.concurrent.GenericFutureListener<?> r5) {
        /*
            boolean r0 = r3.inEventLoop()
            if (r0 == 0) goto L_0x0023
            io.netty.util.internal.InternalThreadLocalMap r0 = io.netty.util.internal.InternalThreadLocalMap.get()
            int r1 = r0.futureListenerStackDepth()
            int r2 = MAX_LISTENER_STACK_DEPTH
            if (r1 >= r2) goto L_0x0023
            int r3 = r1 + 1
            r0.setFutureListenerStackDepth(r3)
            notifyListener0(r4, r5)     // Catch:{ all -> 0x001e }
            r0.setFutureListenerStackDepth(r1)
            return
        L_0x001e:
            r3 = move-exception
            r0.setFutureListenerStackDepth(r1)
            throw r3
        L_0x0023:
            io.netty.util.concurrent.DefaultPromise$2 r0 = new io.netty.util.concurrent.DefaultPromise$2
            r0.<init>(r4, r5)
            safeExecute(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.concurrent.DefaultPromise.notifyListenerWithStackOverFlowProtection(io.netty.util.concurrent.EventExecutor, io.netty.util.concurrent.Future, io.netty.util.concurrent.GenericFutureListener):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r1 = io.netty.util.internal.InternalThreadLocalMap.get();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void notifyListeners() {
        /*
            r4 = this;
            io.netty.util.concurrent.EventExecutor r0 = r4.executor()
            boolean r1 = r0.inEventLoop()
            if (r1 == 0) goto L_0x0027
            io.netty.util.internal.InternalThreadLocalMap r1 = io.netty.util.internal.InternalThreadLocalMap.get()
            int r2 = r1.futureListenerStackDepth()
            int r3 = MAX_LISTENER_STACK_DEPTH
            if (r2 >= r3) goto L_0x0027
            int r0 = r2 + 1
            r1.setFutureListenerStackDepth(r0)
            r4.notifyListenersNow()     // Catch:{ all -> 0x0022 }
            r1.setFutureListenerStackDepth(r2)
            return
        L_0x0022:
            r0 = move-exception
            r1.setFutureListenerStackDepth(r2)
            throw r0
        L_0x0027:
            io.netty.util.concurrent.DefaultPromise$1 r1 = new io.netty.util.concurrent.DefaultPromise$1
            r1.<init>()
            safeExecute(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.concurrent.DefaultPromise.notifyListeners():void");
    }

    private void notifyListeners0(DefaultFutureListeners defaultFutureListeners) {
        GenericFutureListener[] listeners2 = defaultFutureListeners.listeners();
        int size = defaultFutureListeners.size();
        for (int i10 = 0; i10 < size; i10++) {
            notifyListener0(this, listeners2[i10]);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001a, code lost:
        if (r0 == null) goto L_0x0020;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001c, code lost:
        notifyListener0(r3, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0020, code lost:
        notifyListeners0(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0023, code lost:
        monitor-enter(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        r0 = r3.listener;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0026, code lost:
        if (r0 != null) goto L_0x0031;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x002a, code lost:
        if (r3.listeners != null) goto L_0x0031;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x002c, code lost:
        r3.notifyingListeners = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x002f, code lost:
        monitor-exit(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0030, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0031, code lost:
        r1 = r3.listeners;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0033, code lost:
        if (r0 == null) goto L_0x0038;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0035, code lost:
        r3.listener = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0038, code lost:
        r3.listeners = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x003a, code lost:
        monitor-exit(r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void notifyListenersNow() {
        /*
            r3 = this;
            monitor-enter(r3)
            io.netty.util.concurrent.GenericFutureListener<? extends io.netty.util.concurrent.Future<?>> r0 = r3.listener     // Catch:{ all -> 0x0041 }
            io.netty.util.concurrent.DefaultFutureListeners r1 = r3.listeners     // Catch:{ all -> 0x0041 }
            boolean r2 = r3.notifyingListeners     // Catch:{ all -> 0x0041 }
            if (r2 != 0) goto L_0x003f
            if (r0 != 0) goto L_0x000e
            if (r1 != 0) goto L_0x000e
            goto L_0x003f
        L_0x000e:
            r2 = 1
            r3.notifyingListeners = r2     // Catch:{ all -> 0x0041 }
            r2 = 0
            if (r0 == 0) goto L_0x0017
            r3.listener = r2     // Catch:{ all -> 0x0041 }
            goto L_0x0019
        L_0x0017:
            r3.listeners = r2     // Catch:{ all -> 0x0041 }
        L_0x0019:
            monitor-exit(r3)     // Catch:{ all -> 0x0041 }
        L_0x001a:
            if (r0 == 0) goto L_0x0020
            notifyListener0(r3, r0)
            goto L_0x0023
        L_0x0020:
            r3.notifyListeners0(r1)
        L_0x0023:
            monitor-enter(r3)
            io.netty.util.concurrent.GenericFutureListener<? extends io.netty.util.concurrent.Future<?>> r0 = r3.listener     // Catch:{ all -> 0x003c }
            if (r0 != 0) goto L_0x0031
            io.netty.util.concurrent.DefaultFutureListeners r1 = r3.listeners     // Catch:{ all -> 0x003c }
            if (r1 != 0) goto L_0x0031
            r0 = 0
            r3.notifyingListeners = r0     // Catch:{ all -> 0x003c }
            monitor-exit(r3)     // Catch:{ all -> 0x003c }
            return
        L_0x0031:
            io.netty.util.concurrent.DefaultFutureListeners r1 = r3.listeners     // Catch:{ all -> 0x003c }
            if (r0 == 0) goto L_0x0038
            r3.listener = r2     // Catch:{ all -> 0x003c }
            goto L_0x003a
        L_0x0038:
            r3.listeners = r2     // Catch:{ all -> 0x003c }
        L_0x003a:
            monitor-exit(r3)     // Catch:{ all -> 0x003c }
            goto L_0x001a
        L_0x003c:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x003c }
            throw r0
        L_0x003f:
            monitor-exit(r3)     // Catch:{ all -> 0x0041 }
            return
        L_0x0041:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0041 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.concurrent.DefaultPromise.notifyListenersNow():void");
    }

    /* access modifiers changed from: private */
    public static void notifyProgressiveListener0(ProgressiveFuture progressiveFuture, GenericProgressiveFutureListener genericProgressiveFutureListener, long j10, long j11) {
        try {
            genericProgressiveFutureListener.operationProgressed(progressiveFuture, j10, j11);
        } catch (Throwable th2) {
            if (logger.isWarnEnabled()) {
                InternalLogger internalLogger = logger;
                internalLogger.warn("An exception was thrown by " + genericProgressiveFutureListener.getClass().getName() + ".operationProgressed()", th2);
            }
        }
    }

    /* access modifiers changed from: private */
    public static void notifyProgressiveListeners0(ProgressiveFuture<?> progressiveFuture, GenericProgressiveFutureListener<?>[] genericProgressiveFutureListenerArr, long j10, long j11) {
        int length = genericProgressiveFutureListenerArr.length;
        int i10 = 0;
        while (i10 < length) {
            GenericProgressiveFutureListener<?> genericProgressiveFutureListener = genericProgressiveFutureListenerArr[i10];
            if (genericProgressiveFutureListener != null) {
                notifyProgressiveListener0(progressiveFuture, genericProgressiveFutureListener, j10, j11);
                i10++;
            } else {
                return;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x004c, code lost:
        if ((r0 instanceof io.netty.util.concurrent.GenericProgressiveFutureListener) == false) goto L_0x004f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x004e, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x004f, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized java.lang.Object progressiveListeners() {
        /*
            r7 = this;
            monitor-enter(r7)
            io.netty.util.concurrent.GenericFutureListener<? extends io.netty.util.concurrent.Future<?>> r0 = r7.listener     // Catch:{ all -> 0x0050 }
            io.netty.util.concurrent.DefaultFutureListeners r1 = r7.listeners     // Catch:{ all -> 0x0050 }
            r2 = 0
            if (r0 != 0) goto L_0x000c
            if (r1 != 0) goto L_0x000c
            monitor-exit(r7)
            return r2
        L_0x000c:
            if (r1 == 0) goto L_0x0049
            int r0 = r1.progressiveSize()     // Catch:{ all -> 0x0050 }
            if (r0 == 0) goto L_0x0047
            r3 = 0
            r4 = 1
            if (r0 == r4) goto L_0x0033
            io.netty.util.concurrent.GenericFutureListener[] r1 = r1.listeners()     // Catch:{ all -> 0x0050 }
            io.netty.util.concurrent.GenericProgressiveFutureListener[] r2 = new io.netty.util.concurrent.GenericProgressiveFutureListener[r0]     // Catch:{ all -> 0x0050 }
            r4 = r3
        L_0x001f:
            if (r3 >= r0) goto L_0x0031
            r5 = r1[r4]     // Catch:{ all -> 0x0050 }
            boolean r6 = r5 instanceof io.netty.util.concurrent.GenericProgressiveFutureListener     // Catch:{ all -> 0x0050 }
            if (r6 == 0) goto L_0x002e
            int r6 = r3 + 1
            io.netty.util.concurrent.GenericProgressiveFutureListener r5 = (io.netty.util.concurrent.GenericProgressiveFutureListener) r5     // Catch:{ all -> 0x0050 }
            r2[r3] = r5     // Catch:{ all -> 0x0050 }
            r3 = r6
        L_0x002e:
            int r4 = r4 + 1
            goto L_0x001f
        L_0x0031:
            monitor-exit(r7)
            return r2
        L_0x0033:
            io.netty.util.concurrent.GenericFutureListener[] r0 = r1.listeners()     // Catch:{ all -> 0x0050 }
            int r1 = r0.length     // Catch:{ all -> 0x0050 }
        L_0x0038:
            if (r3 >= r1) goto L_0x0045
            r4 = r0[r3]     // Catch:{ all -> 0x0050 }
            boolean r5 = r4 instanceof io.netty.util.concurrent.GenericProgressiveFutureListener     // Catch:{ all -> 0x0050 }
            if (r5 == 0) goto L_0x0042
            monitor-exit(r7)
            return r4
        L_0x0042:
            int r3 = r3 + 1
            goto L_0x0038
        L_0x0045:
            monitor-exit(r7)
            return r2
        L_0x0047:
            monitor-exit(r7)
            return r2
        L_0x0049:
            boolean r1 = r0 instanceof io.netty.util.concurrent.GenericProgressiveFutureListener     // Catch:{ all -> 0x0050 }
            monitor-exit(r7)
            if (r1 == 0) goto L_0x004f
            return r0
        L_0x004f:
            return r2
        L_0x0050:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.concurrent.DefaultPromise.progressiveListeners():java.lang.Object");
    }

    private void removeListener0(GenericFutureListener<? extends Future<? super V>> genericFutureListener) {
        if (this.listener == genericFutureListener) {
            this.listener = null;
            return;
        }
        DefaultFutureListeners defaultFutureListeners = this.listeners;
        if (defaultFutureListeners != null) {
            defaultFutureListeners.remove(genericFutureListener);
            if (this.listeners.size() == 0) {
                this.listeners = null;
            }
        }
    }

    private void rethrowIfFailed() {
        Throwable cause = cause();
        if (cause != null) {
            PlatformDependent.throwException(cause);
        }
    }

    private static void safeExecute(EventExecutor eventExecutor, Runnable runnable) {
        try {
            eventExecutor.execute(runnable);
        } catch (Throwable th2) {
            rejectedExecutionLogger.error("Failed to submit a listener notification task. Event loop shut down?", th2);
        }
    }

    private boolean setFailure0(Throwable th2) {
        return setValue0(new CauseHolder((Throwable) ObjectUtil.checkNotNull(th2, "cause")));
    }

    private boolean setSuccess0(V v10) {
        if (v10 == null) {
            v10 = SUCCESS;
        }
        return setValue0(v10);
    }

    private boolean setValue0(Object obj) {
        AtomicReferenceFieldUpdater<DefaultPromise, Object> atomicReferenceFieldUpdater = RESULT_UPDATER;
        if (!a.a(atomicReferenceFieldUpdater, this, (Object) null, obj) && !a.a(atomicReferenceFieldUpdater, this, UNCANCELLABLE, obj)) {
            return false;
        }
        if (!checkNotifyWaiters()) {
            return true;
        }
        notifyListeners();
        return true;
    }

    public Promise<V> addListener(GenericFutureListener<? extends Future<? super V>> genericFutureListener) {
        ObjectUtil.checkNotNull(genericFutureListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        synchronized (this) {
            addListener0(genericFutureListener);
        }
        if (isDone()) {
            notifyListeners();
        }
        return this;
    }

    public Promise<V> addListeners(GenericFutureListener<? extends Future<? super V>>... genericFutureListenerArr) {
        ObjectUtil.checkNotNull(genericFutureListenerArr, "listeners");
        synchronized (this) {
            int length = genericFutureListenerArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                GenericFutureListener<? extends Future<? super V>> genericFutureListener = genericFutureListenerArr[i10];
                if (genericFutureListener == null) {
                    break;
                }
                addListener0(genericFutureListener);
                i10++;
            }
        }
        if (isDone()) {
            notifyListeners();
        }
        return this;
    }

    /* JADX INFO: finally extract failed */
    public Promise<V> await() throws InterruptedException {
        if (isDone()) {
            return this;
        }
        if (!Thread.interrupted()) {
            checkDeadLock();
            synchronized (this) {
                while (!isDone()) {
                    incWaiters();
                    try {
                        wait();
                        decWaiters();
                    } catch (Throwable th2) {
                        decWaiters();
                        throw th2;
                    }
                }
            }
            return this;
        }
        throw new InterruptedException(toString());
    }

    public boolean await(long j10) throws InterruptedException {
        return await0(TimeUnit.MILLISECONDS.toNanos(j10), true);
    }

    public boolean await(long j10, TimeUnit timeUnit) throws InterruptedException {
        return await0(timeUnit.toNanos(j10), true);
    }

    public Promise<V> awaitUninterruptibly() {
        boolean z10;
        if (isDone()) {
            return this;
        }
        checkDeadLock();
        synchronized (this) {
            z10 = false;
            while (!isDone()) {
                incWaiters();
                try {
                    wait();
                    decWaiters();
                } catch (InterruptedException unused) {
                    decWaiters();
                    z10 = true;
                } catch (Throwable th2) {
                    decWaiters();
                    throw th2;
                }
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return this;
    }

    public boolean awaitUninterruptibly(long j10) {
        try {
            return await0(TimeUnit.MILLISECONDS.toNanos(j10), false);
        } catch (InterruptedException unused) {
            throw new InternalError();
        }
    }

    public boolean awaitUninterruptibly(long j10, TimeUnit timeUnit) {
        try {
            return await0(timeUnit.toNanos(j10), false);
        } catch (InterruptedException unused) {
            throw new InternalError();
        }
    }

    public boolean cancel(boolean z10) {
        if (!a.a(RESULT_UPDATER, this, (Object) null, CANCELLATION_CAUSE_HOLDER)) {
            return false;
        }
        if (!checkNotifyWaiters()) {
            return true;
        }
        notifyListeners();
        return true;
    }

    public Throwable cause() {
        return cause0(this.result);
    }

    /* access modifiers changed from: protected */
    public void checkDeadLock() {
        EventExecutor executor2 = executor();
        if (executor2 != null && executor2.inEventLoop()) {
            throw new BlockingOperationException(toString());
        }
    }

    /* access modifiers changed from: protected */
    public EventExecutor executor() {
        return this.executor;
    }

    public V get() throws InterruptedException, ExecutionException {
        V v10 = this.result;
        if (!isDone0(v10)) {
            await();
            v10 = this.result;
        }
        if (v10 == SUCCESS || v10 == UNCANCELLABLE) {
            return null;
        }
        Throwable cause0 = cause0(v10);
        if (cause0 == null) {
            return v10;
        }
        if (cause0 instanceof CancellationException) {
            throw ((CancellationException) cause0);
        }
        throw new ExecutionException(cause0);
    }

    public V get(long j10, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        V v10 = this.result;
        if (!isDone0(v10)) {
            if (await(j10, timeUnit)) {
                v10 = this.result;
            } else {
                throw new TimeoutException();
            }
        }
        if (v10 == SUCCESS || v10 == UNCANCELLABLE) {
            return null;
        }
        Throwable cause0 = cause0(v10);
        if (cause0 == null) {
            return v10;
        }
        if (cause0 instanceof CancellationException) {
            throw ((CancellationException) cause0);
        }
        throw new ExecutionException(cause0);
    }

    public V getNow() {
        V v10 = this.result;
        if ((v10 instanceof CauseHolder) || v10 == SUCCESS || v10 == UNCANCELLABLE) {
            return null;
        }
        return v10;
    }

    public boolean isCancellable() {
        return this.result == null;
    }

    public boolean isCancelled() {
        return isCancelled0(this.result);
    }

    public boolean isDone() {
        return isDone0(this.result);
    }

    public boolean isSuccess() {
        Object obj = this.result;
        return (obj == null || obj == UNCANCELLABLE || (obj instanceof CauseHolder)) ? false : true;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Runnable] */
    /* JADX WARNING: type inference failed for: r1v7, types: [io.netty.util.concurrent.DefaultPromise$4] */
    /* JADX WARNING: type inference failed for: r1v8, types: [io.netty.util.concurrent.DefaultPromise$3] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void notifyProgressiveListeners(long r11, long r13) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.progressiveListeners()
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            r3 = r10
            io.netty.util.concurrent.ProgressiveFuture r3 = (io.netty.util.concurrent.ProgressiveFuture) r3
            io.netty.util.concurrent.EventExecutor r9 = r10.executor()
            boolean r1 = r9.inEventLoop()
            if (r1 == 0) goto L_0x002e
            boolean r1 = r0 instanceof io.netty.util.concurrent.GenericProgressiveFutureListener[]
            if (r1 == 0) goto L_0x0024
            io.netty.util.concurrent.GenericProgressiveFutureListener[] r0 = (io.netty.util.concurrent.GenericProgressiveFutureListener[]) r0
            r2 = r0
            io.netty.util.concurrent.GenericProgressiveFutureListener[] r2 = (io.netty.util.concurrent.GenericProgressiveFutureListener[]) r2
            r1 = r3
            r3 = r11
            r5 = r13
            notifyProgressiveListeners0(r1, r2, r3, r5)
            goto L_0x0050
        L_0x0024:
            r2 = r0
            io.netty.util.concurrent.GenericProgressiveFutureListener r2 = (io.netty.util.concurrent.GenericProgressiveFutureListener) r2
            r1 = r3
            r3 = r11
            r5 = r13
            notifyProgressiveListener0(r1, r2, r3, r5)
            goto L_0x0050
        L_0x002e:
            boolean r1 = r0 instanceof io.netty.util.concurrent.GenericProgressiveFutureListener[]
            if (r1 == 0) goto L_0x0041
            io.netty.util.concurrent.GenericProgressiveFutureListener[] r0 = (io.netty.util.concurrent.GenericProgressiveFutureListener[]) r0
            r4 = r0
            io.netty.util.concurrent.GenericProgressiveFutureListener[] r4 = (io.netty.util.concurrent.GenericProgressiveFutureListener[]) r4
            io.netty.util.concurrent.DefaultPromise$3 r0 = new io.netty.util.concurrent.DefaultPromise$3
            r1 = r0
            r2 = r10
            r5 = r11
            r7 = r13
            r1.<init>(r3, r4, r5, r7)
            goto L_0x004d
        L_0x0041:
            r4 = r0
            io.netty.util.concurrent.GenericProgressiveFutureListener r4 = (io.netty.util.concurrent.GenericProgressiveFutureListener) r4
            io.netty.util.concurrent.DefaultPromise$4 r0 = new io.netty.util.concurrent.DefaultPromise$4
            r1 = r0
            r2 = r10
            r5 = r11
            r7 = r13
            r1.<init>(r3, r4, r5, r7)
        L_0x004d:
            safeExecute(r9, r0)
        L_0x0050:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.concurrent.DefaultPromise.notifyProgressiveListeners(long, long):void");
    }

    public Promise<V> removeListener(GenericFutureListener<? extends Future<? super V>> genericFutureListener) {
        ObjectUtil.checkNotNull(genericFutureListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        synchronized (this) {
            removeListener0(genericFutureListener);
        }
        return this;
    }

    public Promise<V> removeListeners(GenericFutureListener<? extends Future<? super V>>... genericFutureListenerArr) {
        ObjectUtil.checkNotNull(genericFutureListenerArr, "listeners");
        synchronized (this) {
            int length = genericFutureListenerArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                GenericFutureListener<? extends Future<? super V>> genericFutureListener = genericFutureListenerArr[i10];
                if (genericFutureListener == null) {
                    break;
                }
                removeListener0(genericFutureListener);
                i10++;
            }
        }
        return this;
    }

    public Promise<V> setFailure(Throwable th2) {
        if (setFailure0(th2)) {
            return this;
        }
        throw new IllegalStateException("complete already: " + this, th2);
    }

    public Promise<V> setSuccess(V v10) {
        if (setSuccess0(v10)) {
            return this;
        }
        throw new IllegalStateException("complete already: " + this);
    }

    public boolean setUncancellable() {
        if (a.a(RESULT_UPDATER, this, (Object) null, UNCANCELLABLE)) {
            return true;
        }
        Object obj = this.result;
        return !isDone0(obj) || !isCancelled0(obj);
    }

    public Promise<V> sync() throws InterruptedException {
        await();
        rethrowIfFailed();
        return this;
    }

    public Promise<V> syncUninterruptibly() {
        awaitUninterruptibly();
        rethrowIfFailed();
        return this;
    }

    public String toString() {
        return toStringBuilder().toString();
    }

    /* access modifiers changed from: protected */
    public StringBuilder toStringBuilder() {
        String str;
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(StringUtil.simpleClassName((Object) this));
        sb2.append('@');
        sb2.append(Integer.toHexString(hashCode()));
        Object obj = this.result;
        if (obj == SUCCESS) {
            str = "(success)";
        } else if (obj == UNCANCELLABLE) {
            str = "(uncancellable)";
        } else {
            if (obj instanceof CauseHolder) {
                sb2.append("(failure: ");
                obj = ((CauseHolder) obj).cause;
            } else if (obj != null) {
                sb2.append("(success: ");
            } else {
                str = "(incomplete)";
            }
            sb2.append(obj);
            sb2.append(')');
            return sb2;
        }
        sb2.append(str);
        return sb2;
    }

    public boolean tryFailure(Throwable th2) {
        return setFailure0(th2);
    }

    public boolean trySuccess(V v10) {
        return setSuccess0(v10);
    }
}
