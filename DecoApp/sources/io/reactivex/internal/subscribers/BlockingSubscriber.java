package io.reactivex.internal.subscribers;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.o;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.q;

public final class BlockingSubscriber<T> extends AtomicReference<q> implements o<T>, q {
    public static final Object TERMINATED = new Object();
    private static final long serialVersionUID = -4875965440900746268L;
    final Queue<Object> queue;

    public BlockingSubscriber(Queue<Object> queue2) {
        this.queue = queue2;
    }

    public void cancel() {
        if (SubscriptionHelper.cancel(this)) {
            this.queue.offer(TERMINATED);
        }
    }

    public boolean isCancelled() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    public void onComplete() {
        this.queue.offer(NotificationLite.complete());
    }

    public void onError(Throwable th2) {
        this.queue.offer(NotificationLite.error(th2));
    }

    public void onNext(T t10) {
        this.queue.offer(NotificationLite.next(t10));
    }

    public void onSubscribe(q qVar) {
        if (SubscriptionHelper.setOnce(this, qVar)) {
            this.queue.offer(NotificationLite.subscription(this));
        }
    }

    public void request(long j10) {
        ((q) get()).request(j10);
    }
}
