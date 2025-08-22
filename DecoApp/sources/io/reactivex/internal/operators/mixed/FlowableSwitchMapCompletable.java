package io.reactivex.internal.operators.mixed;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.j;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;
import org.reactivestreams.q;

public final class FlowableSwitchMapCompletable<T> extends a {

    /* renamed from: a  reason: collision with root package name */
    final j<T> f89116a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends g> f89117b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f89118c;

    static final class SwitchMapCompletableObserver<T> implements io.reactivex.o<T>, b {

        /* renamed from: h  reason: collision with root package name */
        static final SwitchMapInnerObserver f89119h = new SwitchMapInnerObserver((SwitchMapCompletableObserver<?>) null);

        /* renamed from: a  reason: collision with root package name */
        final d f89120a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super T, ? extends g> f89121b;

        /* renamed from: c  reason: collision with root package name */
        final boolean f89122c;

        /* renamed from: d  reason: collision with root package name */
        final AtomicThrowable f89123d = new AtomicThrowable();

        /* renamed from: e  reason: collision with root package name */
        final AtomicReference<SwitchMapInnerObserver> f89124e = new AtomicReference<>();

        /* renamed from: f  reason: collision with root package name */
        volatile boolean f89125f;

        /* renamed from: g  reason: collision with root package name */
        q f89126g;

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
            this.f89120a = dVar;
            this.f89121b = oVar;
            this.f89122c = z10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            AtomicReference<SwitchMapInnerObserver> atomicReference = this.f89124e;
            SwitchMapInnerObserver switchMapInnerObserver = f89119h;
            SwitchMapInnerObserver andSet = atomicReference.getAndSet(switchMapInnerObserver);
            if (andSet != null && andSet != switchMapInnerObserver) {
                andSet.a();
            }
        }

        /* access modifiers changed from: package-private */
        public void b(SwitchMapInnerObserver switchMapInnerObserver) {
            if (androidx.camera.view.o.a(this.f89124e, switchMapInnerObserver, (Object) null) && this.f89125f) {
                Throwable terminate = this.f89123d.terminate();
                if (terminate == null) {
                    this.f89120a.onComplete();
                } else {
                    this.f89120a.onError(terminate);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void c(SwitchMapInnerObserver switchMapInnerObserver, Throwable th2) {
            Throwable th3;
            if (!androidx.camera.view.o.a(this.f89124e, switchMapInnerObserver, (Object) null) || !this.f89123d.addThrowable(th2)) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            if (!this.f89122c) {
                dispose();
                th3 = this.f89123d.terminate();
                if (th3 == ExceptionHelper.f90335a) {
                    return;
                }
            } else if (this.f89125f) {
                th3 = this.f89123d.terminate();
            } else {
                return;
            }
            this.f89120a.onError(th3);
        }

        public void dispose() {
            this.f89126g.cancel();
            a();
        }

        public boolean isDisposed() {
            return this.f89124e.get() == f89119h;
        }

        public void onComplete() {
            this.f89125f = true;
            if (this.f89124e.get() == null) {
                Throwable terminate = this.f89123d.terminate();
                if (terminate == null) {
                    this.f89120a.onComplete();
                } else {
                    this.f89120a.onError(terminate);
                }
            }
        }

        public void onError(Throwable th2) {
            if (!this.f89123d.addThrowable(th2)) {
                io.reactivex.plugins.a.Y(th2);
            } else if (this.f89122c) {
                onComplete();
            } else {
                a();
                Throwable terminate = this.f89123d.terminate();
                if (terminate != ExceptionHelper.f90335a) {
                    this.f89120a.onError(terminate);
                }
            }
        }

        public void onNext(T t10) {
            SwitchMapInnerObserver switchMapInnerObserver;
            try {
                g gVar = (g) io.reactivex.internal.functions.a.g(this.f89121b.apply(t10), "The mapper returned a null CompletableSource");
                SwitchMapInnerObserver switchMapInnerObserver2 = new SwitchMapInnerObserver(this);
                do {
                    switchMapInnerObserver = this.f89124e.get();
                    if (switchMapInnerObserver == f89119h) {
                        return;
                    }
                } while (!androidx.camera.view.o.a(this.f89124e, switchMapInnerObserver, switchMapInnerObserver2));
                if (switchMapInnerObserver != null) {
                    switchMapInnerObserver.a();
                }
                gVar.e(switchMapInnerObserver2);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f89126g.cancel();
                onError(th2);
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f89126g, qVar)) {
                this.f89126g = qVar;
                this.f89120a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public FlowableSwitchMapCompletable(j<T> jVar, o<? super T, ? extends g> oVar, boolean z10) {
        this.f89116a = jVar;
        this.f89117b = oVar;
        this.f89118c = z10;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        this.f89116a.k6(new SwitchMapCompletableObserver(dVar, this.f89117b, this.f89118c));
    }
}
