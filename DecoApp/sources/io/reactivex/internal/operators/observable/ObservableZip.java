package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.z;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class ObservableZip<T, R> extends z<R> {

    /* renamed from: a  reason: collision with root package name */
    final e0<? extends T>[] f89479a;

    /* renamed from: b  reason: collision with root package name */
    final Iterable<? extends e0<? extends T>> f89480b;

    /* renamed from: c  reason: collision with root package name */
    final o<? super Object[], ? extends R> f89481c;

    /* renamed from: d  reason: collision with root package name */
    final int f89482d;

    /* renamed from: e  reason: collision with root package name */
    final boolean f89483e;

    static final class ZipCoordinator<T, R> extends AtomicInteger implements b {
        private static final long serialVersionUID = 2983708048395377667L;
        volatile boolean cancelled;
        final boolean delayError;
        final g0<? super R> downstream;
        final a<T, R>[] observers;
        final T[] row;
        final o<? super Object[], ? extends R> zipper;

        ZipCoordinator(g0<? super R> g0Var, o<? super Object[], ? extends R> oVar, int i10, boolean z10) {
            this.downstream = g0Var;
            this.zipper = oVar;
            this.observers = new a[i10];
            this.row = new Object[i10];
            this.delayError = z10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            d();
            b();
        }

        /* access modifiers changed from: package-private */
        public void b() {
            for (a<T, R> a10 : this.observers) {
                a10.a();
            }
        }

        /* access modifiers changed from: package-private */
        public boolean c(boolean z10, boolean z11, g0<? super R> g0Var, boolean z12, a<?, ?> aVar) {
            if (this.cancelled) {
                a();
                return true;
            } else if (!z10) {
                return false;
            } else {
                if (!z12) {
                    Throwable th2 = aVar.f89487d;
                    if (th2 != null) {
                        this.cancelled = true;
                        a();
                        g0Var.onError(th2);
                        return true;
                    } else if (!z11) {
                        return false;
                    } else {
                        this.cancelled = true;
                        a();
                        g0Var.onComplete();
                        return true;
                    }
                } else if (!z11) {
                    return false;
                } else {
                    Throwable th3 = aVar.f89487d;
                    this.cancelled = true;
                    a();
                    if (th3 != null) {
                        g0Var.onError(th3);
                    } else {
                        g0Var.onComplete();
                    }
                    return true;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void d() {
            for (a<T, R> aVar : this.observers) {
                aVar.f89485b.clear();
            }
        }

        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                b();
                if (getAndIncrement() == 0) {
                    d();
                }
            }
        }

        public void e() {
            Throwable th2;
            if (getAndIncrement() == 0) {
                a<T, R>[] aVarArr = this.observers;
                g0<? super R> g0Var = this.downstream;
                T[] tArr = this.row;
                boolean z10 = this.delayError;
                int i10 = 1;
                while (true) {
                    int i11 = 0;
                    int i12 = 0;
                    for (a<T, R> aVar : aVarArr) {
                        if (tArr[i12] == null) {
                            boolean z11 = aVar.f89486c;
                            T poll = aVar.f89485b.poll();
                            boolean z12 = poll == null;
                            if (!c(z11, z12, g0Var, z10, aVar)) {
                                if (!z12) {
                                    tArr[i12] = poll;
                                } else {
                                    i11++;
                                }
                            } else {
                                return;
                            }
                        } else if (aVar.f89486c && !z10 && (th2 = aVar.f89487d) != null) {
                            this.cancelled = true;
                            a();
                            g0Var.onError(th2);
                            return;
                        }
                        i12++;
                    }
                    if (i11 != 0) {
                        i10 = addAndGet(-i10);
                        if (i10 == 0) {
                            return;
                        }
                    } else {
                        try {
                            g0Var.onNext(io.reactivex.internal.functions.a.g(this.zipper.apply(tArr.clone()), "The zipper returned a null value"));
                            Arrays.fill(tArr, (Object) null);
                        } catch (Throwable th3) {
                            io.reactivex.exceptions.a.b(th3);
                            a();
                            g0Var.onError(th3);
                            return;
                        }
                    }
                }
            }
        }

        public void f(e0<? extends T>[] e0VarArr, int i10) {
            a<T, R>[] aVarArr = this.observers;
            int length = aVarArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                aVarArr[i11] = new a<>(this, i10);
            }
            lazySet(0);
            this.downstream.onSubscribe(this);
            for (int i12 = 0; i12 < length && !this.cancelled; i12++) {
                e0VarArr[i12].subscribe(aVarArr[i12]);
            }
        }

        public boolean isDisposed() {
            return this.cancelled;
        }
    }

    static final class a<T, R> implements g0<T> {

        /* renamed from: a  reason: collision with root package name */
        final ZipCoordinator<T, R> f89484a;

        /* renamed from: b  reason: collision with root package name */
        final io.reactivex.internal.queue.a<T> f89485b;

        /* renamed from: c  reason: collision with root package name */
        volatile boolean f89486c;

        /* renamed from: d  reason: collision with root package name */
        Throwable f89487d;

        /* renamed from: e  reason: collision with root package name */
        final AtomicReference<b> f89488e = new AtomicReference<>();

        a(ZipCoordinator<T, R> zipCoordinator, int i10) {
            this.f89484a = zipCoordinator;
            this.f89485b = new io.reactivex.internal.queue.a<>(i10);
        }

        public void a() {
            DisposableHelper.dispose(this.f89488e);
        }

        public void onComplete() {
            this.f89486c = true;
            this.f89484a.e();
        }

        public void onError(Throwable th2) {
            this.f89487d = th2;
            this.f89486c = true;
            this.f89484a.e();
        }

        public void onNext(T t10) {
            this.f89485b.offer(t10);
            this.f89484a.e();
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this.f89488e, bVar);
        }
    }

    public ObservableZip(e0<? extends T>[] e0VarArr, Iterable<? extends e0<? extends T>> iterable, o<? super Object[], ? extends R> oVar, int i10, boolean z10) {
        this.f89479a = e0VarArr;
        this.f89480b = iterable;
        this.f89481c = oVar;
        this.f89482d = i10;
        this.f89483e = z10;
    }

    public void subscribeActual(g0<? super R> g0Var) {
        int i10;
        e0<? extends T>[] e0VarArr = this.f89479a;
        if (e0VarArr == null) {
            e0VarArr = new e0[8];
            i10 = 0;
            for (e0<? extends T> e0Var : this.f89480b) {
                if (i10 == e0VarArr.length) {
                    e0<? extends T>[] e0VarArr2 = new e0[((i10 >> 2) + i10)];
                    System.arraycopy(e0VarArr, 0, e0VarArr2, 0, i10);
                    e0VarArr = e0VarArr2;
                }
                e0VarArr[i10] = e0Var;
                i10++;
            }
        } else {
            i10 = e0VarArr.length;
        }
        if (i10 == 0) {
            EmptyDisposable.complete((g0<?>) g0Var);
        } else {
            new ZipCoordinator(g0Var, this.f89481c, i10, this.f89483e).f(e0VarArr, this.f89482d);
        }
    }
}
