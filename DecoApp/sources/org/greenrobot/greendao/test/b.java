package org.greenrobot.greendao.test;

import org.greenrobot.greendao.a;
import org.greenrobot.greendao.d;
import org.greenrobot.greendao.g;
import org.greenrobot.greendao.h;

public abstract class b<D extends a<T, K>, T, K> extends f {

    /* renamed from: f  reason: collision with root package name */
    protected final Class<D> f102842f;

    /* renamed from: g  reason: collision with root package name */
    protected D f102843g;

    /* renamed from: h  reason: collision with root package name */
    protected g<T, K> f102844h;

    /* renamed from: i  reason: collision with root package name */
    protected h f102845i;

    /* renamed from: j  reason: collision with root package name */
    protected hp.a<K, T> f102846j;

    public b(Class<D> cls) {
        this(cls, true);
    }

    public b(Class<D> cls, boolean z10) {
        super(z10);
        this.f102842f = cls;
    }

    /* access modifiers changed from: protected */
    public void f() {
        String str;
        hp.a<K, T> aVar = this.f102846j;
        if (aVar != null) {
            aVar.clear();
            str = "Identity scope cleared";
        } else {
            str = "No identity scope to clear";
        }
        d.a(str);
    }

    /* access modifiers changed from: protected */
    public void g() {
        d(this.f102843g.getTablename());
    }

    public void h(hp.a<K, T> aVar) {
        this.f102846j = aVar;
    }

    /* access modifiers changed from: protected */
    public void i() throws Exception {
        try {
            this.f102842f.getMethod("createTable", new Class[]{org.greenrobot.greendao.database.a.class, Boolean.TYPE}).invoke((Object) null, new Object[]{this.f102852c, Boolean.FALSE});
        } catch (NoSuchMethodException unused) {
            d.f("No createTable method");
        }
    }

    /* access modifiers changed from: protected */
    public void setUp() throws Exception {
        super.setUp();
        try {
            i();
            g<T, K> gVar = new g<>(this.f102852c, this.f102842f, this.f102846j);
            this.f102844h = gVar;
            this.f102843g = gVar.a();
        } catch (Exception e10) {
            throw new RuntimeException("Could not prepare DAO Test", e10);
        }
    }
}
