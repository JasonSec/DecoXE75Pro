package org.greenrobot.greendao.query;

import java.util.Date;

public class g<T> extends a<T> {

    /* renamed from: f  reason: collision with root package name */
    private final b<T> f102742f;

    private static final class b<T2> extends b<T2, g<T2>> {
        private b(org.greenrobot.greendao.a<T2, ?> aVar, String str, String[] strArr) {
            super(aVar, str, strArr);
        }

        /* access modifiers changed from: protected */
        /* renamed from: e */
        public g<T2> a() {
            return new g(this, this.f102733b, this.f102732a, (String[]) this.f102734c.clone());
        }
    }

    private g(b<T> bVar, org.greenrobot.greendao.a<T, ?> aVar, String str, String[] strArr) {
        super(aVar, str, strArr);
        this.f102742f = bVar;
    }

    static <T2> g<T2> f(org.greenrobot.greendao.a<T2, ?> aVar, String str, Object[] objArr) {
        return (g) new b(aVar, str, a.e(objArr)).b();
    }

    public void g() {
        a();
        org.greenrobot.greendao.database.a database = this.f102727a.getDatabase();
        if (database.isDbLockedByCurrentThread()) {
            this.f102727a.getDatabase().execSQL(this.f102729c, this.f102730d);
            return;
        }
        database.beginTransaction();
        try {
            this.f102727a.getDatabase().execSQL(this.f102729c, this.f102730d);
            database.setTransactionSuccessful();
        } finally {
            database.endTransaction();
        }
    }

    public g<T> h() {
        return (g) this.f102742f.c(this);
    }

    /* renamed from: i */
    public g<T> b(int i10, Boolean bool) {
        return (g) super.b(i10, bool);
    }

    /* renamed from: j */
    public g<T> c(int i10, Object obj) {
        return (g) super.c(i10, obj);
    }

    /* renamed from: k */
    public g<T> d(int i10, Date date) {
        return (g) super.d(i10, date);
    }
}
