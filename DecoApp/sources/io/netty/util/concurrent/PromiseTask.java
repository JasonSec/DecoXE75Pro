package io.netty.util.concurrent;

import io.netty.util.internal.StringUtil;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

class PromiseTask<V> extends DefaultPromise<V> implements RunnableFuture<V> {
    private static final Runnable CANCELLED = new SentinelRunnable("CANCELLED");
    private static final Runnable COMPLETED = new SentinelRunnable("COMPLETED");
    private static final Runnable FAILED = new SentinelRunnable("FAILED");
    private Object task;

    private static final class RunnableAdapter<T> implements Callable<T> {
        final T result;
        final Runnable task;

        RunnableAdapter(Runnable runnable, T t10) {
            this.task = runnable;
            this.result = t10;
        }

        public T call() {
            this.task.run();
            return this.result;
        }

        public String toString() {
            return "Callable(task: " + this.task + ", result: " + this.result + ')';
        }
    }

    private static class SentinelRunnable implements Runnable {
        private final String name;

        SentinelRunnable(String str) {
            this.name = str;
        }

        public void run() {
        }

        public String toString() {
            return this.name;
        }
    }

    PromiseTask(EventExecutor eventExecutor, Runnable runnable) {
        super(eventExecutor);
        this.task = runnable;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [io.netty.util.concurrent.PromiseTask$RunnableAdapter] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    PromiseTask(io.netty.util.concurrent.EventExecutor r1, java.lang.Runnable r2, V r3) {
        /*
            r0 = this;
            r0.<init>(r1)
            if (r3 != 0) goto L_0x0006
            goto L_0x000c
        L_0x0006:
            io.netty.util.concurrent.PromiseTask$RunnableAdapter r1 = new io.netty.util.concurrent.PromiseTask$RunnableAdapter
            r1.<init>(r2, r3)
            r2 = r1
        L_0x000c:
            r0.task = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.concurrent.PromiseTask.<init>(io.netty.util.concurrent.EventExecutor, java.lang.Runnable, java.lang.Object):void");
    }

    PromiseTask(EventExecutor eventExecutor, Callable<V> callable) {
        super(eventExecutor);
        this.task = callable;
    }

    private boolean clearTaskAfterCompletion(boolean z10, Runnable runnable) {
        if (z10) {
            this.task = runnable;
        }
        return z10;
    }

    public boolean cancel(boolean z10) {
        return clearTaskAfterCompletion(super.cancel(z10), CANCELLED);
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public void run() {
        try {
            if (setUncancellableInternal()) {
                setSuccessInternal(runTask());
            }
        } catch (Throwable th2) {
            setFailureInternal(th2);
        }
    }

    /* access modifiers changed from: package-private */
    public V runTask() throws Throwable {
        Object obj = this.task;
        if (obj instanceof Callable) {
            return ((Callable) obj).call();
        }
        ((Runnable) obj).run();
        return null;
    }

    public final Promise<V> setFailure(Throwable th2) {
        throw new IllegalStateException();
    }

    /* access modifiers changed from: protected */
    public final Promise<V> setFailureInternal(Throwable th2) {
        super.setFailure(th2);
        clearTaskAfterCompletion(true, FAILED);
        return this;
    }

    public final Promise<V> setSuccess(V v10) {
        throw new IllegalStateException();
    }

    /* access modifiers changed from: protected */
    public final Promise<V> setSuccessInternal(V v10) {
        super.setSuccess(v10);
        clearTaskAfterCompletion(true, COMPLETED);
        return this;
    }

    public final boolean setUncancellable() {
        throw new IllegalStateException();
    }

    /* access modifiers changed from: protected */
    public final boolean setUncancellableInternal() {
        return super.setUncancellable();
    }

    /* access modifiers changed from: protected */
    public StringBuilder toStringBuilder() {
        StringBuilder stringBuilder = super.toStringBuilder();
        stringBuilder.setCharAt(stringBuilder.length() - 1, StringUtil.COMMA);
        stringBuilder.append(" task: ");
        stringBuilder.append(this.task);
        stringBuilder.append(')');
        return stringBuilder;
    }

    public final boolean tryFailure(Throwable th2) {
        return false;
    }

    /* access modifiers changed from: protected */
    public final boolean tryFailureInternal(Throwable th2) {
        return clearTaskAfterCompletion(super.tryFailure(th2), FAILED);
    }

    public final boolean trySuccess(V v10) {
        return false;
    }

    /* access modifiers changed from: protected */
    public final boolean trySuccessInternal(V v10) {
        return clearTaskAfterCompletion(super.trySuccess(v10), COMPLETED);
    }
}
