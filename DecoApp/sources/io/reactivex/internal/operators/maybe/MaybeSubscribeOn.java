package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeSubscribeOn<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final h0 f88958b;

    static final class SubscribeOnMaybeObserver<T> extends AtomicReference<b> implements t<T>, b {
        private static final long serialVersionUID = 8571289934935992137L;
        final t<? super T> downstream;
        final SequentialDisposable task = new SequentialDisposable();

        SubscribeOnMaybeObserver(t<? super T> tVar) {
            this.downstream = tVar;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
            this.task.dispose();
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        public void onSuccess(T t10) {
            this.downstream.onSuccess(t10);
        }
    }

    static final class a<T> implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f88959a;

        /* renamed from: b  reason: collision with root package name */
        final w<T> f88960b;

        a(t<? super T> tVar, w<T> wVar) {
            this.f88959a = tVar;
            this.f88960b = wVar;
        }

        public void run() {
            this.f88960b.a(this.f88959a);
        }
    }

    public MaybeSubscribeOn(w<T> wVar, h0 h0Var) {
        super(wVar);
        this.f88958b = h0Var;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        SubscribeOnMaybeObserver subscribeOnMaybeObserver = new SubscribeOnMaybeObserver(tVar);
        tVar.onSubscribe(subscribeOnMaybeObserver);
        subscribeOnMaybeObserver.task.replace(this.f88958b.scheduleDirect(new a(subscribeOnMaybeObserver, this.f88987a)));
    }
}
