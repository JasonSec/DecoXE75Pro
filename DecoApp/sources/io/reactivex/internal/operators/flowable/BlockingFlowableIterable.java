package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.c;
import io.reactivex.j;
import io.reactivex.o;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.reactivestreams.q;

public final class BlockingFlowableIterable<T> implements Iterable<T> {

    /* renamed from: a  reason: collision with root package name */
    final j<T> f88181a;

    /* renamed from: b  reason: collision with root package name */
    final int f88182b;

    static final class BlockingFlowableIterator<T> extends AtomicReference<q> implements o<T>, Iterator<T>, Runnable, b {
        private static final long serialVersionUID = 6695226475494099826L;
        final long batchSize;
        final Condition condition;
        volatile boolean done;
        volatile Throwable error;
        final long limit;
        final Lock lock;
        long produced;
        final SpscArrayQueue<T> queue;

        BlockingFlowableIterator(int i10) {
            this.queue = new SpscArrayQueue<>(i10);
            this.batchSize = (long) i10;
            this.limit = (long) (i10 - (i10 >> 2));
            ReentrantLock reentrantLock = new ReentrantLock();
            this.lock = reentrantLock;
            this.condition = reentrantLock.newCondition();
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.lock.lock();
            try {
                this.condition.signalAll();
            } finally {
                this.lock.unlock();
            }
        }

        public void dispose() {
            SubscriptionHelper.cancel(this);
            a();
        }

        public boolean hasNext() {
            while (!isDisposed()) {
                boolean z10 = this.done;
                boolean isEmpty = this.queue.isEmpty();
                if (z10) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        throw ExceptionHelper.f(th2);
                    } else if (isEmpty) {
                        return false;
                    }
                }
                if (!isEmpty) {
                    return true;
                }
                c.b();
                this.lock.lock();
                while (!this.done && this.queue.isEmpty() && !isDisposed()) {
                    try {
                        this.condition.await();
                    } catch (InterruptedException e10) {
                        run();
                        throw ExceptionHelper.f(e10);
                    } catch (Throwable th3) {
                        this.lock.unlock();
                        throw th3;
                    }
                }
                this.lock.unlock();
            }
            Throwable th4 = this.error;
            if (th4 == null) {
                return false;
            }
            throw ExceptionHelper.f(th4);
        }

        public boolean isDisposed() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        public T next() {
            if (hasNext()) {
                T poll = this.queue.poll();
                long j10 = this.produced + 1;
                if (j10 == this.limit) {
                    this.produced = 0;
                    ((q) get()).request(j10);
                } else {
                    this.produced = j10;
                }
                return poll;
            }
            throw new NoSuchElementException();
        }

        public void onComplete() {
            this.done = true;
            a();
        }

        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            a();
        }

        public void onNext(T t10) {
            if (!this.queue.offer(t10)) {
                SubscriptionHelper.cancel(this);
                onError(new MissingBackpressureException("Queue full?!"));
                return;
            }
            a();
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.setOnce(this, qVar, this.batchSize);
        }

        public void remove() {
            throw new UnsupportedOperationException("remove");
        }

        public void run() {
            SubscriptionHelper.cancel(this);
            a();
        }
    }

    public BlockingFlowableIterable(j<T> jVar, int i10) {
        this.f88181a = jVar;
        this.f88182b = i10;
    }

    public Iterator<T> iterator() {
        BlockingFlowableIterator blockingFlowableIterator = new BlockingFlowableIterator(this.f88182b);
        this.f88181a.k6(blockingFlowableIterator);
        return blockingFlowableIterator;
    }
}
