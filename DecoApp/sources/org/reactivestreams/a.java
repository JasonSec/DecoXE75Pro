package org.reactivestreams;

import java.util.Objects;
import java.util.concurrent.Flow;

public final class a {

    /* renamed from: org.reactivestreams.a$a  reason: collision with other inner class name */
    static final class C0730a<T> implements Flow.Publisher<T> {

        /* renamed from: a  reason: collision with root package name */
        final o<? extends T> f103637a;

        public C0730a(o<? extends T> oVar) {
            this.f103637a = oVar;
        }

        public void subscribe(Flow.Subscriber<? super T> subscriber) {
            this.f103637a.subscribe(subscriber == null ? null : new g(subscriber));
        }
    }

    static final class b<T, U> implements Flow.Processor<T, U> {

        /* renamed from: a  reason: collision with root package name */
        final n<? super T, ? extends U> f103638a;

        public b(n<? super T, ? extends U> nVar) {
            this.f103638a = nVar;
        }

        public void onComplete() {
            this.f103638a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f103638a.onError(th2);
        }

        public void onNext(T t10) {
            this.f103638a.onNext(t10);
        }

        public void onSubscribe(Flow.Subscription subscription) {
            this.f103638a.onSubscribe(subscription == null ? null : new h(subscription));
        }

        public void subscribe(Flow.Subscriber<? super U> subscriber) {
            this.f103638a.subscribe(subscriber == null ? null : new g(subscriber));
        }
    }

    static final class c<T> implements Flow.Subscriber<T> {

        /* renamed from: a  reason: collision with root package name */
        final p<? super T> f103639a;

        public c(p<? super T> pVar) {
            this.f103639a = pVar;
        }

        public void onComplete() {
            this.f103639a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f103639a.onError(th2);
        }

        public void onNext(T t10) {
            this.f103639a.onNext(t10);
        }

        public void onSubscribe(Flow.Subscription subscription) {
            this.f103639a.onSubscribe(subscription == null ? null : new h(subscription));
        }
    }

    static final class d implements Flow.Subscription {

        /* renamed from: a  reason: collision with root package name */
        final q f103640a;

        public d(q qVar) {
            this.f103640a = qVar;
        }

        public void cancel() {
            this.f103640a.cancel();
        }

        public void request(long j10) {
            this.f103640a.request(j10);
        }
    }

    static final class e<T> implements o<T> {

        /* renamed from: a  reason: collision with root package name */
        final Flow.Publisher<? extends T> f103641a;

        public e(Flow.Publisher<? extends T> publisher) {
            this.f103641a = publisher;
        }

        public void subscribe(p<? super T> pVar) {
            this.f103641a.subscribe(pVar == null ? null : new c(pVar));
        }
    }

    static final class f<T, U> implements n<T, U> {

        /* renamed from: a  reason: collision with root package name */
        final Flow.Processor<? super T, ? extends U> f103642a;

        public f(Flow.Processor<? super T, ? extends U> processor) {
            this.f103642a = processor;
        }

        public void onComplete() {
            this.f103642a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f103642a.onError(th2);
        }

        public void onNext(T t10) {
            this.f103642a.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            this.f103642a.onSubscribe(qVar == null ? null : new d(qVar));
        }

        public void subscribe(p<? super U> pVar) {
            this.f103642a.subscribe(pVar == null ? null : new c(pVar));
        }
    }

    static final class g<T> implements p<T> {

        /* renamed from: a  reason: collision with root package name */
        final Flow.Subscriber<? super T> f103643a;

        public g(Flow.Subscriber<? super T> subscriber) {
            this.f103643a = subscriber;
        }

        public void onComplete() {
            this.f103643a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f103643a.onError(th2);
        }

        public void onNext(T t10) {
            this.f103643a.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            this.f103643a.onSubscribe(qVar == null ? null : new d(qVar));
        }
    }

    static final class h implements q {

        /* renamed from: a  reason: collision with root package name */
        final Flow.Subscription f103644a;

        public h(Flow.Subscription subscription) {
            this.f103644a = subscription;
        }

        public void cancel() {
            this.f103644a.cancel();
        }

        public void request(long j10) {
            this.f103644a.request(j10);
        }
    }

    private a() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> Flow.Processor<T, U> a(n<? super T, ? extends U> nVar) {
        Objects.requireNonNull(nVar, "reactiveStreamsProcessor");
        return nVar instanceof f ? ((f) nVar).f103642a : nVar instanceof Flow.Processor ? (Flow.Processor) nVar : new b<>(nVar);
    }

    public static <T> Flow.Publisher<T> b(o<? extends T> oVar) {
        Objects.requireNonNull(oVar, "reactiveStreamsPublisher");
        return oVar instanceof e ? ((e) oVar).f103641a : oVar instanceof Flow.Publisher ? (Flow.Publisher) oVar : new C0730a<>(oVar);
    }

    public static <T> Flow.Subscriber<T> c(p<T> pVar) {
        Objects.requireNonNull(pVar, "reactiveStreamsSubscriber");
        return pVar instanceof g ? ((g) pVar).f103643a : pVar instanceof Flow.Subscriber ? (Flow.Subscriber) pVar : new c<>(pVar);
    }

    public static <T, U> n<T, U> d(Flow.Processor<? super T, ? extends U> processor) {
        Objects.requireNonNull(processor, "flowProcessor");
        return processor instanceof b ? ((b) processor).f103638a : processor instanceof n ? (n) processor : new f(processor);
    }

    public static <T> o<T> e(Flow.Publisher<? extends T> publisher) {
        Objects.requireNonNull(publisher, "flowPublisher");
        return publisher instanceof C0730a ? ((C0730a) publisher).f103637a : publisher instanceof o ? (o) publisher : new e(publisher);
    }

    public static <T> p<T> f(Flow.Subscriber<T> subscriber) {
        Objects.requireNonNull(subscriber, "flowSubscriber");
        return subscriber instanceof c ? ((c) subscriber).f103639a : subscriber instanceof p ? (p) subscriber : new g(subscriber);
    }
}
