package com.tplink.libtpnetwork.cloud.nbu.repository;

import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.tplink.libtpnetwork.persistence.database.AppDatabase;
import com.tplink.libtpnetwork.persistence.database.dao.d;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.nbu.AbstractNbuCloudRepository;
import com.tplink.nbu.https.u;
import io.reactivex.q;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import rd.b;

public abstract class AbstractStoreNbuCloudRepository extends AbstractNbuCloudRepository {

    /* renamed from: g  reason: collision with root package name */
    private static final Gson f56086g = b.a();

    /* renamed from: d  reason: collision with root package name */
    protected final AppDataStoreDAO f56087d = AppDataStoreDAO.A();

    /* renamed from: e  reason: collision with root package name */
    protected final com.tplink.libtpnetwork.persistence.datastore.a f56088e;

    /* renamed from: f  reason: collision with root package name */
    protected final d f56089f;

    private static class a implements ParameterizedType {

        /* renamed from: a  reason: collision with root package name */
        private final Type[] f56090a;

        a(Type[] typeArr) {
            this.f56090a = typeArr;
        }

        @NonNull
        public Type[] getActualTypeArguments() {
            return this.f56090a;
        }

        public Type getOwnerType() {
            return null;
        }

        @NonNull
        public Type getRawType() {
            return List.class;
        }
    }

    public AbstractStoreNbuCloudRepository(mb.d dVar) {
        super(dVar);
        this.f56088e = new com.tplink.libtpnetwork.persistence.datastore.a(dVar.d() != null ? dVar.d().getAccountId() : null);
        this.f56089f = AppDatabase.f56747q.R();
    }

    public AbstractStoreNbuCloudRepository(mb.d dVar, u uVar) {
        super(dVar, uVar);
        this.f56088e = new com.tplink.libtpnetwork.persistence.datastore.a(dVar.d() != null ? dVar.d().getAccountId() : null);
        this.f56089f = AppDatabase.f56747q.R();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List D2(Class cls, md.b bVar) throws Exception {
        return (List) f56086g.o(bVar.b(), new a(new Class[]{cls}));
    }

    /* access modifiers changed from: protected */
    public final void B2(String str, String str2, String str3) {
        if (str != null && str2 != null && str3 != null) {
            this.f56089f.c(str, str2, str3).J0();
        }
    }

    /* access modifiers changed from: protected */
    public final <R> q<R> E2(String str, String str2, String str3, Class<R> cls) {
        return (str == null || str2 == null || str3 == null) ? q.X() : this.f56089f.f(str, str2, str3).x0(new a(cls)).t1(io.reactivex.schedulers.b.d());
    }

    /* access modifiers changed from: protected */
    public final <R> q<List<R>> F2(String str, String str2, String str3, Class<R> cls) {
        return (str == null || str2 == null || str3 == null) ? q.X() : this.f56089f.f(str, str2, str3).x0(new b(cls)).t1(io.reactivex.schedulers.b.d());
    }

    /* access modifiers changed from: protected */
    public final <R> void G2(String str, String str2, String str3, R r10) {
        if (r10 != null && str != null && str2 != null && str3 != null) {
            this.f56089f.h(str, str2, str3, f56086g.z(r10)).J0();
        }
    }

    public boolean s2() {
        return true;
    }

    public void x2() {
        this.f56087d.G0(this.mAccountContext.d());
    }
}
