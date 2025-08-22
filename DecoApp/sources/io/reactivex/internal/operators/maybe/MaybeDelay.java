package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeDelay<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final long f88910b;

    /* renamed from: c  reason: collision with root package name */
    final TimeUnit f88911c;

    /* renamed from: d  reason: collision with root package name */
    final h0 f88912d;

    static final class DelayMaybeObserver<T> extends AtomicReference<b> implements t<T>, b, Runnable {
        private static final long serialVersionUID = 5566860102500855068L;
        final long delay;
        final t<? super T> downstream;
        Throwable error;
        final h0 scheduler;
        final TimeUnit unit;
        T value;

        DelayMaybeObserver(t<? super T> tVar, long j10, TimeUnit timeUnit, h0 h0Var) {
            this.downstream = tVar;
            this.delay = j10;
            this.unit = timeUnit;
            this.scheduler = h0Var;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this, this.delay, this.unit));
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            a();
        }

        public void onError(Throwable th2) {
            this.error = th2;
            a();
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.downstream.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.value = t10;
            a();
        }

        public void run() {
            Throwable th2 = this.error;
            if (th2 != null) {
                this.downstream.onError(th2);
                return;
            }
            T t10 = this.value;
            if (t10 != null) {
                this.downstream.onSuccess(t10);
            } else {
                this.downstream.onComplete();
            }
        }
    }

    public MaybeDelay(w<T> wVar, long j10, TimeUnit timeUnit, h0 h0Var) {
        super(wVar);
        this.f88910b = j10;
        this.f88911c = timeUnit;
        this.f88912d = h0Var;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88987a.a(new DelayMaybeObserver(tVar, this.f88910b, this.f88911c, this.f88912d));
    }
}
