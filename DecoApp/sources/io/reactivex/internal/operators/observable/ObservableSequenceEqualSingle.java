package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.i0;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.l0;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicInteger;
import pl.d;

public final class ObservableSequenceEqualSingle<T> extends i0<Boolean> implements d<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    final e0<? extends T> f89398a;

    /* renamed from: b  reason: collision with root package name */
    final e0<? extends T> f89399b;

    /* renamed from: c  reason: collision with root package name */
    final ol.d<? super T, ? super T> f89400c;

    /* renamed from: d  reason: collision with root package name */
    final int f89401d;

    static final class EqualCoordinator<T> extends AtomicInteger implements b {
        private static final long serialVersionUID = -6178010334400373240L;
        volatile boolean cancelled;
        final ol.d<? super T, ? super T> comparer;
        final l0<? super Boolean> downstream;
        final e0<? extends T> first;
        final a<T>[] observers;
        final ArrayCompositeDisposable resources = new ArrayCompositeDisposable(2);
        final e0<? extends T> second;

        /* renamed from: v1  reason: collision with root package name */
        T f89402v1;

        /* renamed from: v2  reason: collision with root package name */
        T f89403v2;

        EqualCoordinator(l0<? super Boolean> l0Var, int i10, e0<? extends T> e0Var, e0<? extends T> e0Var2, ol.d<? super T, ? super T> dVar) {
            this.downstream = l0Var;
            this.first = e0Var;
            this.second = e0Var2;
            this.comparer = dVar;
            a<T>[] aVarArr = new a[2];
            this.observers = aVarArr;
            aVarArr[0] = new a<>(this, 0, i10);
            aVarArr[1] = new a<>(this, 1, i10);
        }

        /* access modifiers changed from: package-private */
        public void a(io.reactivex.internal.queue.a<T> aVar, io.reactivex.internal.queue.a<T> aVar2) {
            this.cancelled = true;
            aVar.clear();
            aVar2.clear();
        }

        /* access modifiers changed from: package-private */
        public void b() {
            Throwable th2;
            Throwable th3;
            if (getAndIncrement() == 0) {
                a<T>[] aVarArr = this.observers;
                a<T> aVar = aVarArr[0];
                io.reactivex.internal.queue.a<T> aVar2 = aVar.f89405b;
                a<T> aVar3 = aVarArr[1];
                io.reactivex.internal.queue.a<T> aVar4 = aVar3.f89405b;
                int i10 = 1;
                while (!this.cancelled) {
                    boolean z10 = aVar.f89407d;
                    if (!z10 || (th3 = aVar.f89408e) == null) {
                        boolean z11 = aVar3.f89407d;
                        if (!z11 || (th2 = aVar3.f89408e) == null) {
                            if (this.f89402v1 == null) {
                                this.f89402v1 = aVar2.poll();
                            }
                            boolean z12 = this.f89402v1 == null;
                            if (this.f89403v2 == null) {
                                this.f89403v2 = aVar4.poll();
                            }
                            T t10 = this.f89403v2;
                            boolean z13 = t10 == null;
                            if (z10 && z11 && z12 && z13) {
                                this.downstream.onSuccess(Boolean.TRUE);
                                return;
                            } else if (!z10 || !z11 || z12 == z13) {
                                if (!z12 && !z13) {
                                    try {
                                        if (!this.comparer.a(this.f89402v1, t10)) {
                                            a(aVar2, aVar4);
                                            this.downstream.onSuccess(Boolean.FALSE);
                                            return;
                                        }
                                        this.f89402v1 = null;
                                        this.f89403v2 = null;
                                    } catch (Throwable th4) {
                                        io.reactivex.exceptions.a.b(th4);
                                        a(aVar2, aVar4);
                                        this.downstream.onError(th4);
                                        return;
                                    }
                                }
                                if ((z12 || z13) && (i10 = addAndGet(-i10)) == 0) {
                                    return;
                                }
                            } else {
                                a(aVar2, aVar4);
                                this.downstream.onSuccess(Boolean.FALSE);
                                return;
                            }
                        } else {
                            a(aVar2, aVar4);
                            this.downstream.onError(th2);
                            return;
                        }
                    } else {
                        a(aVar2, aVar4);
                        this.downstream.onError(th3);
                        return;
                    }
                }
                aVar2.clear();
                aVar4.clear();
            }
        }

        /* access modifiers changed from: package-private */
        public boolean c(b bVar, int i10) {
            return this.resources.setResource(i10, bVar);
        }

        /* access modifiers changed from: package-private */
        public void d() {
            a<T>[] aVarArr = this.observers;
            this.first.subscribe(aVarArr[0]);
            this.second.subscribe(aVarArr[1]);
        }

        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.resources.dispose();
                if (getAndIncrement() == 0) {
                    a<T>[] aVarArr = this.observers;
                    aVarArr[0].f89405b.clear();
                    aVarArr[1].f89405b.clear();
                }
            }
        }

        public boolean isDisposed() {
            return this.cancelled;
        }
    }

    static final class a<T> implements g0<T> {

        /* renamed from: a  reason: collision with root package name */
        final EqualCoordinator<T> f89404a;

        /* renamed from: b  reason: collision with root package name */
        final io.reactivex.internal.queue.a<T> f89405b;

        /* renamed from: c  reason: collision with root package name */
        final int f89406c;

        /* renamed from: d  reason: collision with root package name */
        volatile boolean f89407d;

        /* renamed from: e  reason: collision with root package name */
        Throwable f89408e;

        a(EqualCoordinator<T> equalCoordinator, int i10, int i11) {
            this.f89404a = equalCoordinator;
            this.f89406c = i10;
            this.f89405b = new io.reactivex.internal.queue.a<>(i11);
        }

        public void onComplete() {
            this.f89407d = true;
            this.f89404a.b();
        }

        public void onError(Throwable th2) {
            this.f89408e = th2;
            this.f89407d = true;
            this.f89404a.b();
        }

        public void onNext(T t10) {
            this.f89405b.offer(t10);
            this.f89404a.b();
        }

        public void onSubscribe(b bVar) {
            this.f89404a.c(bVar, this.f89406c);
        }
    }

    public ObservableSequenceEqualSingle(e0<? extends T> e0Var, e0<? extends T> e0Var2, ol.d<? super T, ? super T> dVar, int i10) {
        this.f89398a = e0Var;
        this.f89399b = e0Var2;
        this.f89400c = dVar;
        this.f89401d = i10;
    }

    public z<Boolean> b() {
        return io.reactivex.plugins.a.R(new ObservableSequenceEqual(this.f89398a, this.f89399b, this.f89400c, this.f89401d));
    }

    public void b1(l0<? super Boolean> l0Var) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(l0Var, this.f89401d, this.f89398a, this.f89399b, this.f89400c);
        l0Var.onSubscribe(equalCoordinator);
        equalCoordinator.d();
    }
}
