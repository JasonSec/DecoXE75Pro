package com.tplink.apps.feature.subscription.viewmodel;

import android.app.Activity;
import android.app.Application;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.android.billingclient.api.Purchase;
import com.tplink.apps.architecture.BaseSavedStateAndroidViewModel;
import com.tplink.apps.data.subscription.model.ActivateDeviceResult;
import com.tplink.apps.data.subscription.model.ActivateDeviceResultV2;
import com.tplink.apps.data.subscription.model.ProductDetailsResult;
import com.tplink.apps.data.subscription.model.ProductPurchase;
import com.tplink.apps.data.subscription.model.SubscriptionABTestBean;
import com.tplink.apps.data.subscription.model.SubscriptionException;
import com.tplink.apps.data.subscription.repository.p;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.b2;
import com.tplink.apps.feature.subscription.bean.HighContrastModeBean;
import com.tplink.apps.feature.subscription.bean.InterfaceStyleBean;
import com.tplink.apps.feature.subscription.bean.SubscriptionMessageBean;
import com.tplink.apps.feature.subscription.bean.analysis.SubscriptionABTestAnalysisBean;
import com.tplink.apps.feature.subscription.bean.analysis.SubscriptionAnalysis;
import com.tplink.apps.feature.subscription.bean.analysis.SubscriptionAnalysisBean;
import com.tplink.apps.feature.subscription.bean.analysis.SubscriptionApplyingBean;
import com.tplink.apps.feature.subscription.bean.analysis.SubscriptionEntryAnalysisBean;
import com.tplink.apps.feature.subscription.bean.analysis.SubscriptionNortonBean;
import com.tplink.apps.feature.subscription.bean.analysis.SubscriptionPaymentBean;
import com.tplink.apps.feature.subscription.bean.analysis.SubscriptionQuitPaymentBean;
import com.tplink.apps.feature.subscription.view.BillingPage;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.CloudException;
import com.tplink.iab.BillingException;
import com.tplink.nbu.bean.billing.ProductGroupInfoBean;
import com.tplink.nbu.bean.billing.SubscriptionGroup;
import com.tplink.nbu.bean.billing.VerifyReceiptResult;
import com.tplink.nbu.exception.NbuCloudException;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.disposables.a;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;

@HiltViewModel
public class BillingViewModel extends BaseSavedStateAndroidViewModel {

    /* renamed from: o  reason: collision with root package name */
    public static final int f43133o = 1003;

    /* renamed from: p  reason: collision with root package name */
    private static final String f43134p = "light";

    /* renamed from: q  reason: collision with root package name */
    private static final String f43135q = "dark";

    /* renamed from: c  reason: collision with root package name */
    private final p f43136c;

    /* renamed from: d  reason: collision with root package name */
    private final f0<Integer> f43137d = new f0<>();

    /* renamed from: e  reason: collision with root package name */
    private final f0<Integer> f43138e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    private final f0<Pair<String, Pair<String, String>>> f43139f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final f0<Boolean> f43140g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent2<SubscriptionPaymentBean> f43141h = new SingleLiveEvent2<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<Boolean> f43142i = new SingleLiveEvent2();

    /* renamed from: j  reason: collision with root package name */
    private final a f43143j = new a();

    /* renamed from: k  reason: collision with root package name */
    private Purchase f43144k;

    /* renamed from: l  reason: collision with root package name */
    private int f43145l;

    /* renamed from: m  reason: collision with root package name */
    private String f43146m;

    /* renamed from: n  reason: collision with root package name */
    private long f43147n;

    @Inject
    public BillingViewModel(@NonNull Application application, @NonNull m0 m0Var, p pVar) {
        super(application, m0Var);
        this.f43136c = pVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J0(Throwable th2) throws Exception {
        this.f43145l = th2 instanceof BillingException ? ((BillingException) th2).getResponseCode() : 6;
        this.f43146m = th2.getMessage();
        this.f43138e.n(-3);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 K0(Throwable th2) throws Exception {
        if (th2 instanceof BillingException) {
            ((BillingException) th2).setResponseCode(1001);
        }
        return z.error(th2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L0(Throwable th2) throws Exception {
        String str;
        if (th2 instanceof NbuCloudException) {
            NbuCloudException nbuCloudException = (NbuCloudException) th2;
            this.f43145l = nbuCloudException.getErrorCode();
            str = nbuCloudException.getMsg();
        } else {
            this.f43145l = -2;
            str = th2.getMessage();
        }
        this.f43146m = str;
        this.f43138e.n(-2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 M0(Purchase purchase) throws Exception {
        this.f43137d.n(null);
        this.f43144k = purchase;
        return z(f0(), purchase);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 N0(Purchase purchase) throws Exception {
        return f1(this.f43136c.y(), purchase).subscribeOn(b.d());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O0(io.reactivex.disposables.b bVar) throws Exception {
        this.f43141h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P0(Integer num) throws Exception {
        if (num.intValue() == 2) {
            u0();
        } else {
            this.f43137d.n(1003);
        }
        d1(0, num);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q0(Throwable th2) throws Exception {
        int i10;
        if (th2 instanceof BillingException) {
            BillingException billingException = (BillingException) th2;
            if (billingException.getResponseCode() == 1001) {
                this.f43137d.n(1001);
                i10 = 1001;
            } else {
                this.f43137d.n(Integer.valueOf(billingException.getResponseCode()));
                i10 = Integer.valueOf(billingException.getResponseCode());
            }
        } else {
            this.f43137d.n(6);
            i10 = 6;
        }
        d1(i10, (Integer) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R0() throws Exception {
        this.f43142i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S0(Throwable th2) throws Exception {
        this.f43142i.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T0(io.reactivex.disposables.b bVar) throws Exception {
        this.f43147n = System.currentTimeMillis();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U0(ProductDetailsResult productDetailsResult) throws Exception {
        this.f43139f.n(Pair.create(rd.b.a().z(productDetailsResult), Pair.create(N(System.currentTimeMillis() - this.f43147n, (String) null), (Object) null)));
    }

    private String V(int i10) {
        return i10 == 32 ? "dark" : "light";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V0(Throwable th2) throws Exception {
        String str;
        Object obj = null;
        if (th2 instanceof BillingException) {
            int responseCode = ((BillingException) th2).getResponseCode();
            str = String.format(Locale.US, SubscriptionAnalysis.LABEL_IAP_PRODUCT_CODE, new Object[]{Integer.valueOf(responseCode), th2.getMessage()});
            if (responseCode == -2 || responseCode == 3) {
                obj = "";
            }
        } else if (th2 instanceof NbuCloudException) {
            NbuCloudException nbuCloudException = (NbuCloudException) th2;
            str = String.format(Locale.US, SubscriptionAnalysis.LABEL_IAP_PRODUCT_CODE, new Object[]{Integer.valueOf(nbuCloudException.getErrorCode()), nbuCloudException.getMsg()});
        } else {
            str = String.format(Locale.US, SubscriptionAnalysis.LABEL_IAP_PRODUCT_CODE, new Object[]{-1, th2.getMessage()});
        }
        this.f43139f.n(Pair.create(obj, Pair.create(N(System.currentTimeMillis() - this.f43147n, str), str)));
    }

    private String W(String str) {
        Map<String, ProductGroupInfoBean> e10;
        if (BillingPage.HOME_PAGE_NORTON.equals(str) || (e10 = this.f43136c.e()) == null) {
            return str;
        }
        ProductGroupInfoBean productGroupInfoBean = e10.get(SubscriptionGroup.NORTON);
        return (productGroupInfoBean == null || productGroupInfoBean.getState() != 1) ? BillingPage.NORTON : BillingPage.HOME_PAGE_NORTON;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W0() throws Exception {
        this.f43138e.n(3);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 X0(Purchase purchase) throws Exception {
        return f1(this.f43136c.y(), purchase);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Integer Y0(VerifyReceiptResult verifyReceiptResult) throws Exception {
        this.f43145l = verifyReceiptResult.getStatus();
        this.f43146m = verifyReceiptResult.getStatus() == 0 ? "" : "verify purchase RECEIPT_VALID";
        return Integer.valueOf(verifyReceiptResult.getStatus() == 0 ? 2 : -1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Integer Z0(Throwable th2) throws Exception {
        String str;
        if (th2 instanceof NbuCloudException) {
            NbuCloudException nbuCloudException = (NbuCloudException) th2;
            this.f43145l = nbuCloudException.getErrorCode();
            str = nbuCloudException.getMsg();
        } else {
            this.f43145l = -1;
            str = th2.getMessage();
        }
        this.f43146m = str;
        return -1;
    }

    private void d1(Integer num, Integer num2) {
        ProductPurchase T = this.f43136c.T();
        if (T != null) {
            this.f43141h.n(new SubscriptionPaymentBean(T, this.f43136c.I(), num, num2, this.f43136c.X(), num.intValue() == 0));
        }
    }

    private z<Integer> e1(String str, Purchase purchase) {
        return this.f43136c.d0(str, purchase).map(new n(this)).onErrorReturn(new o(this));
    }

    private z<Integer> f1(String str, Purchase purchase) {
        z<Integer> e12 = e1(str, purchase);
        f0<Integer> f0Var = this.f43138e;
        Objects.requireNonNull(f0Var);
        return e12.doOnNext(new b2(f0Var));
    }

    /* access modifiers changed from: private */
    public int s0(int i10) {
        this.f43145l = i10;
        return (i10 == 0 || i10 == 100 || i10 == 200) ? 1 : -2;
    }

    /* access modifiers changed from: private */
    public void t0(Throwable th2) {
        if (th2 instanceof SubscriptionException) {
            switch (((SubscriptionException) th2).getErrCode()) {
                case 1001:
                    this.f43138e.n(6);
                    return;
                case 1002:
                    this.f43138e.n(5);
                    return;
                case 1003:
                    this.f43138e.n(4);
                    return;
            }
        } else if (CloudException.isCloudAuthException(th2)) {
            this.f43138e.n(7);
            return;
        }
        this.f43138e.n(4);
    }

    private void u0() {
        this.f43136c.f().subscribe();
        this.f43137d.n(0);
    }

    private z<Purchase> z(String str, Purchase purchase) {
        return this.f43136c.C(str, purchase).doOnError(new a(this)).onErrorResumeNext(new k());
    }

    private boolean z0(String str) {
        return "trial".equals(str) || "pkgmgr".equals(str) || "pkgmgr/networkProtection".equals(str) || BillingPage.NO_TRANSFER_NETWORK_PROTECTION.equals(str);
    }

    public void A() {
        z<R> map = this.f43136c.w().map(new l(this));
        f0<Integer> f0Var = this.f43138e;
        Objects.requireNonNull(f0Var);
        map.subscribe(new b2(f0Var), new m(this));
    }

    public boolean A0() {
        return this.f43136c.A();
    }

    public void B() {
        this.f43140g.n(null);
    }

    public boolean B0() {
        return this.f43136c.O();
    }

    public void C(Activity activity, String str) {
        this.f43136c.M(activity, str).flatMap(new s(this)).flatMap(new b(this)).doOnSubscribe(new c(this)).subscribe(new d(this), new e(this));
    }

    public boolean C0() {
        return this.f43136c.Q();
    }

    public void D() {
        this.f43143j.b(this.f43136c.L().L0(new i(this), new j(this)));
    }

    public boolean D0() {
        return this.f43136c.W();
    }

    public String E() {
        return rd.b.a().z(new HighContrastModeBean(this.f43136c.B()));
    }

    public boolean E0() {
        return this.f43136c.D();
    }

    public String F(int i10) {
        InterfaceStyleBean interfaceStyleBean = new InterfaceStyleBean();
        interfaceStyleBean.setInterfaceStyle(V(i10));
        return rd.b.a().z(interfaceStyleBean);
    }

    public boolean F0() {
        return this.f43136c.S();
    }

    public String G() {
        SubscriptionABTestBean P = this.f43136c.P();
        if (P != null) {
            return rd.b.a().z(P);
        }
        return null;
    }

    public boolean G0() {
        return this.f43136c.o();
    }

    public String H() {
        SubscriptionMessageBean subscriptionMessageBean = new SubscriptionMessageBean();
        subscriptionMessageBean.setSupportVPN(I0());
        return rd.b.a().z(subscriptionMessageBean);
    }

    public boolean H0() {
        return this.f43136c.s();
    }

    public String I(long j10, boolean z10) {
        if (j10 != 0) {
            j10 = System.currentTimeMillis() - j10;
        }
        return new SubscriptionApplyingBean(j10, this.f43136c.X(), z10).toString();
    }

    public boolean I0() {
        return this.f43136c.u();
    }

    public String J(String str, String str2, long j10) {
        SubscriptionABTestBean P = this.f43136c.P();
        SubscriptionABTestAnalysisBean subscriptionABTestAnalysisBean = new SubscriptionABTestAnalysisBean();
        if (P != null) {
            subscriptionABTestAnalysisBean.setTrial(Boolean.valueOf(P.isSupportFreeTrial()));
            subscriptionABTestAnalysisBean.setVariableList(P.getVariableList());
            subscriptionABTestAnalysisBean.setTestId(P.getTestId());
        }
        subscriptionABTestAnalysisBean.setCountryCode(this.f43136c.d() == null ? "" : this.f43136c.d().getCountryCode());
        subscriptionABTestAnalysisBean.setDeviceModel(this.f43136c.G());
        subscriptionABTestAnalysisBean.setPage(str2);
        subscriptionABTestAnalysisBean.setEntry(str);
        subscriptionABTestAnalysisBean.setDuration(j10);
        return subscriptionABTestAnalysisBean.toString();
    }

    public String K(String str, String str2, String str3) {
        SubscriptionEntryAnalysisBean subscriptionEntryAnalysisBean = new SubscriptionEntryAnalysisBean(xd.b.i(this.f43136c.j()) ? this.f43136c.c() : this.f43136c.j(), str, this.f43136c.X(), str2);
        SubscriptionABTestBean P = this.f43136c.P();
        if (P != null && v0() && z0(str3)) {
            subscriptionEntryAnalysisBean.setTrial(Boolean.valueOf(P.isSupportFreeTrial()));
            subscriptionEntryAnalysisBean.setVariableList(P.getVariableList());
            subscriptionEntryAnalysisBean.setTestId(P.getTestId());
            subscriptionEntryAnalysisBean.setCountryCode(this.f43136c.d() == null ? "" : this.f43136c.d().getCountryCode());
            subscriptionEntryAnalysisBean.setDeviceModel(this.f43136c.G());
        }
        return subscriptionEntryAnalysisBean.toString();
    }

    public String L() {
        TCAccountBean d10 = this.f43136c.d();
        return new SubscriptionNortonBean(d10 != null ? d10.getCountryCode() : "", this.f43136c.G()).toString();
    }

    public String M() {
        return new SubscriptionQuitPaymentBean(e0(), f0(), this.f43136c.I(), this.f43136c.X()).toString();
    }

    public String N(long j10, String str) {
        return (str == null ? new SubscriptionAnalysisBean("success", j10) : new SubscriptionAnalysisBean("fail", j10, str)).toString();
    }

    public void O() {
        X();
        g0();
    }

    public String P() {
        return this.f43136c.k();
    }

    public String Q() {
        return this.f43136c.F();
    }

    public String R() {
        return this.f43136c.l();
    }

    public LiveData<Boolean> S() {
        return this.f43142i;
    }

    public String T() {
        return this.f43136c.d().getAccountId();
    }

    public String U() {
        return this.f43136c.U();
    }

    public void X() {
        if (y0()) {
            this.f43136c.H(getApplication()).doOnSubscribe(new f(this)).subscribe(new g(this), new h(this));
        }
    }

    public LiveData<Pair<String, Pair<String, String>>> Y() {
        return this.f43139f;
    }

    public Purchase Z() {
        return this.f43144k;
    }

    public String a0() {
        return this.f43136c.r();
    }

    public void a1() {
        this.f43143j.b(this.f43136c.E(getApplication()).L0(new p(this), new q(this)));
    }

    public int b0() {
        return this.f43145l;
    }

    public void b1() {
        z(f0(), this.f43144k).flatMap(new r(this)).subscribeOn(b.d()).subscribe();
    }

    public String c0() {
        return this.f43146m;
    }

    public void c1() {
        if (this.f43144k == null) {
            this.f43138e.n(-1);
        } else {
            f1(this.f43136c.y(), this.f43144k).subscribeOn(b.d()).subscribe();
        }
    }

    public LiveData<Integer> d0() {
        return this.f43137d;
    }

    public String e0() {
        return this.f43136c.T() != null ? this.f43136c.T().getProductGroup() : "";
    }

    public String f0() {
        return this.f43136c.b0();
    }

    public void g0() {
        if (y0()) {
            this.f43136c.a0(getApplication()).J0();
        }
    }

    public String h0() {
        return this.f43136c.a();
    }

    public LiveData<SubscriptionPaymentBean> i0() {
        return this.f43141h;
    }

    public LiveData<Boolean> j0() {
        return this.f43140g;
    }

    public LiveData<Integer> k0() {
        return this.f43138e;
    }

    public String l0(String str) {
        if ("homepage".equals(str)) {
            return str;
        }
        if (BillingPage.HOME_PAGE_NORTON.equals(str) || BillingPage.NORTON.equals(str)) {
            return W(str);
        }
        if (str != null) {
            char c10 = 65535;
            switch (str.hashCode()) {
                case -1331421567:
                    if (str.equals(BillingPage.NO_TRANSFER_FAMILY_CARE)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -17332165:
                    if (str.equals(BillingPage.NO_TRANSFER_NETWORK_PROTECTION)) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 62590136:
                    if (str.equals(BillingPage.NO_TRANSFER_PKG_MGR)) {
                        c10 = 2;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    return "pkgmgr/familyCare";
                case 1:
                    return "pkgmgr/networkProtection";
                case 2:
                    return "pkgmgr";
            }
        }
        Map<String, ProductGroupInfoBean> e10 = this.f43136c.e();
        if (e10 == null) {
            return str;
        }
        ProductGroupInfoBean productGroupInfoBean = e10.get("HOMECARE_PRO");
        ProductGroupInfoBean productGroupInfoBean2 = e10.get(SubscriptionGroup.HOMESHIELD_SECURITY);
        ProductGroupInfoBean productGroupInfoBean3 = e10.get(SubscriptionGroup.HOMESHIELD_PARENTALCONTROL);
        ProductGroupInfoBean productGroupInfoBean4 = e10.get(SubscriptionGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS);
        return this.f43136c.b() ? ((productGroupInfoBean == null || productGroupInfoBean.getState() != 1) && (productGroupInfoBean2 == null || productGroupInfoBean2.getState() != 1) && ((productGroupInfoBean3 == null || productGroupInfoBean3.getState() != 1) && (productGroupInfoBean4 == null || productGroupInfoBean4.getState() != 1))) ? str : "selectDevice" : BillingPage.HOME_CARE_UPGRADE.equals(str) ? ((productGroupInfoBean4 == null || productGroupInfoBean4.getState() != 1) && (productGroupInfoBean3 == null || productGroupInfoBean3.getState() != 1 || (productGroupInfoBean2 != null && productGroupInfoBean2.getState() == 1))) ? "pkgmgr/familyCare" : "selectDevice" : (productGroupInfoBean == null || productGroupInfoBean.getState() != 1) ? (productGroupInfoBean2 == null || productGroupInfoBean2.getState() != 1 || !"pkgmgr/networkProtection".equals(str)) ? (productGroupInfoBean3 == null || productGroupInfoBean3.getState() != 1 || !"pkgmgr/familyCare".equals(str)) ? (productGroupInfoBean4 == null || productGroupInfoBean4.getState() != 1 || !"pkgmgr/familyCare".equals(str)) ? str : "selectDevice" : "selectDevice" : "selectDevice" : "selectDevice";
    }

    public String m0(String str, int i10) {
        return this.f43136c.K(str, i10);
    }

    public String n0(String str, int i10, int i11, String str2) {
        return this.f43136c.Z(str, i10, i11, str2);
    }

    public void o0() {
        this.f43137d.n(0);
        this.f43140g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f43143j.e();
    }

    public void p0() {
        this.f43140g.n(Boolean.TRUE);
    }

    public void q0(String str) {
        ActivateDeviceResult activateDeviceResult = (ActivateDeviceResult) rd.b.a().n(str, ActivateDeviceResult.class);
        if (activateDeviceResult == null) {
            this.f43138e.n(-2);
        } else {
            this.f43138e.n(Integer.valueOf(s0(this.f43136c.z(activateDeviceResult))));
        }
    }

    public void r0(String str) {
        ActivateDeviceResultV2 activateDeviceResultV2 = (ActivateDeviceResultV2) rd.b.a().n(str, ActivateDeviceResultV2.class);
        if (activateDeviceResultV2 == null || activateDeviceResultV2.getActiveResultList() == null) {
            this.f43138e.n(-2);
            return;
        }
        this.f43138e.n(Integer.valueOf(s0(this.f43136c.n(activateDeviceResultV2))));
    }

    public boolean v0() {
        return this.f43136c.P() != null && Boolean.TRUE.equals(this.f43136c.P().getTracking());
    }

    public boolean w0() {
        return this.f43136c.h();
    }

    public boolean x0() {
        return this.f43136c.V();
    }

    public boolean y0() {
        return this.f43136c.R();
    }
}
