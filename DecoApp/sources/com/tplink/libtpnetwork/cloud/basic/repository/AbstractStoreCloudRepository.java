package com.tplink.libtpnetwork.cloud.basic.repository;

import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.tplink.cloud.repository.e;
import com.tplink.libtpnetwork.persistence.database.AppDatabase;
import com.tplink.libtpnetwork.persistence.database.dao.d;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import io.reactivex.q;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import rd.b;

public abstract class AbstractStoreCloudRepository extends e {

    /* renamed from: d  reason: collision with root package name */
    private static final Gson f55998d = b.a();

    /* renamed from: a  reason: collision with root package name */
    protected final AppDataStoreDAO f55999a = AppDataStoreDAO.A();

    /* renamed from: b  reason: collision with root package name */
    protected final com.tplink.libtpnetwork.persistence.datastore.a f56000b;

    /* renamed from: c  reason: collision with root package name */
    protected final d f56001c;

    private static class a implements ParameterizedType {

        /* renamed from: a  reason: collision with root package name */
        private final Type[] f56002a;

        a(Type[] typeArr) {
            this.f56002a = typeArr;
        }

        @NonNull
        public Type[] getActualTypeArguments() {
            return this.f56002a;
        }

        public Type getOwnerType() {
            return null;
        }

        @NonNull
        public Type getRawType() {
            return List.class;
        }
    }

    public AbstractStoreCloudRepository(mb.d dVar) {
        super(dVar);
        this.f56000b = new com.tplink.libtpnetwork.persistence.datastore.a(dVar.d() != null ? dVar.d().getAccountId() : null);
        this.f56001c = AppDatabase.f56747q.R();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List o2(Class cls, md.b bVar) throws Exception {
        return (List) f55998d.o(bVar.b(), new a(new Class[]{cls}));
    }

    /* access modifiers changed from: protected */
    public final void m2(String str, String str2, String str3) {
        if (str != null && str2 != null && str3 != null) {
            this.f56001c.c(str, str2, str3).J0();
        }
    }

    /* access modifiers changed from: protected */
    public final <R> q<R> p2(String str, String str2, String str3, Class<R> cls) {
        return (str == null || str2 == null || str3 == null) ? q.X() : this.f56001c.f(str, str2, str3).x0(new a(cls)).t1(io.reactivex.schedulers.b.d());
    }

    /* access modifiers changed from: protected */
    public final <R> q<List<R>> q2(String str, String str2, String str3, Class<R> cls) {
        return (str == null || str2 == null || str3 == null) ? q.X() : this.f56001c.f(str, str2, str3).x0(new b(cls)).t1(io.reactivex.schedulers.b.d());
    }

    /* access modifiers changed from: protected */
    public final <R> void r2(String str, String str2, String str3, R r10) {
        if (r10 != null && str != null && str2 != null && str3 != null) {
            this.f56001c.h(str, str2, str3, f55998d.z(r10)).J0();
        }
    }
}
