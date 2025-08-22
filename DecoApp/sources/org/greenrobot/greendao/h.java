package org.greenrobot.greendao;

import java.util.Collection;
import org.greenrobot.greendao.internal.d;
import org.greenrobot.greendao.query.m;

public class h {

    /* renamed from: a  reason: collision with root package name */
    public final int f102688a;

    /* renamed from: b  reason: collision with root package name */
    public final Class<?> f102689b;

    /* renamed from: c  reason: collision with root package name */
    public final String f102690c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f102691d;

    /* renamed from: e  reason: collision with root package name */
    public final String f102692e;

    public h(int i10, Class<?> cls, String str, boolean z10, String str2) {
        this.f102688a = i10;
        this.f102689b = cls;
        this.f102690c = str;
        this.f102691d = z10;
        this.f102692e = str2;
    }

    public m a(Object obj, Object obj2) {
        return new m.b(this, " BETWEEN ? AND ?", new Object[]{obj, obj2});
    }

    public m b(Object obj) {
        return new m.b(this, "=?", obj);
    }

    public m c(Object obj) {
        return new m.b(this, ">=?", obj);
    }

    public m d(Object obj) {
        return new m.b(this, ">?", obj);
    }

    public m e(Collection<?> collection) {
        return f(collection.toArray());
    }

    public m f(Object... objArr) {
        StringBuilder sb2 = new StringBuilder(" IN (");
        d.g(sb2, objArr.length).append(')');
        return new m.b(this, sb2.toString(), objArr);
    }

    public m g() {
        return new m.b(this, " IS NOT NULL");
    }

    public m h() {
        return new m.b(this, " IS NULL");
    }

    public m i(Object obj) {
        return new m.b(this, "<=?", obj);
    }

    public m j(String str) {
        return new m.b(this, " LIKE ?", (Object) str);
    }

    public m k(Object obj) {
        return new m.b(this, "<?", obj);
    }

    public m l(Object obj) {
        return new m.b(this, "<>?", obj);
    }

    public m m(Collection<?> collection) {
        return n(collection.toArray());
    }

    public m n(Object... objArr) {
        StringBuilder sb2 = new StringBuilder(" NOT IN (");
        d.g(sb2, objArr.length).append(')');
        return new m.b(this, sb2.toString(), objArr);
    }
}
