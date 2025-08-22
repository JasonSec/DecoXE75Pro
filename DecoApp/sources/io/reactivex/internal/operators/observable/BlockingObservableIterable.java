package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.a;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.c;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public final class BlockingObservableIterable<T> implements Iterable<T> {

    /* renamed from: a  reason: collision with root package name */
    final e0<? extends T> f89180a;

    /* renamed from: b  reason: collision with root package name */
    final int f89181b;

    static final class BlockingObservableIterator<T> extends AtomicReference<b> implements g0<T>, Iterator<T>, b {
        private static final long serialVersionUID = 6695226475494099826L;
        final Condition condition;
        volatile boolean done;
        volatile Throwable error;
        final Lock lock;
        final a<T> queue;

        BlockingObservableIterator(int i10) {
            this.queue = new a<>(i10);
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
            DisposableHelper.dispose(this);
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
                        DisposableHelper.dispose(this);
                        a();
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
            return DisposableHelper.isDisposed((b) get());
        }

        public T next() {
            if (hasNext()) {
                return this.queue.poll();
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
            this.queue.offer(t10);
            a();
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        public void remove() {
            throw new UnsupportedOperationException("remove");
        }
    }

    public BlockingObservableIterable(e0<? extends T> e0Var, int i10) {
        this.f89180a = e0Var;
        this.f89181b = i10;
    }

    public Iterator<T> iterator() {
        BlockingObservableIterator blockingObservableIterator = new BlockingObservableIterator(this.f89181b);
        this.f89180a.subscribe(blockingObservableIterator);
        return blockingObservableIterator;
    }
}
