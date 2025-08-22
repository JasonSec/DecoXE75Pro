package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.a;
import io.reactivex.q;
import io.reactivex.s;
import io.reactivex.t;
import io.reactivex.u;
import java.util.concurrent.atomic.AtomicReference;
import ol.f;

public final class MaybeCreate<T> extends q<T> {

    /* renamed from: a  reason: collision with root package name */
    final u<T> f88909a;

    static final class Emitter<T> extends AtomicReference<b> implements s<T>, b {
        private static final long serialVersionUID = -2467358622224974244L;
        final t<? super T> downstream;

        Emitter(t<? super T> tVar) {
            this.downstream = tVar;
        }

        public boolean a(Throwable th2) {
            b bVar;
            if (th2 == null) {
                th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            Object obj = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (obj == disposableHelper || (bVar = (b) getAndSet(disposableHelper)) == disposableHelper) {
                return false;
            }
            try {
                this.downstream.onError(th2);
            } finally {
                if (bVar != null) {
                    bVar.dispose();
                }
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
            b bVar;
            Object obj = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (obj != disposableHelper && (bVar = (b) getAndSet(disposableHelper)) != disposableHelper) {
                try {
                    this.downstream.onComplete();
                } finally {
                    if (bVar != null) {
                        bVar.dispose();
                    }
                }
            }
        }

        public void onError(Throwable th2) {
            if (!a(th2)) {
                a.Y(th2);
            }
        }

        public void onSuccess(T t10) {
            b bVar;
            Object obj = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (obj != disposableHelper && (bVar = (b) getAndSet(disposableHelper)) != disposableHelper) {
                if (t10 == null) {
                    try {
                        this.downstream.onError(new NullPointerException("onSuccess called with null. Null values are generally not allowed in 2.x operators and sources."));
                    } catch (Throwable th2) {
                        if (bVar != null) {
                            bVar.dispose();
                        }
                        throw th2;
                    }
                } else {
                    this.downstream.onSuccess(t10);
                }
                if (bVar != null) {
                    bVar.dispose();
                }
            }
        }

        public String toString() {
            return String.format("%s{%s}", new Object[]{Emitter.class.getSimpleName(), super.toString()});
        }
    }

    public MaybeCreate(u<T> uVar) {
        this.f88909a = uVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        Emitter emitter = new Emitter(tVar);
        tVar.onSubscribe(emitter);
        try {
            this.f88909a.a(emitter);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            emitter.onError(th2);
        }
    }
}
