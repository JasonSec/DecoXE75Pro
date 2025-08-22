package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.processors.UnicastProcessor;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ol.c;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends a<TLeft, R> {

    /* renamed from: c  reason: collision with root package name */
    final o<? extends TRight> f88291c;

    /* renamed from: d  reason: collision with root package name */
    final ol.o<? super TLeft, ? extends o<TLeftEnd>> f88292d;

    /* renamed from: e  reason: collision with root package name */
    final ol.o<? super TRight, ? extends o<TRightEnd>> f88293e;

    /* renamed from: f  reason: collision with root package name */
    final c<? super TLeft, ? super j<TRight>, ? extends R> f88294f;

    static final class GroupJoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements q, a {

        /* renamed from: a  reason: collision with root package name */
        static final Integer f88295a = 1;

        /* renamed from: b  reason: collision with root package name */
        static final Integer f88296b = 2;

        /* renamed from: c  reason: collision with root package name */
        static final Integer f88297c = 3;

        /* renamed from: d  reason: collision with root package name */
        static final Integer f88298d = 4;
        private static final long serialVersionUID = -6071216598687999801L;
        final AtomicInteger active;
        volatile boolean cancelled;
        final io.reactivex.disposables.a disposables = new io.reactivex.disposables.a();
        final p<? super R> downstream;
        final AtomicReference<Throwable> error = new AtomicReference<>();
        final ol.o<? super TLeft, ? extends o<TLeftEnd>> leftEnd;
        int leftIndex;
        final Map<Integer, UnicastProcessor<TRight>> lefts = new LinkedHashMap();
        final io.reactivex.internal.queue.a<Object> queue = new io.reactivex.internal.queue.a<>(j.Y());
        final AtomicLong requested = new AtomicLong();
        final c<? super TLeft, ? super j<TRight>, ? extends R> resultSelector;
        final ol.o<? super TRight, ? extends o<TRightEnd>> rightEnd;
        int rightIndex;
        final Map<Integer, TRight> rights = new LinkedHashMap();

        GroupJoinSubscription(p<? super R> pVar, ol.o<? super TLeft, ? extends o<TLeftEnd>> oVar, ol.o<? super TRight, ? extends o<TRightEnd>> oVar2, c<? super TLeft, ? super j<TRight>, ? extends R> cVar) {
            this.downstream = pVar;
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
                this.queue.offer(z10 ? f88295a : f88296b, obj);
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

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                f();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        public void d(boolean z10, LeftRightEndSubscriber leftRightEndSubscriber) {
            synchronized (this) {
                this.queue.offer(z10 ? f88297c : f88298d, leftRightEndSubscriber);
            }
            g();
        }

        public void e(LeftRightSubscriber leftRightSubscriber) {
            this.disposables.c(leftRightSubscriber);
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
                p<? super R> pVar = this.downstream;
                int i10 = 1;
                while (!this.cancelled) {
                    if (this.error.get() != null) {
                        aVar.clear();
                        f();
                        h(pVar);
                        return;
                    }
                    boolean z10 = this.active.get() == 0;
                    Integer num = (Integer) aVar.poll();
                    boolean z11 = num == null;
                    if (z10 && z11) {
                        for (UnicastProcessor<TRight> onComplete : this.lefts.values()) {
                            onComplete.onComplete();
                        }
                        this.lefts.clear();
                        this.rights.clear();
                        this.disposables.dispose();
                        pVar.onComplete();
                        return;
                    } else if (z11) {
                        i10 = addAndGet(-i10);
                        if (i10 == 0) {
                            return;
                        }
                    } else {
                        Object poll = aVar.poll();
                        if (num == f88295a) {
                            UnicastProcessor T8 = UnicastProcessor.T8();
                            int i11 = this.leftIndex;
                            this.leftIndex = i11 + 1;
                            this.lefts.put(Integer.valueOf(i11), T8);
                            try {
                                o oVar = (o) io.reactivex.internal.functions.a.g(this.leftEnd.apply(poll), "The leftEnd returned a null Publisher");
                                LeftRightEndSubscriber leftRightEndSubscriber = new LeftRightEndSubscriber(this, true, i11);
                                this.disposables.b(leftRightEndSubscriber);
                                oVar.subscribe(leftRightEndSubscriber);
                                if (this.error.get() != null) {
                                    aVar.clear();
                                    f();
                                    h(pVar);
                                    return;
                                }
                                try {
                                    Object g10 = io.reactivex.internal.functions.a.g(this.resultSelector.apply(poll, T8), "The resultSelector returned a null value");
                                    if (this.requested.get() != 0) {
                                        pVar.onNext(g10);
                                        b.e(this.requested, 1);
                                        for (TRight onNext : this.rights.values()) {
                                            T8.onNext(onNext);
                                        }
                                    } else {
                                        i(new MissingBackpressureException("Could not emit value due to lack of requests"), pVar, aVar);
                                        return;
                                    }
                                } catch (Throwable th2) {
                                    i(th2, pVar, aVar);
                                    return;
                                }
                            } catch (Throwable th3) {
                                i(th3, pVar, aVar);
                                return;
                            }
                        } else if (num == f88296b) {
                            int i12 = this.rightIndex;
                            this.rightIndex = i12 + 1;
                            this.rights.put(Integer.valueOf(i12), poll);
                            try {
                                o oVar2 = (o) io.reactivex.internal.functions.a.g(this.rightEnd.apply(poll), "The rightEnd returned a null Publisher");
                                LeftRightEndSubscriber leftRightEndSubscriber2 = new LeftRightEndSubscriber(this, false, i12);
                                this.disposables.b(leftRightEndSubscriber2);
                                oVar2.subscribe(leftRightEndSubscriber2);
                                if (this.error.get() != null) {
                                    aVar.clear();
                                    f();
                                    h(pVar);
                                    return;
                                }
                                for (UnicastProcessor<TRight> onNext2 : this.lefts.values()) {
                                    onNext2.onNext(poll);
                                }
                            } catch (Throwable th4) {
                                i(th4, pVar, aVar);
                                return;
                            }
                        } else if (num == f88297c) {
                            LeftRightEndSubscriber leftRightEndSubscriber3 = (LeftRightEndSubscriber) poll;
                            UnicastProcessor remove = this.lefts.remove(Integer.valueOf(leftRightEndSubscriber3.index));
                            this.disposables.a(leftRightEndSubscriber3);
                            if (remove != null) {
                                remove.onComplete();
                            }
                        } else if (num == f88298d) {
                            LeftRightEndSubscriber leftRightEndSubscriber4 = (LeftRightEndSubscriber) poll;
                            this.rights.remove(Integer.valueOf(leftRightEndSubscriber4.index));
                            this.disposables.a(leftRightEndSubscriber4);
                        }
                    }
                }
                aVar.clear();
            }
        }

        /* access modifiers changed from: package-private */
        public void h(p<?> pVar) {
            Throwable c10 = ExceptionHelper.c(this.error);
            for (UnicastProcessor<TRight> onError : this.lefts.values()) {
                onError.onError(c10);
            }
            this.lefts.clear();
            this.rights.clear();
            pVar.onError(c10);
        }

        /* access modifiers changed from: package-private */
        public void i(Throwable th2, p<?> pVar, pl.o<?> oVar) {
            io.reactivex.exceptions.a.b(th2);
            ExceptionHelper.a(this.error, th2);
            oVar.clear();
            f();
            h(pVar);
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.a(this.requested, j10);
            }
        }
    }

    static final class LeftRightEndSubscriber extends AtomicReference<q> implements io.reactivex.o<Object>, io.reactivex.disposables.b {
        private static final long serialVersionUID = 1883890389173668373L;
        final int index;
        final boolean isLeft;
        final a parent;

        LeftRightEndSubscriber(a aVar, boolean z10, int i10) {
            this.parent = aVar;
            this.isLeft = z10;
            this.index = i10;
        }

        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        public boolean isDisposed() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            this.parent.d(this.isLeft, this);
        }

        public void onError(Throwable th2) {
            this.parent.c(th2);
        }

        public void onNext(Object obj) {
            if (SubscriptionHelper.cancel(this)) {
                this.parent.d(this.isLeft, this);
            }
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.setOnce(this, qVar, Long.MAX_VALUE);
        }
    }

    static final class LeftRightSubscriber extends AtomicReference<q> implements io.reactivex.o<Object>, io.reactivex.disposables.b {
        private static final long serialVersionUID = 1883890389173668373L;
        final boolean isLeft;
        final a parent;

        LeftRightSubscriber(a aVar, boolean z10) {
            this.parent = aVar;
            this.isLeft = z10;
        }

        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        public boolean isDisposed() {
            return get() == SubscriptionHelper.CANCELLED;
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

        public void onSubscribe(q qVar) {
            SubscriptionHelper.setOnce(this, qVar, Long.MAX_VALUE);
        }
    }

    interface a {
        void a(Throwable th2);

        void b(boolean z10, Object obj);

        void c(Throwable th2);

        void d(boolean z10, LeftRightEndSubscriber leftRightEndSubscriber);

        void e(LeftRightSubscriber leftRightSubscriber);
    }

    public FlowableGroupJoin(j<TLeft> jVar, o<? extends TRight> oVar, ol.o<? super TLeft, ? extends o<TLeftEnd>> oVar2, ol.o<? super TRight, ? extends o<TRightEnd>> oVar3, c<? super TLeft, ? super j<TRight>, ? extends R> cVar) {
        super(jVar);
        this.f88291c = oVar;
        this.f88292d = oVar2;
        this.f88293e = oVar3;
        this.f88294f = cVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        GroupJoinSubscription groupJoinSubscription = new GroupJoinSubscription(pVar, this.f88292d, this.f88293e, this.f88294f);
        pVar.onSubscribe(groupJoinSubscription);
        LeftRightSubscriber leftRightSubscriber = new LeftRightSubscriber(groupJoinSubscription, true);
        groupJoinSubscription.disposables.b(leftRightSubscriber);
        LeftRightSubscriber leftRightSubscriber2 = new LeftRightSubscriber(groupJoinSubscription, false);
        groupJoinSubscription.disposables.b(leftRightSubscriber2);
        this.f88548b.k6(leftRightSubscriber);
        this.f88291c.subscribe(leftRightSubscriber2);
    }
}
