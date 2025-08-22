package com.tplink.tpm5.component.quicksetup.viewmodel.ap;

import android.app.Application;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.exception.AppException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode;
import com.tplink.tpm5.component.quicksetup.bean.DslIspInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.MeshPPPOEAdvancedBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.DialType;
import com.tplink.tpm5.component.quicksetup.repository.bo.DslMode;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetCpeBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsMacCloneBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanIPv6Bean;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsModeParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsSyncConfigParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsSyncConfigResult;
import com.tplink.tpm5.component.quicksetup.repository.c;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.schedulers.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public class v extends a {
    public static final String E = "ROUTER_WAN";
    public static final String F = "DSL_WAN";
    public static final String G = "CPE_WAN";
    public static final long H = 3;
    public static final long I = 30;
    public static final long J = 1000;
    private QsVlanBean A = null;
    private QsMacCloneBean B = null;
    private QsWanIPv6Bean C = null;
    private c D;

    /* renamed from: g  reason: collision with root package name */
    private MeshInfoBean f78645g;

    /* renamed from: h  reason: collision with root package name */
    private final List<EnumVLANMode> f78646h;

    /* renamed from: i  reason: collision with root package name */
    private String f78647i;

    /* renamed from: j  reason: collision with root package name */
    private List<CpeProfileBean> f78648j;

    /* renamed from: k  reason: collision with root package name */
    private com.tplink.tpm5.component.quicksetup.bean.a f78649k;

    /* renamed from: l  reason: collision with root package name */
    private CpeProfileBean f78650l;

    /* renamed from: m  reason: collision with root package name */
    private final SingleLiveEvent2<String> f78651m = new SingleLiveEvent2<>();

    /* renamed from: n  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f78652n = new SingleLiveEvent2<>();

    /* renamed from: o  reason: collision with root package name */
    private final SingleLiveEvent2<String> f78653o = new SingleLiveEvent2<>();

    /* renamed from: p  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f78654p = new SingleLiveEvent2<>();

    /* renamed from: q  reason: collision with root package name */
    private final f0<MeshPPPOEAdvancedBean> f78655q = new f0<>();

    /* renamed from: r  reason: collision with root package name */
    private final f0<QsMacCloneBean> f78656r = new f0<>();

    /* renamed from: s  reason: collision with root package name */
    private final SingleLiveEvent2<k<InternetBean>> f78657s = new SingleLiveEvent2<>();

    /* renamed from: t  reason: collision with root package name */
    private final f0<QsWanIPv6Bean> f78658t = new f0<>();

    /* renamed from: u  reason: collision with root package name */
    private final f0<QsVlanBean> f78659u = new SingleLiveEvent2();

    /* renamed from: v  reason: collision with root package name */
    private final f0<DslIspProfileBean> f78660v = new SingleLiveEvent2();

    /* renamed from: w  reason: collision with root package name */
    private final f0<Pair<Boolean, Boolean>> f78661w = new SingleLiveEvent2();

    /* renamed from: x  reason: collision with root package name */
    private final io.reactivex.disposables.a f78662x = new io.reactivex.disposables.a();

    /* renamed from: y  reason: collision with root package name */
    private final SingleLiveEvent2<QsSyncConfigResult> f78663y = new SingleLiveEvent2<>();

    /* renamed from: z  reason: collision with root package name */
    private QsWanBean f78664z = null;

    public v(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar, MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, m0Var, cVar, meshOnboardingCriteria);
        if (meshOnboardingCriteria != null) {
            this.f78645g = meshOnboardingCriteria.getMeshInfoBean();
        }
        this.f78646h = x();
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x018a  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x01a7  */
    /* JADX WARNING: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void H0(java.util.List<com.tplink.tpm5.component.quicksetup.bean.c> r11) {
        /*
            r10 = this;
            com.tplink.tpm5.component.quicksetup.bean.c r0 = new com.tplink.tpm5.component.quicksetup.bean.c
            android.app.Application r1 = r10.getApplication()
            r2 = 2131954993(0x7f130d31, float:1.95465E38)
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "dynamic_ip"
            r0.<init>(r2, r1)
            r11.add(r0)
            com.tplink.tpm5.component.quicksetup.bean.c r0 = new com.tplink.tpm5.component.quicksetup.bean.c
            android.app.Application r1 = r10.getApplication()
            r2 = 2131954998(0x7f130d36, float:1.9546511E38)
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "pppoe"
            r0.<init>(r2, r1)
            r11.add(r0)
            boolean r0 = r10.b0()
            r1 = 2131953406(0x7f1306fe, float:1.9543282E38)
            r2 = 2131953405(0x7f1306fd, float:1.954328E38)
            r3 = 0
            r4 = 1
            if (r0 != 0) goto L_0x00d4
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r0 = r10.f78645g
            boolean r0 = r0.isV6PlusCarrierSupport()
            if (r0 == 0) goto L_0x00a4
            com.tplink.tpm5.component.quicksetup.bean.c r0 = new com.tplink.tpm5.component.quicksetup.bean.c
            android.app.Application r5 = r10.getApplication()
            java.lang.Object[] r6 = new java.lang.Object[r4]
            android.app.Application r7 = r10.getApplication()
            r8 = 2131953410(0x7f130702, float:1.954329E38)
            java.lang.String r7 = r7.getString(r8)
            r6[r3] = r7
            java.lang.String r5 = r5.getString(r2, r6)
            java.lang.String r6 = "map_e_v6_plus"
            r0.<init>(r6, r5)
            r11.add(r0)
            com.tplink.tpm5.component.quicksetup.bean.c r0 = new com.tplink.tpm5.component.quicksetup.bean.c
            android.app.Application r5 = r10.getApplication()
            java.lang.Object[] r6 = new java.lang.Object[r4]
            android.app.Application r7 = r10.getApplication()
            r8 = 2131953407(0x7f1306ff, float:1.9543284E38)
            java.lang.String r7 = r7.getString(r8)
            r6[r3] = r7
            java.lang.String r5 = r5.getString(r1, r6)
            java.lang.String r6 = "map_e_ipv6_option"
            r0.<init>(r6, r5)
            r11.add(r0)
            com.tplink.tpm5.component.quicksetup.bean.c r0 = new com.tplink.tpm5.component.quicksetup.bean.c
            android.app.Application r5 = r10.getApplication()
            java.lang.Object[] r6 = new java.lang.Object[r4]
            android.app.Application r7 = r10.getApplication()
            r8 = 2131953408(0x7f130700, float:1.9543286E38)
            java.lang.String r7 = r7.getString(r8)
            r6[r3] = r7
            java.lang.String r5 = r5.getString(r1, r6)
            java.lang.String r6 = "map_e_ocn"
            r0.<init>(r6, r5)
        L_0x00a0:
            r11.add(r0)
            goto L_0x00d4
        L_0x00a4:
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r0 = r10.f78645g
            int r0 = r0.getV6PlusVersion()
            if (r0 <= 0) goto L_0x00d4
            com.tplink.tpm5.component.quicksetup.bean.c r0 = new com.tplink.tpm5.component.quicksetup.bean.c
            android.app.Application r5 = r10.getApplication()
            r6 = 2131955002(0x7f130d3a, float:1.954652E38)
            java.lang.String r5 = r5.getString(r6)
            java.lang.String r6 = "v6_plus"
            r0.<init>(r6, r5)
            r11.add(r0)
            com.tplink.tpm5.component.quicksetup.bean.c r0 = new com.tplink.tpm5.component.quicksetup.bean.c
            android.app.Application r5 = r10.getApplication()
            r6 = 2131954996(0x7f130d34, float:1.9546507E38)
            java.lang.String r5 = r5.getString(r6)
            java.lang.String r6 = "ocn"
            r0.<init>(r6, r5)
            goto L_0x00a0
        L_0x00d4:
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r0 = r10.f78645g
            boolean r0 = r0.isDSLiteDSLiteTypeSupport()
            r5 = 2131954992(0x7f130d30, float:1.9546499E38)
            if (r0 == 0) goto L_0x0155
            com.tplink.tpm5.component.quicksetup.bean.c r0 = new com.tplink.tpm5.component.quicksetup.bean.c
            android.app.Application r6 = r10.getApplication()
            java.lang.Object[] r7 = new java.lang.Object[r4]
            android.app.Application r8 = r10.getApplication()
            r9 = 2131953402(0x7f1306fa, float:1.9543274E38)
            java.lang.String r8 = r8.getString(r9)
            r7[r3] = r8
            java.lang.String r6 = r6.getString(r2, r7)
            java.lang.String r7 = "ds_lite_transix"
            r0.<init>(r7, r6)
            r11.add(r0)
            com.tplink.tpm5.component.quicksetup.bean.c r0 = new com.tplink.tpm5.component.quicksetup.bean.c
            android.app.Application r6 = r10.getApplication()
            java.lang.Object[] r7 = new java.lang.Object[r4]
            android.app.Application r8 = r10.getApplication()
            r9 = 2131953404(0x7f1306fc, float:1.9543278E38)
            java.lang.String r8 = r8.getString(r9)
            r7[r3] = r8
            java.lang.String r1 = r6.getString(r1, r7)
            java.lang.String r6 = "ds_lite_xpass"
            r0.<init>(r6, r1)
            r11.add(r0)
            com.tplink.tpm5.component.quicksetup.bean.c r0 = new com.tplink.tpm5.component.quicksetup.bean.c
            android.app.Application r1 = r10.getApplication()
            java.lang.Object[] r4 = new java.lang.Object[r4]
            android.app.Application r6 = r10.getApplication()
            r7 = 2131953403(0x7f1306fb, float:1.9543276E38)
            java.lang.String r6 = r6.getString(r7)
            r4[r3] = r6
            java.lang.String r1 = r1.getString(r2, r4)
            java.lang.String r2 = "ds_lite_v6_connect"
            r0.<init>(r2, r1)
            r11.add(r0)
            com.tplink.tpm5.component.quicksetup.bean.c r0 = new com.tplink.tpm5.component.quicksetup.bean.c
            android.app.Application r1 = r10.getApplication()
            java.lang.String r1 = r1.getString(r5)
            java.lang.String r2 = "ds_lite_other"
            r0.<init>(r2, r1)
        L_0x0151:
            r11.add(r0)
            goto L_0x016d
        L_0x0155:
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r0 = r10.f78645g
            int r0 = r0.getDsLiteVersion()
            if (r0 <= 0) goto L_0x016d
            com.tplink.tpm5.component.quicksetup.bean.c r0 = new com.tplink.tpm5.component.quicksetup.bean.c
            android.app.Application r1 = r10.getApplication()
            java.lang.String r1 = r1.getString(r5)
            java.lang.String r2 = "dslite"
            r0.<init>(r2, r1)
            goto L_0x0151
        L_0x016d:
            com.tplink.tpm5.component.quicksetup.bean.c r0 = new com.tplink.tpm5.component.quicksetup.bean.c
            android.app.Application r1 = r10.getApplication()
            r2 = 2131955000(0x7f130d38, float:1.9546515E38)
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "static_ip"
            r0.<init>(r2, r1)
            r11.add(r0)
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r0 = r10.f78645g
            int r0 = r0.getL2tpVersion()
            if (r0 <= 0) goto L_0x019f
            com.tplink.tpm5.component.quicksetup.bean.c r0 = new com.tplink.tpm5.component.quicksetup.bean.c
            android.app.Application r1 = r10.getApplication()
            r2 = 2131954995(0x7f130d33, float:1.9546505E38)
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "l2tp"
            r0.<init>(r2, r1)
            r11.add(r0)
        L_0x019f:
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r0 = r10.f78645g
            int r0 = r0.getPptpVersion()
            if (r0 <= 0) goto L_0x01bc
            com.tplink.tpm5.component.quicksetup.bean.c r0 = new com.tplink.tpm5.component.quicksetup.bean.c
            android.app.Application r1 = r10.getApplication()
            r2 = 2131954999(0x7f130d37, float:1.9546513E38)
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "pptp"
            r0.<init>(r2, r1)
            r11.add(r0)
        L_0x01bc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.viewmodel.ap.v.H0(java.util.List):void");
    }

    private void I0(List<com.tplink.tpm5.component.quicksetup.bean.c> list) {
        list.add(new com.tplink.tpm5.component.quicksetup.bean.c("dynamic_ip", getApplication().getString(R.string.mesh_onboarding_internet_connection_dynamic_description)));
        list.add(new com.tplink.tpm5.component.quicksetup.bean.c("pppoe", getApplication().getString(R.string.mesh_onboarding_internet_connection_pppoe_description)));
        list.add(new com.tplink.tpm5.component.quicksetup.bean.c("static_ip", getApplication().getString(R.string.mesh_onboarding_internet_connection_static_description)));
        if (this.f78658t.f() == null || !DialType.IPV6_6RD.equals(this.f78658t.f().getDialType())) {
            if (this.f78645g.getL2tpVersion() > 0) {
                list.add(new com.tplink.tpm5.component.quicksetup.bean.c("l2tp", getApplication().getString(R.string.mesh_onboarding_internet_connection_l2tp_description)));
            }
            if (this.f78645g.getPptpVersion() > 0) {
                list.add(new com.tplink.tpm5.component.quicksetup.bean.c("pptp", getApplication().getString(R.string.mesh_onboarding_internet_connection_pptp_description)));
            }
            if (this.f78645g.getDsLiteVersion() > 0) {
                list.add(new com.tplink.tpm5.component.quicksetup.bean.c("dslite", getApplication().getString(R.string.mesh_onboarding_internet_connection_dslite_description)));
            }
            if (this.f78645g.getV6PlusVersion() > 0 && !b0()) {
                list.add(new com.tplink.tpm5.component.quicksetup.bean.c("v6_plus", getApplication().getString(R.string.mesh_onboarding_internet_connection_v6plus_description)));
                list.add(new com.tplink.tpm5.component.quicksetup.bean.c("ocn", getApplication().getString(R.string.mesh_onboarding_internet_connection_ocn_description)));
            }
        }
    }

    private boolean b0() {
        QsWanIPv6Bean f10 = this.f78658t.f();
        return f10 != null && Boolean.TRUE.equals(f10.getEnableIpv6()) && ("6to4".equals(f10.getDialType()) || "bridge".equals(f10.getDialType()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(InternetBean internetBean) throws Exception {
        this.f78657s.n(k.m(internetBean));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(Throwable th2) throws Exception {
        this.f78657s.n(k.a(null, (Throwable) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean o0(long j10, QsSyncConfigParams qsSyncConfigParams, QsSyncConfigResult qsSyncConfigResult) throws Exception {
        if (qsSyncConfigResult.getErrorCode() == 0) {
            this.f78663y.n(qsSyncConfigResult);
            throw new AppException(0, qsSyncConfigResult.getErrorMsg());
        } else if (System.currentTimeMillis() - j10 <= ((long) qsSyncConfigResult.getMaxWaitingTime()) * 1000) {
            qsSyncConfigParams.setCheckLink(false);
            return Boolean.TRUE;
        } else {
            this.f78663y.n(qsSyncConfigResult);
            throw new AppException(1, qsSyncConfigResult.getErrorMsg());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0(Throwable th2) throws Exception {
        if (!(th2 instanceof AppException)) {
            this.f78663y.n(null);
        }
    }

    private QsModeParams y(EnumOperationMode enumOperationMode) {
        if (enumOperationMode == null || enumOperationMode == EnumOperationMode.MODE_ROUTER) {
            return null;
        }
        return new QsModeParams(enumOperationMode);
    }

    public LiveData<MeshPPPOEAdvancedBean> A() {
        return this.f78655q;
    }

    public void A0(QsVlanBean qsVlanBean) {
        this.A = qsVlanBean;
    }

    public Integer B() {
        MeshInfoBean meshInfoBean = this.f78645g;
        if (meshInfoBean == null || meshInfoBean.getVlanBean() == null || !this.f78645g.isFapIptvPortSupport()) {
            return 0;
        }
        return this.f78645g.getVlanBean().getPortCount();
    }

    public void B0(String str) {
        this.f78653o.q(str);
    }

    public LiveData<QsWanIPv6Bean> C() {
        return this.f78658t;
    }

    public void C0(int i10) {
        this.f78654p.q(Integer.valueOf(i10));
    }

    public QsWanBean D() {
        return this.f78664z;
    }

    public void D0(QsVlanBean qsVlanBean) {
        this.f78659u.n(qsVlanBean);
    }

    public QsMacCloneBean E() {
        return this.B;
    }

    public void E0(QsWanIPv6Bean qsWanIPv6Bean) {
        this.C = qsWanIPv6Bean;
    }

    public QsVlanBean F() {
        return this.A;
    }

    public void F0(Pair<Boolean, Boolean> pair) {
        Pair f10 = this.f78661w.f();
        if (f10 != null) {
            Boolean bool = (Boolean) f10.first;
            Boolean bool2 = (Boolean) f10.second;
            Object obj = pair.first;
            if (obj != null) {
                bool = (Boolean) obj;
            }
            Object obj2 = pair.second;
            if (obj2 != null) {
                bool2 = (Boolean) obj2;
            }
            pair = new Pair<>(bool, bool2);
        }
        this.f78661w.n(pair);
    }

    public LiveData<String> G() {
        return this.f78653o;
    }

    public void G0(DslIspProfileBean dslIspProfileBean) {
        this.f78660v.n(dslIspProfileBean);
    }

    public List<com.tplink.tpm5.component.quicksetup.bean.c> H() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.tplink.tpm5.component.quicksetup.bean.c("dynamic_ip", getApplication().getString(R.string.mesh_onboarding_internet_connection_dynamic_description)));
        arrayList.add(new com.tplink.tpm5.component.quicksetup.bean.c("static_ip", getApplication().getString(R.string.mesh_onboarding_internet_connection_dynamic_description)));
        return arrayList;
    }

    public LiveData<Integer> I() {
        return this.f78654p;
    }

    public LiveData<QsSyncConfigResult> J() {
        return this.f78663y;
    }

    public void J0() {
        L0();
        this.f78662x.b(this.D.t(new QsSyncConfigParams(true)).repeatWhen(new u()).subscribeOn(b.d()).subscribe());
    }

    public String K() {
        return ExtensionsKt.u(this.f60392b, getApplication());
    }

    public void K0() {
        L0();
        long currentTimeMillis = System.currentTimeMillis();
        QsSyncConfigParams qsSyncConfigParams = new QsSyncConfigParams(true);
        this.f78662x.b(this.D.t(qsSyncConfigParams).map(new r(this, currentTimeMillis, qsSyncConfigParams)).repeatWhen(new s()).doOnError(new t(this)).subscribeOn(b.d()).subscribe());
    }

    public List<String> L() {
        String vlanIspName;
        Application application;
        int i10;
        ArrayList arrayList = new ArrayList();
        Iterator<EnumVLANMode> it2 = this.f78646h.iterator();
        while (it2.hasNext()) {
            EnumVLANMode next = it2.next();
            if (j0() || !EnumVLANMode.isSkipModeBelowV3(next)) {
                if (next == EnumVLANMode.CUSTOM) {
                    application = getApplication();
                    i10 = R.string.location_custom;
                } else if (next == EnumVLANMode.BRIDGE) {
                    application = getApplication();
                    i10 = R.string.advanced_bridge_ipv6;
                } else {
                    vlanIspName = next == EnumVLANMode.NEW_ZEALAND_UFB_SPARK_FIBRE ? "New Zealand UFB" : next == EnumVLANMode.MALAYSIA_CELCOM ? "Malaysia-CELCOM EAST(HOME)" : next == EnumVLANMode.MALAYSIA_TM_UNIFI ? "Malaysia-Unifi" : next.getVlanIspName();
                    arrayList.add(vlanIspName);
                }
                vlanIspName = application.getString(i10);
                arrayList.add(vlanIspName);
            }
        }
        return arrayList;
    }

    public void L0() {
        this.f78662x.e();
    }

    public LiveData<QsVlanBean> M() {
        return this.f78659u;
    }

    public void M0(List<CpeProfileBean> list) {
        this.f78648j = list;
    }

    public QsWanIPv6Bean N() {
        return this.C;
    }

    public void N0(CpeProfileBean cpeProfileBean) {
        this.f78650l = cpeProfileBean;
    }

    public LiveData<Pair<Boolean, Boolean>> O() {
        return this.f78661w;
    }

    public void O0() {
        this.f78652n.n(Boolean.TRUE);
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        if (meshOnboardingCriteria != null) {
            p(meshOnboardingCriteria.getAppOnboardingMode());
        }
    }

    public LiveData<DslIspProfileBean> P() {
        return this.f78660v;
    }

    public List<DslIspProfileBean> Q() {
        Map<String, DslIspInfoBean.IspInfoBean> dslIspInfoMap;
        DslIspInfoBean.IspInfoBean ispInfoBean;
        ArrayList arrayList = new ArrayList();
        DslIspInfoBean dslIspInfoBean = (DslIspInfoBean) kk.a.a(getApplication(), "wan_isp.json", DslIspInfoBean.class);
        if (!(dslIspInfoBean == null || dslIspInfoBean.getDslIspInfoMap() == null || (dslIspInfoMap = dslIspInfoBean.getDslIspInfoMap()) == null || (ispInfoBean = dslIspInfoMap.get(RegionCode.DE.getRegionCode())) == null || ispInfoBean.getIspProfileList() == null)) {
            arrayList.addAll(ispInfoBean.getIspProfileList());
        }
        return arrayList;
    }

    public Integer R() {
        MeshInfoBean meshInfoBean = this.f78645g;
        if (meshInfoBean == null || meshInfoBean.getVlanBean() == null || !this.f78645g.isFapIptvPortSupport()) {
            return 0;
        }
        return this.f78645g.getVlanBean().getWanPort();
    }

    public String S() {
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        if (meshOnboardingCriteria == null) {
            return E;
        }
        EnumOperationMode appOnboardingMode = meshOnboardingCriteria.getAppOnboardingMode();
        return appOnboardingMode == EnumOperationMode.MODE_DSL_MODEM ? F : (appOnboardingMode == EnumOperationMode.MODE_MOBILE_5G || appOnboardingMode == EnumOperationMode.MODE_LTE) ? G : E;
    }

    public void T(Integer num, boolean z10, String str) {
        boolean z11;
        Application application;
        int i10;
        List<CpeProfileBean> list;
        this.f78650l = null;
        if (num != null && num.intValue() >= 0 && (list = this.f78648j) != null) {
            Iterator<CpeProfileBean> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                CpeProfileBean next = it2.next();
                if (num.equals(next.getId())) {
                    this.f78650l = next;
                    break;
                }
            }
        } else if (this.f78648j == null) {
            this.f78648j = new ArrayList();
        }
        Iterator<CpeProfileBean> it3 = this.f78648j.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z11 = false;
                break;
            }
            CpeProfileBean next2 = it3.next();
            if (next2.getType().equals("custom")) {
                if (this.f78650l == null) {
                    this.f78650l = next2;
                }
                z11 = true;
            }
        }
        if (!z11 || this.f78648j.isEmpty()) {
            CpeProfileBean cpeProfileBean = new CpeProfileBean();
            if (z10) {
                application = getApplication();
                i10 = R.string.location_custom;
            } else {
                application = getApplication();
                i10 = R.string.client_type_other;
            }
            cpeProfileBean.setName(application.getString(i10));
            cpeProfileBean.setType("custom");
            if (xd.b.i(str)) {
                str = CpeProfileBean.PdpType.IPV4;
            }
            cpeProfileBean.setPdpType(str);
            cpeProfileBean.setApnType("static");
            cpeProfileBean.setAuthenticationType("none");
            this.f78648j.add(cpeProfileBean);
            if (this.f78650l == null) {
                this.f78650l = cpeProfileBean;
            }
        }
    }

    public void U() {
        boolean z10;
        String str;
        this.f78648j = new ArrayList();
        InternetCpeBean internetCpeBean = this.f78645g.getInternetCpeBean();
        int i10 = -1;
        if (internetCpeBean != null) {
            if (internetCpeBean.getAutoDetectProfileId() != null) {
                i10 = internetCpeBean.getAutoDetectProfileId().intValue();
            }
            this.f78648j = internetCpeBean.getProfiles();
            z10 = internetCpeBean.isHideIspProfileUpdate();
            str = internetCpeBean.getDefaultPdpType();
        } else {
            z10 = false;
            str = null;
        }
        com.tplink.tpm5.component.quicksetup.bean.a aVar = new com.tplink.tpm5.component.quicksetup.bean.a();
        this.f78649k = aVar;
        aVar.h(Integer.valueOf(i10));
        this.f78649k.k(z10);
        this.f78649k.i(this.f78648j);
        this.f78649k.n(this.f78645g.getSsidWifiOnBoarding());
        this.f78649k.m(this.f78645g.getDetectDeviceOnBoardingMode().getName());
        this.f78649k.j(str);
        if (this.f78645g.getExtraInfoBean() != null) {
            this.f78649k.l(this.f78645g.getExtraInfoBean().getIspProfileVer());
        }
    }

    public void V(com.tplink.libtpnetwork.mesh.context.c cVar) {
        if (cVar != null) {
            this.D = (c) t.a(cVar, c.class);
        }
    }

    public boolean W() {
        MeshInfoBean meshInfoBean = this.f78645g;
        return meshInfoBean != null && meshInfoBean.is6rdSupport();
    }

    public boolean X() {
        MeshInfoBean meshInfoBean = this.f78645g;
        return meshInfoBean != null && meshInfoBean.getDsLiteVersion() > 1;
    }

    public boolean Y() {
        MeshInfoBean meshInfoBean = this.f78645g;
        return meshInfoBean != null && meshInfoBean.isFapIptvPortSupport();
    }

    public boolean Z() {
        return k0() && ExtensionsKt.F(this.f60392b, getApplication());
    }

    public boolean a0() {
        com.tplink.tpm5.component.quicksetup.bean.a aVar = this.f78649k;
        if (aVar != null) {
            return aVar.g();
        }
        return false;
    }

    public boolean c0() {
        MeshInfoBean meshInfoBean = this.f78645g;
        return meshInfoBean != null && meshInfoBean.isQuickSetupIPv6Support();
    }

    public boolean d0() {
        MeshInfoBean meshInfoBean = this.f78645g;
        return meshInfoBean != null && meshInfoBean.getMacCloneVersion() > 0;
    }

    public boolean e0() {
        MeshInfoBean meshInfoBean = this.f78645g;
        return meshInfoBean != null && meshInfoBean.getPppoeServiceVersion() > 0;
    }

    public boolean f0() {
        MeshInfoBean meshInfoBean = this.f78645g;
        return (meshInfoBean == null || meshInfoBean.getVlanBean() == null || !this.f78645g.getVlanBean().isSupportTagVLAN()) ? false : true;
    }

    public boolean g0() {
        MeshInfoBean meshInfoBean = this.f78645g;
        return meshInfoBean != null && meshInfoBean.getVlanBean() != null && this.f78645g.getVlanBean().isSupportTagIPTV() && this.f78645g.getVlanVersion() >= 4;
    }

    public boolean h0() {
        MeshInfoBean meshInfoBean = this.f78645g;
        return meshInfoBean != null && meshInfoBean.getVlanVersion() > 0;
    }

    public boolean i(String str, int i10) {
        if (!vd.b.l(str) || !str.endsWith("::")) {
            return false;
        }
        String[] split = str.split(":");
        int i11 = i10 / 16;
        int i12 = i10 % 16;
        if (split.length <= i11) {
            return true;
        }
        if (split.length > i11 + 1 || i12 == 0) {
            return false;
        }
        int i13 = 65535 << (16 - i12);
        try {
            int parseInt = Integer.parseInt(split[i11], 16);
            return (i13 & parseInt) == parseInt;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean i0() {
        MeshInfoBean meshInfoBean = this.f78645g;
        return meshInfoBean != null && meshInfoBean.getVlanVersion() > 1;
    }

    public List<CpeProfileBean> j() {
        return this.f78648j;
    }

    public boolean j0() {
        MeshInfoBean meshInfoBean = this.f78645g;
        return meshInfoBean != null && meshInfoBean.getVlanVersion() > 2;
    }

    public CpeProfileBean k() {
        return this.f78650l;
    }

    public boolean k0() {
        MeshInfoBean meshInfoBean = this.f78645g;
        return meshInfoBean != null && meshInfoBean.isWanIspSupport();
    }

    public List<com.tplink.tpm5.component.quicksetup.bean.c> l() {
        com.tplink.tpm5.component.quicksetup.bean.c cVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.tplink.tpm5.component.quicksetup.bean.c("dynamic_ip", getApplication().getString(R.string.mesh_onboarding_internet_connection_dynamic_description)));
        arrayList.add(new com.tplink.tpm5.component.quicksetup.bean.c("pppoe", getApplication().getString(R.string.mesh_onboarding_internet_connection_pppoe_description)));
        if (this.f78658t.f() == null || !DialType.IPV6_6RD.equals(this.f78658t.f().getDialType())) {
            if (DslMode.ADSL.equals(this.f78647i)) {
                arrayList.add(new com.tplink.tpm5.component.quicksetup.bean.c("pppoa", getApplication().getString(R.string.mesh_onboarding_internet_connection_pppoa_description)));
            }
            arrayList.add(new com.tplink.tpm5.component.quicksetup.bean.c("static_ip", getApplication().getString(R.string.mesh_onboarding_internet_connection_static_description)));
            if (DslMode.ADSL.equals(this.f78647i)) {
                arrayList.add(new com.tplink.tpm5.component.quicksetup.bean.c("ipoa", getApplication().getString(R.string.mesh_onboarding_internet_connection_ipoa_description)));
            }
            cVar = new com.tplink.tpm5.component.quicksetup.bean.c("dslite", getApplication().getString(R.string.mesh_onboarding_internet_connection_dslite_description));
        } else {
            cVar = new com.tplink.tpm5.component.quicksetup.bean.c("static_ip", getApplication().getString(R.string.mesh_onboarding_internet_connection_static_description));
        }
        arrayList.add(cVar);
        return arrayList;
    }

    public String m() {
        MeshInfoBean meshInfoBean = this.f78645g;
        if (meshInfoBean == null || meshInfoBean.getExtraInfoBean() == null) {
            return null;
        }
        return this.f78645g.getExtraInfoBean().getDeviceModel();
    }

    public LiveData<String> n() {
        return this.f78651m;
    }

    public List<com.tplink.tpm5.component.quicksetup.bean.c> o() {
        if (this.f78645g.isDslModeEnable()) {
            return l();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f78645g.getOnBoardingVersion() == 1) {
            arrayList.add(new com.tplink.tpm5.component.quicksetup.bean.c("dynamic_ip", getApplication().getString(R.string.mesh_onboarding_internet_connection_dynamic_description)));
            arrayList.add(new com.tplink.tpm5.component.quicksetup.bean.c("pppoe", getApplication().getString(R.string.mesh_onboarding_internet_connection_pppoe_description)));
            arrayList.add(new com.tplink.tpm5.component.quicksetup.bean.c("static_ip", getApplication().getString(R.string.mesh_onboarding_internet_connection_static_description)));
        } else if (this.f78645g.isJapanRegion()) {
            H0(arrayList);
        } else {
            I0(arrayList);
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        L0();
    }

    public void p(EnumOperationMode enumOperationMode) {
        c cVar = this.D;
        if (cVar == null) {
            this.f78657s.n(k.a(null, (Throwable) null));
        } else {
            cVar.o(y(enumOperationMode)).doOnNext(new p(this)).doOnError(new q(this)).subscribe();
        }
    }

    public LiveData<k<InternetBean>> q() {
        return this.f78657s;
    }

    public String r() {
        MeshInfoBean meshInfoBean = this.f78645g;
        if (meshInfoBean == null || meshInfoBean.getVlanBean() == null) {
            return null;
        }
        return this.f78645g.getVlanBean().getIspName();
    }

    public EnumVLANMode r0(String str) {
        for (EnumVLANMode next : this.f78646h) {
            if (next.iptvIspNameEquals(str)) {
                return next;
            }
        }
        return this.f78646h.get(0);
    }

    public LiveData<Boolean> s() {
        return this.f78652n;
    }

    public EnumVLANMode s0(String str) {
        for (EnumVLANMode next : this.f78646h) {
            if (next.getVlanIspName().equals(str)) {
                return next;
            }
        }
        return this.f78646h.get(0);
    }

    public LiveData<QsMacCloneBean> t() {
        return this.f78656r;
    }

    public void t0(String str) {
        String str2 = this.f78647i;
        if (str2 == null || !str2.equals(str)) {
            this.f78647i = str;
        }
    }

    public Integer u() {
        MeshInfoBean meshInfoBean = this.f78645g;
        if (meshInfoBean == null || meshInfoBean.getVlanBean() == null || !this.f78645g.isFapIptvPortSupport()) {
            return 0;
        }
        return this.f78645g.getVlanBean().getMaxPort();
    }

    public void u0(String str) {
        this.f78651m.q(str);
    }

    public com.tplink.tpm5.component.quicksetup.bean.a v() {
        return this.f78649k;
    }

    public void v0(QsMacCloneBean qsMacCloneBean) {
        this.f78656r.n(qsMacCloneBean);
    }

    public MeshInfoBean w() {
        return this.f78645g;
    }

    public void w0(MeshPPPOEAdvancedBean meshPPPOEAdvancedBean) {
        this.f78655q.q(meshPPPOEAdvancedBean);
    }

    public List<EnumVLANMode> x() {
        ArrayList arrayList = new ArrayList();
        if (Z()) {
            arrayList.addAll(EnumVLANMode.getWanIspList());
        } else {
            for (EnumVLANMode enumVLANMode : EnumVLANMode.values()) {
                if ((j0() || !EnumVLANMode.isSkipModeBelowV3(enumVLANMode)) && !EnumVLANMode.isSkipWanIspMode(enumVLANMode)) {
                    arrayList.add(enumVLANMode);
                }
            }
        }
        return arrayList;
    }

    public void x0(QsWanIPv6Bean qsWanIPv6Bean) {
        this.f78658t.n(qsWanIPv6Bean);
    }

    public void y0(QsWanBean qsWanBean) {
        this.f78664z = qsWanBean;
    }

    public String z() {
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        return (meshOnboardingCriteria == null || meshOnboardingCriteria.getNickNameBean() == null) ? "" : "custom".equals(this.f78671f.getNickNameBean().getNickname()) ? this.f78671f.getNickNameBean().getCustomNickname() : EnumDeviceNicknameType.getLocation(this.f78671f.getNickNameBean().getNickname());
    }

    public void z0(QsMacCloneBean qsMacCloneBean) {
        this.B = qsMacCloneBean;
    }
}
