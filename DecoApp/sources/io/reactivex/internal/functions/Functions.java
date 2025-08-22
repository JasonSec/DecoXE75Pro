package io.reactivex.internal.functions;

import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public final class Functions {

    /* renamed from: a  reason: collision with root package name */
    static final ol.o<Object, Object> f87959a = new w();

    /* renamed from: b  reason: collision with root package name */
    public static final Runnable f87960b = new r();

    /* renamed from: c  reason: collision with root package name */
    public static final ol.a f87961c = new o();

    /* renamed from: d  reason: collision with root package name */
    static final ol.g<Object> f87962d = new p();

    /* renamed from: e  reason: collision with root package name */
    public static final ol.g<Throwable> f87963e = new t();

    /* renamed from: f  reason: collision with root package name */
    public static final ol.g<Throwable> f87964f = new f0();

    /* renamed from: g  reason: collision with root package name */
    public static final ol.q f87965g = new q();

    /* renamed from: h  reason: collision with root package name */
    static final ol.r<Object> f87966h = new k0();

    /* renamed from: i  reason: collision with root package name */
    static final ol.r<Object> f87967i = new u();

    /* renamed from: j  reason: collision with root package name */
    static final Callable<Object> f87968j = new e0();

    /* renamed from: k  reason: collision with root package name */
    static final Comparator<Object> f87969k = new a0();

    /* renamed from: l  reason: collision with root package name */
    public static final ol.g<org.reactivestreams.q> f87970l = new z();

    enum HashSetCallable implements Callable<Set<Object>> {
        INSTANCE;

        public Set<Object> call() throws Exception {
            return new HashSet();
        }
    }

    enum NaturalComparator implements Comparator<Object> {
        INSTANCE;

        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    static final class a<T> implements ol.g<T> {

        /* renamed from: a  reason: collision with root package name */
        final ol.a f87971a;

        a(ol.a aVar) {
            this.f87971a = aVar;
        }

        public void accept(T t10) throws Exception {
            this.f87971a.run();
        }
    }

    static final class a0 implements Comparator<Object> {
        a0() {
        }

        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    static final class b<T1, T2, R> implements ol.o<Object[], R> {

        /* renamed from: a  reason: collision with root package name */
        final ol.c<? super T1, ? super T2, ? extends R> f87972a;

        b(ol.c<? super T1, ? super T2, ? extends R> cVar) {
            this.f87972a = cVar;
        }

        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 2) {
                return this.f87972a.apply(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }
    }

    static final class b0<T> implements ol.a {

        /* renamed from: a  reason: collision with root package name */
        final ol.g<? super io.reactivex.y<T>> f87973a;

        b0(ol.g<? super io.reactivex.y<T>> gVar) {
            this.f87973a = gVar;
        }

        public void run() throws Exception {
            this.f87973a.accept(io.reactivex.y.a());
        }
    }

    static final class c<T1, T2, T3, R> implements ol.o<Object[], R> {

        /* renamed from: a  reason: collision with root package name */
        final ol.h<T1, T2, T3, R> f87974a;

        c(ol.h<T1, T2, T3, R> hVar) {
            this.f87974a = hVar;
        }

        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 3) {
                return this.f87974a.a(objArr[0], objArr[1], objArr[2]);
            }
            throw new IllegalArgumentException("Array of size 3 expected but got " + objArr.length);
        }
    }

    static final class c0<T> implements ol.g<Throwable> {

        /* renamed from: a  reason: collision with root package name */
        final ol.g<? super io.reactivex.y<T>> f87975a;

        c0(ol.g<? super io.reactivex.y<T>> gVar) {
            this.f87975a = gVar;
        }

        /* renamed from: a */
        public void accept(Throwable th2) throws Exception {
            this.f87975a.accept(io.reactivex.y.b(th2));
        }
    }

    static final class d<T1, T2, T3, T4, R> implements ol.o<Object[], R> {

        /* renamed from: a  reason: collision with root package name */
        final ol.i<T1, T2, T3, T4, R> f87976a;

        d(ol.i<T1, T2, T3, T4, R> iVar) {
            this.f87976a = iVar;
        }

        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 4) {
                return this.f87976a.a(objArr[0], objArr[1], objArr[2], objArr[3]);
            }
            throw new IllegalArgumentException("Array of size 4 expected but got " + objArr.length);
        }
    }

    static final class d0<T> implements ol.g<T> {

        /* renamed from: a  reason: collision with root package name */
        final ol.g<? super io.reactivex.y<T>> f87977a;

        d0(ol.g<? super io.reactivex.y<T>> gVar) {
            this.f87977a = gVar;
        }

        public void accept(T t10) throws Exception {
            this.f87977a.accept(io.reactivex.y.c(t10));
        }
    }

    static final class e<T1, T2, T3, T4, T5, R> implements ol.o<Object[], R> {

        /* renamed from: a  reason: collision with root package name */
        private final ol.j<T1, T2, T3, T4, T5, R> f87978a;

        e(ol.j<T1, T2, T3, T4, T5, R> jVar) {
            this.f87978a = jVar;
        }

        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 5) {
                return this.f87978a.a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            }
            throw new IllegalArgumentException("Array of size 5 expected but got " + objArr.length);
        }
    }

    static final class e0 implements Callable<Object> {
        e0() {
        }

        public Object call() {
            return null;
        }
    }

    static final class f<T1, T2, T3, T4, T5, T6, R> implements ol.o<Object[], R> {

        /* renamed from: a  reason: collision with root package name */
        final ol.k<T1, T2, T3, T4, T5, T6, R> f87979a;

        f(ol.k<T1, T2, T3, T4, T5, T6, R> kVar) {
            this.f87979a = kVar;
        }

        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 6) {
                return this.f87979a.a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
            }
            throw new IllegalArgumentException("Array of size 6 expected but got " + objArr.length);
        }
    }

    static final class f0 implements ol.g<Throwable> {
        f0() {
        }

        /* renamed from: a */
        public void accept(Throwable th2) {
            io.reactivex.plugins.a.Y(new OnErrorNotImplementedException(th2));
        }
    }

    static final class g<T1, T2, T3, T4, T5, T6, T7, R> implements ol.o<Object[], R> {

        /* renamed from: a  reason: collision with root package name */
        final ol.l<T1, T2, T3, T4, T5, T6, T7, R> f87980a;

        g(ol.l<T1, T2, T3, T4, T5, T6, T7, R> lVar) {
            this.f87980a = lVar;
        }

        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 7) {
                return this.f87980a.a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6]);
            }
            throw new IllegalArgumentException("Array of size 7 expected but got " + objArr.length);
        }
    }

    static final class g0<T> implements ol.o<T, io.reactivex.schedulers.d<T>> {

        /* renamed from: a  reason: collision with root package name */
        final TimeUnit f87981a;

        /* renamed from: b  reason: collision with root package name */
        final io.reactivex.h0 f87982b;

        g0(TimeUnit timeUnit, io.reactivex.h0 h0Var) {
            this.f87981a = timeUnit;
            this.f87982b = h0Var;
        }

        /* renamed from: a */
        public io.reactivex.schedulers.d<T> apply(T t10) throws Exception {
            return new io.reactivex.schedulers.d<>(t10, this.f87982b.now(this.f87981a), this.f87981a);
        }
    }

    static final class h<T1, T2, T3, T4, T5, T6, T7, T8, R> implements ol.o<Object[], R> {

        /* renamed from: a  reason: collision with root package name */
        final ol.m<T1, T2, T3, T4, T5, T6, T7, T8, R> f87983a;

        h(ol.m<T1, T2, T3, T4, T5, T6, T7, T8, R> mVar) {
            this.f87983a = mVar;
        }

        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 8) {
                return this.f87983a.a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7]);
            }
            throw new IllegalArgumentException("Array of size 8 expected but got " + objArr.length);
        }
    }

    static final class h0<K, T> implements ol.b<Map<K, T>, T> {

        /* renamed from: a  reason: collision with root package name */
        private final ol.o<? super T, ? extends K> f87984a;

        h0(ol.o<? super T, ? extends K> oVar) {
            this.f87984a = oVar;
        }

        /* renamed from: a */
        public void accept(Map<K, T> map, T t10) throws Exception {
            map.put(this.f87984a.apply(t10), t10);
        }
    }

    static final class i<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> implements ol.o<Object[], R> {

        /* renamed from: a  reason: collision with root package name */
        final ol.n<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> f87985a;

        i(ol.n<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> nVar) {
            this.f87985a = nVar;
        }

        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 9) {
                return this.f87985a.a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7], objArr[8]);
            }
            throw new IllegalArgumentException("Array of size 9 expected but got " + objArr.length);
        }
    }

    static final class i0<K, V, T> implements ol.b<Map<K, V>, T> {

        /* renamed from: a  reason: collision with root package name */
        private final ol.o<? super T, ? extends V> f87986a;

        /* renamed from: b  reason: collision with root package name */
        private final ol.o<? super T, ? extends K> f87987b;

        i0(ol.o<? super T, ? extends V> oVar, ol.o<? super T, ? extends K> oVar2) {
            this.f87986a = oVar;
            this.f87987b = oVar2;
        }

        /* renamed from: a */
        public void accept(Map<K, V> map, T t10) throws Exception {
            map.put(this.f87987b.apply(t10), this.f87986a.apply(t10));
        }
    }

    static final class j<T> implements Callable<List<T>> {

        /* renamed from: a  reason: collision with root package name */
        final int f87988a;

        j(int i10) {
            this.f87988a = i10;
        }

        public List<T> call() throws Exception {
            return new ArrayList(this.f87988a);
        }
    }

    static final class j0<K, V, T> implements ol.b<Map<K, Collection<V>>, T> {

        /* renamed from: a  reason: collision with root package name */
        private final ol.o<? super K, ? extends Collection<? super V>> f87989a;

        /* renamed from: b  reason: collision with root package name */
        private final ol.o<? super T, ? extends V> f87990b;

        /* renamed from: c  reason: collision with root package name */
        private final ol.o<? super T, ? extends K> f87991c;

        j0(ol.o<? super K, ? extends Collection<? super V>> oVar, ol.o<? super T, ? extends V> oVar2, ol.o<? super T, ? extends K> oVar3) {
            this.f87989a = oVar;
            this.f87990b = oVar2;
            this.f87991c = oVar3;
        }

        /* renamed from: a */
        public void accept(Map<K, Collection<V>> map, T t10) throws Exception {
            Object apply = this.f87991c.apply(t10);
            Collection collection = map.get(apply);
            if (collection == null) {
                collection = (Collection) this.f87989a.apply(apply);
                map.put(apply, collection);
            }
            collection.add(this.f87990b.apply(t10));
        }
    }

    static final class k<T> implements ol.r<T> {

        /* renamed from: a  reason: collision with root package name */
        final ol.e f87992a;

        k(ol.e eVar) {
            this.f87992a = eVar;
        }

        public boolean test(T t10) throws Exception {
            return !this.f87992a.a();
        }
    }

    static final class k0 implements ol.r<Object> {
        k0() {
        }

        public boolean test(Object obj) {
            return true;
        }
    }

    public static class l implements ol.g<org.reactivestreams.q> {

        /* renamed from: a  reason: collision with root package name */
        final int f87993a;

        l(int i10) {
            this.f87993a = i10;
        }

        /* renamed from: a */
        public void accept(org.reactivestreams.q qVar) throws Exception {
            qVar.request((long) this.f87993a);
        }
    }

    static final class m<T, U> implements ol.o<T, U> {

        /* renamed from: a  reason: collision with root package name */
        final Class<U> f87994a;

        m(Class<U> cls) {
            this.f87994a = cls;
        }

        public U apply(T t10) throws Exception {
            return this.f87994a.cast(t10);
        }
    }

    static final class n<T, U> implements ol.r<T> {

        /* renamed from: a  reason: collision with root package name */
        final Class<U> f87995a;

        n(Class<U> cls) {
            this.f87995a = cls;
        }

        public boolean test(T t10) throws Exception {
            return this.f87995a.isInstance(t10);
        }
    }

    static final class o implements ol.a {
        o() {
        }

        public void run() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    static final class p implements ol.g<Object> {
        p() {
        }

        public void accept(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    static final class q implements ol.q {
        q() {
        }

        public void a(long j10) {
        }
    }

    static final class r implements Runnable {
        r() {
        }

        public void run() {
        }

        public String toString() {
            return "EmptyRunnable";
        }
    }

    static final class s<T> implements ol.r<T> {

        /* renamed from: a  reason: collision with root package name */
        final T f87996a;

        s(T t10) {
            this.f87996a = t10;
        }

        public boolean test(T t10) throws Exception {
            return a.c(t10, this.f87996a);
        }
    }

    static final class t implements ol.g<Throwable> {
        t() {
        }

        /* renamed from: a */
        public void accept(Throwable th2) {
            io.reactivex.plugins.a.Y(th2);
        }
    }

    static final class u implements ol.r<Object> {
        u() {
        }

        public boolean test(Object obj) {
            return false;
        }
    }

    static final class v implements ol.a {

        /* renamed from: a  reason: collision with root package name */
        final Future<?> f87997a;

        v(Future<?> future) {
            this.f87997a = future;
        }

        public void run() throws Exception {
            this.f87997a.get();
        }
    }

    static final class w implements ol.o<Object, Object> {
        w() {
        }

        public Object apply(Object obj) {
            return obj;
        }

        public String toString() {
            return "IdentityFunction";
        }
    }

    static final class x<T, U> implements Callable<U>, ol.o<T, U> {

        /* renamed from: a  reason: collision with root package name */
        final U f87998a;

        x(U u10) {
            this.f87998a = u10;
        }

        public U apply(T t10) throws Exception {
            return this.f87998a;
        }

        public U call() throws Exception {
            return this.f87998a;
        }
    }

    static final class y<T> implements ol.o<List<T>, List<T>> {

        /* renamed from: a  reason: collision with root package name */
        final Comparator<? super T> f87999a;

        y(Comparator<? super T> comparator) {
            this.f87999a = comparator;
        }

        /* renamed from: a */
        public List<T> apply(List<T> list) {
            Collections.sort(list, this.f87999a);
            return list;
        }
    }

    static final class z implements ol.g<org.reactivestreams.q> {
        z() {
        }

        /* renamed from: a */
        public void accept(org.reactivestreams.q qVar) throws Exception {
            qVar.request(Long.MAX_VALUE);
        }
    }

    private Functions() {
        throw new IllegalStateException("No instances!");
    }

    public static <T1, T2, T3, T4, T5, R> ol.o<Object[], R> A(ol.j<T1, T2, T3, T4, T5, R> jVar) {
        a.g(jVar, "f is null");
        return new e(jVar);
    }

    public static <T1, T2, T3, T4, T5, T6, R> ol.o<Object[], R> B(ol.k<T1, T2, T3, T4, T5, T6, R> kVar) {
        a.g(kVar, "f is null");
        return new f(kVar);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> ol.o<Object[], R> C(ol.l<T1, T2, T3, T4, T5, T6, T7, R> lVar) {
        a.g(lVar, "f is null");
        return new g(lVar);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> ol.o<Object[], R> D(ol.m<T1, T2, T3, T4, T5, T6, T7, T8, R> mVar) {
        a.g(mVar, "f is null");
        return new h(mVar);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> ol.o<Object[], R> E(ol.n<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> nVar) {
        a.g(nVar, "f is null");
        return new i(nVar);
    }

    public static <T, K> ol.b<Map<K, T>, T> F(ol.o<? super T, ? extends K> oVar) {
        return new h0(oVar);
    }

    public static <T, K, V> ol.b<Map<K, V>, T> G(ol.o<? super T, ? extends K> oVar, ol.o<? super T, ? extends V> oVar2) {
        return new i0(oVar2, oVar);
    }

    public static <T, K, V> ol.b<Map<K, Collection<V>>, T> H(ol.o<? super T, ? extends K> oVar, ol.o<? super T, ? extends V> oVar2, ol.o<? super K, ? extends Collection<? super V>> oVar3) {
        return new j0(oVar3, oVar2, oVar);
    }

    public static <T> ol.g<T> a(ol.a aVar) {
        return new a(aVar);
    }

    public static <T> ol.r<T> b() {
        return f87967i;
    }

    public static <T> ol.r<T> c() {
        return f87966h;
    }

    public static <T> ol.g<T> d(int i10) {
        return new l(i10);
    }

    public static <T, U> ol.o<T, U> e(Class<U> cls) {
        return new m(cls);
    }

    public static <T> Callable<List<T>> f(int i10) {
        return new j(i10);
    }

    public static <T> Callable<Set<T>> g() {
        return HashSetCallable.INSTANCE;
    }

    public static <T> ol.g<T> h() {
        return f87962d;
    }

    public static <T> ol.r<T> i(T t10) {
        return new s(t10);
    }

    public static ol.a j(Future<?> future) {
        return new v(future);
    }

    public static <T> ol.o<T, T> k() {
        return f87959a;
    }

    public static <T, U> ol.r<T> l(Class<U> cls) {
        return new n(cls);
    }

    public static <T> Callable<T> m(T t10) {
        return new x(t10);
    }

    public static <T, U> ol.o<T, U> n(U u10) {
        return new x(u10);
    }

    public static <T> ol.o<List<T>, List<T>> o(Comparator<? super T> comparator) {
        return new y(comparator);
    }

    public static <T> Comparator<T> p() {
        return NaturalComparator.INSTANCE;
    }

    public static <T> Comparator<T> q() {
        return f87969k;
    }

    public static <T> ol.a r(ol.g<? super io.reactivex.y<T>> gVar) {
        return new b0(gVar);
    }

    public static <T> ol.g<Throwable> s(ol.g<? super io.reactivex.y<T>> gVar) {
        return new c0(gVar);
    }

    public static <T> ol.g<T> t(ol.g<? super io.reactivex.y<T>> gVar) {
        return new d0(gVar);
    }

    public static <T> Callable<T> u() {
        return f87968j;
    }

    public static <T> ol.r<T> v(ol.e eVar) {
        return new k(eVar);
    }

    public static <T> ol.o<T, io.reactivex.schedulers.d<T>> w(TimeUnit timeUnit, io.reactivex.h0 h0Var) {
        return new g0(timeUnit, h0Var);
    }

    public static <T1, T2, R> ol.o<Object[], R> x(ol.c<? super T1, ? super T2, ? extends R> cVar) {
        a.g(cVar, "f is null");
        return new b(cVar);
    }

    public static <T1, T2, T3, R> ol.o<Object[], R> y(ol.h<T1, T2, T3, R> hVar) {
        a.g(hVar, "f is null");
        return new c(hVar);
    }

    public static <T1, T2, T3, T4, R> ol.o<Object[], R> z(ol.i<T1, T2, T3, T4, R> iVar) {
        a.g(iVar, "f is null");
        return new d(iVar);
    }
}
