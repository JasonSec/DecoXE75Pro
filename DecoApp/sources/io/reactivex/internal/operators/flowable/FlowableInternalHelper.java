package io.reactivex.internal.operators.flowable;

import io.reactivex.h0;
import io.reactivex.internal.functions.Functions;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableInternalHelper {

    public enum RequestMax implements ol.g<q> {
        INSTANCE;

        public void accept(q qVar) throws Exception {
            qVar.request(Long.MAX_VALUE);
        }
    }

    static final class a<T> implements Callable<io.reactivex.flowables.a<T>> {

        /* renamed from: a  reason: collision with root package name */
        private final io.reactivex.j<T> f88299a;

        /* renamed from: b  reason: collision with root package name */
        private final int f88300b;

        a(io.reactivex.j<T> jVar, int i10) {
            this.f88299a = jVar;
            this.f88300b = i10;
        }

        /* renamed from: a */
        public io.reactivex.flowables.a<T> call() {
            return this.f88299a.h5(this.f88300b);
        }
    }

    static final class b<T> implements Callable<io.reactivex.flowables.a<T>> {

        /* renamed from: a  reason: collision with root package name */
        private final io.reactivex.j<T> f88301a;

        /* renamed from: b  reason: collision with root package name */
        private final int f88302b;

        /* renamed from: c  reason: collision with root package name */
        private final long f88303c;

        /* renamed from: d  reason: collision with root package name */
        private final TimeUnit f88304d;

        /* renamed from: e  reason: collision with root package name */
        private final h0 f88305e;

        b(io.reactivex.j<T> jVar, int i10, long j10, TimeUnit timeUnit, h0 h0Var) {
            this.f88301a = jVar;
            this.f88302b = i10;
            this.f88303c = j10;
            this.f88304d = timeUnit;
            this.f88305e = h0Var;
        }

        /* renamed from: a */
        public io.reactivex.flowables.a<T> call() {
            return this.f88301a.j5(this.f88302b, this.f88303c, this.f88304d, this.f88305e);
        }
    }

    static final class c<T, U> implements ol.o<T, org.reactivestreams.o<U>> {

        /* renamed from: a  reason: collision with root package name */
        private final ol.o<? super T, ? extends Iterable<? extends U>> f88306a;

        c(ol.o<? super T, ? extends Iterable<? extends U>> oVar) {
            this.f88306a = oVar;
        }

        /* renamed from: a */
        public org.reactivestreams.o<U> apply(T t10) throws Exception {
            return new FlowableFromIterable((Iterable) io.reactivex.internal.functions.a.g(this.f88306a.apply(t10), "The mapper returned a null Iterable"));
        }
    }

    static final class d<U, R, T> implements ol.o<U, R> {

        /* renamed from: a  reason: collision with root package name */
        private final ol.c<? super T, ? super U, ? extends R> f88307a;

        /* renamed from: b  reason: collision with root package name */
        private final T f88308b;

        d(ol.c<? super T, ? super U, ? extends R> cVar, T t10) {
            this.f88307a = cVar;
            this.f88308b = t10;
        }

        public R apply(U u10) throws Exception {
            return this.f88307a.apply(this.f88308b, u10);
        }
    }

    static final class e<T, R, U> implements ol.o<T, org.reactivestreams.o<R>> {

        /* renamed from: a  reason: collision with root package name */
        private final ol.c<? super T, ? super U, ? extends R> f88309a;

        /* renamed from: b  reason: collision with root package name */
        private final ol.o<? super T, ? extends org.reactivestreams.o<? extends U>> f88310b;

        e(ol.c<? super T, ? super U, ? extends R> cVar, ol.o<? super T, ? extends org.reactivestreams.o<? extends U>> oVar) {
            this.f88309a = cVar;
            this.f88310b = oVar;
        }

        /* renamed from: a */
        public org.reactivestreams.o<R> apply(T t10) throws Exception {
            return new q0((org.reactivestreams.o) io.reactivex.internal.functions.a.g(this.f88310b.apply(t10), "The mapper returned a null Publisher"), new d(this.f88309a, t10));
        }
    }

    static final class f<T, U> implements ol.o<T, org.reactivestreams.o<T>> {

        /* renamed from: a  reason: collision with root package name */
        final ol.o<? super T, ? extends org.reactivestreams.o<U>> f88311a;

        f(ol.o<? super T, ? extends org.reactivestreams.o<U>> oVar) {
            this.f88311a = oVar;
        }

        /* renamed from: a */
        public org.reactivestreams.o<T> apply(T t10) throws Exception {
            return new e1((org.reactivestreams.o) io.reactivex.internal.functions.a.g(this.f88311a.apply(t10), "The itemDelay returned a null Publisher"), 1).L3(Functions.n(t10)).B1(t10);
        }
    }

    static final class g<T> implements Callable<io.reactivex.flowables.a<T>> {

        /* renamed from: a  reason: collision with root package name */
        private final io.reactivex.j<T> f88312a;

        g(io.reactivex.j<T> jVar) {
            this.f88312a = jVar;
        }

        /* renamed from: a */
        public io.reactivex.flowables.a<T> call() {
            return this.f88312a.g5();
        }
    }

    static final class h<T, R> implements ol.o<io.reactivex.j<T>, org.reactivestreams.o<R>> {

        /* renamed from: a  reason: collision with root package name */
        private final ol.o<? super io.reactivex.j<T>, ? extends org.reactivestreams.o<R>> f88313a;

        /* renamed from: b  reason: collision with root package name */
        private final h0 f88314b;

        h(ol.o<? super io.reactivex.j<T>, ? extends org.reactivestreams.o<R>> oVar, h0 h0Var) {
            this.f88313a = oVar;
            this.f88314b = h0Var;
        }

        /* renamed from: a */
        public org.reactivestreams.o<R> apply(io.reactivex.j<T> jVar) throws Exception {
            return io.reactivex.j.Z2((org.reactivestreams.o) io.reactivex.internal.functions.a.g(this.f88313a.apply(jVar), "The selector returned a null Publisher")).m4(this.f88314b);
        }
    }

    static final class i<T, S> implements ol.c<S, io.reactivex.i<T>, S> {

        /* renamed from: a  reason: collision with root package name */
        final ol.b<S, io.reactivex.i<T>> f88315a;

        i(ol.b<S, io.reactivex.i<T>> bVar) {
            this.f88315a = bVar;
        }

        /* renamed from: a */
        public S apply(S s10, io.reactivex.i<T> iVar) throws Exception {
            this.f88315a.accept(s10, iVar);
            return s10;
        }
    }

    static final class j<T, S> implements ol.c<S, io.reactivex.i<T>, S> {

        /* renamed from: a  reason: collision with root package name */
        final ol.g<io.reactivex.i<T>> f88316a;

        j(ol.g<io.reactivex.i<T>> gVar) {
            this.f88316a = gVar;
        }

        /* renamed from: a */
        public S apply(S s10, io.reactivex.i<T> iVar) throws Exception {
            this.f88316a.accept(iVar);
            return s10;
        }
    }

    static final class k<T> implements ol.a {

        /* renamed from: a  reason: collision with root package name */
        final p<T> f88317a;

        k(p<T> pVar) {
            this.f88317a = pVar;
        }

        public void run() throws Exception {
            this.f88317a.onComplete();
        }
    }

    static final class l<T> implements ol.g<Throwable> {

        /* renamed from: a  reason: collision with root package name */
        final p<T> f88318a;

        l(p<T> pVar) {
            this.f88318a = pVar;
        }

        /* renamed from: a */
        public void accept(Throwable th2) throws Exception {
            this.f88318a.onError(th2);
        }
    }

    static final class m<T> implements ol.g<T> {

        /* renamed from: a  reason: collision with root package name */
        final p<T> f88319a;

        m(p<T> pVar) {
            this.f88319a = pVar;
        }

        public void accept(T t10) throws Exception {
            this.f88319a.onNext(t10);
        }
    }

    static final class n<T> implements Callable<io.reactivex.flowables.a<T>> {

        /* renamed from: a  reason: collision with root package name */
        private final io.reactivex.j<T> f88320a;

        /* renamed from: b  reason: collision with root package name */
        private final long f88321b;

        /* renamed from: c  reason: collision with root package name */
        private final TimeUnit f88322c;

        /* renamed from: d  reason: collision with root package name */
        private final h0 f88323d;

        n(io.reactivex.j<T> jVar, long j10, TimeUnit timeUnit, h0 h0Var) {
            this.f88320a = jVar;
            this.f88321b = j10;
            this.f88322c = timeUnit;
            this.f88323d = h0Var;
        }

        /* renamed from: a */
        public io.reactivex.flowables.a<T> call() {
            return this.f88320a.m5(this.f88321b, this.f88322c, this.f88323d);
        }
    }

    static final class o<T, R> implements ol.o<List<org.reactivestreams.o<? extends T>>, org.reactivestreams.o<? extends R>> {

        /* renamed from: a  reason: collision with root package name */
        private final ol.o<? super Object[], ? extends R> f88324a;

        o(ol.o<? super Object[], ? extends R> oVar) {
            this.f88324a = oVar;
        }

        /* renamed from: a */
        public org.reactivestreams.o<? extends R> apply(List<org.reactivestreams.o<? extends T>> list) {
            return io.reactivex.j.I8(list, this.f88324a, false, io.reactivex.j.Y());
        }
    }

    private FlowableInternalHelper() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> ol.o<T, org.reactivestreams.o<U>> a(ol.o<? super T, ? extends Iterable<? extends U>> oVar) {
        return new c(oVar);
    }

    public static <T, U, R> ol.o<T, org.reactivestreams.o<R>> b(ol.o<? super T, ? extends org.reactivestreams.o<? extends U>> oVar, ol.c<? super T, ? super U, ? extends R> cVar) {
        return new e(cVar, oVar);
    }

    public static <T, U> ol.o<T, org.reactivestreams.o<T>> c(ol.o<? super T, ? extends org.reactivestreams.o<U>> oVar) {
        return new f(oVar);
    }

    public static <T> Callable<io.reactivex.flowables.a<T>> d(io.reactivex.j<T> jVar) {
        return new g(jVar);
    }

    public static <T> Callable<io.reactivex.flowables.a<T>> e(io.reactivex.j<T> jVar, int i10) {
        return new a(jVar, i10);
    }

    public static <T> Callable<io.reactivex.flowables.a<T>> f(io.reactivex.j<T> jVar, int i10, long j10, TimeUnit timeUnit, h0 h0Var) {
        return new b(jVar, i10, j10, timeUnit, h0Var);
    }

    public static <T> Callable<io.reactivex.flowables.a<T>> g(io.reactivex.j<T> jVar, long j10, TimeUnit timeUnit, h0 h0Var) {
        return new n(jVar, j10, timeUnit, h0Var);
    }

    public static <T, R> ol.o<io.reactivex.j<T>, org.reactivestreams.o<R>> h(ol.o<? super io.reactivex.j<T>, ? extends org.reactivestreams.o<R>> oVar, h0 h0Var) {
        return new h(oVar, h0Var);
    }

    public static <T, S> ol.c<S, io.reactivex.i<T>, S> i(ol.b<S, io.reactivex.i<T>> bVar) {
        return new i(bVar);
    }

    public static <T, S> ol.c<S, io.reactivex.i<T>, S> j(ol.g<io.reactivex.i<T>> gVar) {
        return new j(gVar);
    }

    public static <T> ol.a k(p<T> pVar) {
        return new k(pVar);
    }

    public static <T> ol.g<Throwable> l(p<T> pVar) {
        return new l(pVar);
    }

    public static <T> ol.g<T> m(p<T> pVar) {
        return new m(pVar);
    }

    public static <T, R> ol.o<List<org.reactivestreams.o<? extends T>>, org.reactivestreams.o<? extends R>> n(ol.o<? super Object[], ? extends R> oVar) {
        return new o(oVar);
    }
}
