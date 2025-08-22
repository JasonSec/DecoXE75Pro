package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.k0;
import io.reactivex.l0;
import io.reactivex.m0;
import io.reactivex.plugins.a;
import java.util.concurrent.atomic.AtomicReference;
import ol.f;

public final class SingleCreate<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final m0<T> f89996a;

    static final class Emitter<T> extends AtomicReference<b> implements k0<T>, b {
        private static final long serialVersionUID = -2467358622224974244L;
        final l0<? super T> downstream;

        Emitter(l0<? super T> l0Var) {
            this.downstream = l0Var;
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

    public SingleCreate(m0<T> m0Var) {
        this.f89996a = m0Var;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        Emitter emitter = new Emitter(l0Var);
        l0Var.onSubscribe(emitter);
        try {
            this.f89996a.a(emitter);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            emitter.onError(th2);
        }
    }
}
