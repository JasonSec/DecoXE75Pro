package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.functions.Functions;
import io.reactivex.z;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

public final class ObservableInternalHelper {

    enum MapToInt implements ol.o<Object, Object> {
        INSTANCE;

        public Object apply(Object obj) throws Exception {
            return 0;
        }
    }

    static final class a<T> implements Callable<io.reactivex.observables.a<T>> {

        /* renamed from: a  reason: collision with root package name */
        private final z<T> f89270a;

        /* renamed from: b  reason: collision with root package name */
        private final int f89271b;

        a(z<T> zVar, int i10) {
            this.f89270a = zVar;
            this.f89271b = i10;
        }

        /* renamed from: a */
        public io.reactivex.observables.a<T> call() {
            return this.f89270a.replay(this.f89271b);
        }
    }

    static final class b<T> implements Callable<io.reactivex.observables.a<T>> {

        /* renamed from: a  reason: collision with root package name */
        private final z<T> f89272a;

        /* renamed from: b  reason: collision with root package name */
        private final int f89273b;

        /* renamed from: c  reason: collision with root package name */
        private final long f89274c;

        /* renamed from: d  reason: collision with root package name */
        private final TimeUnit f89275d;

        /* renamed from: e  reason: collision with root package name */
        private final h0 f89276e;

        b(z<T> zVar, int i10, long j10, TimeUnit timeUnit, h0 h0Var) {
            this.f89272a = zVar;
            this.f89273b = i10;
            this.f89274c = j10;
            this.f89275d = timeUnit;
            this.f89276e = h0Var;
        }

        /* renamed from: a */
        public io.reactivex.observables.a<T> call() {
            return this.f89272a.replay(this.f89273b, this.f89274c, this.f89275d, this.f89276e);
        }
    }

    static final class c<T, U> implements ol.o<T, e0<U>> {

        /* renamed from: a  reason: collision with root package name */
        private final ol.o<? super T, ? extends Iterable<? extends U>> f89277a;

        c(ol.o<? super T, ? extends Iterable<? extends U>> oVar) {
            this.f89277a = oVar;
        }

        /* renamed from: a */
        public e0<U> apply(T t10) throws Exception {
            return new m0((Iterable) io.reactivex.internal.functions.a.g(this.f89277a.apply(t10), "The mapper returned a null Iterable"));
        }
    }

    static final class d<U, R, T> implements ol.o<U, R> {

        /* renamed from: a  reason: collision with root package name */
        private final ol.c<? super T, ? super U, ? extends R> f89278a;

        /* renamed from: b  reason: collision with root package name */
        private final T f89279b;

        d(ol.c<? super T, ? super U, ? extends R> cVar, T t10) {
            this.f89278a = cVar;
            this.f89279b = t10;
        }

        public R apply(U u10) throws Exception {
            return this.f89278a.apply(this.f89279b, u10);
        }
    }

    static final class e<T, R, U> implements ol.o<T, e0<R>> {

        /* renamed from: a  reason: collision with root package name */
        private final ol.c<? super T, ? super U, ? extends R> f89280a;

        /* renamed from: b  reason: collision with root package name */
        private final ol.o<? super T, ? extends e0<? extends U>> f89281b;

        e(ol.c<? super T, ? super U, ? extends R> cVar, ol.o<? super T, ? extends e0<? extends U>> oVar) {
            this.f89280a = cVar;
            this.f89281b = oVar;
        }

        /* renamed from: a */
        public e0<R> apply(T t10) throws Exception {
            return new x0((e0) io.reactivex.internal.functions.a.g(this.f89281b.apply(t10), "The mapper returned a null ObservableSource"), new d(this.f89280a, t10));
        }
    }

    static final class f<T, U> implements ol.o<T, e0<T>> {

        /* renamed from: a  reason: collision with root package name */
        final ol.o<? super T, ? extends e0<U>> f89282a;

        f(ol.o<? super T, ? extends e0<U>> oVar) {
            this.f89282a = oVar;
        }

        /* renamed from: a */
        public e0<T> apply(T t10) throws Exception {
            return new q1((e0) io.reactivex.internal.functions.a.g(this.f89282a.apply(t10), "The itemDelay returned a null ObservableSource"), 1).map(Functions.n(t10)).defaultIfEmpty(t10);
        }
    }

    static final class g<T> implements ol.a {

        /* renamed from: a  reason: collision with root package name */
        final g0<T> f89283a;

        g(g0<T> g0Var) {
            this.f89283a = g0Var;
        }

        public void run() throws Exception {
            this.f89283a.onComplete();
        }
    }

    static final class h<T> implements ol.g<Throwable> {

        /* renamed from: a  reason: collision with root package name */
        final g0<T> f89284a;

        h(g0<T> g0Var) {
            this.f89284a = g0Var;
        }

        /* renamed from: a */
        public void accept(Throwable th2) throws Exception {
            this.f89284a.onError(th2);
        }
    }

    static final class i<T> implements ol.g<T> {

        /* renamed from: a  reason: collision with root package name */
        final g0<T> f89285a;

        i(g0<T> g0Var) {
            this.f89285a = g0Var;
        }

        public void accept(T t10) throws Exception {
            this.f89285a.onNext(t10);
        }
    }

    static final class j<T> implements Callable<io.reactivex.observables.a<T>> {

        /* renamed from: a  reason: collision with root package name */
        private final z<T> f89286a;

        j(z<T> zVar) {
            this.f89286a = zVar;
        }

        /* renamed from: a */
        public io.reactivex.observables.a<T> call() {
            return this.f89286a.replay();
        }
    }

    static final class k<T, R> implements ol.o<z<T>, e0<R>> {

        /* renamed from: a  reason: collision with root package name */
        private final ol.o<? super z<T>, ? extends e0<R>> f89287a;

        /* renamed from: b  reason: collision with root package name */
        private final h0 f89288b;

        k(ol.o<? super z<T>, ? extends e0<R>> oVar, h0 h0Var) {
            this.f89287a = oVar;
            this.f89288b = h0Var;
        }

        /* renamed from: a */
        public e0<R> apply(z<T> zVar) throws Exception {
            return z.wrap((e0) io.reactivex.internal.functions.a.g(this.f89287a.apply(zVar), "The selector returned a null ObservableSource")).observeOn(this.f89288b);
        }
    }

    static final class l<T, S> implements ol.c<S, io.reactivex.i<T>, S> {

        /* renamed from: a  reason: collision with root package name */
        final ol.b<S, io.reactivex.i<T>> f89289a;

        l(ol.b<S, io.reactivex.i<T>> bVar) {
            this.f89289a = bVar;
        }

        /* renamed from: a */
        public S apply(S s10, io.reactivex.i<T> iVar) throws Exception {
            this.f89289a.accept(s10, iVar);
            return s10;
        }
    }

    static final class m<T, S> implements ol.c<S, io.reactivex.i<T>, S> {

        /* renamed from: a  reason: collision with root package name */
        final ol.g<io.reactivex.i<T>> f89290a;

        m(ol.g<io.reactivex.i<T>> gVar) {
            this.f89290a = gVar;
        }

        /* renamed from: a */
        public S apply(S s10, io.reactivex.i<T> iVar) throws Exception {
            this.f89290a.accept(iVar);
            return s10;
        }
    }

    static final class n<T> implements Callable<io.reactivex.observables.a<T>> {

        /* renamed from: a  reason: collision with root package name */
        private final z<T> f89291a;

        /* renamed from: b  reason: collision with root package name */
        private final long f89292b;

        /* renamed from: c  reason: collision with root package name */
        private final TimeUnit f89293c;

        /* renamed from: d  reason: collision with root package name */
        private final h0 f89294d;

        n(z<T> zVar, long j10, TimeUnit timeUnit, h0 h0Var) {
            this.f89291a = zVar;
            this.f89292b = j10;
            this.f89293c = timeUnit;
            this.f89294d = h0Var;
        }

        /* renamed from: a */
        public io.reactivex.observables.a<T> call() {
            return this.f89291a.replay(this.f89292b, this.f89293c, this.f89294d);
        }
    }

    static final class o<T, R> implements ol.o<List<e0<? extends T>>, e0<? extends R>> {

        /* renamed from: a  reason: collision with root package name */
        private final ol.o<? super Object[], ? extends R> f89295a;

        o(ol.o<? super Object[], ? extends R> oVar) {
            this.f89295a = oVar;
        }

        /* renamed from: a */
        public e0<? extends R> apply(List<e0<? extends T>> list) {
            return z.zipIterable(list, this.f89295a, false, z.bufferSize());
        }
    }

    private ObservableInternalHelper() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> ol.o<T, e0<U>> a(ol.o<? super T, ? extends Iterable<? extends U>> oVar) {
        return new c(oVar);
    }

    public static <T, U, R> ol.o<T, e0<R>> b(ol.o<? super T, ? extends e0<? extends U>> oVar, ol.c<? super T, ? super U, ? extends R> cVar) {
        return new e(cVar, oVar);
    }

    public static <T, U> ol.o<T, e0<T>> c(ol.o<? super T, ? extends e0<U>> oVar) {
        return new f(oVar);
    }

    public static <T> ol.a d(g0<T> g0Var) {
        return new g(g0Var);
    }

    public static <T> ol.g<Throwable> e(g0<T> g0Var) {
        return new h(g0Var);
    }

    public static <T> ol.g<T> f(g0<T> g0Var) {
        return new i(g0Var);
    }

    public static <T> Callable<io.reactivex.observables.a<T>> g(z<T> zVar) {
        return new j(zVar);
    }

    public static <T> Callable<io.reactivex.observables.a<T>> h(z<T> zVar, int i10) {
        return new a(zVar, i10);
    }

    public static <T> Callable<io.reactivex.observables.a<T>> i(z<T> zVar, int i10, long j10, TimeUnit timeUnit, h0 h0Var) {
        return new b(zVar, i10, j10, timeUnit, h0Var);
    }

    public static <T> Callable<io.reactivex.observables.a<T>> j(z<T> zVar, long j10, TimeUnit timeUnit, h0 h0Var) {
        return new n(zVar, j10, timeUnit, h0Var);
    }

    public static <T, R> ol.o<z<T>, e0<R>> k(ol.o<? super z<T>, ? extends e0<R>> oVar, h0 h0Var) {
        return new k(oVar, h0Var);
    }

    public static <T, S> ol.c<S, io.reactivex.i<T>, S> l(ol.b<S, io.reactivex.i<T>> bVar) {
        return new l(bVar);
    }

    public static <T, S> ol.c<S, io.reactivex.i<T>, S> m(ol.g<io.reactivex.i<T>> gVar) {
        return new m(gVar);
    }

    public static <T, R> ol.o<List<e0<? extends T>>, e0<? extends R>> n(ol.o<? super Object[], ? extends R> oVar) {
        return new o(oVar);
    }
}
