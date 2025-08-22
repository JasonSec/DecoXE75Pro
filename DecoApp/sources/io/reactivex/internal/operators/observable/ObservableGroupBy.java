package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.observables.b;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class ObservableGroupBy<T, K, V> extends a<T, b<K, V>> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends K> f89257b;

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, ? extends V> f89258c;

    /* renamed from: d  reason: collision with root package name */
    final int f89259d;

    /* renamed from: e  reason: collision with root package name */
    final boolean f89260e;

    public static final class GroupByObserver<T, K, V> extends AtomicInteger implements g0<T>, io.reactivex.disposables.b {
        static final Object NULL_KEY = new Object();
        private static final long serialVersionUID = -3688291656102519502L;
        final int bufferSize;
        final AtomicBoolean cancelled = new AtomicBoolean();
        final boolean delayError;
        final g0<? super b<K, V>> downstream;
        final Map<Object, a<K, V>> groups;
        final o<? super T, ? extends K> keySelector;
        io.reactivex.disposables.b upstream;
        final o<? super T, ? extends V> valueSelector;

        public GroupByObserver(g0<? super b<K, V>> g0Var, o<? super T, ? extends K> oVar, o<? super T, ? extends V> oVar2, int i10, boolean z10) {
            this.downstream = g0Var;
            this.keySelector = oVar;
            this.valueSelector = oVar2;
            this.bufferSize = i10;
            this.delayError = z10;
            this.groups = new ConcurrentHashMap();
            lazySet(1);
        }

        public void cancel(K k10) {
            if (k10 == null) {
                k10 = NULL_KEY;
            }
            this.groups.remove(k10);
            if (decrementAndGet() == 0) {
                this.upstream.dispose();
            }
        }

        public void dispose() {
            if (this.cancelled.compareAndSet(false, true) && decrementAndGet() == 0) {
                this.upstream.dispose();
            }
        }

        public boolean isDisposed() {
            return this.cancelled.get();
        }

        public void onComplete() {
            ArrayList<a> arrayList = new ArrayList<>(this.groups.values());
            this.groups.clear();
            for (a onComplete : arrayList) {
                onComplete.onComplete();
            }
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            ArrayList<a> arrayList = new ArrayList<>(this.groups.values());
            this.groups.clear();
            for (a onError : arrayList) {
                onError.onError(th2);
            }
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            try {
                Object apply = this.keySelector.apply(t10);
                Object obj = apply != null ? apply : NULL_KEY;
                a aVar = this.groups.get(obj);
                if (aVar == null) {
                    if (!this.cancelled.get()) {
                        aVar = a.g(apply, this.bufferSize, this, this.delayError);
                        this.groups.put(obj, aVar);
                        getAndIncrement();
                        this.downstream.onNext(aVar);
                    } else {
                        return;
                    }
                }
                aVar.onNext(io.reactivex.internal.functions.a.g(this.valueSelector.apply(t10), "The value supplied is null"));
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.upstream.dispose();
                onError(th2);
            }
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    static final class State<T, K> extends AtomicInteger implements io.reactivex.disposables.b, e0<T> {
        private static final long serialVersionUID = -3852313036005250360L;
        final AtomicReference<g0<? super T>> actual = new AtomicReference<>();
        final AtomicBoolean cancelled = new AtomicBoolean();
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final K key;
        final AtomicBoolean once = new AtomicBoolean();
        final GroupByObserver<?, K, T> parent;
        final io.reactivex.internal.queue.a<T> queue;

        State(int i10, GroupByObserver<?, K, T> groupByObserver, K k10, boolean z10) {
            this.queue = new io.reactivex.internal.queue.a<>(i10);
            this.parent = groupByObserver;
            this.key = k10;
            this.delayError = z10;
        }

        /* access modifiers changed from: package-private */
        public boolean a(boolean z10, boolean z11, g0<? super T> g0Var, boolean z12) {
            if (this.cancelled.get()) {
                this.queue.clear();
                this.parent.cancel(this.key);
                this.actual.lazySet((Object) null);
                return true;
            } else if (!z10) {
                return false;
            } else {
                if (!z12) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        this.queue.clear();
                        this.actual.lazySet((Object) null);
                        g0Var.onError(th2);
                        return true;
                    } else if (!z11) {
                        return false;
                    } else {
                        this.actual.lazySet((Object) null);
                        g0Var.onComplete();
                        return true;
                    }
                } else if (!z11) {
                    return false;
                } else {
                    Throwable th3 = this.error;
                    this.actual.lazySet((Object) null);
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
        public void b() {
            if (getAndIncrement() == 0) {
                io.reactivex.internal.queue.a<T> aVar = this.queue;
                boolean z10 = this.delayError;
                g0 g0Var = this.actual.get();
                int i10 = 1;
                while (true) {
                    if (g0Var != null) {
                        while (true) {
                            boolean z11 = this.done;
                            T poll = aVar.poll();
                            boolean z12 = poll == null;
                            if (!a(z11, z12, g0Var, z10)) {
                                if (z12) {
                                    break;
                                }
                                g0Var.onNext(poll);
                            } else {
                                return;
                            }
                        }
                    }
                    i10 = addAndGet(-i10);
                    if (i10 != 0) {
                        if (g0Var == null) {
                            g0Var = this.actual.get();
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        public void c() {
            this.done = true;
            b();
        }

        public void d(Throwable th2) {
            this.error = th2;
            this.done = true;
            b();
        }

        public void dispose() {
            if (this.cancelled.compareAndSet(false, true) && getAndIncrement() == 0) {
                this.actual.lazySet((Object) null);
                this.parent.cancel(this.key);
            }
        }

        public void e(T t10) {
            this.queue.offer(t10);
            b();
        }

        public boolean isDisposed() {
            return this.cancelled.get();
        }

        public void subscribe(g0<? super T> g0Var) {
            if (this.once.compareAndSet(false, true)) {
                g0Var.onSubscribe(this);
                this.actual.lazySet(g0Var);
                if (this.cancelled.get()) {
                    this.actual.lazySet((Object) null);
                } else {
                    b();
                }
            } else {
                EmptyDisposable.error((Throwable) new IllegalStateException("Only one Observer allowed!"), (g0<?>) g0Var);
            }
        }
    }

    static final class a<K, T> extends b<K, T> {

        /* renamed from: b  reason: collision with root package name */
        final State<T, K> f89261b;

        protected a(K k10, State<T, K> state) {
            super(k10);
            this.f89261b = state;
        }

        public static <T, K> a<K, T> g(K k10, int i10, GroupByObserver<?, K, T> groupByObserver, boolean z10) {
            return new a<>(k10, new State(i10, groupByObserver, k10, z10));
        }

        public void onComplete() {
            this.f89261b.c();
        }

        public void onError(Throwable th2) {
            this.f89261b.d(th2);
        }

        public void onNext(T t10) {
            this.f89261b.e(t10);
        }

        /* access modifiers changed from: protected */
        public void subscribeActual(g0<? super T> g0Var) {
            this.f89261b.subscribe(g0Var);
        }
    }

    public ObservableGroupBy(e0<T> e0Var, o<? super T, ? extends K> oVar, o<? super T, ? extends V> oVar2, int i10, boolean z10) {
        super(e0Var);
        this.f89257b = oVar;
        this.f89258c = oVar2;
        this.f89259d = i10;
        this.f89260e = z10;
    }

    public void subscribeActual(g0<? super b<K, V>> g0Var) {
        this.f89489a.subscribe(new GroupByObserver(g0Var, this.f89257b, this.f89258c, this.f89259d, this.f89260e));
    }
}
