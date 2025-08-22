package org.greenrobot.greendao.query;

import java.util.Date;
import java.util.List;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.annotation.apihint.Internal;
import org.greenrobot.greendao.rx.c;
import rx.schedulers.Schedulers;

public class j<T> extends c<T> {

    /* renamed from: h  reason: collision with root package name */
    private final b<T> f102758h;

    /* renamed from: i  reason: collision with root package name */
    private volatile c f102759i;

    /* renamed from: j  reason: collision with root package name */
    private volatile c f102760j;

    private static final class b<T2> extends b<T2, j<T2>> {

        /* renamed from: e  reason: collision with root package name */
        private final int f102761e;

        /* renamed from: f  reason: collision with root package name */
        private final int f102762f;

        b(org.greenrobot.greendao.a<T2, ?> aVar, String str, String[] strArr, int i10, int i11) {
            super(aVar, str, strArr);
            this.f102761e = i10;
            this.f102762f = i11;
        }

        /* access modifiers changed from: protected */
        /* renamed from: e */
        public j<T2> a() {
            return new j(this, this.f102733b, this.f102732a, (String[]) this.f102734c.clone(), this.f102761e, this.f102762f);
        }
    }

    private j(b<T> bVar, org.greenrobot.greendao.a<T, ?> aVar, String str, String[] strArr, int i10, int i11) {
        super(aVar, str, strArr, i10, i11);
        this.f102758h = bVar;
    }

    static <T2> j<T2> k(org.greenrobot.greendao.a<T2, ?> aVar, String str, Object[] objArr, int i10, int i11) {
        return (j) new b(aVar, str, a.e(objArr), i10, i11).b();
    }

    public static <T2> j<T2> m(org.greenrobot.greendao.a<T2, ?> aVar, String str, Object[] objArr) {
        return k(aVar, str, objArr, -1, -1);
    }

    public /* bridge */ /* synthetic */ void f(int i10) {
        super.f(i10);
    }

    public /* bridge */ /* synthetic */ void g(int i10) {
        super.g(i10);
    }

    @Internal
    public c i() {
        if (this.f102760j == null) {
            this.f102760j = new c(this, Schedulers.io());
        }
        return this.f102760j;
    }

    @Internal
    public c j() {
        if (this.f102759i == null) {
            this.f102759i = new c(this);
        }
        return this.f102759i;
    }

    public j<T> l() {
        return (j) this.f102758h.c(this);
    }

    public List<T> n() {
        a();
        return this.f102728b.c(this.f102727a.getDatabase().b(this.f102729c, this.f102730d));
    }

    public d<T> o() {
        return q().x0();
    }

    public i<T> p() {
        a();
        return new i<>(this.f102728b, this.f102727a.getDatabase().b(this.f102729c, this.f102730d), true);
    }

    public i<T> q() {
        a();
        return new i<>(this.f102728b, this.f102727a.getDatabase().b(this.f102729c, this.f102730d), false);
    }

    /* renamed from: r */
    public j<T> b(int i10, Boolean bool) {
        return (j) super.b(i10, bool);
    }

    /* renamed from: s */
    public j<T> h(int i10, Object obj) {
        return (j) super.c(i10, obj);
    }

    /* renamed from: t */
    public j<T> d(int i10, Date date) {
        return (j) super.d(i10, date);
    }

    public T u() {
        a();
        return this.f102728b.e(this.f102727a.getDatabase().b(this.f102729c, this.f102730d));
    }

    public T v() {
        T u10 = u();
        if (u10 != null) {
            return u10;
        }
        throw new DaoException("No entity found for query");
    }
}
