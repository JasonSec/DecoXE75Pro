package org.greenrobot.greendao.query;

import android.database.sqlite.SQLiteDatabase;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.annotation.apihint.Experimental;
import org.greenrobot.greendao.h;
import org.greenrobot.greendao.internal.d;
import org.greenrobot.greendao.rx.c;

public class k<T> {

    /* renamed from: k  reason: collision with root package name */
    public static boolean f102763k;

    /* renamed from: l  reason: collision with root package name */
    public static boolean f102764l;

    /* renamed from: a  reason: collision with root package name */
    private final l<T> f102765a;

    /* renamed from: b  reason: collision with root package name */
    private StringBuilder f102766b;

    /* renamed from: c  reason: collision with root package name */
    private final List<Object> f102767c;

    /* renamed from: d  reason: collision with root package name */
    private final List<h<T, ?>> f102768d;

    /* renamed from: e  reason: collision with root package name */
    private final a<T, ?> f102769e;

    /* renamed from: f  reason: collision with root package name */
    private final String f102770f;

    /* renamed from: g  reason: collision with root package name */
    private Integer f102771g;

    /* renamed from: h  reason: collision with root package name */
    private Integer f102772h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f102773i;

    /* renamed from: j  reason: collision with root package name */
    private String f102774j;

    protected k(a<T, ?> aVar) {
        this(aVar, ExifInterface.GPS_DIRECTION_TRUE);
    }

    protected k(a<T, ?> aVar, String str) {
        this.f102769e = aVar;
        this.f102770f = str;
        this.f102767c = new ArrayList();
        this.f102768d = new ArrayList();
        this.f102765a = new l<>(aVar, str);
        this.f102774j = " COLLATE NOCASE";
    }

    private void C(String str, h... hVarArr) {
        String str2;
        for (h hVar : hVarArr) {
            l();
            c(this.f102766b, hVar);
            if (String.class.equals(hVar.f102689b) && (str2 = this.f102774j) != null) {
                this.f102766b.append(str2);
            }
            this.f102766b.append(str);
        }
    }

    private <J> h<T, J> a(String str, h hVar, a<J, ?> aVar, h hVar2) {
        h hVar3 = new h(str, hVar, aVar, hVar2, "J" + (this.f102768d.size() + 1));
        this.f102768d.add(hVar3);
        return hVar3;
    }

    private void d(StringBuilder sb2, String str) {
        this.f102767c.clear();
        for (h next : this.f102768d) {
            sb2.append(" JOIN ");
            sb2.append('\"');
            sb2.append(next.f102744b.getTablename());
            sb2.append('\"');
            sb2.append(' ');
            sb2.append(next.f102747e);
            sb2.append(" ON ");
            d.h(sb2, next.f102743a, next.f102745c).append('=');
            d.h(sb2, next.f102747e, next.f102746d);
        }
        boolean z10 = !this.f102765a.g();
        if (z10) {
            sb2.append(" WHERE ");
            this.f102765a.c(sb2, str, this.f102767c);
        }
        for (h next2 : this.f102768d) {
            if (!next2.f102748f.g()) {
                if (!z10) {
                    sb2.append(" WHERE ");
                    z10 = true;
                } else {
                    sb2.append(" AND ");
                }
                next2.f102748f.c(sb2, next2.f102747e, this.f102767c);
            }
        }
    }

    private int i(StringBuilder sb2) {
        if (this.f102771g == null) {
            return -1;
        }
        sb2.append(" LIMIT ?");
        this.f102767c.add(this.f102771g);
        return this.f102767c.size() - 1;
    }

    private int j(StringBuilder sb2) {
        if (this.f102772h == null) {
            return -1;
        }
        if (this.f102771g != null) {
            sb2.append(" OFFSET ?");
            this.f102767c.add(this.f102772h);
            return this.f102767c.size() - 1;
        }
        throw new IllegalStateException("Offset cannot be set without limit");
    }

    private void k(String str) {
        if (f102763k) {
            org.greenrobot.greendao.d.a("Built SQL for query: " + str);
        }
        if (f102764l) {
            org.greenrobot.greendao.d.a("Values for query: " + this.f102767c);
        }
    }

    private void l() {
        StringBuilder sb2 = this.f102766b;
        if (sb2 == null) {
            this.f102766b = new StringBuilder();
        } else if (sb2.length() > 0) {
            this.f102766b.append(AppInfo.f17638o);
        }
    }

    private StringBuilder n() {
        StringBuilder sb2 = new StringBuilder(d.l(this.f102769e.getTablename(), this.f102770f, this.f102769e.getAllColumns(), this.f102773i));
        d(sb2, this.f102770f);
        StringBuilder sb3 = this.f102766b;
        if (sb3 != null && sb3.length() > 0) {
            sb2.append(" ORDER BY ");
            sb2.append(this.f102766b);
        }
        return sb2;
    }

    public static <T2> k<T2> p(a<T2, ?> aVar) {
        return new k<>(aVar);
    }

    public m A(m mVar, m mVar2, m... mVarArr) {
        return this.f102765a.f(" OR ", mVar, mVar2, mVarArr);
    }

    public k<T> B(h... hVarArr) {
        C(" ASC", hVarArr);
        return this;
    }

    public k<T> D(h hVar, String str) {
        l();
        c(this.f102766b, hVar).append(' ');
        this.f102766b.append(str);
        return this;
    }

    public k<T> E(h... hVarArr) {
        C(" DESC", hVarArr);
        return this;
    }

    public k<T> F(String str) {
        l();
        this.f102766b.append(str);
        return this;
    }

    public k<T> G() {
        if (this.f102769e.getDatabase().a() instanceof SQLiteDatabase) {
            this.f102774j = " COLLATE LOCALIZED";
        }
        return this;
    }

    @Experimental
    public c<T> H() {
        return e().i();
    }

    @Experimental
    public c<T> I() {
        return e().j();
    }

    public k<T> J(String str) {
        if (str != null && !str.startsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
            str = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str;
        }
        this.f102774j = str;
        return this;
    }

    public T K() {
        return e().u();
    }

    public T L() {
        return e().v();
    }

    public k<T> M(m mVar, m... mVarArr) {
        this.f102765a.a(mVar, mVarArr);
        return this;
    }

    public k<T> N(m mVar, m mVar2, m... mVarArr) {
        this.f102765a.a(A(mVar, mVar2, mVarArr), new m[0]);
        return this;
    }

    public m b(m mVar, m mVar2, m... mVarArr) {
        return this.f102765a.f(" AND ", mVar, mVar2, mVarArr);
    }

    /* access modifiers changed from: protected */
    public StringBuilder c(StringBuilder sb2, h hVar) {
        this.f102765a.e(hVar);
        sb2.append(this.f102770f);
        sb2.append('.');
        sb2.append('\'');
        sb2.append(hVar.f102692e);
        sb2.append('\'');
        return sb2;
    }

    public j<T> e() {
        StringBuilder n10 = n();
        int i10 = i(n10);
        int j10 = j(n10);
        String sb2 = n10.toString();
        k(sb2);
        return j.k(this.f102769e, sb2, this.f102767c.toArray(), i10, j10);
    }

    public e<T> f() {
        StringBuilder sb2 = new StringBuilder(d.m(this.f102769e.getTablename(), this.f102770f));
        d(sb2, this.f102770f);
        String sb3 = sb2.toString();
        k(sb3);
        return e.g(this.f102769e, sb3, this.f102767c.toArray());
    }

    public f g() {
        StringBuilder n10 = n();
        int i10 = i(n10);
        int j10 = j(n10);
        String sb2 = n10.toString();
        k(sb2);
        return f.i(this.f102769e, sb2, this.f102767c.toArray(), i10, j10);
    }

    public g<T> h() {
        if (this.f102768d.isEmpty()) {
            String tablename = this.f102769e.getTablename();
            StringBuilder sb2 = new StringBuilder(d.j(tablename, (String[]) null));
            d(sb2, this.f102770f);
            String replace = sb2.toString().replace(this.f102770f + ".\"", '\"' + tablename + "\".\"");
            k(replace);
            return g.f(this.f102769e, replace, this.f102767c.toArray());
        }
        throw new DaoException("JOINs are not supported for DELETE queries");
    }

    public long m() {
        return f().f();
    }

    public k<T> o() {
        this.f102773i = true;
        return this;
    }

    public <J> h<T, J> q(Class<J> cls, h hVar) {
        return s(this.f102769e.getPkProperty(), cls, hVar);
    }

    public <J> h<T, J> r(h hVar, Class<J> cls) {
        a<?, ?> dao = this.f102769e.getSession().getDao(cls);
        return a(this.f102770f, hVar, dao, dao.getPkProperty());
    }

    public <J> h<T, J> s(h hVar, Class<J> cls, h hVar2) {
        return a(this.f102770f, hVar, this.f102769e.getSession().getDao(cls), hVar2);
    }

    public <J> h<T, J> t(h<?, T> hVar, h hVar2, Class<J> cls, h hVar3) {
        return a(hVar.f102747e, hVar2, this.f102769e.getSession().getDao(cls), hVar3);
    }

    public k<T> u(int i10) {
        this.f102771g = Integer.valueOf(i10);
        return this;
    }

    public List<T> v() {
        return e().n();
    }

    public d<T> w() {
        return e().o();
    }

    public i<T> x() {
        return e().p();
    }

    public i<T> y() {
        return e().q();
    }

    public k<T> z(int i10) {
        this.f102772h = Integer.valueOf(i10);
        return this;
    }
}
