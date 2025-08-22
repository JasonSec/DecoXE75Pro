package org.greenrobot.greendao.query;

import org.greenrobot.greendao.a;

abstract class c<T> extends a<T> {

    /* renamed from: f  reason: collision with root package name */
    protected final int f102736f;

    /* renamed from: g  reason: collision with root package name */
    protected final int f102737g;

    protected c(a<T, ?> aVar, String str, String[] strArr, int i10, int i11) {
        super(aVar, str, strArr);
        this.f102736f = i10;
        this.f102737g = i11;
    }

    public void f(int i10) {
        a();
        int i11 = this.f102736f;
        if (i11 != -1) {
            this.f102730d[i11] = Integer.toString(i10);
            return;
        }
        throw new IllegalStateException("Limit must be set with QueryBuilder before it can be used here");
    }

    public void g(int i10) {
        a();
        int i11 = this.f102737g;
        if (i11 != -1) {
            this.f102730d[i11] = Integer.toString(i10);
            return;
        }
        throw new IllegalStateException("Offset must be set with QueryBuilder before it can be used here");
    }

    /* renamed from: h */
    public c<T> c(int i10, Object obj) {
        if (i10 < 0 || (i10 != this.f102736f && i10 != this.f102737g)) {
            return (c) super.c(i10, obj);
        }
        throw new IllegalArgumentException("Illegal parameter index: " + i10);
    }
}
