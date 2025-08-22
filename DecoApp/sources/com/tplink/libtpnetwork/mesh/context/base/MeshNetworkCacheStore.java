package com.tplink.libtpnetwork.mesh.context.base;

import com.google.gson.Gson;
import com.tplink.apps.network.repo.f;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.persistence.database.AppDatabase;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.libtpnetwork.persistence.datastore.m;
import com.tplink.libtpnetwork.persistence.datastore.n;
import gm.l;
import io.reactivex.q;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import ol.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010&\u001a\u00020$¢\u0006\u0004\b7\u00108J:\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016J@\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\t\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016J5\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0016J)\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001a\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001e\u0010\u0016J-\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001f\u0010\u0019J'\u0010 \u001a\u00020\u001b\"\u0004\b\u0000\u0010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001a\u001a\u00028\u0000H\u0016¢\u0006\u0004\b \u0010\u001dJ)\u0010!\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\u0016J-\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\"\u0010\u0019J'\u0010#\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001a\u001a\u00028\u0000H\u0016¢\u0006\u0004\b#\u0010\u001dR\u0014\u0010&\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010%R\u001c\u0010*\u001a\n (*\u0004\u0018\u00010'0'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010/R\u001c\u00103\u001a\n (*\u0004\u0018\u000101018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u00102R\u0016\u00106\u001a\u0004\u0018\u00010\u00038BX\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/tplink/libtpnetwork/mesh/context/base/MeshNetworkCacheStore;", "Lcom/tplink/apps/network/repo/f;", "Q", "", "networkKey", "moduleTag", "extrasTag", "Ljava/lang/Class;", "resultTypeClass", "Lio/reactivex/q;", "i", "", "h", "result", "Lio/reactivex/a;", "m", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lio/reactivex/a;", "g", "R", "tag", "defaultValue", "a", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "Lio/reactivex/z;", "f", "(Ljava/lang/String;Ljava/lang/Object;)Lio/reactivex/z;", "info", "Lkotlin/d1;", "e", "(Ljava/lang/String;Ljava/lang/Object;)V", "d", "b", "c", "k", "l", "j", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/libtpnetwork/persistence/datastore/AppDataStoreDAO;", "kotlin.jvm.PlatformType", "Lcom/tplink/libtpnetwork/persistence/datastore/AppDataStoreDAO;", "appDataStoreDAO", "Lcom/tplink/libtpnetwork/persistence/datastore/a;", "Lcom/tplink/libtpnetwork/persistence/datastore/a;", "accountDataStoreDAO", "Lcom/tplink/libtpnetwork/persistence/datastore/n;", "Lcom/tplink/libtpnetwork/persistence/datastore/n;", "networkDataStoreDAO", "Lcom/tplink/libtpnetwork/persistence/database/dao/f;", "Lcom/tplink/libtpnetwork/persistence/database/dao/f;", "networkModuleDao", "C", "()Ljava/lang/String;", "deprecatedCacheKey", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class MeshNetworkCacheStore implements f {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f56147f = new a((u) null);
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static final Gson f56148g = b.a();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c f56149a;

    /* renamed from: b  reason: collision with root package name */
    private final AppDataStoreDAO f56150b = AppDataStoreDAO.A();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final com.tplink.libtpnetwork.persistence.datastore.a f56151c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final n f56152d;

    /* renamed from: e  reason: collision with root package name */
    private final com.tplink.libtpnetwork.persistence.database.dao.f f56153e;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/tplink/libtpnetwork/mesh/context/base/MeshNetworkCacheStore$a;", "", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "GSON", "Lcom/google/gson/Gson;", "<init>", "()V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public MeshNetworkCacheStore(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        this.f56149a = cVar;
        this.f56151c = new com.tplink.libtpnetwork.persistence.datastore.a(cVar.g().d().getAccountId());
        this.f56152d = new n(cVar);
        this.f56153e = AppDatabase.f56747q.S();
    }

    private final String C() {
        String u02 = this.f56149a.u0();
        if (u02 == null) {
            return null;
        }
        return xd.a.r(u02);
    }

    /* access modifiers changed from: private */
    public static final Object D(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List E(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Object F(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Object G(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Object H(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Object I(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Object J(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Object K(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Object L(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Object M(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Object N(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Object O(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Object P(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Object Q(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return lVar.invoke(obj);
    }

    @Nullable
    public <R> R a(@Nullable String str, R r10) {
        if (r10 instanceof String) {
            return this.f56150b.a().w(str, (String) r10);
        }
        if (r10 instanceof Boolean) {
            return Boolean.valueOf(this.f56150b.a().j(str, ((Boolean) r10).booleanValue()));
        }
        if (r10 instanceof Integer) {
            return Integer.valueOf(this.f56150b.a().q(str, ((Number) r10).intValue()));
        }
        if (r10 instanceof Long) {
            return Long.valueOf(this.f56150b.a().t(str, ((Number) r10).longValue()));
        }
        return null;
    }

    @NotNull
    public <R> z<R> b(@Nullable String str, R r10) {
        z v10;
        o qVar;
        String accountId = this.f56149a.g().d().getAccountId();
        if (accountId == null || accountId.length() == 0) {
            z<R> empty = z.empty();
            f0.o(empty, "empty()");
            return empty;
        }
        if (r10 instanceof String) {
            m a10 = this.f56151c.a();
            v10 = a10.A(str + accountId, (String) r10);
            qVar = new n(MeshNetworkCacheStore$readFromAccountDataStoreObservable$1.f56154a);
        } else if (r10 instanceof Boolean) {
            m a11 = this.f56151c.a();
            v10 = a11.l(str + accountId, ((Boolean) r10).booleanValue());
            qVar = new o(MeshNetworkCacheStore$readFromAccountDataStoreObservable$2.f56155a);
        } else if (r10 instanceof Integer) {
            m a12 = this.f56151c.a();
            v10 = a12.s(str + accountId, ((Number) r10).intValue());
            qVar = new p(MeshNetworkCacheStore$readFromAccountDataStoreObservable$3.f56156a);
        } else if (r10 instanceof Long) {
            m a13 = this.f56151c.a();
            v10 = a13.v(str + accountId, ((Number) r10).longValue());
            qVar = new q(MeshNetworkCacheStore$readFromAccountDataStoreObservable$4.f56157a);
        } else {
            z<R> empty2 = z.empty();
            f0.o(empty2, "empty()");
            return empty2;
        }
        z<R> map = v10.map(qVar);
        f0.o(map, "{\n                accoun…{ it as R }\n            }");
        return map;
    }

    public <R> void c(@Nullable String str, R r10) {
        String accountId = this.f56149a.g().d().getAccountId();
        if (!(accountId == null || accountId.length() == 0)) {
            if (r10 instanceof String) {
                m a10 = this.f56151c.a();
                a10.T(str + accountId, (String) r10);
            } else if (r10 instanceof Boolean) {
                m a11 = this.f56151c.a();
                a11.I(str + accountId, (Boolean) r10);
            } else if (r10 instanceof Integer) {
                m a12 = this.f56151c.a();
                a12.P(str + accountId, (Integer) r10);
            } else if (r10 instanceof Long) {
                m a13 = this.f56151c.a();
                a13.R(str + accountId, (Long) r10);
            }
        }
    }

    @Nullable
    public <R> R d(@Nullable String str, R r10) {
        String accountId = this.f56149a.g().d().getAccountId();
        if (accountId == null || accountId.length() == 0) {
            return null;
        }
        if (r10 instanceof String) {
            m a10 = this.f56151c.a();
            return a10.w(str + accountId, (String) r10);
        } else if (r10 instanceof Boolean) {
            m a11 = this.f56151c.a();
            return Boolean.valueOf(a11.j(str + accountId, ((Boolean) r10).booleanValue()));
        } else if (r10 instanceof Integer) {
            m a12 = this.f56151c.a();
            return Integer.valueOf(a12.q(str + accountId, ((Number) r10).intValue()));
        } else if (!(r10 instanceof Long)) {
            return null;
        } else {
            m a13 = this.f56151c.a();
            return Long.valueOf(a13.t(str + accountId, ((Number) r10).longValue()));
        }
    }

    public <R> void e(@Nullable String str, R r10) {
        if (r10 instanceof String) {
            this.f56150b.a().T(str, (String) r10);
        } else if (r10 instanceof Boolean) {
            this.f56150b.a().I(str, (Boolean) r10);
        } else if (r10 instanceof Integer) {
            this.f56150b.a().P(str, (Integer) r10);
        } else if (r10 instanceof Long) {
            this.f56150b.a().R(str, (Long) r10);
        }
    }

    @NotNull
    public <R> z<R> f(@Nullable String str, R r10) {
        z v10;
        o hVar;
        if (r10 instanceof String) {
            v10 = this.f56150b.a().A(str, (String) r10);
            hVar = new r(MeshNetworkCacheStore$readFromAppDataStoreObservable$1.f56158a);
        } else if (r10 instanceof Boolean) {
            v10 = this.f56150b.a().l(str, ((Boolean) r10).booleanValue());
            hVar = new f(MeshNetworkCacheStore$readFromAppDataStoreObservable$2.f56159a);
        } else if (r10 instanceof Integer) {
            v10 = this.f56150b.a().s(str, ((Number) r10).intValue());
            hVar = new g(MeshNetworkCacheStore$readFromAppDataStoreObservable$3.f56160a);
        } else if (r10 instanceof Long) {
            v10 = this.f56150b.a().v(str, ((Number) r10).longValue());
            hVar = new h(MeshNetworkCacheStore$readFromAppDataStoreObservable$4.f56161a);
        } else {
            z<R> empty = z.empty();
            f0.o(empty, "empty()");
            return empty;
        }
        z<R> map = v10.map(hVar);
        f0.o(map, "{\n                appDat…{ it as R }\n            }");
        return map;
    }

    @NotNull
    public io.reactivex.a g(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "networkKey");
        f0.p(str2, "moduleTag");
        f0.p(str3, "extrasTag");
        io.reactivex.a c10 = this.f56153e.c(str, str2, str3);
        f0.o(c10, "networkModuleDao.deleteS…ey, moduleTag, extrasTag)");
        return c10;
    }

    @NotNull
    public <Q> q<List<Q>> h(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Class<Q> cls) {
        String str4;
        q<md.c> qVar;
        f0.p(str, "networkKey");
        f0.p(str2, "moduleTag");
        f0.p(str3, "extrasTag");
        f0.p(cls, "resultTypeClass");
        String C = C();
        if (C == null) {
            qVar = q.X();
            str4 = "{\n            Maybe.empty()\n        }";
        } else {
            qVar = this.f56153e.f(C, str2, str3);
            str4 = "{\n            networkMod…Tag, extrasTag)\n        }";
        }
        f0.o(qVar, str4);
        q<R> x02 = this.f56153e.f(str, str2, str3).v1(qVar).x0(new e(new MeshNetworkCacheStore$loadSpecificModuleExtrasInfoList$1(cls)));
        f0.o(x02, "resultTypeClass: Class<Q… resultList\n            }");
        return x02;
    }

    @NotNull
    public <Q> q<Q> i(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Class<Q> cls) {
        String str4;
        q<md.c> qVar;
        f0.p(str, "networkKey");
        f0.p(str2, "moduleTag");
        f0.p(str3, "extrasTag");
        f0.p(cls, "resultTypeClass");
        String C = C();
        if (C == null) {
            qVar = q.X();
            str4 = "{\n            Maybe.empty()\n        }";
        } else {
            qVar = this.f56153e.f(C, str2, str3);
            str4 = "{\n            networkMod…Tag, extrasTag)\n        }";
        }
        f0.o(qVar, str4);
        q<R> x02 = this.f56153e.f(str, str2, str3).v1(qVar).x0(new i(new MeshNetworkCacheStore$loadSpecificModuleExtrasInfo$1(cls)));
        f0.o(x02, "resultTypeClass: Class<Q…          )\n            }");
        return x02;
    }

    public <R> void j(@Nullable String str, R r10) {
        String z10 = this.f56149a.z();
        if (!(z10.length() == 0)) {
            if (r10 instanceof String) {
                m a10 = this.f56151c.a();
                a10.T(str + z10, (String) r10);
            } else if (r10 instanceof Boolean) {
                m a11 = this.f56151c.a();
                a11.I(str + z10, (Boolean) r10);
            } else if (r10 instanceof Integer) {
                m a12 = this.f56151c.a();
                a12.P(str + z10, (Integer) r10);
            } else if (r10 instanceof Long) {
                m a13 = this.f56151c.a();
                a13.R(str + z10, (Long) r10);
            }
        }
    }

    @Nullable
    public <R> R k(@Nullable String str, R r10) {
        String z10 = this.f56149a.z();
        if (z10.length() == 0) {
            return null;
        }
        if (r10 instanceof String) {
            m a10 = this.f56152d.a();
            return a10.w(str + z10, (String) r10);
        } else if (r10 instanceof Boolean) {
            m a11 = this.f56152d.a();
            return Boolean.valueOf(a11.j(str + z10, ((Boolean) r10).booleanValue()));
        } else if (r10 instanceof Integer) {
            m a12 = this.f56152d.a();
            return Integer.valueOf(a12.q(str + z10, ((Number) r10).intValue()));
        } else if (!(r10 instanceof Long)) {
            return null;
        } else {
            m a13 = this.f56152d.a();
            return Long.valueOf(a13.t(str + z10, ((Number) r10).longValue()));
        }
    }

    @NotNull
    public <R> z<R> l(@Nullable String str, R r10) {
        z v10;
        o mVar;
        String z10 = this.f56149a.z();
        if (z10.length() == 0) {
            z<R> empty = z.empty();
            f0.o(empty, "empty()");
            return empty;
        }
        if (r10 instanceof String) {
            m a10 = this.f56152d.a();
            v10 = a10.A(str + z10, (String) r10);
            mVar = new j(MeshNetworkCacheStore$readFromNetworkDataStoreObservable$1.f56162a);
        } else if (r10 instanceof Boolean) {
            m a11 = this.f56152d.a();
            v10 = a11.l(str + z10, ((Boolean) r10).booleanValue());
            mVar = new k(MeshNetworkCacheStore$readFromNetworkDataStoreObservable$2.f56163a);
        } else if (r10 instanceof Integer) {
            m a12 = this.f56152d.a();
            v10 = a12.s(str + z10, ((Number) r10).intValue());
            mVar = new l(MeshNetworkCacheStore$readFromNetworkDataStoreObservable$3.f56164a);
        } else if (r10 instanceof Long) {
            m a13 = this.f56152d.a();
            v10 = a13.v(str + z10, ((Number) r10).longValue());
            mVar = new m(MeshNetworkCacheStore$readFromNetworkDataStoreObservable$4.f56165a);
        } else {
            z<R> empty2 = z.empty();
            f0.o(empty2, "empty()");
            return empty2;
        }
        z<R> map = v10.map(mVar);
        f0.o(map, "{\n                networ…{ it as R }\n            }");
        return map;
    }

    @NotNull
    public <Q> io.reactivex.a m(@NotNull String str, @NotNull String str2, @NotNull String str3, Q q10) {
        f0.p(str, "networkKey");
        f0.p(str2, "moduleTag");
        f0.p(str3, "extrasTag");
        io.reactivex.a h10 = this.f56153e.h(str, str2, str3, f56148g.z(q10));
        f0.o(h10, "networkModuleDao.updateS…Tag, GSON.toJson(result))");
        return h10;
    }
}
