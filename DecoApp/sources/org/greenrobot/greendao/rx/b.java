package org.greenrobot.greendao.rx;

import java.util.List;
import java.util.concurrent.Callable;
import org.greenrobot.greendao.annotation.apihint.Experimental;
import rx.Observable;
import rx.Scheduler;

@Experimental
public class b<T, K> extends a {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final org.greenrobot.greendao.a<T, K> f102785b;

    class a implements Callable<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f102786a;

        a(Object obj) {
            this.f102786a = obj;
        }

        public T call() throws Exception {
            b.this.f102785b.save(this.f102786a);
            return this.f102786a;
        }
    }

    /* renamed from: org.greenrobot.greendao.rx.b$b  reason: collision with other inner class name */
    class C0699b implements Callable<Iterable<T>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Iterable f102788a;

        C0699b(Iterable iterable) {
            this.f102788a = iterable;
        }

        /* renamed from: a */
        public Iterable<T> call() throws Exception {
            b.this.f102785b.saveInTx(this.f102788a);
            return this.f102788a;
        }
    }

    class c implements Callable<Object[]> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object[] f102790a;

        c(Object[] objArr) {
            this.f102790a = objArr;
        }

        /* renamed from: a */
        public Object[] call() throws Exception {
            b.this.f102785b.saveInTx((T[]) this.f102790a);
            return this.f102790a;
        }
    }

    class d implements Callable<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f102792a;

        d(Object obj) {
            this.f102792a = obj;
        }

        public T call() throws Exception {
            b.this.f102785b.update(this.f102792a);
            return this.f102792a;
        }
    }

    class e implements Callable<Iterable<T>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Iterable f102794a;

        e(Iterable iterable) {
            this.f102794a = iterable;
        }

        /* renamed from: a */
        public Iterable<T> call() throws Exception {
            b.this.f102785b.updateInTx(this.f102794a);
            return this.f102794a;
        }
    }

    class f implements Callable<Object[]> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object[] f102796a;

        f(Object[] objArr) {
            this.f102796a = objArr;
        }

        /* renamed from: a */
        public Object[] call() throws Exception {
            b.this.f102785b.updateInTx((T[]) this.f102796a);
            return this.f102796a;
        }
    }

    class g implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f102798a;

        g(Object obj) {
            this.f102798a = obj;
        }

        /* renamed from: a */
        public Void call() throws Exception {
            b.this.f102785b.delete(this.f102798a);
            return null;
        }
    }

    class h implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f102800a;

        h(Object obj) {
            this.f102800a = obj;
        }

        /* renamed from: a */
        public Void call() throws Exception {
            b.this.f102785b.deleteByKey(this.f102800a);
            return null;
        }
    }

    class i implements Callable<Void> {
        i() {
        }

        /* renamed from: a */
        public Void call() throws Exception {
            b.this.f102785b.deleteAll();
            return null;
        }
    }

    class j implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Iterable f102803a;

        j(Iterable iterable) {
            this.f102803a = iterable;
        }

        /* renamed from: a */
        public Void call() throws Exception {
            b.this.f102785b.deleteInTx(this.f102803a);
            return null;
        }
    }

    class k implements Callable<List<T>> {
        k() {
        }

        public List<T> call() throws Exception {
            return b.this.f102785b.loadAll();
        }
    }

    class l implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object[] f102806a;

        l(Object[] objArr) {
            this.f102806a = objArr;
        }

        /* renamed from: a */
        public Void call() throws Exception {
            b.this.f102785b.deleteInTx((T[]) this.f102806a);
            return null;
        }
    }

    class m implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Iterable f102808a;

        m(Iterable iterable) {
            this.f102808a = iterable;
        }

        /* renamed from: a */
        public Void call() throws Exception {
            b.this.f102785b.deleteByKeyInTx(this.f102808a);
            return null;
        }
    }

    class n implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object[] f102810a;

        n(Object[] objArr) {
            this.f102810a = objArr;
        }

        /* renamed from: a */
        public Void call() throws Exception {
            b.this.f102785b.deleteByKeyInTx((K[]) this.f102810a);
            return null;
        }
    }

    class o implements Callable<Long> {
        o() {
        }

        /* renamed from: a */
        public Long call() throws Exception {
            return Long.valueOf(b.this.f102785b.count());
        }
    }

    class p implements Callable<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f102813a;

        p(Object obj) {
            this.f102813a = obj;
        }

        public T call() throws Exception {
            return b.this.f102785b.load(this.f102813a);
        }
    }

    class q implements Callable<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f102815a;

        q(Object obj) {
            this.f102815a = obj;
        }

        public T call() throws Exception {
            b.this.f102785b.refresh(this.f102815a);
            return this.f102815a;
        }
    }

    class r implements Callable<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f102817a;

        r(Object obj) {
            this.f102817a = obj;
        }

        public T call() throws Exception {
            b.this.f102785b.insert(this.f102817a);
            return this.f102817a;
        }
    }

    class s implements Callable<Iterable<T>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Iterable f102819a;

        s(Iterable iterable) {
            this.f102819a = iterable;
        }

        /* renamed from: a */
        public Iterable<T> call() throws Exception {
            b.this.f102785b.insertInTx(this.f102819a);
            return this.f102819a;
        }
    }

    class t implements Callable<Object[]> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object[] f102821a;

        t(Object[] objArr) {
            this.f102821a = objArr;
        }

        /* renamed from: a */
        public Object[] call() throws Exception {
            b.this.f102785b.insertInTx((T[]) this.f102821a);
            return this.f102821a;
        }
    }

    class u implements Callable<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f102823a;

        u(Object obj) {
            this.f102823a = obj;
        }

        public T call() throws Exception {
            b.this.f102785b.insertOrReplace(this.f102823a);
            return this.f102823a;
        }
    }

    class v implements Callable<Iterable<T>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Iterable f102825a;

        v(Iterable iterable) {
            this.f102825a = iterable;
        }

        /* renamed from: a */
        public Iterable<T> call() throws Exception {
            b.this.f102785b.insertOrReplaceInTx(this.f102825a);
            return this.f102825a;
        }
    }

    class w implements Callable<Object[]> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object[] f102827a;

        w(Object[] objArr) {
            this.f102827a = objArr;
        }

        /* renamed from: a */
        public Object[] call() throws Exception {
            b.this.f102785b.insertOrReplaceInTx((T[]) this.f102827a);
            return this.f102827a;
        }
    }

    @Experimental
    public b(org.greenrobot.greendao.a<T, K> aVar) {
        this(aVar, (Scheduler) null);
    }

    @Experimental
    public b(org.greenrobot.greendao.a<T, K> aVar, Scheduler scheduler) {
        super(scheduler);
        this.f102785b = aVar;
    }

    @Experimental
    public Observable<Iterable<T>> A(Iterable<T> iterable) {
        return b(new e(iterable));
    }

    @Experimental
    public Observable<Object[]> B(T... tArr) {
        return b(new f(tArr));
    }

    @Experimental
    public /* bridge */ /* synthetic */ Scheduler a() {
        return super.a();
    }

    @Experimental
    public Observable<Long> e() {
        return b(new o());
    }

    @Experimental
    public Observable<Void> f(T t10) {
        return b(new g(t10));
    }

    @Experimental
    public Observable<Void> g() {
        return b(new i());
    }

    @Experimental
    public Observable<Void> h(K k10) {
        return b(new h(k10));
    }

    @Experimental
    public Observable<Void> i(Iterable<K> iterable) {
        return b(new m(iterable));
    }

    @Experimental
    public Observable<Void> j(K... kArr) {
        return b(new n(kArr));
    }

    @Experimental
    public Observable<Void> k(Iterable<T> iterable) {
        return b(new j(iterable));
    }

    @Experimental
    public Observable<Void> l(T... tArr) {
        return b(new l(tArr));
    }

    @Experimental
    public org.greenrobot.greendao.a<T, K> m() {
        return this.f102785b;
    }

    @Experimental
    public Observable<T> n(T t10) {
        return b(new r(t10));
    }

    @Experimental
    public Observable<Iterable<T>> o(Iterable<T> iterable) {
        return b(new s(iterable));
    }

    @Experimental
    public Observable<Object[]> p(T... tArr) {
        return b(new t(tArr));
    }

    @Experimental
    public Observable<T> q(T t10) {
        return b(new u(t10));
    }

    @Experimental
    public Observable<Iterable<T>> r(Iterable<T> iterable) {
        return b(new v(iterable));
    }

    @Experimental
    public Observable<Object[]> s(T... tArr) {
        return b(new w(tArr));
    }

    @Experimental
    public Observable<T> t(K k10) {
        return b(new p(k10));
    }

    @Experimental
    public Observable<List<T>> u() {
        return b(new k());
    }

    @Experimental
    public Observable<T> v(T t10) {
        return b(new q(t10));
    }

    @Experimental
    public Observable<T> w(T t10) {
        return b(new a(t10));
    }

    @Experimental
    public Observable<Iterable<T>> x(Iterable<T> iterable) {
        return b(new C0699b(iterable));
    }

    @Experimental
    public Observable<Object[]> y(T... tArr) {
        return b(new c(tArr));
    }

    @Experimental
    public Observable<T> z(T t10) {
        return b(new d(t10));
    }
}
