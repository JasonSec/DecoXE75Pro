package com.tplink.libtpnetwork.cloud;

import com.google.gson.Gson;
import com.tplink.apps.network.cloud.basic.repo.account.TcAccountIntegratedRepository;
import com.tplink.apps.network.cloud.basic.repo.account.TcMFAIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository;
import com.tplink.libtpnetwork.persistence.database.AppDatabase;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.nbu.bean.billing.ReceiptParams;
import gm.l;
import io.reactivex.q;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import mb.d;
import ol.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010$\u001a\u00020\"¢\u0006\u0004\b1\u00102J\u0012\u0010\u0004\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016JB\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0016JH\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\r\"\u0004\b\u0000\u0010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0016J;\u0010\u0013\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J&\u0010\u0015\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016J)\u0010\u0017\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019\"\u0004\b\u0000\u0010\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001d\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001c\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010\u001f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001f\u0010\u0018J-\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u0019\"\u0004\b\u0000\u0010\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0004\b \u0010\u001bJ'\u0010!\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001c\u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\u001eR\u0014\u0010$\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010#R\u0014\u0010'\u001a\u00020%8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010&R\u0014\u0010*\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010,R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010/¨\u00063"}, d2 = {"Lcom/tplink/libtpnetwork/cloud/CloudDataStore;", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "", "tag", "y", "Lcom/tplink/libtputility/security/a;", "g", "R", "accountKey", "moduleTag", "extrasTag", "Ljava/lang/Class;", "resultTypeClass", "Lio/reactivex/q;", "h", "", "j", "result", "Lkotlin/d1;", "k", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "i", "defaultValue", "a", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "Lio/reactivex/z;", "f", "(Ljava/lang/String;Ljava/lang/Object;)Lio/reactivex/z;", "info", "e", "(Ljava/lang/String;Ljava/lang/Object;)V", "d", "b", "c", "Lmb/d;", "Lmb/d;", "accountContext", "Lcom/tplink/libtpnetwork/persistence/datastore/AppDataStoreDAO;", "Lcom/tplink/libtpnetwork/persistence/datastore/AppDataStoreDAO;", "mAppDataStoreDAO", "Lcom/tplink/libtpnetwork/persistence/datastore/a;", "Lcom/tplink/libtpnetwork/persistence/datastore/a;", "mAccountDataStoreDAO", "Lcom/tplink/libtpnetwork/persistence/database/dao/d;", "Lcom/tplink/libtpnetwork/persistence/database/dao/d;", "mCloudModuleDao", "Lcom/tplink/libtpnetwork/persistence/database/dao/b;", "Lcom/tplink/libtpnetwork/persistence/database/dao/b;", "mBillingDao", "<init>", "(Lmb/d;)V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class CloudDataStore implements com.tplink.apps.network.cloud.basic.repo.a {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f55977f = new a((u) null);

    /* renamed from: g  reason: collision with root package name */
    private static final String f55978g = CloudDataStore.class.getSimpleName();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static final Gson f55979h = b.a();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d f55980a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final AppDataStoreDAO f55981b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final com.tplink.libtpnetwork.persistence.datastore.a f55982c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final com.tplink.libtpnetwork.persistence.database.dao.d f55983d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private com.tplink.libtpnetwork.persistence.database.dao.b f55984e;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0007\u001a\n \u0003*\u0004\u0018\u00010\u00060\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/libtpnetwork/cloud/CloudDataStore$a;", "", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "GSON", "Lcom/google/gson/Gson;", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public CloudDataStore(@NotNull d dVar) {
        f0.p(dVar, "accountContext");
        this.f55980a = dVar;
        AppDataStoreDAO A = AppDataStoreDAO.A();
        f0.o(A, "getInstance()");
        this.f55981b = A;
        this.f55982c = new com.tplink.libtpnetwork.persistence.datastore.a(dVar.d().getAccountId());
        com.tplink.libtpnetwork.persistence.database.dao.d R = AppDatabase.f56747q.R();
        f0.o(R, "INSTANCE.cloudModuleDao()");
        this.f55983d = R;
        com.tplink.libtpnetwork.persistence.database.dao.b Q = AppDatabase.f56747q.Q();
        f0.o(Q, "INSTANCE.billingDao()");
        this.f55984e = Q;
    }

    /* access modifiers changed from: private */
    public static final List A(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List B(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List C(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Object D(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Object E(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return lVar.invoke(obj);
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

    private final String y(String str) {
        TcMFAIntegratedRepository.a aVar = TcMFAIntegratedRepository.f43640i;
        if (f0.g(str, aVar.f())) {
            return aVar.f() + this.f55980a.d().getCloudUserName();
        } else if (f0.g(str, aVar.h())) {
            return aVar.h() + this.f55980a.d().getCloudUserName();
        } else if (f0.g(str, this.f55980a.d().getCloudUserName())) {
            String cloudUserName = this.f55980a.d().getCloudUserName();
            return cloudUserName == null ? "" : cloudUserName;
        } else {
            boolean z10 = false;
            if (str != null && u.u2(str, TcAccountIntegratedRepository.f43623e.k(), false, 2, (Object) null)) {
                z10 = true;
            }
            if (z10) {
                return str;
            }
            return str + this.f55980a.d().getAccountId();
        }
    }

    /* access modifiers changed from: private */
    public static final Object z(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return lVar.invoke(obj);
    }

    @Nullable
    public <R> R a(@Nullable String str, R r10) {
        return r10 instanceof String ? this.f55981b.a().w(str, (String) r10) : r10 instanceof Boolean ? Boolean.valueOf(this.f55981b.a().j(str, ((Boolean) r10).booleanValue())) : r10 instanceof Integer ? Integer.valueOf(this.f55981b.a().q(str, ((Number) r10).intValue())) : r10 instanceof Long ? Long.valueOf(this.f55981b.a().t(str, ((Number) r10).longValue())) : r10;
    }

    @NotNull
    public <R> z<R> b(@Nullable String str, R r10) {
        z v10;
        o jVar;
        String accountId = this.f55980a.d().getAccountId();
        if (accountId == null || accountId.length() == 0) {
            String str2 = f55978g;
            td.a.e(str2, "ReadFromAccountDataStoreObservable failed: tag = " + str);
            z<R> just = z.just(r10);
            f0.o(just, "just(defaultValue)");
            return just;
        }
        if (r10 instanceof String) {
            v10 = this.f55982c.a().A(y(str), (String) r10);
            jVar = new g(CloudDataStore$readFromAccountDataStoreObservable$1.f55987a);
        } else if (r10 instanceof Boolean) {
            v10 = this.f55982c.a().l(y(str), ((Boolean) r10).booleanValue());
            jVar = new h(CloudDataStore$readFromAccountDataStoreObservable$2.f55988a);
        } else if (r10 instanceof Integer) {
            v10 = this.f55982c.a().s(y(str), ((Number) r10).intValue());
            jVar = new i(CloudDataStore$readFromAccountDataStoreObservable$3.f55989a);
        } else if (r10 instanceof Long) {
            v10 = this.f55982c.a().v(y(str), ((Number) r10).longValue());
            jVar = new j(CloudDataStore$readFromAccountDataStoreObservable$4.f55990a);
        } else {
            z<R> just2 = z.just(r10);
            f0.o(just2, "just(defaultValue)");
            return just2;
        }
        z<R> map = v10.map(jVar);
        f0.o(map, "{\n                mAccou…{ it as R }\n            }");
        return map;
    }

    public <R> void c(@Nullable String str, R r10) {
        String accountId = this.f55980a.d().getAccountId();
        if (accountId == null || accountId.length() == 0) {
            String str2 = f55978g;
            td.a.e(str2, "WriteToAccountDataStore failed: tag = " + str);
        } else if (r10 instanceof String) {
            this.f55982c.a().T(y(str), (String) r10);
        } else if (r10 instanceof Boolean) {
            this.f55982c.a().I(y(str), (Boolean) r10);
        } else if (r10 instanceof Integer) {
            this.f55982c.a().P(y(str), (Integer) r10);
        } else if (r10 instanceof Long) {
            this.f55982c.a().R(y(str), (Long) r10);
        }
    }

    @Nullable
    public <R> R d(@Nullable String str, R r10) {
        String accountId = this.f55980a.d().getAccountId();
        if (!(accountId == null || accountId.length() == 0)) {
            return r10 instanceof String ? this.f55982c.a().w(y(str), (String) r10) : r10 instanceof Boolean ? Boolean.valueOf(this.f55982c.a().j(y(str), ((Boolean) r10).booleanValue())) : r10 instanceof Integer ? Integer.valueOf(this.f55982c.a().q(y(str), ((Number) r10).intValue())) : r10 instanceof Long ? Long.valueOf(this.f55982c.a().t(y(str), ((Number) r10).longValue())) : r10;
        }
        String str2 = f55978g;
        td.a.e(str2, "ReadFromAccountDataStore failed: tag = " + str);
        return r10;
    }

    public <R> void e(@Nullable String str, R r10) {
        if (r10 instanceof String) {
            this.f55981b.a().T(str, (String) r10);
        } else if (r10 instanceof Boolean) {
            this.f55981b.a().I(str, (Boolean) r10);
        } else if (r10 instanceof Integer) {
            this.f55981b.a().P(str, (Integer) r10);
        } else if (r10 instanceof Long) {
            this.f55981b.a().R(str, (Long) r10);
        }
    }

    @NotNull
    public <R> z<R> f(@Nullable String str, R r10) {
        z v10;
        o cVar;
        if (r10 instanceof String) {
            v10 = this.f55981b.a().A(str, (String) r10);
            cVar = new k(CloudDataStore$readFromAppDataStoreObservable$1.f55991a);
        } else if (r10 instanceof Boolean) {
            v10 = this.f55981b.a().l(str, ((Boolean) r10).booleanValue());
            cVar = new l(CloudDataStore$readFromAppDataStoreObservable$2.f55992a);
        } else if (r10 instanceof Integer) {
            v10 = this.f55981b.a().s(str, ((Number) r10).intValue());
            cVar = new b(CloudDataStore$readFromAppDataStoreObservable$3.f55993a);
        } else if (r10 instanceof Long) {
            v10 = this.f55981b.a().v(str, ((Number) r10).longValue());
            cVar = new c(CloudDataStore$readFromAppDataStoreObservable$4.f55994a);
        } else {
            z<R> just = z.just(r10);
            f0.o(just, "just(defaultValue)");
            return just;
        }
        z<R> map = v10.map(cVar);
        f0.o(map, "{\n                mAppDa…{ it as R }\n            }");
        return map;
    }

    @Nullable
    public com.tplink.libtputility.security.a g() {
        return this.f55981b.t();
    }

    @NotNull
    public <R> q<R> h(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Class<R> cls) {
        String str4;
        q<R> qVar;
        if (str == null || str2 == null || str3 == null) {
            qVar = q.X();
            str4 = "{\n            Maybe.empty()\n        }";
        } else {
            qVar = this.f55983d.f(str, str2, str3).x0(new a(new CloudDataStore$loadFromDatabase$1(cls))).t1(io.reactivex.schedulers.b.d());
            str4 = "resultTypeClass: Class<R…scribeOn(Schedulers.io())";
        }
        f0.o(qVar, str4);
        return qVar;
    }

    public void i(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        if (str != null && str2 != null && str3 != null) {
            (f0.g(NbuBillingIntegratedRepository.f44047p, str2) ? this.f55984e.b(str3) : this.f55983d.c(str, str2, str3)).J0();
        }
    }

    @NotNull
    public <R> q<List<R>> j(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Class<R> cls) {
        String str4;
        q<R> qVar;
        if (str == null || str2 == null || str3 == null) {
            qVar = q.X();
            str4 = "{\n            Maybe.empty()\n        }";
        } else if (f0.g(NbuBillingIntegratedRepository.f44047p, str2)) {
            qVar = this.f55984e.g(str).s0(new d(CloudDataStore$loadListFromDatabase$1.f55985a)).s0(new e(CloudDataStore$loadListFromDatabase$2.f55986a)).u1();
            str4 = "R> loadListFromDatabase(…     .toMaybe()\n        }";
        } else {
            qVar = this.f55983d.f(str, str2, str3).x0(new f(new CloudDataStore$loadListFromDatabase$3(cls))).t1(io.reactivex.schedulers.b.d());
            str4 = "resultTypeClass: Class<R…scribeOn(Schedulers.io())";
        }
        f0.o(qVar, str4);
        return qVar;
    }

    public <R> void k(@Nullable String str, @Nullable String str2, @Nullable String str3, R r10) {
        io.reactivex.a aVar;
        if (r10 != null && str != null && str2 != null && str3 != null) {
            if (f0.g(NbuBillingIntegratedRepository.f44047p, str2)) {
                ReceiptParams receiptParams = (ReceiptParams) r10;
                aVar = this.f55984e.d(receiptParams.getAccountId(), receiptParams.getPurchaseData().getPackageName(), receiptParams.getPurchaseData().getProductId(), receiptParams.getPurchaseData().getPurchaseToken());
            } else {
                aVar = this.f55983d.h(str, str2, str3, f55979h.z(r10));
            }
            aVar.J0();
        }
    }
}
