package org.greenrobot.greendao.test;

import org.greenrobot.greendao.b;
import org.greenrobot.greendao.c;

public abstract class a<T extends b, S extends c> extends f {

    /* renamed from: f  reason: collision with root package name */
    private final Class<T> f102839f;

    /* renamed from: g  reason: collision with root package name */
    protected T f102840g;

    /* renamed from: h  reason: collision with root package name */
    protected S f102841h;

    public a(Class<T> cls) {
        this(cls, true);
    }

    public a(Class<T> cls, boolean z10) {
        super(z10);
        this.f102839f = cls;
    }

    /* access modifiers changed from: protected */
    public void setUp() throws Exception {
        Class<org.greenrobot.greendao.database.a> cls = org.greenrobot.greendao.database.a.class;
        super.setUp();
        try {
            this.f102840g = (b) this.f102839f.getConstructor(new Class[]{cls}).newInstance(new Object[]{this.f102852c});
            this.f102839f.getMethod("createAllTables", new Class[]{cls, Boolean.TYPE}).invoke((Object) null, new Object[]{this.f102852c, Boolean.FALSE});
            this.f102841h = this.f102840g.newSession();
        } catch (Exception e10) {
            throw new RuntimeException("Could not prepare DAO session test", e10);
        }
    }
}
