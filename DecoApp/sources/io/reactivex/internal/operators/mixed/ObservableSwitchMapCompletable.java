package io.reactivex.internal.operators.mixed;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class ObservableSwitchMapCompletable<T> extends a {

    /* renamed from: a  reason: collision with root package name */
    final z<T> f89157a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends g> f89158b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f89159c;

    static final class SwitchMapCompletableObserver<T> implements g0<T>, b {

        /* renamed from: h  reason: collision with root package name */
        static final SwitchMapInnerObserver f89160h = new SwitchMapInnerObserver((SwitchMapCompletableObserver<?>) null);

        /* renamed from: a  reason: collision with root package name */
        final d f89161a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super T, ? extends g> f89162b;

        /* renamed from: c  reason: collision with root package name */
        final boolean f89163c;

        /* renamed from: d  reason: collision with root package name */
        final AtomicThrowable f89164d = new AtomicThrowable();

        /* renamed from: e  reason: collision with root package name */
        final AtomicReference<SwitchMapInnerObserver> f89165e = new AtomicReference<>();

        /* renamed from: f  reason: collision with root package name */
        volatile boolean f89166f;

        /* renamed from: g  reason: collision with root package name */
        b f89167g;

        static final class SwitchMapInnerObserver extends AtomicReference<b> implements d {
            private static final long serialVersionUID = -8003404460084760287L;
            final SwitchMapCompletableObserver<?> parent;

            SwitchMapInnerObserver(SwitchMapCompletableObserver<?> switchMapCompletableObserver) {
                this.parent = switchMapCompletableObserver;
            }

            /* access modifiers changed from: package-private */
            public void a() {
                DisposableHelper.dispose(this);
            }

            public void onComplete() {
                this.parent.b(this);
            }

            public void onError(Throwable th2) {
                this.parent.c(this, th2);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }
        }

        SwitchMapCompletableObserver(d dVar, o<? super T, ? extends g> oVar, boolean z10) {
            this.f89161a = dVar;
            this.f89162b = oVar;
            this.f89163c = z10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            AtomicReference<SwitchMapInnerObserver> atomicReference = this.f89165e;
            SwitchMapInnerObserver switchMapInnerObserver = f89160h;
            SwitchMapInnerObserver andSet = atomicReference.getAndSet(switchMapInnerObserver);
            if (andSet != null && andSet != switchMapInnerObserver) {
                andSet.a();
            }
        }

        /* access modifiers changed from: package-private */
        public void b(SwitchMapInnerObserver switchMapInnerObserver) {
            if (androidx.camera.view.o.a(this.f89165e, switchMapInnerObserver, (Object) null) && this.f89166f) {
                Throwable terminate = this.f89164d.terminate();
                if (terminate == null) {
                    this.f89161a.onComplete();
                } else {
                    this.f89161a.onError(terminate);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void c(SwitchMapInnerObserver switchMapInnerObserver, Throwable th2) {
            Throwable th3;
            if (!androidx.camera.view.o.a(this.f89165e, switchMapInnerObserver, (Object) null) || !this.f89164d.addThrowable(th2)) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            if (!this.f89163c) {
                dispose();
                th3 = this.f89164d.terminate();
                if (th3 == ExceptionHelper.f90335a) {
                    return;
                }
            } else if (this.f89166f) {
                th3 = this.f89164d.terminate();
            } else {
                return;
            }
            this.f89161a.onError(th3);
        }

        public void dispose() {
            this.f89167g.dispose();
            a();
        }

        public boolean isDisposed() {
            return this.f89165e.get() == f89160h;
        }

        public void onComplete() {
            this.f89166f = true;
            if (this.f89165e.get() == null) {
                Throwable terminate = this.f89164d.terminate();
                if (terminate == null) {
                    this.f89161a.onComplete();
                } else {
                    this.f89161a.onError(terminate);
                }
            }
        }

        public void onError(Throwable th2) {
            if (!this.f89164d.addThrowable(th2)) {
                io.reactivex.plugins.a.Y(th2);
            } else if (this.f89163c) {
                onComplete();
            } else {
                a();
                Throwable terminate = this.f89164d.terminate();
                if (terminate != ExceptionHelper.f90335a) {
                    this.f89161a.onError(terminate);
                }
            }
        }

        public void onNext(T t10) {
            SwitchMapInnerObserver switchMapInnerObserver;
            try {
                g gVar = (g) io.reactivex.internal.functions.a.g(this.f89162b.apply(t10), "The mapper returned a null CompletableSource");
                SwitchMapInnerObserver switchMapInnerObserver2 = new SwitchMapInnerObserver(this);
                do {
                    switchMapInnerObserver = this.f89165e.get();
                    if (switchMapInnerObserver == f89160h) {
                        return;
                    }
                } while (!androidx.camera.view.o.a(this.f89165e, switchMapInnerObserver, switchMapInnerObserver2));
                if (switchMapInnerObserver != null) {
                    switchMapInnerObserver.a();
                }
                gVar.e(switchMapInnerObserver2);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f89167g.dispose();
                onError(th2);
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89167g, bVar)) {
                this.f89167g = bVar;
                this.f89161a.onSubscribe(this);
            }
        }
    }

    public ObservableSwitchMapCompletable(z<T> zVar, o<? super T, ? extends g> oVar, boolean z10) {
        this.f89157a = zVar;
        this.f89158b = oVar;
        this.f89159c = z10;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        if (!b.a(this.f89157a, this.f89158b, dVar)) {
            this.f89157a.subscribe(new SwitchMapCompletableObserver(dVar, this.f89158b, this.f89159c));
        }
    }
}
