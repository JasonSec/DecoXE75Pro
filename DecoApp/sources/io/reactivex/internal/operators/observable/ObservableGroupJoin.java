package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.subjects.UnicastSubject;
import io.reactivex.z;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ol.c;
import ol.o;

public final class ObservableGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends a<TLeft, R> {

    /* renamed from: b  reason: collision with root package name */
    final e0<? extends TRight> f89262b;

    /* renamed from: c  reason: collision with root package name */
    final o<? super TLeft, ? extends e0<TLeftEnd>> f89263c;

    /* renamed from: d  reason: collision with root package name */
    final o<? super TRight, ? extends e0<TRightEnd>> f89264d;

    /* renamed from: e  reason: collision with root package name */
    final c<? super TLeft, ? super z<TRight>, ? extends R> f89265e;

    static final class GroupJoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements b, a {

        /* renamed from: a  reason: collision with root package name */
        static final Integer f89266a = 1;

        /* renamed from: b  reason: collision with root package name */
        static final Integer f89267b = 2;

        /* renamed from: c  reason: collision with root package name */
        static final Integer f89268c = 3;

        /* renamed from: d  reason: collision with root package name */
        static final Integer f89269d = 4;
        private static final long serialVersionUID = -6071216598687999801L;
        final AtomicInteger active;
        volatile boolean cancelled;
        final io.reactivex.disposables.a disposables = new io.reactivex.disposables.a();
        final g0<? super R> downstream;
        final AtomicReference<Throwable> error = new AtomicReference<>();
        final o<? super TLeft, ? extends e0<TLeftEnd>> leftEnd;
        int leftIndex;
        final Map<Integer, UnicastSubject<TRight>> lefts = new LinkedHashMap();
        final io.reactivex.internal.queue.a<Object> queue = new io.reactivex.internal.queue.a<>(z.bufferSize());
        final c<? super TLeft, ? super z<TRight>, ? extends R> resultSelector;
        final o<? super TRight, ? extends e0<TRightEnd>> rightEnd;
        int rightIndex;
        final Map<Integer, TRight> rights = new LinkedHashMap();

        GroupJoinDisposable(g0<? super R> g0Var, o<? super TLeft, ? extends e0<TLeftEnd>> oVar, o<? super TRight, ? extends e0<TRightEnd>> oVar2, c<? super TLeft, ? super z<TRight>, ? extends R> cVar) {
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
                this.queue.offer(z10 ? f89266a : f89267b, obj);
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

        public void d(boolean z10, LeftRightEndObserver leftRightEndObserver) {
            synchronized (this) {
                this.queue.offer(z10 ? f89268c : f89269d, leftRightEndObserver);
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

        public void e(LeftRightObserver leftRightObserver) {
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
                        for (UnicastSubject<TRight> onComplete : this.lefts.values()) {
                            onComplete.onComplete();
                        }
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
                        if (num == f89266a) {
                            UnicastSubject k10 = UnicastSubject.k();
                            int i11 = this.leftIndex;
                            this.leftIndex = i11 + 1;
                            this.lefts.put(Integer.valueOf(i11), k10);
                            try {
                                e0 e0Var = (e0) io.reactivex.internal.functions.a.g(this.leftEnd.apply(poll), "The leftEnd returned a null ObservableSource");
                                LeftRightEndObserver leftRightEndObserver = new LeftRightEndObserver(this, true, i11);
                                this.disposables.b(leftRightEndObserver);
                                e0Var.subscribe(leftRightEndObserver);
                                if (this.error.get() != null) {
                                    aVar.clear();
                                    f();
                                    h(g0Var);
                                    return;
                                }
                                try {
                                    g0Var.onNext(io.reactivex.internal.functions.a.g(this.resultSelector.apply(poll, k10), "The resultSelector returned a null value"));
                                    for (TRight onNext : this.rights.values()) {
                                        k10.onNext(onNext);
                                    }
                                } catch (Throwable th2) {
                                    i(th2, g0Var, aVar);
                                    return;
                                }
                            } catch (Throwable th3) {
                                i(th3, g0Var, aVar);
                                return;
                            }
                        } else if (num == f89267b) {
                            int i12 = this.rightIndex;
                            this.rightIndex = i12 + 1;
                            this.rights.put(Integer.valueOf(i12), poll);
                            try {
                                e0 e0Var2 = (e0) io.reactivex.internal.functions.a.g(this.rightEnd.apply(poll), "The rightEnd returned a null ObservableSource");
                                LeftRightEndObserver leftRightEndObserver2 = new LeftRightEndObserver(this, false, i12);
                                this.disposables.b(leftRightEndObserver2);
                                e0Var2.subscribe(leftRightEndObserver2);
                                if (this.error.get() != null) {
                                    aVar.clear();
                                    f();
                                    h(g0Var);
                                    return;
                                }
                                for (UnicastSubject<TRight> onNext2 : this.lefts.values()) {
                                    onNext2.onNext(poll);
                                }
                            } catch (Throwable th4) {
                                i(th4, g0Var, aVar);
                                return;
                            }
                        } else if (num == f89268c) {
                            LeftRightEndObserver leftRightEndObserver3 = (LeftRightEndObserver) poll;
                            UnicastSubject remove = this.lefts.remove(Integer.valueOf(leftRightEndObserver3.index));
                            this.disposables.a(leftRightEndObserver3);
                            if (remove != null) {
                                remove.onComplete();
                            }
                        } else if (num == f89269d) {
                            LeftRightEndObserver leftRightEndObserver4 = (LeftRightEndObserver) poll;
                            this.rights.remove(Integer.valueOf(leftRightEndObserver4.index));
                            this.disposables.a(leftRightEndObserver4);
                        }
                    }
                }
                aVar.clear();
            }
        }

        /* access modifiers changed from: package-private */
        public void h(g0<?> g0Var) {
            Throwable c10 = ExceptionHelper.c(this.error);
            for (UnicastSubject<TRight> onError : this.lefts.values()) {
                onError.onError(c10);
            }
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

    static final class LeftRightEndObserver extends AtomicReference<b> implements g0<Object>, b {
        private static final long serialVersionUID = 1883890389173668373L;
        final int index;
        final boolean isLeft;
        final a parent;

        LeftRightEndObserver(a aVar, boolean z10, int i10) {
            this.parent = aVar;
            this.isLeft = z10;
            this.index = i10;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            this.parent.d(this.isLeft, this);
        }

        public void onError(Throwable th2) {
            this.parent.c(th2);
        }

        public void onNext(Object obj) {
            if (DisposableHelper.dispose(this)) {
                this.parent.d(this.isLeft, this);
            }
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    static final class LeftRightObserver extends AtomicReference<b> implements g0<Object>, b {
        private static final long serialVersionUID = 1883890389173668373L;
        final boolean isLeft;
        final a parent;

        LeftRightObserver(a aVar, boolean z10) {
            this.parent = aVar;
            this.isLeft = z10;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            this.parent.e(this);
        }

        public void onError(Throwable th2) {
            this.parent.a(th2);
        }

        public void onNext(Object obj) {
            this.parent.b(this.isLeft, obj);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    interface a {
        void a(Throwable th2);

        void b(boolean z10, Object obj);

        void c(Throwable th2);

        void d(boolean z10, LeftRightEndObserver leftRightEndObserver);

        void e(LeftRightObserver leftRightObserver);
    }

    public ObservableGroupJoin(e0<TLeft> e0Var, e0<? extends TRight> e0Var2, o<? super TLeft, ? extends e0<TLeftEnd>> oVar, o<? super TRight, ? extends e0<TRightEnd>> oVar2, c<? super TLeft, ? super z<TRight>, ? extends R> cVar) {
        super(e0Var);
        this.f89262b = e0Var2;
        this.f89263c = oVar;
        this.f89264d = oVar2;
        this.f89265e = cVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super R> g0Var) {
        GroupJoinDisposable groupJoinDisposable = new GroupJoinDisposable(g0Var, this.f89263c, this.f89264d, this.f89265e);
        g0Var.onSubscribe(groupJoinDisposable);
        LeftRightObserver leftRightObserver = new LeftRightObserver(groupJoinDisposable, true);
        groupJoinDisposable.disposables.b(leftRightObserver);
        LeftRightObserver leftRightObserver2 = new LeftRightObserver(groupJoinDisposable, false);
        groupJoinDisposable.disposables.b(leftRightObserver2);
        this.f89489a.subscribe(leftRightObserver);
        this.f89262b.subscribe(leftRightObserver2);
    }
}
