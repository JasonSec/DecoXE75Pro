package io.reactivex.internal.operators.observable;

import io.reactivex.b0;
import io.reactivex.c0;
import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.a;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ol.f;

public final class ObservableCreate<T> extends z<T> {

    /* renamed from: a  reason: collision with root package name */
    final c0<T> f89227a;

    static final class CreateEmitter<T> extends AtomicReference<b> implements b0<T>, b {
        private static final long serialVersionUID = -3434801548987643227L;
        final g0<? super T> observer;

        CreateEmitter(g0<? super T> g0Var) {
            this.observer = g0Var;
        }

        /* JADX INFO: finally extract failed */
        public boolean a(Throwable th2) {
            if (th2 == null) {
                th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (isDisposed()) {
                return false;
            }
            try {
                this.observer.onError(th2);
                dispose();
                return true;
            } catch (Throwable th3) {
                dispose();
                throw th3;
            }
        }

        public void b(f fVar) {
            c(new CancellableDisposable(fVar));
        }

        public void c(b bVar) {
            DisposableHelper.set(this, bVar);
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            if (!isDisposed()) {
                try {
                    this.observer.onComplete();
                } finally {
                    dispose();
                }
            }
        }

        public void onError(Throwable th2) {
            if (!a(th2)) {
                a.Y(th2);
            }
        }

        public void onNext(T t10) {
            if (t10 == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else if (!isDisposed()) {
                this.observer.onNext(t10);
            }
        }

        public b0<T> serialize() {
            return new SerializedEmitter(this);
        }

        public String toString() {
            return String.format("%s{%s}", new Object[]{CreateEmitter.class.getSimpleName(), super.toString()});
        }
    }

    static final class SerializedEmitter<T> extends AtomicInteger implements b0<T> {
        private static final long serialVersionUID = 4883307006032401862L;
        volatile boolean done;
        final b0<T> emitter;
        final AtomicThrowable error = new AtomicThrowable();
        final io.reactivex.internal.queue.a<T> queue = new io.reactivex.internal.queue.a<>(16);

        SerializedEmitter(b0<T> b0Var) {
            this.emitter = b0Var;
        }

        public boolean a(Throwable th2) {
            if (!this.emitter.isDisposed() && !this.done) {
                if (th2 == null) {
                    th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
                }
                if (this.error.addThrowable(th2)) {
                    this.done = true;
                    e();
                    return true;
                }
            }
            return false;
        }

        public void b(f fVar) {
            this.emitter.b(fVar);
        }

        public void c(b bVar) {
            this.emitter.c(bVar);
        }

        /* access modifiers changed from: package-private */
        public void e() {
            if (getAndIncrement() == 0) {
                f();
            }
        }

        /* access modifiers changed from: package-private */
        public void f() {
            b0<T> b0Var = this.emitter;
            io.reactivex.internal.queue.a<T> aVar = this.queue;
            AtomicThrowable atomicThrowable = this.error;
            int i10 = 1;
            while (!b0Var.isDisposed()) {
                if (atomicThrowable.get() != null) {
                    aVar.clear();
                    b0Var.onError(atomicThrowable.terminate());
                    return;
                }
                boolean z10 = this.done;
                T poll = aVar.poll();
                boolean z11 = poll == null;
                if (z10 && z11) {
                    b0Var.onComplete();
                    return;
                } else if (z11) {
                    i10 = addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                } else {
                    b0Var.onNext(poll);
                }
            }
            aVar.clear();
        }

        public boolean isDisposed() {
            return this.emitter.isDisposed();
        }

        public void onComplete() {
            if (!this.emitter.isDisposed() && !this.done) {
                this.done = true;
                e();
            }
        }

        public void onError(Throwable th2) {
            if (!a(th2)) {
                a.Y(th2);
            }
        }

        public void onNext(T t10) {
            if (!this.emitter.isDisposed() && !this.done) {
                if (t10 == null) {
                    onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                    return;
                }
                if (get() != 0 || !compareAndSet(0, 1)) {
                    io.reactivex.internal.queue.a<T> aVar = this.queue;
                    synchronized (aVar) {
                        aVar.offer(t10);
                    }
                    if (getAndIncrement() != 0) {
                        return;
                    }
                } else {
                    this.emitter.onNext(t10);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                f();
            }
        }

        public b0<T> serialize() {
            return this;
        }

        public String toString() {
            return this.emitter.toString();
        }
    }

    public ObservableCreate(c0<T> c0Var) {
        this.f89227a = c0Var;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        CreateEmitter createEmitter = new CreateEmitter(g0Var);
        g0Var.onSubscribe(createEmitter);
        try {
            this.f89227a.subscribe(createEmitter);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            createEmitter.onError(th2);
        }
    }
}
