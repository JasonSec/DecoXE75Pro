package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicInteger;
import ol.d;

public final class ObservableSequenceEqual<T> extends z<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    final e0<? extends T> f89387a;

    /* renamed from: b  reason: collision with root package name */
    final e0<? extends T> f89388b;

    /* renamed from: c  reason: collision with root package name */
    final d<? super T, ? super T> f89389c;

    /* renamed from: d  reason: collision with root package name */
    final int f89390d;

    static final class EqualCoordinator<T> extends AtomicInteger implements b {
        private static final long serialVersionUID = -6178010334400373240L;
        volatile boolean cancelled;
        final d<? super T, ? super T> comparer;
        final g0<? super Boolean> downstream;
        final e0<? extends T> first;
        final a<T>[] observers;
        final ArrayCompositeDisposable resources = new ArrayCompositeDisposable(2);
        final e0<? extends T> second;

        /* renamed from: v1  reason: collision with root package name */
        T f89391v1;

        /* renamed from: v2  reason: collision with root package name */
        T f89392v2;

        EqualCoordinator(g0<? super Boolean> g0Var, int i10, e0<? extends T> e0Var, e0<? extends T> e0Var2, d<? super T, ? super T> dVar) {
            this.downstream = g0Var;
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
                io.reactivex.internal.queue.a<T> aVar2 = aVar.f89394b;
                a<T> aVar3 = aVarArr[1];
                io.reactivex.internal.queue.a<T> aVar4 = aVar3.f89394b;
                int i10 = 1;
                while (!this.cancelled) {
                    boolean z10 = aVar.f89396d;
                    if (!z10 || (th3 = aVar.f89397e) == null) {
                        boolean z11 = aVar3.f89396d;
                        if (!z11 || (th2 = aVar3.f89397e) == null) {
                            if (this.f89391v1 == null) {
                                this.f89391v1 = aVar2.poll();
                            }
                            boolean z12 = this.f89391v1 == null;
                            if (this.f89392v2 == null) {
                                this.f89392v2 = aVar4.poll();
                            }
                            T t10 = this.f89392v2;
                            boolean z13 = t10 == null;
                            if (z10 && z11 && z12 && z13) {
                                this.downstream.onNext(Boolean.TRUE);
                                this.downstream.onComplete();
                                return;
                            } else if (!z10 || !z11 || z12 == z13) {
                                if (!z12 && !z13) {
                                    try {
                                        if (!this.comparer.a(this.f89391v1, t10)) {
                                            a(aVar2, aVar4);
                                            this.downstream.onNext(Boolean.FALSE);
                                            this.downstream.onComplete();
                                            return;
                                        }
                                        this.f89391v1 = null;
                                        this.f89392v2 = null;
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
                                this.downstream.onNext(Boolean.FALSE);
                                this.downstream.onComplete();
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
                    aVarArr[0].f89394b.clear();
                    aVarArr[1].f89394b.clear();
                }
            }
        }

        public boolean isDisposed() {
            return this.cancelled;
        }
    }

    static final class a<T> implements g0<T> {

        /* renamed from: a  reason: collision with root package name */
        final EqualCoordinator<T> f89393a;

        /* renamed from: b  reason: collision with root package name */
        final io.reactivex.internal.queue.a<T> f89394b;

        /* renamed from: c  reason: collision with root package name */
        final int f89395c;

        /* renamed from: d  reason: collision with root package name */
        volatile boolean f89396d;

        /* renamed from: e  reason: collision with root package name */
        Throwable f89397e;

        a(EqualCoordinator<T> equalCoordinator, int i10, int i11) {
            this.f89393a = equalCoordinator;
            this.f89395c = i10;
            this.f89394b = new io.reactivex.internal.queue.a<>(i11);
        }

        public void onComplete() {
            this.f89396d = true;
            this.f89393a.b();
        }

        public void onError(Throwable th2) {
            this.f89397e = th2;
            this.f89396d = true;
            this.f89393a.b();
        }

        public void onNext(T t10) {
            this.f89394b.offer(t10);
            this.f89393a.b();
        }

        public void onSubscribe(b bVar) {
            this.f89393a.c(bVar, this.f89395c);
        }
    }

    public ObservableSequenceEqual(e0<? extends T> e0Var, e0<? extends T> e0Var2, d<? super T, ? super T> dVar, int i10) {
        this.f89387a = e0Var;
        this.f89388b = e0Var2;
        this.f89389c = dVar;
        this.f89390d = i10;
    }

    public void subscribeActual(g0<? super Boolean> g0Var) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(g0Var, this.f89390d, this.f89387a, this.f89388b, this.f89389c);
        g0Var.onSubscribe(equalCoordinator);
        equalCoordinator.d();
    }
}
