package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.l;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableDebounceTimed<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final long f89228b;

    /* renamed from: c  reason: collision with root package name */
    final TimeUnit f89229c;

    /* renamed from: d  reason: collision with root package name */
    final h0 f89230d;

    static final class DebounceEmitter<T> extends AtomicReference<b> implements Runnable, b {
        private static final long serialVersionUID = 6812032969491025141L;
        final long idx;
        final AtomicBoolean once = new AtomicBoolean();
        final a<T> parent;
        final T value;

        DebounceEmitter(T t10, long j10, a<T> aVar) {
            this.value = t10;
            this.idx = j10;
            this.parent = aVar;
        }

        public void a(b bVar) {
            DisposableHelper.replace(this, bVar);
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }

        public void run() {
            if (this.once.compareAndSet(false, true)) {
                this.parent.a(this.idx, this.value, this);
            }
        }
    }

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89231a;

        /* renamed from: b  reason: collision with root package name */
        final long f89232b;

        /* renamed from: c  reason: collision with root package name */
        final TimeUnit f89233c;

        /* renamed from: d  reason: collision with root package name */
        final h0.c f89234d;

        /* renamed from: e  reason: collision with root package name */
        b f89235e;

        /* renamed from: f  reason: collision with root package name */
        b f89236f;

        /* renamed from: g  reason: collision with root package name */
        volatile long f89237g;

        /* renamed from: h  reason: collision with root package name */
        boolean f89238h;

        a(g0<? super T> g0Var, long j10, TimeUnit timeUnit, h0.c cVar) {
            this.f89231a = g0Var;
            this.f89232b = j10;
            this.f89233c = timeUnit;
            this.f89234d = cVar;
        }

        /* access modifiers changed from: package-private */
        public void a(long j10, T t10, DebounceEmitter<T> debounceEmitter) {
            if (j10 == this.f89237g) {
                this.f89231a.onNext(t10);
                debounceEmitter.dispose();
            }
        }

        public void dispose() {
            this.f89235e.dispose();
            this.f89234d.dispose();
        }

        public boolean isDisposed() {
            return this.f89234d.isDisposed();
        }

        public void onComplete() {
            if (!this.f89238h) {
                this.f89238h = true;
                b bVar = this.f89236f;
                if (bVar != null) {
                    bVar.dispose();
                }
                DebounceEmitter debounceEmitter = (DebounceEmitter) bVar;
                if (debounceEmitter != null) {
                    debounceEmitter.run();
                }
                this.f89231a.onComplete();
                this.f89234d.dispose();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89238h) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            b bVar = this.f89236f;
            if (bVar != null) {
                bVar.dispose();
            }
            this.f89238h = true;
            this.f89231a.onError(th2);
            this.f89234d.dispose();
        }

        public void onNext(T t10) {
            if (!this.f89238h) {
                long j10 = this.f89237g + 1;
                this.f89237g = j10;
                b bVar = this.f89236f;
                if (bVar != null) {
                    bVar.dispose();
                }
                DebounceEmitter debounceEmitter = new DebounceEmitter(t10, j10, this);
                this.f89236f = debounceEmitter;
                debounceEmitter.a(this.f89234d.schedule(debounceEmitter, this.f89232b, this.f89233c));
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89235e, bVar)) {
                this.f89235e = bVar;
                this.f89231a.onSubscribe(this);
            }
        }
    }

    public ObservableDebounceTimed(e0<T> e0Var, long j10, TimeUnit timeUnit, h0 h0Var) {
        super(e0Var);
        this.f89228b = j10;
        this.f89229c = timeUnit;
        this.f89230d = h0Var;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(new l(g0Var), this.f89228b, this.f89229c, this.f89230d.createWorker()));
    }
}
