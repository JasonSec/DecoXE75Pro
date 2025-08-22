package com.tplink.libtpnetwork.cloud.basic.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.network.cloud.basic.repo.account.TcAccountIntegratedRepository;
import com.tplink.cloud.bean.account.result.CloudUserResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.cloud.CloudDataStore;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.u;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sk.c;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010#\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 X2\u00020\u0001:\u0001YB\u001b\b\u0007\u0012\u0006\u0010S\u001a\u00020R\u0012\b\b\u0002\u0010U\u001a\u00020T¢\u0006\u0004\bV\u0010WJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\u0006\u0010\n\u001a\u00020\u0004J\u0010\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\rJ\u0006\u0010\u0012\u001a\u00020\u0004J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013J\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0002J\u0006\u0010\u0018\u001a\u00020\u0002J\u000e\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0010J\u0006\u0010\u001c\u001a\u00020\u001bJ\u000e\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001bJ\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013J\u000e\u0010!\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\"\u001a\u00020\u0004J\u0010\u0010$\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\u0006J\u0010\u0010%\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\u0006J\u0010\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&H\u0016J\"\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016J\b\u0010,\u001a\u00020 H\u0016J\u0018\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\r2\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0016R\u0014\u00103\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0002088\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u0002088\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010:R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00020>8\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010D\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00060H8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0011\u0010N\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0017\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00060\r8F¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006Z"}, d2 = {"Lcom/tplink/libtpnetwork/cloud/basic/repository/TCAccountRepository;", "Lcom/tplink/apps/network/cloud/basic/repo/account/TcAccountIntegratedRepository;", "", "show", "Lkotlin/d1;", "r5", "", "notificationTag", "y5", "X4", "q5", "value", "z5", "Lio/reactivex/z;", "Z4", "s5", "", "d5", "v5", "Landroidx/lifecycle/LiveData;", "c5", "Y4", "hasNewMessage", "u5", "m5", "lastShowTime", "w5", "", "e5", "newMessageCount", "x5", "j5", "Lio/reactivex/a;", "f5", "t5", "deviceIdMd5", "V4", "n5", "Lcom/tplink/cloud/context/TCAccountBean;", "accountInfo", "i0", "Lba/a;", "mfaMetadata", "n1", "L1", "cloudUserName", "Lcom/tplink/cloud/bean/account/result/CloudUserResult;", "R0", "Lcom/tplink/libtpnetwork/persistence/datastore/AppDataStoreDAO;", "l", "Lcom/tplink/libtpnetwork/persistence/datastore/AppDataStoreDAO;", "mAppDataStoreDAO", "Lcom/tplink/libtpnetwork/persistence/datastore/a;", "m", "Lcom/tplink/libtpnetwork/persistence/datastore/a;", "mAccountDataStoreDAO", "Landroidx/lifecycle/f0;", "n", "Landroidx/lifecycle/f0;", "mDiscoverNewEvent", "o", "mDiscoverEntranceEvent", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "p", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "mRequestNotification", "q", "J", "mLastShowTime", "r", "I", "mNewMessageCount", "", "s", "Ljava/util/Set;", "mOwnershipTransferDeviceSet", "l5", "()Z", "isFirstTimeApplyCameraPermission", "k5", "()Lio/reactivex/z;", "touchId", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "dataStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "t", "a", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TCAccountRepository extends TcAccountIntegratedRepository {
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public static final a f56003t = new a((u) null);
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final String f56004u = "NOTIFICATION_TEST_A";
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public static final String f56005v = "NOTIFICATION_TEST_B";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final AppDataStoreDAO f56006l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final com.tplink.libtpnetwork.persistence.datastore.a f56007m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final f0<Boolean> f56008n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final f0<Boolean> f56009o;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public final SingleLiveEvent<Boolean> f56010p;

    /* renamed from: q  reason: collision with root package name */
    private long f56011q;

    /* renamed from: r  reason: collision with root package name */
    private int f56012r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final Set<String> f56013s;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/libtpnetwork/cloud/basic/repository/TCAccountRepository$a;", "", "", "NOTIFICATION_TEST_A", "Ljava/lang/String;", "NOTIFICATION_TEST_B", "<init>", "()V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TCAccountRepository(@NotNull d dVar) {
        this(dVar, (com.tplink.apps.network.cloud.basic.repo.a) null, 2, (u) null);
        kotlin.jvm.internal.f0.p(dVar, "accountContext");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TCAccountRepository(@NotNull d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        kotlin.jvm.internal.f0.p(dVar, "accountContext");
        kotlin.jvm.internal.f0.p(aVar, "dataStore");
        AppDataStoreDAO A = AppDataStoreDAO.A();
        kotlin.jvm.internal.f0.o(A, "getInstance()");
        this.f56006l = A;
        this.f56008n = new f0<>();
        this.f56009o = new f0<>();
        this.f56010p = new SingleLiveEvent<>();
        this.f56012r = -1;
        this.f56013s = new LinkedHashSet();
        this.f56007m = new com.tplink.libtpnetwork.persistence.datastore.a(this.mAccountContext.d() != null ? this.mAccountContext.d().getAccountId() : null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TCAccountRepository(d dVar, com.tplink.apps.network.cloud.basic.repo.a aVar, int i10, u uVar) {
        this(dVar, (i10 & 2) != 0 ? new CloudDataStore(dVar) : aVar);
    }

    /* access modifiers changed from: private */
    public static final void W4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String X4() {
        String cloudUserName = i1().getCloudUserName();
        if (cloudUserName == null || cloudUserName.length() == 0) {
            return "";
        }
        String r10 = xd.a.r(cloudUserName);
        kotlin.jvm.internal.f0.o(r10, "{\n            CodecUtils…(cloudUserName)\n        }");
        return r10;
    }

    /* access modifiers changed from: private */
    public static final void a5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void b5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 g5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Boolean h5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void i5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void o5(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void p5() {
        c.k().i();
    }

    /* access modifiers changed from: private */
    public final void r5(boolean z10) {
        this.f56009o.n(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: private */
    public final void y5(String str) {
        String str2 = ((int) ((Math.random() * ((double) 10)) + ((double) 1))) % 2 == 0 ? f56004u : f56005v;
        this.f56010p.n(Boolean.valueOf(kotlin.jvm.internal.f0.g(str2, str)));
        this.f56006l.w1(str2);
    }

    @NotNull
    public io.reactivex.a L1() {
        io.reactivex.a M = super.L1().M(new d());
        kotlin.jvm.internal.f0.o(M, "super.logoutCurrentAccou…TrackerId()\n            }");
        return M;
    }

    @NotNull
    public z<CloudUserResult> R0(@Nullable String str) {
        z<CloudUserResult> doOnNext = super.R0(str).doOnNext(new g(new TCAccountRepository$getAccountInfo$1(this)));
        kotlin.jvm.internal.f0.o(doOnNext, "override fun getAccountI…        )\n        }\n    }");
        return doOnNext;
    }

    public final void V4(@Nullable String str) {
        if (str != null) {
            this.f56013s.add(str);
        }
    }

    @NotNull
    public final LiveData<Boolean> Y4() {
        return this.f56009o;
    }

    @NotNull
    public final z<Boolean> Z4() {
        z<Boolean> doOnError = this.f56007m.i(X4()).doOnNext(new e(new TCAccountRepository$getDiscoverEntranceShow$1(this))).doOnError(new f(new TCAccountRepository$getDiscoverEntranceShow$2(this)));
        kotlin.jvm.internal.f0.o(doOnError, "fun getDiscoverEntranceS…ranceEvent(false) }\n    }");
        return doOnError;
    }

    @NotNull
    public final LiveData<Boolean> c5() {
        return this.f56008n;
    }

    @NotNull
    public final z<Long> d5() {
        z<Long> n10 = this.f56007m.n(X4());
        kotlin.jvm.internal.f0.o(n10, "mAccountDataStoreDAO.get…me(getCloudUserNameMD5())");
        return n10;
    }

    public final int e5() {
        return this.f56012r;
    }

    @NotNull
    public final io.reactivex.a f5(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "notificationTag");
        io.reactivex.a ignoreElements = this.f56006l.m0().flatMap(new h(new TCAccountRepository$getNotificationTestTag$1(this))).map(new i(new TCAccountRepository$getNotificationTestTag$2(this, str))).doOnError(new j(new TCAccountRepository$getNotificationTestTag$3(this))).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "fun getNotificationTestT…  .ignoreElements()\n    }");
        return ignoreElements;
    }

    public void i0(@NotNull TCAccountBean tCAccountBean) {
        kotlin.jvm.internal.f0.p(tCAccountBean, "accountInfo");
        super.i0(tCAccountBean);
        this.f56007m.B(this.mAccountContext.d().getAccountId());
    }

    @NotNull
    public final LiveData<Boolean> j5() {
        return this.f56010p;
    }

    @NotNull
    public final z<String> k5() {
        z<String> S = this.f56006l.S();
        kotlin.jvm.internal.f0.o(S, "mAppDataStoreDAO.touchId");
        return S;
    }

    public final boolean l5() {
        return this.f56006l.h0();
    }

    public final boolean m5() {
        return kotlin.jvm.internal.f0.g(this.f56008n.f(), Boolean.TRUE);
    }

    @NotNull
    public z<Boolean> n1(@Nullable TCAccountBean tCAccountBean, @Nullable ba.a aVar) {
        z<Boolean> doOnNext = super.n1(tCAccountBean, aVar).doOnNext(new k(new TCAccountRepository$loginCloudAccount$1(this)));
        kotlin.jvm.internal.f0.o(doOnNext, "override fun loginCloudA…    )\n            }\n    }");
        return doOnNext;
    }

    public final boolean n5(@Nullable String str) {
        return (str == null || str.length() == 0) || !this.f56013s.contains(str);
    }

    public final void q5() {
        this.f56006l.Q0();
    }

    public final void s5(boolean z10) {
        this.f56009o.n(Boolean.valueOf(z10));
        this.f56007m.G(X4(), z10);
    }

    public final void t5() {
        this.f56006l.h1();
    }

    public final void u5(boolean z10) {
        this.f56008n.n(Boolean.valueOf(z10));
    }

    public final void v5() {
        this.f56007m.N(X4(), this.f56011q);
    }

    public final void w5(long j10) {
        this.f56011q = j10;
    }

    public final void x5(int i10) {
        this.f56012r = i10;
    }

    public final void z5(@Nullable String str) {
        this.f56006l.E1(str);
    }
}
