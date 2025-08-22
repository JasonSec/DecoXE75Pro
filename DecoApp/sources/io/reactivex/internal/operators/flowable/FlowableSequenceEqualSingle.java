package io.reactivex.internal.operators.flowable;

import io.reactivex.i0;
import io.reactivex.internal.operators.flowable.FlowableSequenceEqual;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.j;
import io.reactivex.l0;
import io.reactivex.plugins.a;
import java.util.concurrent.atomic.AtomicInteger;
import ol.d;
import org.reactivestreams.o;
import pl.b;

public final class FlowableSequenceEqualSingle<T> extends i0<Boolean> implements b<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    final o<? extends T> f88461a;

    /* renamed from: b  reason: collision with root package name */
    final o<? extends T> f88462b;

    /* renamed from: c  reason: collision with root package name */
    final d<? super T, ? super T> f88463c;

    /* renamed from: d  reason: collision with root package name */
    final int f88464d;

    static final class EqualCoordinator<T> extends AtomicInteger implements io.reactivex.disposables.b, FlowableSequenceEqual.a {
        private static final long serialVersionUID = -6178010334400373240L;
        final d<? super T, ? super T> comparer;
        final l0<? super Boolean> downstream;
        final AtomicThrowable error = new AtomicThrowable();
        final FlowableSequenceEqual.EqualSubscriber<T> first;
        final FlowableSequenceEqual.EqualSubscriber<T> second;

        /* renamed from: v1  reason: collision with root package name */
        T f88465v1;

        /* renamed from: v2  reason: collision with root package name */
        T f88466v2;

        EqualCoordinator(l0<? super Boolean> l0Var, int i10, d<? super T, ? super T> dVar) {
            this.downstream = l0Var;
            this.comparer = dVar;
            this.first = new FlowableSequenceEqual.EqualSubscriber<>(this, i10);
            this.second = new FlowableSequenceEqual.EqualSubscriber<>(this, i10);
        }

        public void a(Throwable th2) {
            if (this.error.addThrowable(th2)) {
                drain();
            } else {
                a.Y(th2);
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.first.a();
            this.first.b();
            this.second.a();
            this.second.b();
        }

        /* access modifiers changed from: package-private */
        public void c(o<? extends T> oVar, o<? extends T> oVar2) {
            oVar.subscribe(this.first);
            oVar2.subscribe(this.second);
        }

        public void dispose() {
            this.first.a();
            this.second.a();
            if (getAndIncrement() == 0) {
                this.first.b();
                this.second.b();
            }
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                int i10 = 1;
                do {
                    pl.o<T> oVar = this.first.queue;
                    pl.o<T> oVar2 = this.second.queue;
                    if (oVar != null && oVar2 != null) {
                        while (!isDisposed()) {
                            if (((Throwable) this.error.get()) != null) {
                                b();
                                this.downstream.onError(this.error.terminate());
                                return;
                            }
                            boolean z10 = this.first.done;
                            T t10 = this.f88465v1;
                            if (t10 == null) {
                                try {
                                    t10 = oVar.poll();
                                    this.f88465v1 = t10;
                                } catch (Throwable th2) {
                                    io.reactivex.exceptions.a.b(th2);
                                    b();
                                    this.error.addThrowable(th2);
                                    this.downstream.onError(this.error.terminate());
                                    return;
                                }
                            }
                            boolean z11 = false;
                            boolean z12 = t10 == null;
                            boolean z13 = this.second.done;
                            T t11 = this.f88466v2;
                            if (t11 == null) {
                                try {
                                    t11 = oVar2.poll();
                                    this.f88466v2 = t11;
                                } catch (Throwable th3) {
                                    io.reactivex.exceptions.a.b(th3);
                                    b();
                                    this.error.addThrowable(th3);
                                    this.downstream.onError(this.error.terminate());
                                    return;
                                }
                            }
                            if (t11 == null) {
                                z11 = true;
                            }
                            if (z10 && z13 && z12 && z11) {
                                this.downstream.onSuccess(Boolean.TRUE);
                                return;
                            } else if (z10 && z13 && z12 != z11) {
                                b();
                                this.downstream.onSuccess(Boolean.FALSE);
                                return;
                            } else if (!z12 && !z11) {
                                try {
                                    if (!this.comparer.a(t10, t11)) {
                                        b();
                                        this.downstream.onSuccess(Boolean.FALSE);
                                        return;
                                    }
                                    this.f88465v1 = null;
                                    this.f88466v2 = null;
                                    this.first.c();
                                    this.second.c();
                                } catch (Throwable th4) {
                                    io.reactivex.exceptions.a.b(th4);
                                    b();
                                    this.error.addThrowable(th4);
                                    this.downstream.onError(this.error.terminate());
                                    return;
                                }
                            }
                        }
                        this.first.b();
                        this.second.b();
                        return;
                    } else if (isDisposed()) {
                        this.first.b();
                        this.second.b();
                        return;
                    } else if (((Throwable) this.error.get()) != null) {
                        b();
                        this.downstream.onError(this.error.terminate());
                        return;
                    }
                    i10 = addAndGet(-i10);
                } while (i10 != 0);
            }
        }

        public boolean isDisposed() {
            return this.first.get() == SubscriptionHelper.CANCELLED;
        }
    }

    public FlowableSequenceEqualSingle(o<? extends T> oVar, o<? extends T> oVar2, d<? super T, ? super T> dVar, int i10) {
        this.f88461a = oVar;
        this.f88462b = oVar2;
        this.f88463c = dVar;
        this.f88464d = i10;
    }

    public void b1(l0<? super Boolean> l0Var) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(l0Var, this.f88464d, this.f88463c);
        l0Var.onSubscribe(equalCoordinator);
        equalCoordinator.c(this.f88461a, this.f88462b);
    }

    public j<Boolean> h() {
        return a.P(new FlowableSequenceEqual(this.f88461a, this.f88462b, this.f88463c, this.f88464d));
    }
}
