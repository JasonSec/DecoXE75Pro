package org.greenrobot.greendao.query;

import android.database.Cursor;
import java.util.Date;

public class f<T> extends c<T> {

    /* renamed from: h  reason: collision with root package name */
    private final b<T> f102739h;

    private static final class b<T2> extends b<T2, f<T2>> {

        /* renamed from: e  reason: collision with root package name */
        private final int f102740e;

        /* renamed from: f  reason: collision with root package name */
        private final int f102741f;

        b(org.greenrobot.greendao.a aVar, String str, String[] strArr, int i10, int i11) {
            super(aVar, str, strArr);
            this.f102740e = i10;
            this.f102741f = i11;
        }

        /* access modifiers changed from: protected */
        /* renamed from: e */
        public f<T2> a() {
            return new f(this, this.f102733b, this.f102732a, (String[]) this.f102734c.clone(), this.f102740e, this.f102741f);
        }
    }

    private f(b<T> bVar, org.greenrobot.greendao.a<T, ?> aVar, String str, String[] strArr, int i10, int i11) {
        super(aVar, str, strArr, i10, i11);
        this.f102739h = bVar;
    }

    static <T2> f<T2> i(org.greenrobot.greendao.a<T2, ?> aVar, String str, Object[] objArr, int i10, int i11) {
        return (f) new b(aVar, str, a.e(objArr), i10, i11).b();
    }

    public static <T2> f<T2> k(org.greenrobot.greendao.a<T2, ?> aVar, String str, Object[] objArr) {
        return i(aVar, str, objArr, -1, -1);
    }

    public /* bridge */ /* synthetic */ void f(int i10) {
        super.f(i10);
    }

    public /* bridge */ /* synthetic */ void g(int i10) {
        super.g(i10);
    }

    public f j() {
        return (f) this.f102739h.c(this);
    }

    public Cursor l() {
        a();
        return this.f102727a.getDatabase().b(this.f102729c, this.f102730d);
    }

    /* renamed from: m */
    public f<T> b(int i10, Boolean bool) {
        return (f) super.b(i10, bool);
    }

    /* renamed from: n */
    public f<T> h(int i10, Object obj) {
        return (f) super.c(i10, obj);
    }

    /* renamed from: o */
    public f<T> d(int i10, Date date) {
        return (f) super.d(i10, date);
    }
}
