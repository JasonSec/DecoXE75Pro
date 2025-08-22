package io.netty.util.concurrent;

import io.netty.util.concurrent.Future;
import io.netty.util.internal.ObjectUtil;
import java.util.LinkedHashSet;
import java.util.Set;

@Deprecated
public class PromiseAggregator<V, F extends Future<V>> implements GenericFutureListener<F> {
    private final Promise<?> aggregatePromise;
    private final boolean failPending;
    private Set<Promise<V>> pendingPromises;

    public PromiseAggregator(Promise<Void> promise) {
        this(promise, true);
    }

    public PromiseAggregator(Promise<Void> promise, boolean z10) {
        this.aggregatePromise = (Promise) ObjectUtil.checkNotNull(promise, "aggregatePromise");
        this.failPending = z10;
    }

    @SafeVarargs
    public final PromiseAggregator<V, F> add(Promise<V>... promiseArr) {
        ObjectUtil.checkNotNull(promiseArr, "promises");
        if (promiseArr.length == 0) {
            return this;
        }
        synchronized (this) {
            if (this.pendingPromises == null) {
                this.pendingPromises = new LinkedHashSet(promiseArr.length > 1 ? promiseArr.length : 2);
            }
            for (Promise<V> promise : promiseArr) {
                if (promise != null) {
                    this.pendingPromises.add(promise);
                    promise.addListener(this);
                }
            }
        }
        return this;
    }

    public synchronized void operationComplete(F f10) throws Exception {
        Promise<?> promise;
        Set<Promise<V>> set = this.pendingPromises;
        if (set == null) {
            promise = this.aggregatePromise;
        } else {
            set.remove(f10);
            if (!f10.isSuccess()) {
                Throwable cause = f10.cause();
                this.aggregatePromise.setFailure(cause);
                if (this.failPending) {
                    for (Promise<V> failure : this.pendingPromises) {
                        failure.setFailure(cause);
                    }
                }
            } else if (this.pendingPromises.isEmpty()) {
                promise = this.aggregatePromise;
            }
        }
        promise.setSuccess(null);
    }
}
