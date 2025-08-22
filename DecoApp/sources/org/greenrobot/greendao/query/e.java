package org.greenrobot.greendao.query;

import android.database.Cursor;
import java.util.Date;
import org.greenrobot.greendao.DaoException;

public class e<T> extends a<T> {

    /* renamed from: f  reason: collision with root package name */
    private final b<T> f102738f;

    private static final class b<T2> extends b<T2, e<T2>> {
        private b(org.greenrobot.greendao.a<T2, ?> aVar, String str, String[] strArr) {
            super(aVar, str, strArr);
        }

        /* access modifiers changed from: protected */
        /* renamed from: e */
        public e<T2> a() {
            return new e(this, this.f102733b, this.f102732a, (String[]) this.f102734c.clone());
        }
    }

    private e(b<T> bVar, org.greenrobot.greendao.a<T, ?> aVar, String str, String[] strArr) {
        super(aVar, str, strArr);
        this.f102738f = bVar;
    }

    static <T2> e<T2> g(org.greenrobot.greendao.a<T2, ?> aVar, String str, Object[] objArr) {
        return (e) new b(aVar, str, a.e(objArr)).b();
    }

    public long f() {
        a();
        Cursor b10 = this.f102727a.getDatabase().b(this.f102729c, this.f102730d);
        try {
            if (!b10.moveToNext()) {
                throw new DaoException("No result for count");
            } else if (!b10.isLast()) {
                throw new DaoException("Unexpected row count: " + b10.getCount());
            } else if (b10.getColumnCount() == 1) {
                return b10.getLong(0);
            } else {
                throw new DaoException("Unexpected column count: " + b10.getColumnCount());
            }
        } finally {
            b10.close();
        }
    }

    public e<T> h() {
        return (e) this.f102738f.c(this);
    }

    /* renamed from: i */
    public e<T> b(int i10, Boolean bool) {
        return (e) super.b(i10, bool);
    }

    /* renamed from: j */
    public e<T> c(int i10, Object obj) {
        return (e) super.c(i10, obj);
    }

    /* renamed from: k */
    public e<T> d(int i10, Date date) {
        return (e) super.d(i10, date);
    }
}
