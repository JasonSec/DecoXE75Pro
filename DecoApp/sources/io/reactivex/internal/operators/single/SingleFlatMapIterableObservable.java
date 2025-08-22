package io.reactivex.internal.operators.single;

import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.a;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.l0;
import io.reactivex.o0;
import io.reactivex.z;
import java.util.Iterator;
import ol.o;

public final class SingleFlatMapIterableObservable<T, R> extends z<R> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90018a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends Iterable<? extends R>> f90019b;

    static final class FlatMapIterableObserver<T, R> extends BasicIntQueueDisposable<R> implements l0<T> {
        private static final long serialVersionUID = -8938804753851907758L;
        volatile boolean cancelled;
        final g0<? super R> downstream;

        /* renamed from: it  reason: collision with root package name */
        volatile Iterator<? extends R> f90020it;
        final o<? super T, ? extends Iterable<? extends R>> mapper;
        boolean outputFused;
        b upstream;

        FlatMapIterableObserver(g0<? super R> g0Var, o<? super T, ? extends Iterable<? extends R>> oVar) {
            this.downstream = g0Var;
            this.mapper = oVar;
        }

        public void clear() {
            this.f90020it = null;
        }

        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public boolean isEmpty() {
            return this.f90020it == null;
        }

        public void onError(Throwable th2) {
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            g0<? super R> g0Var = this.downstream;
            try {
                Iterator<? extends R> it2 = ((Iterable) this.mapper.apply(t10)).iterator();
                if (!it2.hasNext()) {
                    g0Var.onComplete();
                } else if (this.outputFused) {
                    this.f90020it = it2;
                    g0Var.onNext(null);
                    g0Var.onComplete();
                } else {
                    while (!this.cancelled) {
                        try {
                            g0Var.onNext(it2.next());
                            if (!this.cancelled) {
                                if (!it2.hasNext()) {
                                    g0Var.onComplete();
                                    return;
                                }
                            } else {
                                return;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            a.b(th);
                            g0Var.onError(th);
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                a.b(th);
                g0Var = this.downstream;
                g0Var.onError(th);
            }
        }

        @Nullable
        public R poll() throws Exception {
            Iterator<? extends R> it2 = this.f90020it;
            if (it2 == null) {
                return null;
            }
            R g10 = io.reactivex.internal.functions.a.g(it2.next(), "The iterator returned a null value");
            if (!it2.hasNext()) {
                this.f90020it = null;
            }
            return g10;
        }

        public int requestFusion(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }
    }

    public SingleFlatMapIterableObservable(o0<T> o0Var, o<? super T, ? extends Iterable<? extends R>> oVar) {
        this.f90018a = o0Var;
        this.f90019b = oVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super R> g0Var) {
        this.f90018a.a(new FlatMapIterableObserver(g0Var, this.f90019b));
    }
}
