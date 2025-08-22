package com.tplink.tpm5.component.more.wan.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.WanIspResult;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6LanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv6Result;
import com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean;
import io.reactivex.disposables.b;
import java.util.Objects;

public class f1 extends p0<WanIspResult> {

    /* renamed from: j  reason: collision with root package name */
    private IPv4WanBean f70796j;

    /* renamed from: k  reason: collision with root package name */
    private WanIPv6Result f70797k;

    /* renamed from: l  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f70798l = new SingleLiveEvent2<>();

    /* renamed from: m  reason: collision with root package name */
    private final f0<Boolean> f70799m = new f0<>();

    /* renamed from: n  reason: collision with root package name */
    private final f0<Boolean> f70800n = new f0<>();

    /* renamed from: o  reason: collision with root package name */
    private DslIspProfileBean f70801o = new DslIspProfileBean("custom");

    /* renamed from: p  reason: collision with root package name */
    private Boolean f70802p = null;

    /* renamed from: q  reason: collision with root package name */
    private Boolean f70803q = null;

    /* renamed from: r  reason: collision with root package name */
    private Boolean f70804r = null;

    /* renamed from: s  reason: collision with root package name */
    private Boolean f70805s = null;

    public f1(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        this.f70836g.r(this.f70834e.X(), new b1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z(k kVar) {
        if (kVar != null && kVar.c() != null) {
            this.f70836g.n((WanIspResult) kVar.c());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0(b bVar) throws Exception {
        this.f70798l.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b0() throws Exception {
        this.f70798l.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f70798l.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f70798l.n(1);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x008c A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.tplink.tpm5.component.more.wan.repository.bo.IPv4InfoBean K(com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv4Result r5, com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean r6) {
        /*
            r4 = this;
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r0 = r4.f70801o
            java.lang.String r0 = r0.getType()
            java.lang.String r1 = "isp"
            boolean r0 = r1.equals(r0)
            r2 = 0
            if (r0 == 0) goto L_0x006c
            java.lang.String r0 = r6.getType()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x002e
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r0 = r4.f70801o
            java.lang.String r0 = r0.getIspName()
            java.lang.String r6 = r6.getName()
            boolean r6 = java.util.Objects.equals(r0, r6)
            if (r6 == 0) goto L_0x002e
            if (r5 == 0) goto L_0x002c
            goto L_0x0086
        L_0x002c:
            r6 = r2
            goto L_0x008a
        L_0x002e:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean r6 = new com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean
            r6.<init>()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r6.setEnableAutoDNS(r0)
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r1 = r4.f70801o
            java.lang.String r1 = r1.getAftrName()
            r6.setAftrName(r1)
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r1 = r4.f70801o
            java.lang.String r1 = r1.getDialType()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = r4.O(r1)
            r6.setWanConnectType(r1)
            com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean r1 = new com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean
            r1.<init>()
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r3 = r4.f70801o
            java.lang.String r3 = r3.getUsername()
            r1.setUsername(r3)
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r3 = r4.f70801o
            java.lang.String r3 = r3.getPassword()
            r1.setPassword(r3)
            r1.setAutoConfig(r0)
            r6.setUserInfoBean(r1)
            goto L_0x008a
        L_0x006c:
            java.lang.String r6 = r6.getType()
            boolean r6 = r1.equals(r6)
            if (r6 == 0) goto L_0x0086
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean r6 = new com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean
            r6.<init>()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r6.setEnableAutoDNS(r0)
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DYNAMIC_IPV4
            r6.setWanConnectType(r0)
            goto L_0x008a
        L_0x0086:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean r6 = r5.getIPv4WanBean()
        L_0x008a:
            if (r6 == 0) goto L_0x00d9
            if (r5 == 0) goto L_0x009d
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean r0 = r5.getIPv4WanBean()
            if (r0 != 0) goto L_0x0095
            goto L_0x009d
        L_0x0095:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean r5 = r5.getIPv4WanBean()
            java.lang.Boolean r2 = r5.getSupportMtuSize()
        L_0x009d:
            r6.setSupportMtuSize(r2)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = r5.equals(r2)
            if (r0 == 0) goto L_0x00b9
            java.lang.Integer r0 = r6.getMtuSize()
            if (r0 == 0) goto L_0x00b9
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = r6.getWanConnectType()
            java.lang.Integer r0 = r4.M(r0)
            r6.setMtuSize(r0)
        L_0x00b9:
            com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean r0 = r6.getUserInfoBean()
            if (r0 == 0) goto L_0x00d9
            java.lang.Boolean r0 = r0.getAutoConfig()
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x00d9
            com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean r5 = r6.getUserInfoBean()
            java.lang.String r0 = ""
            r5.setUsername(r0)
            com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean r5 = r6.getUserInfoBean()
            r5.setPassword(r0)
        L_0x00d9:
            com.tplink.tpm5.component.more.wan.repository.bo.IPv4InfoBean r5 = new com.tplink.tpm5.component.more.wan.repository.bo.IPv4InfoBean
            r5.<init>()
            r5.setIPv4WanBean(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.viewmodel.f1.K(com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv4Result, com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean):com.tplink.tpm5.component.more.wan.repository.bo.IPv4InfoBean");
    }

    public IPv6InfoBean L(WanIPv6Result wanIPv6Result, QsIspBean qsIspBean) {
        IPv6InfoBean iPv6InfoBean;
        IPv6LanBean iPv6LanBean;
        IPv6InfoBean iPv6InfoBean2;
        IPv6WanBean iPv6WanBean;
        if ("isp".equals(this.f70801o.getType())) {
            if (!"isp".equals(qsIspBean.getType()) || !Objects.equals(this.f70801o.getIspName(), qsIspBean.getName())) {
                iPv6InfoBean2 = new IPv6InfoBean();
                iPv6LanBean = P((IPv6LanBean) null);
                iPv6WanBean = Q((IPv6WanBean) null, (EnumWanConnectType) null);
            } else if (wanIPv6Result == null) {
                return null;
            } else {
                iPv6InfoBean = new IPv6InfoBean();
                IPv6LanBean P = P(wanIPv6Result.getIPv6LanBean());
                IPv6WanBean Q = Q(wanIPv6Result.getIPv6WanBean(), (EnumWanConnectType) null);
                iPv6InfoBean.setEnable(wanIPv6Result.isEnableIPv6());
                iPv6InfoBean.setIPv6WanBean(Q);
                iPv6InfoBean.setIPv6LanBean(P);
                return iPv6InfoBean;
            }
        } else if ("isp".equals(qsIspBean.getType())) {
            iPv6InfoBean2 = new IPv6InfoBean();
            iPv6LanBean = P((IPv6LanBean) null);
            iPv6WanBean = Q((IPv6WanBean) null, EnumWanConnectType.DYNAMIC_IPV6);
        } else {
            iPv6InfoBean = new IPv6InfoBean();
            IPv6LanBean P2 = P(wanIPv6Result.getIPv6LanBean());
            IPv6WanBean Q2 = Q(wanIPv6Result.getIPv6WanBean(), (EnumWanConnectType) null);
            iPv6InfoBean.setEnable(wanIPv6Result.isEnableIPv6());
            iPv6InfoBean.setIPv6WanBean(Q2);
            iPv6InfoBean.setIPv6LanBean(P2);
            return iPv6InfoBean;
        }
        iPv6InfoBean2.setEnable(true);
        iPv6InfoBean2.setIPv6WanBean(iPv6WanBean);
        iPv6InfoBean2.setIPv6LanBean(iPv6LanBean);
        return iPv6InfoBean2;
    }

    public Integer M(EnumWanConnectType enumWanConnectType) {
        int i10;
        if (enumWanConnectType == null) {
            i10 = 576;
        } else if (enumWanConnectType.equals(EnumWanConnectType.DYNAMIC_IPV4) || enumWanConnectType.equals(EnumWanConnectType.STATIC_IP)) {
            i10 = 1500;
        } else if (enumWanConnectType.equals(EnumWanConnectType.PPPOE_V4)) {
            i10 = 1492;
        } else if (enumWanConnectType.equals(EnumWanConnectType.L2TP)) {
            i10 = 1460;
        } else if (!enumWanConnectType.equals(EnumWanConnectType.PPTP)) {
            return null;
        } else {
            i10 = 1420;
        }
        return Integer.valueOf(i10);
    }

    public EnumVLANMode N(String str) {
        for (EnumVLANMode next : EnumVLANMode.getWanIspList()) {
            if (Objects.equals(str, next.getVlanIspName())) {
                return next;
            }
        }
        return null;
    }

    public EnumWanConnectType O(String str) {
        return Objects.equals(str, "pppoe") ? EnumWanConnectType.PPPOE_V4 : Objects.equals(str, "dslite") ? EnumWanConnectType.DS_LITE : Objects.equals(str, "pppoev6") ? EnumWanConnectType.PPPOE_V6 : EnumWanConnectType.DYNAMIC_IPV4;
    }

    public IPv6LanBean P(IPv6LanBean iPv6LanBean) {
        if (iPv6LanBean != null) {
            return iPv6LanBean;
        }
        IPv6LanBean iPv6LanBean2 = new IPv6LanBean();
        iPv6LanBean2.setAssignedType(EnumWanAssignedType.SLAAC);
        return iPv6LanBean2;
    }

    public IPv6WanBean Q(IPv6WanBean iPv6WanBean, EnumWanConnectType enumWanConnectType) {
        if (enumWanConnectType == null) {
            enumWanConnectType = TextUtils.isEmpty(this.f70801o.getIPv6DialType()) ? EnumWanConnectType.DYNAMIC_IPV6 : O(this.f70801o.getIPv6DialType());
        }
        if (iPv6WanBean == null) {
            iPv6WanBean = new IPv6WanBean();
            Boolean bool = Boolean.TRUE;
            iPv6WanBean.setEnableAutoDNS(bool);
            iPv6WanBean.setEnablePrefixDelegation(bool);
            iPv6WanBean.setWanConnectType(enumWanConnectType);
            iPv6WanBean.setAddressType(EnumIPv6AddressType.AUTO);
            if (Objects.equals(this.f70801o.getIPv6DialType(), "pppoev6")) {
                iPv6WanBean.setEnableShareIPv4UserInfo(Boolean.valueOf(Objects.equals(this.f70801o.getDialType(), "pppoe")));
            } else {
                UserInfoBean userInfoBean = new UserInfoBean();
                userInfoBean.setUsername(this.f70801o.getUsername());
                userInfoBean.setPassword(this.f70801o.getPassword());
                userInfoBean.setAutoConfig(bool);
                iPv6WanBean.setUserInfoBean(userInfoBean);
            }
        }
        return iPv6WanBean;
    }

    public LiveData<Boolean> R() {
        return this.f70800n;
    }

    public LiveData<Boolean> S() {
        return this.f70799m;
    }

    public IPv4WanBean T() {
        return this.f70796j;
    }

    public WanIPv6Result U() {
        return this.f70797k;
    }

    public void V() {
        this.f70834e.W().subscribe();
    }

    public WanIspResult W() {
        return this.f70834e.V();
    }

    public DslIspProfileBean X() {
        return this.f70801o;
    }

    public LiveData<Integer> Y() {
        return this.f70798l;
    }

    public void d0(Boolean bool, Boolean bool2) {
        if (bool != null) {
            this.f70802p = bool;
        }
        if (bool2 != null) {
            this.f70803q = bool2;
        }
        Boolean bool3 = Boolean.TRUE;
        this.f70800n.n(Boolean.valueOf(bool3.equals(this.f70802p) || bool3.equals(this.f70803q)));
    }

    public void e0(Boolean bool, Boolean bool2) {
        f0<Boolean> f0Var;
        Boolean valueOf;
        if (bool != null) {
            this.f70804r = bool;
        }
        if (bool2 != null) {
            this.f70805s = bool2;
        }
        Boolean bool3 = Boolean.TRUE;
        boolean equals = bool3.equals(this.f70802p);
        boolean equals2 = bool3.equals(this.f70803q);
        if (equals || equals2) {
            boolean z10 = false;
            boolean z11 = !equals || !Boolean.FALSE.equals(this.f70804r);
            boolean z12 = !equals2 || !Boolean.FALSE.equals(this.f70805s);
            if (z11 && z12) {
                z10 = true;
            }
            f0Var = this.f70799m;
            valueOf = Boolean.valueOf(z10);
        } else {
            f0Var = this.f70799m;
            valueOf = Boolean.FALSE;
        }
        f0Var.n(valueOf);
    }

    public void f0(IPv4WanBean iPv4WanBean) {
        this.f70796j = iPv4WanBean;
    }

    public void g0(WanIPv6Result wanIPv6Result) {
        this.f70797k = wanIPv6Result;
    }

    public void h0(DslIspProfileBean dslIspProfileBean) {
        this.f70801o = dslIspProfileBean;
    }

    public void i0(WanIspResult wanIspResult) {
        this.f70834e.G0(wanIspResult).R(new c1(this)).L0(new d1(this), new e1(this));
    }
}
