package io.netty.util.concurrent;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PriorityQueue;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.ThreadExecutorMap;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.Async;

public final class GlobalEventExecutor extends AbstractScheduledEventExecutor implements b {
    public static final GlobalEventExecutor INSTANCE = new GlobalEventExecutor();
    private static final long SCHEDULE_QUIET_PERIOD_INTERVAL;
    /* access modifiers changed from: private */
    public static final InternalLogger logger;
    final ScheduledFutureTask<Void> quietPeriodTask;
    /* access modifiers changed from: private */
    public final AtomicBoolean started;
    final BlockingQueue<Runnable> taskQueue = new LinkedBlockingQueue();
    private final TaskRunner taskRunner;
    private final Future<?> terminationFuture;
    volatile Thread thread;
    final ThreadFactory threadFactory;

    final class TaskRunner implements Runnable {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        TaskRunner() {
        }

        public void run() {
            while (true) {
                Runnable takeTask = GlobalEventExecutor.this.takeTask();
                if (takeTask != null) {
                    try {
                        AbstractEventExecutor.runTask(takeTask);
                    } catch (Throwable th2) {
                        GlobalEventExecutor.logger.warn("Unexpected exception from the global event executor: ", th2);
                    }
                    if (takeTask != GlobalEventExecutor.this.quietPeriodTask) {
                        continue;
                    }
                }
                GlobalEventExecutor globalEventExecutor = GlobalEventExecutor.this;
                PriorityQueue<ScheduledFutureTask<?>> priorityQueue = globalEventExecutor.scheduledTaskQueue;
                if (globalEventExecutor.taskQueue.isEmpty() && (priorityQueue == null || priorityQueue.size() == 1)) {
                    GlobalEventExecutor.this.started.compareAndSet(true, false);
                    if (GlobalEventExecutor.this.taskQueue.isEmpty() || !GlobalEventExecutor.this.started.compareAndSet(false, true)) {
                        return;
                    }
                }
            }
        }
    }

    static {
        InternalLogger instance = InternalLoggerFactory.getInstance((Class<?>) GlobalEventExecutor.class);
        logger = instance;
        int i10 = 1;
        int i11 = SystemPropertyUtil.getInt("io.netty.globalEventExecutor.quietPeriodSeconds", 1);
        if (i11 > 0) {
            i10 = i11;
        }
        instance.debug("-Dio.netty.globalEventExecutor.quietPeriodSeconds: {}", (Object) Integer.valueOf(i10));
        SCHEDULE_QUIET_PERIOD_INTERVAL = TimeUnit.SECONDS.toNanos((long) i10);
    }

    private GlobalEventExecutor() {
        Callable callable = Executors.callable(new Runnable() {
            public void run() {
            }
        }, (Object) null);
        long currentTimeNanos = getCurrentTimeNanos();
        long j10 = SCHEDULE_QUIET_PERIOD_INTERVAL;
        ScheduledFutureTask scheduledFutureTask = new ScheduledFutureTask((AbstractScheduledEventExecutor) this, callable, AbstractScheduledEventExecutor.deadlineNanos(currentTimeNanos, j10), -j10);
        this.quietPeriodTask = scheduledFutureTask;
        this.taskRunner = new TaskRunner();
        this.started = new AtomicBoolean();
        this.terminationFuture = new FailedFuture(this, new UnsupportedOperationException());
        scheduledTaskQueue().add(scheduledFutureTask);
        this.threadFactory = ThreadExecutorMap.apply((ThreadFactory) new DefaultThreadFactory(DefaultThreadFactory.toPoolName(GlobalEventExecutor.class), false, 5, (ThreadGroup) null), (EventExecutor) this);
    }

    private void addTask(Runnable runnable) {
        this.taskQueue.add(ObjectUtil.checkNotNull(runnable, "task"));
    }

    private void execute0(@Async.Schedule Runnable runnable) {
        addTask((Runnable) ObjectUtil.checkNotNull(runnable, "task"));
        if (!inEventLoop()) {
            startThread();
        }
    }

    private void fetchFromScheduledTaskQueue() {
        long currentTimeNanos = getCurrentTimeNanos();
        while (true) {
            Runnable pollScheduledTask = pollScheduledTask(currentTimeNanos);
            if (pollScheduledTask != null) {
                this.taskQueue.add(pollScheduledTask);
            } else {
                return;
            }
        }
    }

    private void startThread() {
        if (this.started.compareAndSet(false, true)) {
            final Thread newThread = this.threadFactory.newThread(this.taskRunner);
            AccessController.doPrivileged(new PrivilegedAction<Void>() {
                public Void run() {
                    newThread.setContextClassLoader((ClassLoader) null);
                    return null;
                }
            });
            this.thread = newThread;
            newThread.start();
        }
    }

    public boolean awaitInactivity(long j10, TimeUnit timeUnit) throws InterruptedException {
        ObjectUtil.checkNotNull(timeUnit, "unit");
        Thread thread2 = this.thread;
        if (thread2 != null) {
            thread2.join(timeUnit.toMillis(j10));
            return !thread2.isAlive();
        }
        throw new IllegalStateException("thread was not started");
    }

    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        return false;
    }

    public void execute(Runnable runnable) {
        execute0(runnable);
    }

    public boolean inEventLoop(Thread thread2) {
        return thread2 == this.thread;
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

    public int pendingTasks() {
        return this.taskQueue.size();
    }

    @Deprecated
    public void shutdown() {
        throw new UnsupportedOperationException();
    }

    public Future<?> shutdownGracefully(long j10, long j11, TimeUnit timeUnit) {
        return terminationFuture();
    }

    /* access modifiers changed from: package-private */
    public Runnable takeTask() {
        Runnable runnable;
        BlockingQueue<Runnable> blockingQueue = this.taskQueue;
        do {
            ScheduledFutureTask<?> peekScheduledTask = peekScheduledTask();
            runnable = null;
            if (peekScheduledTask == null) {
                try {
                    return blockingQueue.take();
                } catch (InterruptedException unused) {
                    return null;
                }
            } else {
                long delayNanos = peekScheduledTask.delayNanos();
                if (delayNanos > 0) {
                    try {
                        runnable = blockingQueue.poll(delayNanos, TimeUnit.NANOSECONDS);
                    } catch (InterruptedException unused2) {
                        return null;
                    }
                }
                if (runnable == null) {
                    fetchFromScheduledTaskQueue();
                    runnable = blockingQueue.poll();
                    continue;
                }
            }
        } while (runnable == null);
        return runnable;
    }

    public Future<?> terminationFuture() {
        return this.terminationFuture;
    }
}
