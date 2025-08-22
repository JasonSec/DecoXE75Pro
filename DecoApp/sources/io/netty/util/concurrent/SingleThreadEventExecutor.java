package io.netty.util.concurrent;

import io.netty.util.concurrent.AbstractEventExecutor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.PriorityQueue;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.ThreadExecutorMap;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.Async;

public abstract class SingleThreadEventExecutor extends AbstractScheduledEventExecutor implements b {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int DEFAULT_MAX_PENDING_EXECUTOR_TASKS = Math.max(16, SystemPropertyUtil.getInt("io.netty.eventexecutor.maxPendingTasks", Integer.MAX_VALUE));
    private static final Runnable NOOP_TASK = new Runnable() {
        public void run() {
        }
    };
    private static final AtomicReferenceFieldUpdater<SingleThreadEventExecutor, ThreadProperties> PROPERTIES_UPDATER;
    private static final long SCHEDULE_PURGE_INTERVAL = TimeUnit.SECONDS.toNanos(1);
    /* access modifiers changed from: private */
    public static final AtomicIntegerFieldUpdater<SingleThreadEventExecutor> STATE_UPDATER;
    private static final int ST_NOT_STARTED = 1;
    private static final int ST_SHUTDOWN = 4;
    private static final int ST_SHUTTING_DOWN = 3;
    private static final int ST_STARTED = 2;
    private static final int ST_TERMINATED = 5;
    /* access modifiers changed from: private */
    public static final InternalLogger logger;
    private final boolean addTaskWakesUp;
    private final Executor executor;
    private volatile long gracefulShutdownQuietPeriod;
    /* access modifiers changed from: private */
    public long gracefulShutdownStartTime;
    private volatile long gracefulShutdownTimeout;
    /* access modifiers changed from: private */
    public volatile boolean interrupted;
    private long lastExecutionTime;
    private final int maxPendingTasks;
    private final RejectedExecutionHandler rejectedExecutionHandler;
    /* access modifiers changed from: private */
    public final Set<Runnable> shutdownHooks;
    /* access modifiers changed from: private */
    public volatile int state;
    private final Queue<Runnable> taskQueue;
    /* access modifiers changed from: private */
    public final Promise<?> terminationFuture;
    /* access modifiers changed from: private */
    public volatile Thread thread;
    /* access modifiers changed from: private */
    public final CountDownLatch threadLock;
    private volatile ThreadProperties threadProperties;

    private static final class DefaultThreadProperties implements ThreadProperties {

        /* renamed from: t  reason: collision with root package name */
        private final Thread f87922t;

        DefaultThreadProperties(Thread thread) {
            this.f87922t = thread;
        }

        public long id() {
            return this.f87922t.getId();
        }

        public boolean isAlive() {
            return this.f87922t.isAlive();
        }

        public boolean isDaemon() {
            return this.f87922t.isDaemon();
        }

        public boolean isInterrupted() {
            return this.f87922t.isInterrupted();
        }

        public String name() {
            return this.f87922t.getName();
        }

        public int priority() {
            return this.f87922t.getPriority();
        }

        public StackTraceElement[] stackTrace() {
            return this.f87922t.getStackTrace();
        }

        public Thread.State state() {
            return this.f87922t.getState();
        }
    }

    @Deprecated
    protected interface a extends AbstractEventExecutor.a {
    }

    static {
        Class<SingleThreadEventExecutor> cls = SingleThreadEventExecutor.class;
        logger = InternalLoggerFactory.getInstance((Class<?>) cls);
        STATE_UPDATER = AtomicIntegerFieldUpdater.newUpdater(cls, "state");
        PROPERTIES_UPDATER = AtomicReferenceFieldUpdater.newUpdater(cls, ThreadProperties.class, "threadProperties");
    }

    protected SingleThreadEventExecutor(EventExecutorGroup eventExecutorGroup, Executor executor2, boolean z10) {
        this(eventExecutorGroup, executor2, z10, DEFAULT_MAX_PENDING_EXECUTOR_TASKS, RejectedExecutionHandlers.reject());
    }

    protected SingleThreadEventExecutor(EventExecutorGroup eventExecutorGroup, Executor executor2, boolean z10, int i10, RejectedExecutionHandler rejectedExecutionHandler2) {
        super(eventExecutorGroup);
        this.threadLock = new CountDownLatch(1);
        this.shutdownHooks = new LinkedHashSet();
        this.state = 1;
        this.terminationFuture = new DefaultPromise(GlobalEventExecutor.INSTANCE);
        this.addTaskWakesUp = z10;
        int max = Math.max(16, i10);
        this.maxPendingTasks = max;
        this.executor = ThreadExecutorMap.apply(executor2, (EventExecutor) this);
        this.taskQueue = newTaskQueue(max);
        this.rejectedExecutionHandler = (RejectedExecutionHandler) ObjectUtil.checkNotNull(rejectedExecutionHandler2, "rejectedHandler");
    }

    protected SingleThreadEventExecutor(EventExecutorGroup eventExecutorGroup, Executor executor2, boolean z10, Queue<Runnable> queue, RejectedExecutionHandler rejectedExecutionHandler2) {
        super(eventExecutorGroup);
        this.threadLock = new CountDownLatch(1);
        this.shutdownHooks = new LinkedHashSet();
        this.state = 1;
        this.terminationFuture = new DefaultPromise(GlobalEventExecutor.INSTANCE);
        this.addTaskWakesUp = z10;
        this.maxPendingTasks = DEFAULT_MAX_PENDING_EXECUTOR_TASKS;
        this.executor = ThreadExecutorMap.apply(executor2, (EventExecutor) this);
        this.taskQueue = (Queue) ObjectUtil.checkNotNull(queue, "taskQueue");
        this.rejectedExecutionHandler = (RejectedExecutionHandler) ObjectUtil.checkNotNull(rejectedExecutionHandler2, "rejectedHandler");
    }

    protected SingleThreadEventExecutor(EventExecutorGroup eventExecutorGroup, ThreadFactory threadFactory, boolean z10) {
        this(eventExecutorGroup, (Executor) new ThreadPerTaskExecutor(threadFactory), z10);
    }

    protected SingleThreadEventExecutor(EventExecutorGroup eventExecutorGroup, ThreadFactory threadFactory, boolean z10, int i10, RejectedExecutionHandler rejectedExecutionHandler2) {
        this(eventExecutorGroup, (Executor) new ThreadPerTaskExecutor(threadFactory), z10, i10, rejectedExecutionHandler2);
    }

    private void doStartThread() {
        this.executor.execute(new Runnable() {
            /*  JADX ERROR: StackOverflow in pass: MarkFinallyVisitor
                jadx.core.utils.exceptions.JadxOverflowException: 
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
                	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
                */
            /* JADX WARNING: CFG modification limit reached, blocks count: 259 */
            public void run() {
                /*
                    r10 = this;
                    java.lang.String r0 = "An event executor terminated with non-empty task queue ("
                    io.netty.util.concurrent.SingleThreadEventExecutor r1 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    java.lang.Thread r2 = java.lang.Thread.currentThread()
                    java.lang.Thread unused = r1.thread = r2
                    io.netty.util.concurrent.SingleThreadEventExecutor r1 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    boolean r1 = r1.interrupted
                    if (r1 == 0) goto L_0x001c
                    io.netty.util.concurrent.SingleThreadEventExecutor r1 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    java.lang.Thread r1 = r1.thread
                    r1.interrupt()
                L_0x001c:
                    io.netty.util.concurrent.SingleThreadEventExecutor r1 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    r1.updateLastExecutionTime()
                    r1 = 4
                    r2 = 3
                    r3 = 41
                    r4 = 0
                    r5 = 5
                    io.netty.util.concurrent.SingleThreadEventExecutor r6 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x01de }
                    r6.run()     // Catch:{ all -> 0x01de }
                L_0x002c:
                    io.netty.util.concurrent.SingleThreadEventExecutor r6 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    int r6 = r6.state
                    if (r6 >= r2) goto L_0x0040
                    java.util.concurrent.atomic.AtomicIntegerFieldUpdater r7 = io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER
                    io.netty.util.concurrent.SingleThreadEventExecutor r8 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    boolean r6 = r7.compareAndSet(r8, r6, r2)
                    if (r6 == 0) goto L_0x002c
                L_0x0040:
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    long r6 = r2.gracefulShutdownStartTime
                    r8 = 0
                    int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                    if (r2 != 0) goto L_0x0087
                    io.netty.util.internal.logging.InternalLogger r2 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    boolean r2 = r2.isErrorEnabled()
                    if (r2 == 0) goto L_0x0087
                    io.netty.util.internal.logging.InternalLogger r2 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder
                    r6.<init>()
                    java.lang.String r7 = "Buggy "
                    r6.append(r7)
                    java.lang.Class<io.netty.util.concurrent.EventExecutor> r7 = io.netty.util.concurrent.EventExecutor.class
                    java.lang.String r7 = r7.getSimpleName()
                    r6.append(r7)
                    java.lang.String r7 = " implementation; "
                    r6.append(r7)
                    java.lang.Class<io.netty.util.concurrent.SingleThreadEventExecutor> r7 = io.netty.util.concurrent.SingleThreadEventExecutor.class
                    java.lang.String r7 = r7.getSimpleName()
                    r6.append(r7)
                    java.lang.String r7 = ".confirmShutdown() must be called before run() implementation terminates."
                    r6.append(r7)
                    java.lang.String r6 = r6.toString()
                    r2.error((java.lang.String) r6)
                L_0x0087:
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x0143 }
                    boolean r2 = r2.confirmShutdown()     // Catch:{ all -> 0x0143 }
                    if (r2 == 0) goto L_0x0087
                L_0x008f:
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x0143 }
                    int r2 = r2.state     // Catch:{ all -> 0x0143 }
                    if (r2 >= r1) goto L_0x00a3
                    java.util.concurrent.atomic.AtomicIntegerFieldUpdater r6 = io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER     // Catch:{ all -> 0x0143 }
                    io.netty.util.concurrent.SingleThreadEventExecutor r7 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x0143 }
                    boolean r2 = r6.compareAndSet(r7, r2, r1)     // Catch:{ all -> 0x0143 }
                    if (r2 == 0) goto L_0x008f
                L_0x00a3:
                    io.netty.util.concurrent.SingleThreadEventExecutor r1 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x0143 }
                    r1.confirmShutdown()     // Catch:{ all -> 0x0143 }
                    io.netty.util.concurrent.SingleThreadEventExecutor r1 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x00f8 }
                    r1.cleanup()     // Catch:{ all -> 0x00f8 }
                    io.netty.util.concurrent.FastThreadLocal.removeAll()
                    java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    r1.set(r2, r5)
                    io.netty.util.concurrent.SingleThreadEventExecutor r1 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    java.util.concurrent.CountDownLatch r1 = r1.threadLock
                    r1.countDown()
                    io.netty.util.concurrent.SingleThreadEventExecutor r1 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    int r1 = r1.drainTasks()
                    if (r1 <= 0) goto L_0x00ed
                    io.netty.util.internal.logging.InternalLogger r2 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    boolean r2 = r2.isWarnEnabled()
                    if (r2 == 0) goto L_0x00ed
                    io.netty.util.internal.logging.InternalLogger r2 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    java.lang.StringBuilder r5 = new java.lang.StringBuilder
                    r5.<init>()
                L_0x00dd:
                    r5.append(r0)
                    r5.append(r1)
                    r5.append(r3)
                    java.lang.String r0 = r5.toString()
                    r2.warn((java.lang.String) r0)
                L_0x00ed:
                    io.netty.util.concurrent.SingleThreadEventExecutor r0 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    io.netty.util.concurrent.Promise r0 = r0.terminationFuture
                    r0.setSuccess(r4)
                    goto L_0x0254
                L_0x00f8:
                    r1 = move-exception
                    io.netty.util.concurrent.FastThreadLocal.removeAll()
                    java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER
                    io.netty.util.concurrent.SingleThreadEventExecutor r6 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    r2.set(r6, r5)
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    java.util.concurrent.CountDownLatch r2 = r2.threadLock
                    r2.countDown()
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    int r2 = r2.drainTasks()
                    if (r2 <= 0) goto L_0x0139
                    io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    boolean r5 = r5.isWarnEnabled()
                    if (r5 == 0) goto L_0x0139
                    io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder
                    r6.<init>()
                    r6.append(r0)
                    r6.append(r2)
                    r6.append(r3)
                    java.lang.String r0 = r6.toString()
                    r5.warn((java.lang.String) r0)
                L_0x0139:
                    io.netty.util.concurrent.SingleThreadEventExecutor r0 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    io.netty.util.concurrent.Promise r0 = r0.terminationFuture
                    r0.setSuccess(r4)
                    throw r1
                L_0x0143:
                    r1 = move-exception
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x0193 }
                    r2.cleanup()     // Catch:{ all -> 0x0193 }
                    io.netty.util.concurrent.FastThreadLocal.removeAll()
                    java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER
                    io.netty.util.concurrent.SingleThreadEventExecutor r6 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    r2.set(r6, r5)
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    java.util.concurrent.CountDownLatch r2 = r2.threadLock
                    r2.countDown()
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    int r2 = r2.drainTasks()
                    if (r2 <= 0) goto L_0x0189
                    io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    boolean r5 = r5.isWarnEnabled()
                    if (r5 == 0) goto L_0x0189
                    io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder
                    r6.<init>()
                    r6.append(r0)
                    r6.append(r2)
                    r6.append(r3)
                    java.lang.String r0 = r6.toString()
                    r5.warn((java.lang.String) r0)
                L_0x0189:
                    io.netty.util.concurrent.SingleThreadEventExecutor r0 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    io.netty.util.concurrent.Promise r0 = r0.terminationFuture
                    r0.setSuccess(r4)
                    throw r1
                L_0x0193:
                    r1 = move-exception
                    io.netty.util.concurrent.FastThreadLocal.removeAll()
                    java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER
                    io.netty.util.concurrent.SingleThreadEventExecutor r6 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    r2.set(r6, r5)
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    java.util.concurrent.CountDownLatch r2 = r2.threadLock
                    r2.countDown()
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    int r2 = r2.drainTasks()
                    if (r2 <= 0) goto L_0x01d4
                    io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    boolean r5 = r5.isWarnEnabled()
                    if (r5 == 0) goto L_0x01d4
                    io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder
                    r6.<init>()
                    r6.append(r0)
                    r6.append(r2)
                    r6.append(r3)
                    java.lang.String r0 = r6.toString()
                    r5.warn((java.lang.String) r0)
                L_0x01d4:
                    io.netty.util.concurrent.SingleThreadEventExecutor r0 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    io.netty.util.concurrent.Promise r0 = r0.terminationFuture
                    r0.setSuccess(r4)
                    throw r1
                L_0x01de:
                    r6 = move-exception
                    io.netty.util.internal.logging.InternalLogger r7 = io.netty.util.concurrent.SingleThreadEventExecutor.logger     // Catch:{ all -> 0x033b }
                    java.lang.String r8 = "Unexpected exception from an event executor: "
                    r7.warn((java.lang.String) r8, (java.lang.Throwable) r6)     // Catch:{ all -> 0x033b }
                L_0x01e8:
                    io.netty.util.concurrent.SingleThreadEventExecutor r6 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    int r6 = r6.state
                    if (r6 >= r2) goto L_0x01fc
                    java.util.concurrent.atomic.AtomicIntegerFieldUpdater r7 = io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER
                    io.netty.util.concurrent.SingleThreadEventExecutor r8 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    boolean r6 = r7.compareAndSet(r8, r6, r2)
                    if (r6 == 0) goto L_0x01e8
                L_0x01fc:
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x02a0 }
                    boolean r2 = r2.confirmShutdown()     // Catch:{ all -> 0x02a0 }
                    if (r2 == 0) goto L_0x01fc
                L_0x0204:
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x02a0 }
                    int r2 = r2.state     // Catch:{ all -> 0x02a0 }
                    if (r2 >= r1) goto L_0x0218
                    java.util.concurrent.atomic.AtomicIntegerFieldUpdater r6 = io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER     // Catch:{ all -> 0x02a0 }
                    io.netty.util.concurrent.SingleThreadEventExecutor r7 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x02a0 }
                    boolean r2 = r6.compareAndSet(r7, r2, r1)     // Catch:{ all -> 0x02a0 }
                    if (r2 == 0) goto L_0x0204
                L_0x0218:
                    io.netty.util.concurrent.SingleThreadEventExecutor r1 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x02a0 }
                    r1.confirmShutdown()     // Catch:{ all -> 0x02a0 }
                    io.netty.util.concurrent.SingleThreadEventExecutor r1 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x0255 }
                    r1.cleanup()     // Catch:{ all -> 0x0255 }
                    io.netty.util.concurrent.FastThreadLocal.removeAll()
                    java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    r1.set(r2, r5)
                    io.netty.util.concurrent.SingleThreadEventExecutor r1 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    java.util.concurrent.CountDownLatch r1 = r1.threadLock
                    r1.countDown()
                    io.netty.util.concurrent.SingleThreadEventExecutor r1 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    int r1 = r1.drainTasks()
                    if (r1 <= 0) goto L_0x00ed
                    io.netty.util.internal.logging.InternalLogger r2 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    boolean r2 = r2.isWarnEnabled()
                    if (r2 == 0) goto L_0x00ed
                    io.netty.util.internal.logging.InternalLogger r2 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    java.lang.StringBuilder r5 = new java.lang.StringBuilder
                    r5.<init>()
                    goto L_0x00dd
                L_0x0254:
                    return
                L_0x0255:
                    r1 = move-exception
                    io.netty.util.concurrent.FastThreadLocal.removeAll()
                    java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER
                    io.netty.util.concurrent.SingleThreadEventExecutor r6 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    r2.set(r6, r5)
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    java.util.concurrent.CountDownLatch r2 = r2.threadLock
                    r2.countDown()
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    int r2 = r2.drainTasks()
                    if (r2 <= 0) goto L_0x0296
                    io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    boolean r5 = r5.isWarnEnabled()
                    if (r5 == 0) goto L_0x0296
                    io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder
                    r6.<init>()
                    r6.append(r0)
                    r6.append(r2)
                    r6.append(r3)
                    java.lang.String r0 = r6.toString()
                    r5.warn((java.lang.String) r0)
                L_0x0296:
                    io.netty.util.concurrent.SingleThreadEventExecutor r0 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    io.netty.util.concurrent.Promise r0 = r0.terminationFuture
                    r0.setSuccess(r4)
                    throw r1
                L_0x02a0:
                    r1 = move-exception
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x02f0 }
                    r2.cleanup()     // Catch:{ all -> 0x02f0 }
                    io.netty.util.concurrent.FastThreadLocal.removeAll()
                    java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER
                    io.netty.util.concurrent.SingleThreadEventExecutor r6 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    r2.set(r6, r5)
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    java.util.concurrent.CountDownLatch r2 = r2.threadLock
                    r2.countDown()
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    int r2 = r2.drainTasks()
                    if (r2 <= 0) goto L_0x02e6
                    io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    boolean r5 = r5.isWarnEnabled()
                    if (r5 == 0) goto L_0x02e6
                    io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder
                    r6.<init>()
                    r6.append(r0)
                    r6.append(r2)
                    r6.append(r3)
                    java.lang.String r0 = r6.toString()
                    r5.warn((java.lang.String) r0)
                L_0x02e6:
                    io.netty.util.concurrent.SingleThreadEventExecutor r0 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    io.netty.util.concurrent.Promise r0 = r0.terminationFuture
                    r0.setSuccess(r4)
                    throw r1
                L_0x02f0:
                    r1 = move-exception
                    io.netty.util.concurrent.FastThreadLocal.removeAll()
                    java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER
                    io.netty.util.concurrent.SingleThreadEventExecutor r6 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    r2.set(r6, r5)
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    java.util.concurrent.CountDownLatch r2 = r2.threadLock
                    r2.countDown()
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    int r2 = r2.drainTasks()
                    if (r2 <= 0) goto L_0x0331
                    io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    boolean r5 = r5.isWarnEnabled()
                    if (r5 == 0) goto L_0x0331
                    io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder
                    r6.<init>()
                    r6.append(r0)
                    r6.append(r2)
                    r6.append(r3)
                    java.lang.String r0 = r6.toString()
                    r5.warn((java.lang.String) r0)
                L_0x0331:
                    io.netty.util.concurrent.SingleThreadEventExecutor r0 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    io.netty.util.concurrent.Promise r0 = r0.terminationFuture
                    r0.setSuccess(r4)
                    throw r1
                L_0x033b:
                    r6 = move-exception
                L_0x033c:
                    io.netty.util.concurrent.SingleThreadEventExecutor r7 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    int r7 = r7.state
                    if (r7 >= r2) goto L_0x0350
                    java.util.concurrent.atomic.AtomicIntegerFieldUpdater r8 = io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER
                    io.netty.util.concurrent.SingleThreadEventExecutor r9 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    boolean r7 = r8.compareAndSet(r9, r7, r2)
                    if (r7 == 0) goto L_0x033c
                L_0x0350:
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x040b }
                    boolean r2 = r2.confirmShutdown()     // Catch:{ all -> 0x040b }
                    if (r2 == 0) goto L_0x0350
                L_0x0358:
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x040b }
                    int r2 = r2.state     // Catch:{ all -> 0x040b }
                    if (r2 >= r1) goto L_0x036c
                    java.util.concurrent.atomic.AtomicIntegerFieldUpdater r7 = io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER     // Catch:{ all -> 0x040b }
                    io.netty.util.concurrent.SingleThreadEventExecutor r8 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x040b }
                    boolean r2 = r7.compareAndSet(r8, r2, r1)     // Catch:{ all -> 0x040b }
                    if (r2 == 0) goto L_0x0358
                L_0x036c:
                    io.netty.util.concurrent.SingleThreadEventExecutor r1 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x040b }
                    r1.confirmShutdown()     // Catch:{ all -> 0x040b }
                    io.netty.util.concurrent.SingleThreadEventExecutor r1 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x03c0 }
                    r1.cleanup()     // Catch:{ all -> 0x03c0 }
                    io.netty.util.concurrent.FastThreadLocal.removeAll()
                    java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    r1.set(r2, r5)
                    io.netty.util.concurrent.SingleThreadEventExecutor r1 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    java.util.concurrent.CountDownLatch r1 = r1.threadLock
                    r1.countDown()
                    io.netty.util.concurrent.SingleThreadEventExecutor r1 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    int r1 = r1.drainTasks()
                    if (r1 <= 0) goto L_0x03b6
                    io.netty.util.internal.logging.InternalLogger r2 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    boolean r2 = r2.isWarnEnabled()
                    if (r2 == 0) goto L_0x03b6
                    io.netty.util.internal.logging.InternalLogger r2 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    java.lang.StringBuilder r5 = new java.lang.StringBuilder
                    r5.<init>()
                    r5.append(r0)
                    r5.append(r1)
                    r5.append(r3)
                    java.lang.String r0 = r5.toString()
                    r2.warn((java.lang.String) r0)
                L_0x03b6:
                    io.netty.util.concurrent.SingleThreadEventExecutor r0 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    io.netty.util.concurrent.Promise r0 = r0.terminationFuture
                    r0.setSuccess(r4)
                    throw r6
                L_0x03c0:
                    r1 = move-exception
                    io.netty.util.concurrent.FastThreadLocal.removeAll()
                    java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER
                    io.netty.util.concurrent.SingleThreadEventExecutor r6 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    r2.set(r6, r5)
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    java.util.concurrent.CountDownLatch r2 = r2.threadLock
                    r2.countDown()
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    int r2 = r2.drainTasks()
                    if (r2 <= 0) goto L_0x0401
                    io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    boolean r5 = r5.isWarnEnabled()
                    if (r5 == 0) goto L_0x0401
                    io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder
                    r6.<init>()
                    r6.append(r0)
                    r6.append(r2)
                    r6.append(r3)
                    java.lang.String r0 = r6.toString()
                    r5.warn((java.lang.String) r0)
                L_0x0401:
                    io.netty.util.concurrent.SingleThreadEventExecutor r0 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    io.netty.util.concurrent.Promise r0 = r0.terminationFuture
                    r0.setSuccess(r4)
                    throw r1
                L_0x040b:
                    r1 = move-exception
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this     // Catch:{ all -> 0x045b }
                    r2.cleanup()     // Catch:{ all -> 0x045b }
                    io.netty.util.concurrent.FastThreadLocal.removeAll()
                    java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER
                    io.netty.util.concurrent.SingleThreadEventExecutor r6 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    r2.set(r6, r5)
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    java.util.concurrent.CountDownLatch r2 = r2.threadLock
                    r2.countDown()
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    int r2 = r2.drainTasks()
                    if (r2 <= 0) goto L_0x0451
                    io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    boolean r5 = r5.isWarnEnabled()
                    if (r5 == 0) goto L_0x0451
                    io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder
                    r6.<init>()
                    r6.append(r0)
                    r6.append(r2)
                    r6.append(r3)
                    java.lang.String r0 = r6.toString()
                    r5.warn((java.lang.String) r0)
                L_0x0451:
                    io.netty.util.concurrent.SingleThreadEventExecutor r0 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    io.netty.util.concurrent.Promise r0 = r0.terminationFuture
                    r0.setSuccess(r4)
                    throw r1
                L_0x045b:
                    r1 = move-exception
                    io.netty.util.concurrent.FastThreadLocal.removeAll()
                    java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER
                    io.netty.util.concurrent.SingleThreadEventExecutor r6 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    r2.set(r6, r5)
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    java.util.concurrent.CountDownLatch r2 = r2.threadLock
                    r2.countDown()
                    io.netty.util.concurrent.SingleThreadEventExecutor r2 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    int r2 = r2.drainTasks()
                    if (r2 <= 0) goto L_0x049c
                    io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    boolean r5 = r5.isWarnEnabled()
                    if (r5 == 0) goto L_0x049c
                    io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.concurrent.SingleThreadEventExecutor.logger
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder
                    r6.<init>()
                    r6.append(r0)
                    r6.append(r2)
                    r6.append(r3)
                    java.lang.String r0 = r6.toString()
                    r5.warn((java.lang.String) r0)
                L_0x049c:
                    io.netty.util.concurrent.SingleThreadEventExecutor r0 = io.netty.util.concurrent.SingleThreadEventExecutor.this
                    io.netty.util.concurrent.Promise r0 = r0.terminationFuture
                    r0.setSuccess(r4)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: io.netty.util.concurrent.SingleThreadEventExecutor.AnonymousClass4.run():void");
            }
        });
    }

    private boolean ensureThreadStarted(int i10) {
        if (i10 != 1) {
            return false;
        }
        try {
            doStartThread();
            return false;
        } catch (Throwable th2) {
            STATE_UPDATER.set(this, 5);
            this.terminationFuture.tryFailure(th2);
            if (!(th2 instanceof Exception)) {
                PlatformDependent.throwException(th2);
            }
            return true;
        }
    }

    private void execute(Runnable runnable, boolean z10) {
        boolean z11;
        boolean inEventLoop = inEventLoop();
        addTask(runnable);
        if (!inEventLoop) {
            startThread();
            if (isShutdown()) {
                try {
                    z11 = removeTask(runnable);
                } catch (UnsupportedOperationException unused) {
                    z11 = false;
                }
                if (z11) {
                    reject();
                }
            }
        }
        if (!this.addTaskWakesUp && z10) {
            wakeup(inEventLoop);
        }
    }

    private void execute0(@Async.Schedule Runnable runnable) {
        ObjectUtil.checkNotNull(runnable, "task");
        execute(runnable, wakesUpForTask(runnable));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
        r2 = getCurrentTimeNanos();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean executeExpiredScheduledTasks() {
        /*
            r4 = this;
            io.netty.util.internal.PriorityQueue<io.netty.util.concurrent.ScheduledFutureTask<?>> r0 = r4.scheduledTaskQueue
            r1 = 0
            if (r0 == 0) goto L_0x0022
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x000c
            goto L_0x0022
        L_0x000c:
            long r2 = r4.getCurrentTimeNanos()
            java.lang.Runnable r0 = r4.pollScheduledTask(r2)
            if (r0 != 0) goto L_0x0017
            return r1
        L_0x0017:
            io.netty.util.concurrent.AbstractEventExecutor.safeExecute(r0)
            java.lang.Runnable r0 = r4.pollScheduledTask(r2)
            if (r0 != 0) goto L_0x0017
            r0 = 1
            return r0
        L_0x0022:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.concurrent.SingleThreadEventExecutor.executeExpiredScheduledTasks():boolean");
    }

    private boolean fetchFromScheduledTaskQueue() {
        Runnable pollScheduledTask;
        PriorityQueue<ScheduledFutureTask<?>> priorityQueue = this.scheduledTaskQueue;
        if (priorityQueue == null || priorityQueue.isEmpty()) {
            return true;
        }
        long currentTimeNanos = getCurrentTimeNanos();
        do {
            pollScheduledTask = pollScheduledTask(currentTimeNanos);
            if (pollScheduledTask == null) {
                return true;
            }
        } while (this.taskQueue.offer(pollScheduledTask));
        this.scheduledTaskQueue.add((ScheduledFutureTask) pollScheduledTask);
        return false;
    }

    private void lazyExecute0(@Async.Schedule Runnable runnable) {
        execute((Runnable) ObjectUtil.checkNotNull(runnable, "task"), false);
    }

    protected static Runnable pollTaskFrom(Queue<Runnable> queue) {
        Runnable poll;
        do {
            poll = queue.poll();
        } while (poll == AbstractScheduledEventExecutor.WAKEUP_TASK);
        return poll;
    }

    protected static void reject() {
        throw new RejectedExecutionException("event executor terminated");
    }

    private boolean runExistingTasksFrom(Queue<Runnable> queue) {
        Runnable poll;
        Runnable pollTaskFrom = pollTaskFrom(queue);
        if (pollTaskFrom == null) {
            return false;
        }
        int min = Math.min(this.maxPendingTasks, queue.size());
        AbstractEventExecutor.safeExecute(pollTaskFrom);
        while (true) {
            int i10 = min - 1;
            if (min <= 0 || (poll = queue.poll()) == null) {
                return true;
            }
            AbstractEventExecutor.safeExecute(poll);
            min = i10;
        }
    }

    private boolean runShutdownHooks() {
        boolean z10 = false;
        while (!this.shutdownHooks.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.shutdownHooks);
            this.shutdownHooks.clear();
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    try {
                        AbstractEventExecutor.runTask((Runnable) it2.next());
                    } catch (Throwable th2) {
                        logger.warn("Shutdown hook raised an exception.", th2);
                    }
                    z10 = true;
                }
            }
        }
        if (z10) {
            this.lastExecutionTime = getCurrentTimeNanos();
        }
        return z10;
    }

    private void startThread() {
        if (this.state == 1 && STATE_UPDATER.compareAndSet(this, 1, 2)) {
            try {
                doStartThread();
            } catch (Throwable th2) {
                STATE_UPDATER.compareAndSet(this, 2, 1);
                throw th2;
            }
        }
    }

    private void throwIfInEventLoop(String str) {
        if (inEventLoop()) {
            throw new RejectedExecutionException("Calling " + str + " from within the EventLoop is not allowed");
        }
    }

    public void addShutdownHook(final Runnable runnable) {
        if (inEventLoop()) {
            this.shutdownHooks.add(runnable);
        } else {
            execute(new Runnable() {
                public void run() {
                    SingleThreadEventExecutor.this.shutdownHooks.add(runnable);
                }
            });
        }
    }

    /* access modifiers changed from: protected */
    public void addTask(Runnable runnable) {
        ObjectUtil.checkNotNull(runnable, "task");
        if (!offerTask(runnable)) {
            reject(runnable);
        }
    }

    /* access modifiers changed from: protected */
    public void afterRunningAllTasks() {
    }

    public boolean awaitTermination(long j10, TimeUnit timeUnit) throws InterruptedException {
        ObjectUtil.checkNotNull(timeUnit, "unit");
        if (!inEventLoop()) {
            this.threadLock.await(j10, timeUnit);
            return isTerminated();
        }
        throw new IllegalStateException("cannot await termination of the current thread");
    }

    /* access modifiers changed from: protected */
    public void cleanup() {
    }

    /* access modifiers changed from: protected */
    public boolean confirmShutdown() {
        if (!isShuttingDown()) {
            return false;
        }
        if (inEventLoop()) {
            cancelScheduledTasks();
            if (this.gracefulShutdownStartTime == 0) {
                this.gracefulShutdownStartTime = getCurrentTimeNanos();
            }
            if (!runAllTasks() && !runShutdownHooks()) {
                long currentTimeNanos = getCurrentTimeNanos();
                if (isShutdown() || currentTimeNanos - this.gracefulShutdownStartTime > this.gracefulShutdownTimeout || currentTimeNanos - this.lastExecutionTime > this.gracefulShutdownQuietPeriod) {
                    return true;
                }
                this.taskQueue.offer(AbstractScheduledEventExecutor.WAKEUP_TASK);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException unused) {
                }
                return false;
            } else if (isShutdown() || this.gracefulShutdownQuietPeriod == 0) {
                return true;
            } else {
                this.taskQueue.offer(AbstractScheduledEventExecutor.WAKEUP_TASK);
                return false;
            }
        } else {
            throw new IllegalStateException("must be invoked from an event loop");
        }
    }

    /* access modifiers changed from: protected */
    public long deadlineNanos() {
        ScheduledFutureTask<?> peekScheduledTask = peekScheduledTask();
        return peekScheduledTask == null ? getCurrentTimeNanos() + SCHEDULE_PURGE_INTERVAL : peekScheduledTask.deadlineNanos();
    }

    /* access modifiers changed from: protected */
    public long delayNanos(long j10) {
        long initialNanoTime = j10 - AbstractScheduledEventExecutor.initialNanoTime();
        ScheduledFutureTask<?> peekScheduledTask = peekScheduledTask();
        return peekScheduledTask == null ? SCHEDULE_PURGE_INTERVAL : peekScheduledTask.delayNanos(initialNanoTime);
    }

    /* access modifiers changed from: package-private */
    public final int drainTasks() {
        int i10 = 0;
        while (true) {
            Runnable poll = this.taskQueue.poll();
            if (poll == null) {
                return i10;
            }
            if (AbstractScheduledEventExecutor.WAKEUP_TASK != poll) {
                i10++;
            }
        }
    }

    public void execute(Runnable runnable) {
        execute0(runnable);
    }

    /* access modifiers changed from: protected */
    public boolean hasTasks() {
        return !this.taskQueue.isEmpty();
    }

    public boolean inEventLoop(Thread thread2) {
        return thread2 == this.thread;
    }

    /* access modifiers changed from: protected */
    public void interruptThread() {
        Thread thread2 = this.thread;
        if (thread2 == null) {
            this.interrupted = true;
        } else {
            thread2.interrupt();
        }
    }

    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        throwIfInEventLoop("invokeAll");
        return super.invokeAll(collection);
    }

    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) throws InterruptedException {
        throwIfInEventLoop("invokeAll");
        return super.invokeAll(collection, j10, timeUnit);
    }

    public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws InterruptedException, ExecutionException {
        throwIfInEventLoop("invokeAny");
        return super.invokeAny(collection);
    }

    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        throwIfInEventLoop("invokeAny");
        return super.invokeAny(collection, j10, timeUnit);
    }

    public boolean isShutdown() {
        return this.state >= 4;
    }

    public boolean isShuttingDown() {
        return this.state >= 3;
    }

    public boolean isTerminated() {
        return this.state == 5;
    }

    public void lazyExecute(Runnable runnable) {
        lazyExecute0(runnable);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public Queue<Runnable> newTaskQueue() {
        return newTaskQueue(this.maxPendingTasks);
    }

    /* access modifiers changed from: protected */
    public Queue<Runnable> newTaskQueue(int i10) {
        return new LinkedBlockingQueue(i10);
    }

    /* access modifiers changed from: package-private */
    public final boolean offerTask(Runnable runnable) {
        if (isShutdown()) {
            reject();
        }
        return this.taskQueue.offer(runnable);
    }

    /* access modifiers changed from: protected */
    public Runnable peekTask() {
        return this.taskQueue.peek();
    }

    public int pendingTasks() {
        return this.taskQueue.size();
    }

    /* access modifiers changed from: protected */
    public Runnable pollTask() {
        return pollTaskFrom(this.taskQueue);
    }

    /* access modifiers changed from: protected */
    public final void reject(Runnable runnable) {
        this.rejectedExecutionHandler.rejected(runnable, this);
    }

    public void removeShutdownHook(final Runnable runnable) {
        if (inEventLoop()) {
            this.shutdownHooks.remove(runnable);
        } else {
            execute(new Runnable() {
                public void run() {
                    SingleThreadEventExecutor.this.shutdownHooks.remove(runnable);
                }
            });
        }
    }

    /* access modifiers changed from: protected */
    public boolean removeTask(Runnable runnable) {
        return this.taskQueue.remove(ObjectUtil.checkNotNull(runnable, "task"));
    }

    /* access modifiers changed from: protected */
    public abstract void run();

    /* access modifiers changed from: protected */
    public boolean runAllTasks() {
        boolean fetchFromScheduledTaskQueue;
        boolean z10 = false;
        do {
            fetchFromScheduledTaskQueue = fetchFromScheduledTaskQueue();
            if (runAllTasksFrom(this.taskQueue)) {
                z10 = true;
                continue;
            }
        } while (!fetchFromScheduledTaskQueue);
        if (z10) {
            this.lastExecutionTime = getCurrentTimeNanos();
        }
        afterRunningAllTasks();
        return z10;
    }

    /* access modifiers changed from: protected */
    public boolean runAllTasks(long j10) {
        long j11;
        fetchFromScheduledTaskQueue();
        Runnable pollTask = pollTask();
        if (pollTask == null) {
            afterRunningAllTasks();
            return false;
        }
        long currentTimeNanos = j10 > 0 ? getCurrentTimeNanos() + j10 : 0;
        long j12 = 0;
        while (true) {
            AbstractEventExecutor.safeExecute(pollTask);
            j12++;
            if ((63 & j12) == 0) {
                j11 = getCurrentTimeNanos();
                if (j11 >= currentTimeNanos) {
                    break;
                }
            }
            pollTask = pollTask();
            if (pollTask == null) {
                j11 = getCurrentTimeNanos();
                break;
            }
        }
        afterRunningAllTasks();
        this.lastExecutionTime = j11;
        return true;
    }

    /* access modifiers changed from: protected */
    public final boolean runAllTasksFrom(Queue<Runnable> queue) {
        Runnable pollTaskFrom = pollTaskFrom(queue);
        if (pollTaskFrom == null) {
            return false;
        }
        do {
            AbstractEventExecutor.safeExecute(pollTaskFrom);
            pollTaskFrom = pollTaskFrom(queue);
        } while (pollTaskFrom != null);
        return true;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:1:0x0002 A[LOOP:0: B:1:0x0002->B:4:0x0011, LOOP_START, PHI: r1 
      PHI: (r1v1 int) = (r1v0 int), (r1v3 int) binds: [B:0:0x0000, B:4:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean runScheduledAndExecutorTasks(int r5) {
        /*
            r4 = this;
            r0 = 0
            r1 = r0
        L_0x0002:
            java.util.Queue<java.lang.Runnable> r2 = r4.taskQueue
            boolean r2 = r4.runExistingTasksFrom(r2)
            boolean r3 = r4.executeExpiredScheduledTasks()
            r2 = r2 | r3
            if (r2 == 0) goto L_0x0013
            int r1 = r1 + 1
            if (r1 < r5) goto L_0x0002
        L_0x0013:
            if (r1 <= 0) goto L_0x001b
            long r2 = r4.getCurrentTimeNanos()
            r4.lastExecutionTime = r2
        L_0x001b:
            r4.afterRunningAllTasks()
            if (r1 <= 0) goto L_0x0021
            r0 = 1
        L_0x0021:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.concurrent.SingleThreadEventExecutor.runScheduledAndExecutorTasks(int):boolean");
    }

    @Deprecated
    public void shutdown() {
        if (!isShutdown()) {
            boolean inEventLoop = inEventLoop();
            while (!isShuttingDown()) {
                int i10 = this.state;
                int i11 = 4;
                boolean z10 = true;
                if (!(inEventLoop || i10 == 1 || i10 == 2 || i10 == 3)) {
                    z10 = false;
                    i11 = i10;
                }
                if (STATE_UPDATER.compareAndSet(this, i10, i11)) {
                    if (!ensureThreadStarted(i10) && z10) {
                        this.taskQueue.offer(AbstractScheduledEventExecutor.WAKEUP_TASK);
                        if (!this.addTaskWakesUp) {
                            wakeup(inEventLoop);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    public Future<?> shutdownGracefully(long j10, long j11, TimeUnit timeUnit) {
        ObjectUtil.checkPositiveOrZero(j10, "quietPeriod");
        if (j11 >= j10) {
            ObjectUtil.checkNotNull(timeUnit, "unit");
            if (isShuttingDown()) {
                return terminationFuture();
            }
            boolean inEventLoop = inEventLoop();
            while (!isShuttingDown()) {
                int i10 = this.state;
                int i11 = 3;
                boolean z10 = true;
                if (!(inEventLoop || i10 == 1 || i10 == 2)) {
                    z10 = false;
                    i11 = i10;
                }
                if (STATE_UPDATER.compareAndSet(this, i10, i11)) {
                    this.gracefulShutdownQuietPeriod = timeUnit.toNanos(j10);
                    this.gracefulShutdownTimeout = timeUnit.toNanos(j11);
                    if (ensureThreadStarted(i10)) {
                        return this.terminationFuture;
                    }
                    if (z10) {
                        this.taskQueue.offer(AbstractScheduledEventExecutor.WAKEUP_TASK);
                        if (!this.addTaskWakesUp) {
                            wakeup(inEventLoop);
                        }
                    }
                    return terminationFuture();
                }
            }
            return terminationFuture();
        }
        throw new IllegalArgumentException("timeout: " + j11 + " (expected >= quietPeriod (" + j10 + "))");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.Runnable} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Runnable takeTask() {
        /*
            r7 = this;
            java.util.Queue<java.lang.Runnable> r0 = r7.taskQueue
            boolean r1 = r0 instanceof java.util.concurrent.BlockingQueue
            if (r1 == 0) goto L_0x0040
            java.util.concurrent.BlockingQueue r0 = (java.util.concurrent.BlockingQueue) r0
        L_0x0008:
            io.netty.util.concurrent.ScheduledFutureTask r1 = r7.peekScheduledTask()
            r2 = 0
            if (r1 != 0) goto L_0x001c
            java.lang.Object r0 = r0.take()     // Catch:{ InterruptedException -> 0x001b }
            java.lang.Runnable r0 = (java.lang.Runnable) r0     // Catch:{ InterruptedException -> 0x001b }
            java.lang.Runnable r1 = io.netty.util.concurrent.AbstractScheduledEventExecutor.WAKEUP_TASK     // Catch:{ InterruptedException -> 0x001a }
            if (r0 != r1) goto L_0x001a
            goto L_0x001b
        L_0x001a:
            r2 = r0
        L_0x001b:
            return r2
        L_0x001c:
            long r3 = r1.delayNanos()
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 <= 0) goto L_0x0031
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch:{ InterruptedException -> 0x0030 }
            java.lang.Object r1 = r0.poll(r3, r1)     // Catch:{ InterruptedException -> 0x0030 }
            java.lang.Runnable r1 = (java.lang.Runnable) r1     // Catch:{ InterruptedException -> 0x0030 }
            r2 = r1
            goto L_0x0031
        L_0x0030:
            return r2
        L_0x0031:
            if (r2 != 0) goto L_0x003d
            r7.fetchFromScheduledTaskQueue()
            java.lang.Object r1 = r0.poll()
            r2 = r1
            java.lang.Runnable r2 = (java.lang.Runnable) r2
        L_0x003d:
            if (r2 == 0) goto L_0x0008
            return r2
        L_0x0040:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.concurrent.SingleThreadEventExecutor.takeTask():java.lang.Runnable");
    }

    public Future<?> terminationFuture() {
        return this.terminationFuture;
    }

    public final ThreadProperties threadProperties() {
        ThreadProperties threadProperties2 = this.threadProperties;
        if (threadProperties2 != null) {
            return threadProperties2;
        }
        Thread thread2 = this.thread;
        if (thread2 == null) {
            submit(NOOP_TASK).syncUninterruptibly();
            thread2 = this.thread;
        }
        DefaultThreadProperties defaultThreadProperties = new DefaultThreadProperties(thread2);
        return !androidx.concurrent.futures.a.a(PROPERTIES_UPDATER, this, (Object) null, defaultThreadProperties) ? this.threadProperties : defaultThreadProperties;
    }

    /* access modifiers changed from: protected */
    public void updateLastExecutionTime() {
        this.lastExecutionTime = getCurrentTimeNanos();
    }

    /* access modifiers changed from: protected */
    public boolean wakesUpForTask(Runnable runnable) {
        return true;
    }

    /* access modifiers changed from: protected */
    public void wakeup(boolean z10) {
        if (!z10) {
            this.taskQueue.offer(AbstractScheduledEventExecutor.WAKEUP_TASK);
        }
    }
}
