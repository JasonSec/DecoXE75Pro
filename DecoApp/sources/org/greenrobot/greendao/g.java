package org.greenrobot.greendao;

import android.database.Cursor;
import org.greenrobot.greendao.database.a;

public class g<T, K> {

    /* renamed from: a  reason: collision with root package name */
    private final a<T, K> f102687a;

    public g(a aVar, Class<a<T, K>> cls, hp.a<?, ?> aVar2) throws Exception {
        org.greenrobot.greendao.internal.a aVar3 = new org.greenrobot.greendao.internal.a(aVar, cls);
        aVar3.g(aVar2);
        this.f102687a = cls.getConstructor(new Class[]{org.greenrobot.greendao.internal.a.class}).newInstance(new Object[]{aVar3});
    }

    public a<T, K> a() {
        return this.f102687a;
    }

    public K b(T t10) {
        return this.f102687a.getKey(t10);
    }

    public h[] c() {
        return this.f102687a.getProperties();
    }

    public boolean d() {
        return this.f102687a.isEntityUpdateable();
    }

    public T e(Cursor cursor, int i10) {
        return this.f102687a.readEntity(cursor, i10);
    }

    public K f(Cursor cursor, int i10) {
        return this.f102687a.readKey(cursor, i10);
    }
}
