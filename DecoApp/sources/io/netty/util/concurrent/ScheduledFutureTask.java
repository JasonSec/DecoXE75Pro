package io.netty.util.concurrent;

import io.netty.util.internal.DefaultPriorityQueue;
import io.netty.util.internal.PriorityQueueNode;
import io.netty.util.internal.StringUtil;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

final class ScheduledFutureTask<V> extends PromiseTask<V> implements c<V>, PriorityQueueNode {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private long deadlineNanos;

    /* renamed from: id  reason: collision with root package name */
    private long f87921id;
    private final long periodNanos;
    private int queueIndex = -1;

    ScheduledFutureTask(AbstractScheduledEventExecutor abstractScheduledEventExecutor, Runnable runnable, long j10) {
        super((EventExecutor) abstractScheduledEventExecutor, runnable);
        this.deadlineNanos = j10;
        this.periodNanos = 0;
    }

    ScheduledFutureTask(AbstractScheduledEventExecutor abstractScheduledEventExecutor, Runnable runnable, long j10, long j11) {
        super((EventExecutor) abstractScheduledEventExecutor, runnable);
        this.deadlineNanos = j10;
        this.periodNanos = validatePeriod(j11);
    }

    ScheduledFutureTask(AbstractScheduledEventExecutor abstractScheduledEventExecutor, Callable<V> callable, long j10) {
        super((EventExecutor) abstractScheduledEventExecutor, callable);
        this.deadlineNanos = j10;
        this.periodNanos = 0;
    }

    ScheduledFutureTask(AbstractScheduledEventExecutor abstractScheduledEventExecutor, Callable<V> callable, long j10, long j11) {
        super((EventExecutor) abstractScheduledEventExecutor, callable);
        this.deadlineNanos = j10;
        this.periodNanos = validatePeriod(j11);
    }

    static long deadlineToDelayNanos(long j10, long j11) {
        if (j11 == 0) {
            return 0;
        }
        return Math.max(0, j11 - j10);
    }

    private AbstractScheduledEventExecutor scheduledExecutor() {
        return (AbstractScheduledEventExecutor) executor();
    }

    private static long validatePeriod(long j10) {
        if (j10 != 0) {
            return j10;
        }
        throw new IllegalArgumentException("period: 0 (expected: != 0)");
    }

    public boolean cancel(boolean z10) {
        boolean cancel = super.cancel(z10);
        if (cancel) {
            scheduledExecutor().removeScheduled(this);
        }
        return cancel;
    }

    /* access modifiers changed from: package-private */
    public boolean cancelWithoutRemove(boolean z10) {
        return super.cancel(z10);
    }

    public int compareTo(Delayed delayed) {
        if (this == delayed) {
            return 0;
        }
        ScheduledFutureTask scheduledFutureTask = (ScheduledFutureTask) delayed;
        int i10 = ((deadlineNanos() - scheduledFutureTask.deadlineNanos()) > 0 ? 1 : ((deadlineNanos() - scheduledFutureTask.deadlineNanos()) == 0 ? 0 : -1));
        if (i10 < 0) {
            return -1;
        }
        return (i10 <= 0 && this.f87921id < scheduledFutureTask.f87921id) ? -1 : 1;
    }

    public long deadlineNanos() {
        return this.deadlineNanos;
    }

    public long delayNanos() {
        return delayNanos(scheduledExecutor().getCurrentTimeNanos());
    }

    public long delayNanos(long j10) {
        return deadlineToDelayNanos(j10, this.deadlineNanos);
    }

    /* access modifiers changed from: protected */
    public EventExecutor executor() {
        return super.executor();
    }

    public long getDelay(TimeUnit timeUnit) {
        return timeUnit.convert(delayNanos(), TimeUnit.NANOSECONDS);
    }

    public int priorityQueueIndex(DefaultPriorityQueue<?> defaultPriorityQueue) {
        return this.queueIndex;
    }

    public void priorityQueueIndex(DefaultPriorityQueue<?> defaultPriorityQueue, int i10) {
        this.queueIndex = i10;
    }

    public void run() {
        try {
            if (delayNanos() > 0) {
                if (isCancelled()) {
                    scheduledExecutor().scheduledTaskQueue().removeTyped(this);
                } else {
                    scheduledExecutor().scheduleFromEventLoop(this);
                }
            } else if (this.periodNanos == 0) {
                if (setUncancellableInternal()) {
                    setSuccessInternal(runTask());
                }
            } else if (!isCancelled()) {
                runTask();
                if (!executor().isShutdown()) {
                    long j10 = this.periodNanos;
                    if (j10 > 0) {
                        this.deadlineNanos += j10;
                    } else {
                        this.deadlineNanos = scheduledExecutor().getCurrentTimeNanos() - this.periodNanos;
                    }
                    if (!isCancelled()) {
                        scheduledExecutor().scheduledTaskQueue().add(this);
                    }
                }
            }
        } catch (Throwable th2) {
            setFailureInternal(th2);
        }
    }

    /* access modifiers changed from: package-private */
    public void setConsumed() {
        if (this.periodNanos == 0) {
            this.deadlineNanos = 0;
        }
    }

    /* access modifiers changed from: package-private */
    public ScheduledFutureTask<V> setId(long j10) {
        if (this.f87921id == 0) {
            this.f87921id = j10;
        }
        return this;
    }

    /* access modifiers changed from: protected */
    public StringBuilder toStringBuilder() {
        StringBuilder stringBuilder = super.toStringBuilder();
        stringBuilder.setCharAt(stringBuilder.length() - 1, StringUtil.COMMA);
        stringBuilder.append(" deadline: ");
        stringBuilder.append(this.deadlineNanos);
        stringBuilder.append(", period: ");
        stringBuilder.append(this.periodNanos);
        stringBuilder.append(')');
        return stringBuilder;
    }
}
