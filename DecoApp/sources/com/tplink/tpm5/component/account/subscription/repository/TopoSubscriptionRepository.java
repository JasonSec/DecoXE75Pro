package com.tplink.tpm5.component.account.subscription.repository;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.android.billingclient.api.Purchase;
import com.tplink.apps.data.subscription.model.ProductDetails;
import com.tplink.apps.data.subscription.model.ProductPurchase;
import com.tplink.apps.data.subscription.model.SubscriptionABTestBean;
import com.tplink.apps.data.subscription.repository.SubscriptionIntegratedCloudRepository;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.nbu.repo.abtest.NbuAbTestIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.nbu.bean.abtest.AbTestInfoResult;
import com.tplink.nbu.bean.billing.BillingResult;
import com.tplink.nbu.bean.billing.ProductGroupInfoBean;
import com.tplink.nbu.bean.billing.ReceiptParams;
import com.tplink.nbu.bean.billing.ServiceInfoResult;
import com.tplink.nbu.bean.billing.SubscriptionParams;
import com.tplink.nbu.bean.billing.SubscriptionResult;
import com.tplink.nbu.bean.billing.VerifyReceiptResult;
import com.tplink.nbu.define.HomeShieldProviders;
import com.tplink.tpm5.b;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.more.pp.repository.e;
import com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.AviraFeatureLimitResult;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import dagger.hilt.android.qualifiers.ApplicationContext;
import gm.l;
import io.reactivex.a;
import io.reactivex.g;
import io.reactivex.z;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u00102\u001a\u000201\u0012\u0006\u0010^\u001a\u00020[¢\u0006\u0004\by\u0010zJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\bH\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0014J\b\u0010\u0013\u001a\u00020\u0004H\u0014J\b\u0010\u0014\u001a\u00020\u0004H\u0014J\b\u0010\u0015\u001a\u00020\u0004H\u0014J\b\u0010\u0016\u001a\u00020\u0004H\u0014J\b\u0010\u0017\u001a\u00020\u0004H\u0014J\b\u0010\u0018\u001a\u00020\u0004H\u0014J\b\u0010\u0019\u001a\u00020\u0004H\u0014J\b\u0010\u001a\u001a\u00020\u0004H\u0014J\b\u0010\u001b\u001a\u00020\u0004H\u0014J\b\u0010\u001c\u001a\u00020\u0004H\u0014J\b\u0010\u001d\u001a\u00020\u0004H\u0014J\b\u0010\u001e\u001a\u00020\u0004H\u0014J\b\u0010\u001f\u001a\u00020\bH\u0014J\b\u0010 \u001a\u00020\bH\u0014J\b\u0010!\u001a\u00020\bH\u0014J\b\u0010\"\u001a\u00020\bH\u0014J\u0016\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020$\u0018\u00010#H\u0016J\u0014\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0&H\u0016J\b\u0010+\u001a\u00020*H\u0016J\u001e\u00100\u001a\u00020/2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0,2\u0006\u0010.\u001a\u00020\bH\u0014J\u001c\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030,0&2\u0006\u00102\u001a\u000201H\u0014J\u001c\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050,0&2\u0006\u00102\u001a\u000201H\u0014J\u001e\u0010;\u001a\b\u0012\u0004\u0012\u0002050&2\u0006\u00108\u001a\u0002072\u0006\u0010:\u001a\u000209H\u0014J\u0016\u0010=\u001a\b\u0012\u0004\u0012\u0002050&2\u0006\u0010<\u001a\u000205H\u0014J\u001e\u0010@\u001a\b\u0012\u0004\u0012\u00020?0&2\u0006\u0010>\u001a\u00020\b2\u0006\u0010<\u001a\u000205H\u0014J\u0016\u0010D\u001a\b\u0012\u0004\u0012\u00020C0&2\u0006\u0010B\u001a\u00020AH\u0014J\"\u0010G\u001a\u00020*2\u0006\u00102\u001a\u0002012\b\u0010E\u001a\u0004\u0018\u00010\b2\u0006\u0010F\u001a\u00020\u0004H\u0014J\u0010\u0010I\u001a\u00020/2\u0006\u0010B\u001a\u00020HH\u0014J\u0010\u0010K\u001a\u00020/2\u0006\u0010J\u001a\u00020\bH\u0014J\b\u0010L\u001a\u00020*H\u0014J\b\u0010M\u001a\u00020\bH\u0016J\b\u0010N\u001a\u00020\bH\u0016J\b\u0010O\u001a\u00020\u0004H\u0016J\b\u0010P\u001a\u00020\bH\u0014J\b\u0010Q\u001a\u00020\bH\u0016J\n\u0010S\u001a\u0004\u0018\u00010RH\u0016J&\u0010W\u001a\u00020*2\b\u0010T\u001a\u0004\u0018\u00010\b2\b\u0010U\u001a\u0004\u0018\u00010\b2\b\u0010V\u001a\u0004\u0018\u00010\bH\u0014J\b\u0010X\u001a\u00020\u0004H\u0016R\u0014\u00102\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010^\u001a\u00020[8\u0002X\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u001b\u0010d\u001a\u00020_8BX\u0002¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001b\u0010i\u001a\u00020e8BX\u0002¢\u0006\f\n\u0004\bf\u0010a\u001a\u0004\bg\u0010hR\u001b\u0010m\u001a\u00020j8BX\u0002¢\u0006\f\n\u0004\bX\u0010a\u001a\u0004\bk\u0010lR#\u0010s\u001a\n o*\u0004\u0018\u00010n0n8BX\u0002¢\u0006\f\n\u0004\bp\u0010a\u001a\u0004\bq\u0010rR#\u0010x\u001a\n o*\u0004\u0018\u00010t0t8BX\u0002¢\u0006\f\n\u0004\bu\u0010a\u001a\u0004\bv\u0010w¨\u0006{"}, d2 = {"Lcom/tplink/tpm5/component/account/subscription/repository/TopoSubscriptionRepository;", "Lcom/tplink/apps/data/subscription/repository/SubscriptionIntegratedCloudRepository;", "", "flag", "", "U1", "Lcom/tplink/cloud/context/TCAccountBean;", "d", "", "X", "j", "c", "c0", "b", "h", "O", "s", "V", "o1", "p1", "w1", "q1", "v1", "x1", "k1", "n1", "r1", "u1", "s1", "t1", "l1", "Y0", "U0", "f1", "a1", "", "Lcom/tplink/nbu/bean/billing/ProductGroupInfoBean;", "e", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/billing/BillingResult;", "Lcom/tplink/nbu/bean/billing/ServiceInfoResult;", "f", "Lio/reactivex/a;", "L", "", "ppList", "deviceId", "Lkotlin/d1;", "B1", "Landroid/content/Context;", "context", "Lcom/tplink/apps/data/subscription/model/ProductDetails;", "d1", "Lcom/android/billingclient/api/Purchase;", "e1", "Landroid/app/Activity;", "activity", "Lcom/tplink/apps/data/subscription/model/ProductPurchase;", "productPurchase", "I0", "purchase", "C0", "sku", "Lcom/tplink/nbu/bean/billing/VerifyReceiptResult;", "F1", "Lcom/tplink/nbu/bean/billing/SubscriptionParams;", "params", "Lcom/tplink/nbu/bean/billing/SubscriptionResult;", "D0", "activatedDeviceId", "reconnect", "y1", "Lcom/tplink/nbu/bean/billing/ReceiptParams;", "A1", "purchaseToken", "M0", "L0", "l", "a", "u", "c1", "G", "Lcom/tplink/apps/data/subscription/model/SubscriptionABTestBean;", "P", "purchaseProductId", "accountId", "deviceID", "C1", "B", "x", "Landroid/content/Context;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "y", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/apps/network/cloud/nbu/repo/subscription/NbuBillingIntegratedRepository;", "z", "Lkotlin/p;", "P1", "()Lcom/tplink/apps/network/cloud/nbu/repo/subscription/NbuBillingIntegratedRepository;", "billingRepository", "Lcom/tplink/apps/network/cloud/nbu/repo/abtest/NbuAbTestIntegratedRepository;", "A", "O1", "()Lcom/tplink/apps/network/cloud/nbu/repo/abtest/NbuAbTestIntegratedRepository;", "abTestRepository", "Lcom/tplink/libtpnetwork/mesh/global/MeshNetworkManager;", "R1", "()Lcom/tplink/libtpnetwork/mesh/global/MeshNetworkManager;", "meshNetworkManager", "Lcom/tplink/tpm5/component/account/subscription/repository/a;", "kotlin.jvm.PlatformType", "C", "Q1", "()Lcom/tplink/tpm5/component/account/subscription/repository/a;", "meshAviraRepository", "Lcom/tplink/tpm5/component/more/vpn/repository/MeshVPNClientRepository;", "D", "S1", "()Lcom/tplink/tpm5/component/more/vpn/repository/MeshVPNClientRepository;", "meshVpnClientRepository", "<init>", "(Landroid/content/Context;Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoSubscriptionRepository extends SubscriptionIntegratedCloudRepository {
    @NotNull
    private final p A = r.a(new TopoSubscriptionRepository$abTestRepository$2(this));
    @NotNull
    private final p B = r.a(new TopoSubscriptionRepository$meshNetworkManager$2(this));
    @NotNull
    private final p C = r.a(new TopoSubscriptionRepository$meshAviraRepository$2(this));
    @NotNull
    private final p D = r.a(new TopoSubscriptionRepository$meshVpnClientRepository$2(this));
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final Context f59035x;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    public final c f59036y;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private final p f59037z = r.a(new TopoSubscriptionRepository$billingRepository$2(this));

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public TopoSubscriptionRepository(@ApplicationContext @NotNull Context context, @NotNull c cVar) {
        super(cVar.f44350a);
        f0.p(context, "context");
        f0.p(cVar, "networkContext");
        this.f59035x = context;
        this.f59036y = cVar;
    }

    private final NbuAbTestIntegratedRepository O1() {
        return (NbuAbTestIntegratedRepository) this.A.getValue();
    }

    private final NbuBillingIntegratedRepository P1() {
        return (NbuBillingIntegratedRepository) this.f59037z.getValue();
    }

    private final a Q1() {
        return (a) this.C.getValue();
    }

    private final MeshNetworkManager R1() {
        return (MeshNetworkManager) this.B.getValue();
    }

    private final MeshVPNClientRepository S1() {
        return (MeshVPNClientRepository) this.D.getValue();
    }

    /* access modifiers changed from: private */
    public static final List T1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    private final boolean U1(int i10) {
        return AviraFeatureLimitResult.isFeatureSupport(i10) && AviraFeatureLimitResult.isFeatureDailyFree(i10) && AviraFeatureLimitResult.isFeatureWorkdayFree(i10) && AviraFeatureLimitResult.isFeatureCustomFree(i10);
    }

    /* access modifiers changed from: private */
    public static final void V1(TopoSubscriptionRepository topoSubscriptionRepository, String str) {
        f0.p(topoSubscriptionRepository, "this$0");
        topoSubscriptionRepository.P1().g(str, topoSubscriptionRepository.Q0());
    }

    /* access modifiers changed from: private */
    public static final g W1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void A1(@NotNull ReceiptParams receiptParams) {
        f0.p(receiptParams, "params");
        P1().W1(receiptParams);
    }

    public boolean B() {
        return AccessibilityManager.f58274a.l();
    }

    /* access modifiers changed from: protected */
    public void B1(@NotNull List<String> list, @NotNull String str) {
        f0.p(list, "ppList");
        f0.p(str, "deviceId");
        String d32 = R1().d3(str);
        for (String g10 : list) {
            if (f0.g(HomeShieldProviders.F_SECURE, g10)) {
                if (!(d32 == null || d32.length() == 0)) {
                    ((e) t.a(this.f59036y, e.class)).t(d32);
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public z<Purchase> C0(@NotNull Purchase purchase) {
        f0.p(purchase, "purchase");
        return P1().x0(purchase);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public a C1(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        return P1().H0(str, str2, str3);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public z<SubscriptionResult> D0(@NotNull SubscriptionParams subscriptionParams) {
        f0.p(subscriptionParams, "params");
        return P1().E0(subscriptionParams);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public z<VerifyReceiptResult> F1(@NotNull String str, @NotNull Purchase purchase) {
        f0.p(str, "sku");
        f0.p(purchase, "purchase");
        return P1().S0(str, purchase);
    }

    @NotNull
    public String G() {
        String B2 = this.f59036y.f44351b.B();
        return B2 == null ? "" : B2;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public z<Purchase> I0(@NotNull Activity activity, @NotNull ProductPurchase productPurchase) {
        f0.p(activity, "activity");
        f0.p(productPurchase, "productPurchase");
        return P1().r0(activity, e.a(productPurchase));
    }

    @NotNull
    public a L() {
        a w10 = a.w();
        f0.o(w10, "complete()");
        return w10;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public a L0() {
        a e10 = Q1().e(true);
        f0.o(e10, "meshAviraRepository.checkAviraServiceState(true)");
        return e10;
    }

    /* access modifiers changed from: protected */
    public void M0(@NotNull String str) {
        f0.p(str, "purchaseToken");
        P1().Y0(str);
    }

    public boolean O() {
        return this.f59036y.P();
    }

    @Nullable
    public SubscriptionABTestBean P() {
        String p10 = O1().p();
        AbTestInfoResult l12 = (TextUtils.isEmpty(p10) || !f0.g(this.f59036y.B(), p10)) ? null : O1().l1();
        if (l12 != null) {
            return e.c(l12, ExtensionsKt.h(this.f59036y));
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String U0() {
        String m10 = com.tplink.tpm5.base.e.s().m();
        f0.o(m10, "getInstance().appType");
        return m10;
    }

    public boolean V() {
        return this.f59036y.k1();
    }

    @Nullable
    public String X() {
        return this.f59036y.D();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String Y0() {
        return id.a.f67021r;
    }

    @NotNull
    public String a() {
        return "https://www.tp-link.com/en/support/faq/3293/?app=deco";
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String a1() {
        return this.f59036y.B();
    }

    public boolean b() {
        return this.f59036y.A6();
    }

    @Nullable
    public String c() {
        if (this.f59036y.W3()) {
            return ((u0) t.a(this.f59036y, u0.class)).s0();
        }
        return null;
    }

    public boolean c0() {
        return P1().C0() || this.f59036y.h4();
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0024, code lost:
        r0 = kotlin.text.u.k2((r1 = (java.lang.String) r0.first), "https://", "", false, 4, (java.lang.Object) null);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String c1() {
        /*
            r7 = this;
            java.lang.String r0 = "https://nbu.homecare-cloud"
            java.lang.String r1 = "https://"
            java.lang.String r2 = ""
            r3 = 0
            r4 = 4
            r5 = 0
            java.lang.String r0 = kotlin.text.u.k2(r0, r1, r2, r3, r4, r5)
            com.tplink.cloud.context.TCAccountBean r1 = r7.d()
            java.util.Map r1 = r1.getAppServerMap()
            java.lang.Object r0 = r1.get(r0)
            android.util.Pair r0 = (android.util.Pair) r0
            if (r0 == 0) goto L_0x0031
            java.lang.Object r0 = r0.first
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L_0x0031
            java.lang.String r2 = "https://"
            java.lang.String r3 = ""
            r4 = 0
            r5 = 4
            r6 = 0
            java.lang.String r0 = kotlin.text.u.k2(r1, r2, r3, r4, r5, r6)
            if (r0 != 0) goto L_0x0033
        L_0x0031:
            java.lang.String r0 = ""
        L_0x0033:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.account.subscription.repository.TopoSubscriptionRepository.c1():java.lang.String");
    }

    @NotNull
    public TCAccountBean d() {
        TCAccountBean d10 = this.f59036y.f44350a.d();
        f0.o(d10, "networkContext.accountContext.account");
        return d10;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public z<List<ProductDetails>> d1(@NotNull Context context) {
        f0.p(context, "context");
        z<R> map = P1().d(context).map(new d(TopoSubscriptionRepository$getRemoteProductDetails$1.f59038a));
        f0.o(map, "billingRepository.getPro…em.asProductDetails() } }");
        return map;
    }

    @Nullable
    public Map<String, ProductGroupInfoBean> e() {
        k f10 = P1().e().f();
        if (f10 != null) {
            return (Map) f10.c();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public z<List<Purchase>> e1(@NotNull Context context) {
        f0.p(context, "context");
        return P1().k1(context);
    }

    @NotNull
    public z<BillingResult<ServiceInfoResult>> f() {
        return P1().f();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String f1() {
        String u10 = com.tplink.tpm5.base.e.s().u();
        f0.o(u10, "getInstance().terminalUUID");
        return u10;
    }

    public boolean h() {
        return this.f59036y.Y3() && this.f59036y.Q0();
    }

    @Nullable
    public String j() {
        return this.f59036y.e4() | this.f59036y.d4() ? "homecare_advanced" : c();
    }

    /* access modifiers changed from: protected */
    public boolean k1() {
        return this.f59036y.e1();
    }

    @NotNull
    public String l() {
        return b.f21599j;
    }

    /* access modifiers changed from: protected */
    public boolean l1() {
        return R1().V2();
    }

    /* access modifiers changed from: protected */
    public boolean n1() {
        return this.f59036y.m1();
    }

    /* access modifiers changed from: protected */
    public boolean o1() {
        return this.f59036y.i4() || this.f59036y.d4();
    }

    /* access modifiers changed from: protected */
    public boolean p1() {
        return this.f59036y.r4();
    }

    /* access modifiers changed from: protected */
    public boolean q1() {
        return this.f59036y.M6();
    }

    /* access modifiers changed from: protected */
    public boolean r1() {
        return this.f59036y.W3() ? U1(((u0) t.a(this.f59036y, u0.class)).v0()) : super.r1();
    }

    public boolean s() {
        return this.f59036y.m7();
    }

    /* access modifiers changed from: protected */
    public boolean s1() {
        return this.f59036y.W3() ? U1(((u0) t.a(this.f59036y, u0.class)).U0()) : super.s1();
    }

    /* access modifiers changed from: protected */
    public boolean t1() {
        if (!this.f59036y.W3()) {
            return super.t1();
        }
        int f12 = ((u0) t.a(this.f59036y, u0.class)).f1();
        return AviraFeatureLimitResult.isFeatureSupport(f12) && AviraFeatureLimitResult.isFeatureFree(f12);
    }

    public boolean u() {
        return S1().f0(this.f59035x);
    }

    /* access modifiers changed from: protected */
    public boolean u1() {
        return this.f59036y.W3() ? U1(((u0) t.a(this.f59036y, u0.class)).j1()) : super.u1();
    }

    /* access modifiers changed from: protected */
    public boolean v1() {
        return this.f59036y.y7();
    }

    /* access modifiers changed from: protected */
    public boolean w1() {
        return this.f59036y.D7();
    }

    /* access modifiers changed from: protected */
    public boolean x1() {
        return this.f59036y.A9();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public a y1(@NotNull Context context, @Nullable String str, boolean z10) {
        f0.p(context, "context");
        a u02 = (z10 ? R1().N2(context, str) : a.w()).M(new b(this, str)).u0(new c(TopoSubscriptionRepository$loadDeviceService$2.f59039a));
        f0.o(u02, "loadDeviceService.doOnCo…)\n            }\n        }");
        return u02;
    }
}
