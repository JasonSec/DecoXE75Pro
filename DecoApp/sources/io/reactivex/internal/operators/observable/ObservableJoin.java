package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.operators.observable.ObservableGroupJoin;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.z;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ol.c;
import ol.o;

public final class ObservableJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends a<TLeft, R> {

    /* renamed from: b  reason: collision with root package name */
    final e0<? extends TRight> f89306b;

    /* renamed from: c  reason: collision with root package name */
    final o<? super TLeft, ? extends e0<TLeftEnd>> f89307c;

    /* renamed from: d  reason: collision with root package name */
    final o<? super TRight, ? extends e0<TRightEnd>> f89308d;

    /* renamed from: e  reason: collision with root package name */
    final c<? super TLeft, ? super TRight, ? extends R> f89309e;

    static final class JoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements b, ObservableGroupJoin.a {

        /* renamed from: a  reason: collision with root package name */
        static final Integer f89310a = 1;

        /* renamed from: b  reason: collision with root package name */
        static final Integer f89311b = 2;

        /* renamed from: c  reason: collision with root package name */
        static final Integer f89312c = 3;

        /* renamed from: d  reason: collision with root package name */
        static final Integer f89313d = 4;
        private static final long serialVersionUID = -6071216598687999801L;
        final AtomicInteger active;
        volatile boolean cancelled;
        final a disposables = new a();
        final g0<? super R> downstream;
        final AtomicReference<Throwable> error = new AtomicReference<>();
        final o<? super TLeft, ? extends e0<TLeftEnd>> leftEnd;
        int leftIndex;
        final Map<Integer, TLeft> lefts = new LinkedHashMap();
        final io.reactivex.internal.queue.a<Object> queue = new io.reactivex.internal.queue.a<>(z.bufferSize());
        final c<? super TLeft, ? super TRight, ? extends R> resultSelector;
        final o<? super TRight, ? extends e0<TRightEnd>> rightEnd;
        int rightIndex;
        final Map<Integer, TRight> rights = new LinkedHashMap();

        JoinDisposable(g0<? super R> g0Var, o<? super TLeft, ? extends e0<TLeftEnd>> oVar, o<? super TRight, ? extends e0<TRightEnd>> oVar2, c<? super TLeft, ? super TRight, ? extends R> cVar) {
            this.downstream = g0Var;
            this.leftEnd = oVar;
            this.rightEnd = oVar2;
            this.resultSelector = cVar;
            this.active = new AtomicInteger(2);
        }

        public void a(Throwable th2) {
            if (ExceptionHelper.a(this.error, th2)) {
                this.active.decrementAndGet();
                g();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void b(boolean z10, Object obj) {
            synchronized (this) {
                this.queue.offer(z10 ? f89310a : f89311b, obj);
            }
            g();
        }

        public void c(Throwable th2) {
            if (ExceptionHelper.a(this.error, th2)) {
                g();
            } else {
                io.reactivex.plugins.a.Y(th2);
            }
        }

        public void d(boolean z10, ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver) {
            synchronized (this) {
                this.queue.offer(z10 ? f89312c : f89313d, leftRightEndObserver);
            }
            g();
        }

        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                f();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        public void e(ObservableGroupJoin.LeftRightObserver leftRightObserver) {
            this.disposables.c(leftRightObserver);
            this.active.decrementAndGet();
            g();
        }

        /* access modifiers changed from: package-private */
        public void f() {
            this.disposables.dispose();
        }

        /* access modifiers changed from: package-private */
        public void g() {
            if (getAndIncrement() == 0) {
                io.reactivex.internal.queue.a<Object> aVar = this.queue;
                g0<? super R> g0Var = this.downstream;
                int i10 = 1;
                while (!this.cancelled) {
                    if (this.error.get() != null) {
                        aVar.clear();
                        f();
                        h(g0Var);
                        return;
                    }
                    boolean z10 = this.active.get() == 0;
                    Integer num = (Integer) aVar.poll();
                    boolean z11 = num == null;
                    if (z10 && z11) {
                        this.lefts.clear();
                        this.rights.clear();
                        this.disposables.dispose();
                        g0Var.onComplete();
                        return;
                    } else if (z11) {
                        i10 = addAndGet(-i10);
                        if (i10 == 0) {
                            return;
                        }
                    } else {
                        Object poll = aVar.poll();
                        if (num == f89310a) {
                            int i11 = this.leftIndex;
                            this.leftIndex = i11 + 1;
                            this.lefts.put(Integer.valueOf(i11), poll);
                            try {
                                e0 e0Var = (e0) io.reactivex.internal.functions.a.g(this.leftEnd.apply(poll), "The leftEnd returned a null ObservableSource");
                                ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver = new ObservableGroupJoin.LeftRightEndObserver(this, true, i11);
                                this.disposables.b(leftRightEndObserver);
                                e0Var.subscribe(leftRightEndObserver);
                                if (this.error.get() != null) {
                                    aVar.clear();
                                    f();
                                    h(g0Var);
                                    return;
                                }
                                for (TRight apply : this.rights.values()) {
                                    try {
                                        g0Var.onNext(io.reactivex.internal.functions.a.g(this.resultSelector.apply(poll, apply), "The resultSelector returned a null value"));
                                    } catch (Throwable th2) {
                                        i(th2, g0Var, aVar);
                                        return;
                                    }
                                }
                            } catch (Throwable th3) {
                                i(th3, g0Var, aVar);
                                return;
                            }
                        } else if (num == f89311b) {
                            int i12 = this.rightIndex;
                            this.rightIndex = i12 + 1;
                            this.rights.put(Integer.valueOf(i12), poll);
                            try {
                                e0 e0Var2 = (e0) io.reactivex.internal.functions.a.g(this.rightEnd.apply(poll), "The rightEnd returned a null ObservableSource");
                                ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver2 = new ObservableGroupJoin.LeftRightEndObserver(this, false, i12);
                                this.disposables.b(leftRightEndObserver2);
                                e0Var2.subscribe(leftRightEndObserver2);
                                if (this.error.get() != null) {
                                    aVar.clear();
                                    f();
                                    h(g0Var);
                                    return;
                                }
                                for (TLeft apply2 : this.lefts.values()) {
                                    try {
                                        g0Var.onNext(io.reactivex.internal.functions.a.g(this.resultSelector.apply(apply2, poll), "The resultSelector returned a null value"));
                                    } catch (Throwable th4) {
                                        i(th4, g0Var, aVar);
                                        return;
                                    }
                                }
                            } catch (Throwable th5) {
                                i(th5, g0Var, aVar);
                                return;
                            }
                        } else {
                            ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver3 = (ObservableGroupJoin.LeftRightEndObserver) poll;
                            (num == f89312c ? this.lefts : this.rights).remove(Integer.valueOf(leftRightEndObserver3.index));
                            this.disposables.a(leftRightEndObserver3);
                        }
                    }
                }
                aVar.clear();
            }
        }

        /* access modifiers changed from: package-private */
        public void h(g0<?> g0Var) {
            Throwable c10 = ExceptionHelper.c(this.error);
            this.lefts.clear();
            this.rights.clear();
            g0Var.onError(c10);
        }

        /* access modifiers changed from: package-private */
        public void i(Throwable th2, g0<?> g0Var, io.reactivex.internal.queue.a<?> aVar) {
            io.reactivex.exceptions.a.b(th2);
            ExceptionHelper.a(this.error, th2);
            aVar.clear();
            f();
            h(g0Var);
        }

        public boolean isDisposed() {
            return this.cancelled;
        }
    }

    public ObservableJoin(e0<TLeft> e0Var, e0<? extends TRight> e0Var2, o<? super TLeft, ? extends e0<TLeftEnd>> oVar, o<? super TRight, ? extends e0<TRightEnd>> oVar2, c<? super TLeft, ? super TRight, ? extends R> cVar) {
        super(e0Var);
        this.f89306b = e0Var2;
        this.f89307c = oVar;
        this.f89308d = oVar2;
        this.f89309e = cVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super R> g0Var) {
        JoinDisposable joinDisposable = new JoinDisposable(g0Var, this.f89307c, this.f89308d, this.f89309e);
        g0Var.onSubscribe(joinDisposable);
        ObservableGroupJoin.LeftRightObserver leftRightObserver = new ObservableGroupJoin.LeftRightObserver(joinDisposable, true);
        joinDisposable.disposables.b(leftRightObserver);
        ObservableGroupJoin.LeftRightObserver leftRightObserver2 = new ObservableGroupJoin.LeftRightObserver(joinDisposable, false);
        joinDisposable.disposables.b(leftRightObserver2);
        this.f89489a.subscribe(leftRightObserver);
        this.f89306b.subscribe(leftRightObserver2);
    }
}
