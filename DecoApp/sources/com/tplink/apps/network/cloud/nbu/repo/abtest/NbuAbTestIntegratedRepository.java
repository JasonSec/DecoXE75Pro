package com.tplink.apps.network.cloud.nbu.repo.abtest;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.network.cloud.nbu.repo.AbstractNbuCloudStoreRepository;
import com.tplink.nbu.bean.abtest.AbTestInfoResult;
import com.tplink.nbu.bean.abtest.AbTestResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.u;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 12\u00020\u00012\u00020\u0002:\u00012B\u0017\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J \u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J$\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\f0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J \u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016J \u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\tH\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\tH\u0016J\u0010\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0017H\u0016R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0018\u0010(\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010\"¨\u00063"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/abtest/NbuAbTestIntegratedRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/AbstractNbuCloudStoreRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/abtest/m;", "Lkotlin/d1;", "o3", "m3", "", "deviceId", "testId", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/abtest/AbTestInfoResult;", "j3", "Lcom/tplink/nbu/bean/abtest/AbTestResult;", "f3", "F0", "R", "l1", "p", "p1", "", "b", "Z0", "g1", "Landroidx/lifecycle/LiveData;", "g2", "Lae/a;", "e", "Lae/a;", "mAbTestApi", "Landroidx/lifecycle/f0;", "f", "Landroidx/lifecycle/f0;", "mABTestLiveData", "g", "Ljava/lang/String;", "mJwtToken", "h", "mAbTestNbuCloudUrl", "i", "Lcom/tplink/nbu/bean/abtest/AbTestInfoResult;", "mAbTestInfoResult", "j", "mAbTestDeviceId", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudCacheStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "k", "a", "cloud_release"}, k = 1, mv = {1, 7, 1})
public class NbuAbTestIntegratedRepository extends AbstractNbuCloudStoreRepository implements m {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final a f43831k = new a((u) null);
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final String f43832l = "nbu_ab_test_cloud_url";
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final String f43833m = "_ab_test_device_id_tag";
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final String f43834n = "_ab_test_info_tag";
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final String f43835o = "_ab_test_banner_shown_tag";
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final String f43836p = "_ab_test_banner_closed_manually_tag";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final ae.a f43837e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final f0<AbTestInfoResult> f43838f = new f0<>();
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public String f43839g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final String f43840h;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public AbTestInfoResult f43841i;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    public String f43842j;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/abtest/NbuAbTestIntegratedRepository$a;", "", "", "AB_TEST_BANNER_CLOSED_MANUALLY_TAG", "Ljava/lang/String;", "AB_TEST_BANNER_SHOWN_TAG", "AB_TEST_DEVICE_ID_TAG", "AB_TEST_INFO_TAG", "NBU_AB_TEST_CLOUD_URL", "<init>", "()V", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NbuAbTestIntegratedRepository(@NotNull d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        kotlin.jvm.internal.f0.p(dVar, "accountContext");
        kotlin.jvm.internal.f0.p(aVar, "cloudCacheStore");
        Object m10 = this.f57358a.m(ae.a.class);
        kotlin.jvm.internal.f0.o(m10, "mNbuCloudClient.create(AbTestApi::class.java)");
        this.f43837e = (ae.a) m10;
        String str = this.mAccountContext.i().i().get(f43832l);
        this.f43840h = (String) (str == null ? "" : str);
        this.f43842j = "";
        o3();
        m3();
    }

    /* access modifiers changed from: private */
    public static final e0 d3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 e3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<AbTestResult<AbTestInfoResult>> f3(String str, String str2) {
        z<AbTestResult<AbTestInfoResult>> retry = this.f43837e.a(this.f43840h, this.f43839g, this.mAccountContext.d().getAccountId(), str2, this.mAccountContext.d().getCountryCode()).doOnNext(new a(new NbuAbTestIntegratedRepository$getABTestTaskInfo$1(this))).doFinally(new b(this, str)).retry(3, new c(NbuAbTestIntegratedRepository$getABTestTaskInfo$3.f43844a));
        kotlin.jvm.internal.f0.o(retry, "private fun getABTestTas…Exception\n        }\n    }");
        return retry;
    }

    /* access modifiers changed from: private */
    public static final void g3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void h3(NbuAbTestIntegratedRepository nbuAbTestIntegratedRepository, String str) {
        kotlin.jvm.internal.f0.p(nbuAbTestIntegratedRepository, "this$0");
        kotlin.jvm.internal.f0.p(str, "$deviceId");
        nbuAbTestIntegratedRepository.f43842j = str;
        nbuAbTestIntegratedRepository.I2(nbuAbTestIntegratedRepository.mAccountContext.d().getAccountId() + f43833m, str);
    }

    /* access modifiers changed from: private */
    public static final boolean i3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public final z<AbTestInfoResult> j3(String str, String str2) {
        z<AbTestInfoResult> flatMap = E2(this.mAccountContext.d().getAccountId() + f43834n, "").map(new e(NbuAbTestIntegratedRepository$handleRefreshABTestInfo$1.f43845a)).flatMap(new f(new NbuAbTestIntegratedRepository$handleRefreshABTestInfo$2(this, str, str2)));
        kotlin.jvm.internal.f0.o(flatMap, "private fun handleRefres…    }\n            }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final AbTestResult k3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (AbTestResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 l3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final void m3() {
        E2(this.mAccountContext.d().getAccountId() + f43833m, "").map(new g(new NbuAbTestIntegratedRepository$loadABTestDeviceId$1(this))).subscribeOn(b.d()).subscribe();
    }

    /* access modifiers changed from: private */
    public static final d1 n3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (d1) lVar.invoke(obj);
    }

    private final void o3() {
        E2(this.mAccountContext.d().getAccountId() + f43834n, "").map(new h(NbuAbTestIntegratedRepository$loadABTestTaskInfo$1.f43847a)).map(new i(new NbuAbTestIntegratedRepository$loadABTestTaskInfo$2(this))).subscribeOn(b.d()).subscribe();
    }

    /* access modifiers changed from: private */
    public static final AbTestResult p3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (AbTestResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final d1 q3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (d1) lVar.invoke(obj);
    }

    @NotNull
    public z<AbTestInfoResult> F0(@NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        kotlin.jvm.internal.f0.p(str2, "testId");
        z<AbTestInfoResult> flatMap = E2(this.mAccountContext.d().getAccountId() + f43833m, "").flatMap(new d(new NbuAbTestIntegratedRepository$checkDeviceQualification$1(this, str, str2)));
        kotlin.jvm.internal.f0.o(flatMap, "override fun checkDevice…    }\n            }\n    }");
        return flatMap;
    }

    @NotNull
    public z<AbTestInfoResult> R(@NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        kotlin.jvm.internal.f0.p(str2, "testId");
        z<AbTestInfoResult> flatMap = E2(this.mAccountContext.d().getAccountId() + f43833m, "").flatMap(new j(new NbuAbTestIntegratedRepository$checkAndRefreshABTestInfo$1(str, this, str2)));
        kotlin.jvm.internal.f0.o(flatMap, "override fun checkAndRef…    }\n            }\n    }");
        return flatMap;
    }

    public void Z0() {
        I2(this.mAccountContext.d().getAccountId() + f43835o, Boolean.TRUE);
    }

    @NotNull
    public z<Boolean> b() {
        return E2(this.mAccountContext.d().getAccountId() + f43836p, Boolean.FALSE);
    }

    @NotNull
    public z<Boolean> g1() {
        return E2(this.mAccountContext.d().getAccountId() + f43835o, Boolean.FALSE);
    }

    @NotNull
    public LiveData<AbTestInfoResult> g2() {
        return this.f43838f;
    }

    @Nullable
    public AbTestInfoResult l1() {
        return this.f43841i;
    }

    @Nullable
    public String p() {
        return (String) D2(this.mAccountContext.d().getAccountId() + f43833m, "");
    }

    public void p1() {
        I2(this.mAccountContext.d().getAccountId() + f43836p, Boolean.TRUE);
    }
}
