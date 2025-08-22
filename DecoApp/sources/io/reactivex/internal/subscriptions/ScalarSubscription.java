package io.reactivex.internal.subscriptions;

import io.reactivex.annotations.Nullable;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.p;
import pl.l;

public final class ScalarSubscription<T> extends AtomicInteger implements l<T> {
    static final int CANCELLED = 2;
    static final int NO_REQUEST = 0;
    static final int REQUESTED = 1;
    private static final long serialVersionUID = -3830916580126663321L;
    final p<? super T> subscriber;
    final T value;

    public ScalarSubscription(p<? super T> pVar, T t10) {
        this.subscriber = pVar;
        this.value = t10;
    }

    public void cancel() {
        lazySet(2);
    }

    public void clear() {
        lazySet(1);
    }

    public boolean isCancelled() {
        return get() == 2;
    }

    public boolean isEmpty() {
        return get() != 0;
    }

    public boolean offer(T t10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public boolean offer(T t10, T t11) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Nullable
    public T poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.value;
    }

    public void request(long j10) {
        if (SubscriptionHelper.validate(j10) && compareAndSet(0, 1)) {
            p<? super T> pVar = this.subscriber;
            pVar.onNext(this.value);
            if (get() != 2) {
                pVar.onComplete();
            }
        }
    }

    public int requestFusion(int i10) {
        return i10 & 1;
    }
}
