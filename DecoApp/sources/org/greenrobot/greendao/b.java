package org.greenrobot.greendao;

import java.util.HashMap;
import java.util.Map;
import org.greenrobot.greendao.identityscope.IdentityScopeType;
import org.greenrobot.greendao.internal.a;

public abstract class b {
    protected final Map<Class<? extends a<?, ?>>, a> daoConfigMap = new HashMap();

    /* renamed from: db  reason: collision with root package name */
    protected final org.greenrobot.greendao.database.a f102673db;
    protected final int schemaVersion;

    public b(org.greenrobot.greendao.database.a aVar, int i10) {
        this.f102673db = aVar;
        this.schemaVersion = i10;
    }

    public org.greenrobot.greendao.database.a getDatabase() {
        return this.f102673db;
    }

    public int getSchemaVersion() {
        return this.schemaVersion;
    }

    public abstract c newSession();

    public abstract c newSession(IdentityScopeType identityScopeType);

    /* access modifiers changed from: protected */
    public void registerDaoClass(Class<? extends a<?, ?>> cls) {
        this.daoConfigMap.put(cls, new a(this.f102673db, cls));
    }
}
