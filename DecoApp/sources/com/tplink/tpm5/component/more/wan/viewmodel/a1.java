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
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.InternetStatusBean;
import fj.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;

public class a1 extends p0<IPv6InfoBean> {

    /* renamed from: j  reason: collision with root package name */
    private final f0<Integer> f70775j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    private final f0<b> f70776k = new f0<>();

    /* renamed from: l  reason: collision with root package name */
    private final f0<Boolean> f70777l = new f0<>();

    /* renamed from: m  reason: collision with root package name */
    private final f0<Void> f70778m = new f0<>();

    /* renamed from: n  reason: collision with root package name */
    private final f0<Boolean> f70779n = new f0<>();

    /* renamed from: o  reason: collision with root package name */
    private IPv6InfoBean f70780o;

    /* renamed from: p  reason: collision with root package name */
    private io.reactivex.disposables.b f70781p = null;

    public a1(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        if (!p()) {
            this.f70836g.r(this.f70834e.J(), new z0(this));
        }
    }

    private EnumWanConnectType M() {
        EnumWanConnectType enumWanConnectType = null;
        if (p()) {
            EnumWanConnectType f10 = h().f();
            if (f10 != null) {
                return f10;
            }
            if (!(this.f70834e.V() == null || this.f70834e.V().getIpv4() == null || this.f70834e.V().getIpv4().getIPv4WanBean() == null)) {
                enumWanConnectType = this.f70834e.V().getIpv4().getIPv4WanBean().getWanConnectType();
            }
            return enumWanConnectType;
        } else if (this.f70834e.D() == null || this.f70834e.D().getIPv4WanBean() == null) {
            return null;
        } else {
            return this.f70834e.D().getIPv4WanBean().getWanConnectType();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b0(k kVar) {
        if (kVar != null && kVar.c() != null) {
            this.f70836g.n((IPv6InfoBean) kVar.c());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 c0(Long l10) throws Exception {
        return this.f70834e.H();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0(IPv6InfoBean iPv6InfoBean) throws Exception {
        InternetStatusBean internetStatusBean = new InternetStatusBean();
        internetStatusBean.setErrorCode(0);
        b bVar = new b();
        bVar.d(iPv6InfoBean);
        bVar.c(internetStatusBean);
        this.f70776k.n(bVar);
        g0();
        p.t().B3(this.f60585c.U1(), true, iPv6InfoBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0(IPv6InfoBean iPv6InfoBean, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            InternetStatusBean internetStatusBean = new InternetStatusBean();
            b bVar = new b();
            internetStatusBean.setErrorCode(((TMPException) th2).getErrCode());
            bVar.c(internetStatusBean);
            this.f70776k.n(bVar);
        } else {
            this.f70776k.n(null);
        }
        p.t().B3(this.f60585c.U1(), false, iPv6InfoBean);
    }

    private void g0() {
        k0();
        this.f70781p = z.timer(5, TimeUnit.SECONDS).flatMap(new y0(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    private void k0() {
        io.reactivex.disposables.b bVar = this.f70781p;
        if (bVar != null && !bVar.isDisposed()) {
            this.f70781p.dispose();
        }
    }

    public boolean K(String str, Integer num) {
        if (!vd.b.l(str) || !str.endsWith("::")) {
            return false;
        }
        if (num == null) {
            num = 32;
        }
        String[] split = str.split(":");
        int intValue = num.intValue() / 16;
        int intValue2 = num.intValue() % 16;
        if (split.length <= intValue) {
            return true;
        }
        if (split.length > intValue + 1 || intValue2 == 0) {
            return false;
        }
        int i10 = 65535 << (16 - intValue2);
        try {
            int parseInt = Integer.parseInt(split[intValue], 16);
            return (i10 & parseInt) == parseInt;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean L(String str, String str2) {
        f0<Integer> f0Var;
        int i10;
        if (!vd.b.k(str)) {
            f0Var = this.f70775j;
            i10 = 10;
        } else if (!TextUtils.isEmpty(str2) && !vd.b.k(str2)) {
            f0Var = this.f70775j;
            i10 = 11;
        } else if (!str.equals(str2)) {
            return true;
        } else {
            f0Var = this.f70775j;
            i10 = 32;
        }
        f0Var.q(Integer.valueOf(i10));
        return false;
    }

    public LiveData<Boolean> N() {
        return this.f70777l;
    }

    public IPv6InfoBean O() {
        return this.f70834e.I();
    }

    public LiveData<Integer> P() {
        return this.f70775j;
    }

    public LiveData<Boolean> Q() {
        return this.f70779n;
    }

    public LiveData<Void> R() {
        return this.f70778m;
    }

    public LiveData<b> S() {
        return this.f70776k;
    }

    public IPv6InfoBean T() {
        return this.f70834e.R();
    }

    public IPv6InfoBean U() {
        return this.f70780o;
    }

    public void V() {
        this.f70834e.H().subscribe();
    }

    public boolean W() {
        EnumWanConnectType M = M();
        return (M == EnumWanConnectType.V6_PLUS || M == EnumWanConnectType.OCN || M == EnumWanConnectType.MAP_E_V6_PLUS || M == EnumWanConnectType.MAP_E_IPV6_OPTION || M == EnumWanConnectType.MAP_E_OCN) ? false : true;
    }

    public boolean X() {
        return EnumWanConnectType.PPPOE_V4.equals(M());
    }

    public boolean Y() {
        EnumWanConnectType M = M();
        return (M == EnumWanConnectType.DYNAMIC_IPV4 || M == EnumWanConnectType.PPPOE_V4 || M == EnumWanConnectType.STATIC_IP) && this.f60585c.P0();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0102, code lost:
        if (java.util.Objects.equals(r20, r2.getRelayIPv4Address()) == false) goto L_0x0104;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x015a, code lost:
        r1 = r6.getIPv6LanBean().getAssignedType();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Z(com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r11, com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r12, boolean r13, java.lang.String r14, java.lang.String r15, boolean r16, java.lang.Integer r17, java.lang.Integer r18, java.lang.String r19, java.lang.String r20, boolean r21, java.lang.String r22, java.lang.String r23, boolean r24, com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r25) {
        /*
            r10 = this;
            r0 = r10
            r1 = r11
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r21
            com.tplink.tpm5.component.more.wan.repository.s r6 = r0.f70834e
            com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean r6 = r6.I()
            r7 = 1
            if (r6 == 0) goto L_0x016c
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r8 = r6.getIPv6WanBean()
            if (r8 != 0) goto L_0x0019
            goto L_0x016c
        L_0x0019:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r8 = r6.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r8 = r8.getWanConnectType()
            if (r1 == r8) goto L_0x0024
            return r7
        L_0x0024:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r8 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DYNAMIC_IPV6
            if (r1 == r8) goto L_0x002c
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r8 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPPOE_V6
            if (r1 != r8) goto L_0x004d
        L_0x002c:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r8 = r6.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r8 = r8.getAddressType()
            r9 = r12
            if (r9 == r8) goto L_0x0038
            return r7
        L_0x0038:
            com.tplink.libtpnetwork.mesh.context.c r8 = r0.f60585c
            boolean r8 = r8.a9()
            if (r8 == 0) goto L_0x004d
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r8 = r6.getIPv6WanBean()
            boolean r8 = r8.enablePrefixDelegation()
            r9 = r24
            if (r8 == r9) goto L_0x004d
            return r7
        L_0x004d:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r8 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPPOE_V6
            if (r1 != r8) goto L_0x00b2
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r8 = r6.getIPv6WanBean()
            boolean r8 = r8.isShareIPv4UserInfo()
            if (r2 == r8) goto L_0x005c
            return r7
        L_0x005c:
            if (r2 != 0) goto L_0x00b2
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r2 = r6.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean r2 = r2.getUserInfoBean()
            if (r2 != 0) goto L_0x006d
            java.lang.String r2 = ""
            r9 = r14
            r8 = r2
            goto L_0x0086
        L_0x006d:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r2 = r6.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean r2 = r2.getUserInfoBean()
            java.lang.String r2 = r2.getUsername()
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r8 = r6.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean r8 = r8.getUserInfoBean()
            java.lang.String r8 = r8.getPassword()
            r9 = r14
        L_0x0086:
            boolean r9 = r14.equals(r2)
            if (r9 != 0) goto L_0x008d
            return r7
        L_0x008d:
            if (r8 != 0) goto L_0x00ab
            boolean r8 = android.text.TextUtils.isEmpty(r2)
            if (r8 != 0) goto L_0x009e
            java.lang.String r8 = "********"
            boolean r8 = java.util.Objects.equals(r15, r8)
            if (r8 != 0) goto L_0x009e
            return r7
        L_0x009e:
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L_0x00b2
            boolean r2 = android.text.TextUtils.isEmpty(r15)
            if (r2 != 0) goto L_0x00b2
            return r7
        L_0x00ab:
            boolean r2 = java.util.Objects.equals(r15, r8)
            if (r2 != 0) goto L_0x00b2
            return r7
        L_0x00b2:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r2 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.IPV6_6RD
            if (r1 != r2) goto L_0x0105
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r2 = r6.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r2 = r2.getIpInfoBean()
            if (r2 == 0) goto L_0x0104
            java.lang.Boolean r3 = r2.getAutoConfig()
            if (r3 != 0) goto L_0x00c7
            goto L_0x0104
        L_0x00c7:
            java.lang.Boolean r3 = r2.getAutoConfig()
            boolean r3 = r3.booleanValue()
            if (r4 == r3) goto L_0x00d2
            return r7
        L_0x00d2:
            if (r4 != 0) goto L_0x0105
            java.lang.Integer r3 = r2.getIpv4MaskLength()
            r4 = r17
            boolean r3 = java.util.Objects.equals(r4, r3)
            if (r3 == 0) goto L_0x0104
            java.lang.Integer r3 = r2.getIp6rdPrefixLength()
            r4 = r18
            boolean r3 = java.util.Objects.equals(r4, r3)
            if (r3 == 0) goto L_0x0104
            java.lang.String r3 = r2.getIp6rdPrefix()
            r4 = r19
            boolean r3 = java.util.Objects.equals(r4, r3)
            if (r3 == 0) goto L_0x0104
            java.lang.String r2 = r2.getRelayIPv4Address()
            r3 = r20
            boolean r2 = java.util.Objects.equals(r3, r2)
            if (r2 != 0) goto L_0x0105
        L_0x0104:
            return r7
        L_0x0105:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r2 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.BRIDGE
            r3 = 0
            if (r1 == r2) goto L_0x016b
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r1 = r6.getIPv6WanBean()
            boolean r1 = r1.isAutoDNS()
            if (r1 == r5) goto L_0x0115
            return r7
        L_0x0115:
            if (r5 != 0) goto L_0x014b
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r1 = r6.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r1 = r1.getIpInfoBean()
            if (r1 != 0) goto L_0x0122
            return r7
        L_0x0122:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r1 = r6.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r1 = r1.getIpInfoBean()
            java.lang.String r1 = r1.getPrimaryDNS()
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r2 = r6.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r2 = r2.getIpInfoBean()
            java.lang.String r2 = r2.getSecondaryDNS()
            r4 = r22
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L_0x014a
            r1 = r23
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x014b
        L_0x014a:
            return r7
        L_0x014b:
            com.tplink.libtpnetwork.mesh.context.c r1 = r0.f60585c
            boolean r1 = r1.a9()
            if (r1 == 0) goto L_0x016b
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6LanBean r1 = r6.getIPv6LanBean()
            if (r1 != 0) goto L_0x015a
            return r7
        L_0x015a:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6LanBean r1 = r6.getIPv6LanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r1 = r1.getAssignedType()
            if (r1 == 0) goto L_0x016a
            r2 = r25
            if (r1 == r2) goto L_0x0169
            goto L_0x016a
        L_0x0169:
            r7 = r3
        L_0x016a:
            return r7
        L_0x016b:
            return r3
        L_0x016c:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.viewmodel.a1.Z(com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType, com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0129, code lost:
        if (com.tplink.tpm5.component.more.wan.b.g(r1.getRelayIPv4Address()) == false) goto L_0x012b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a0(com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean r10) {
        /*
            r9 = this;
            r0 = 0
            if (r10 == 0) goto L_0x0186
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r1 = r10.getIPv6WanBean()
            if (r1 == 0) goto L_0x0186
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r1 = r10.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = r1.getWanConnectType()
            if (r1 != 0) goto L_0x0015
            goto L_0x0186
        L_0x0015:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r1 = r10.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = r1.getWanConnectType()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r2 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.BRIDGE
            r3 = 1
            if (r1 != r2) goto L_0x0023
            return r3
        L_0x0023:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r1 = r10.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = r1.getWanConnectType()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r2 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPPOE_V6
            if (r1 != r2) goto L_0x007b
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r1 = r10.getIPv6WanBean()
            boolean r1 = r1.isShareIPv4UserInfo()
            if (r1 != 0) goto L_0x007b
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r1 = r10.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean r1 = r1.getUserInfoBean()
            if (r1 != 0) goto L_0x0044
            return r3
        L_0x0044:
            java.lang.String r2 = r1.getUsername()
            java.lang.String r1 = r1.getPassword()
            boolean r4 = android.text.TextUtils.isEmpty(r2)
            r5 = 255(0xff, double:1.26E-321)
            if (r4 != 0) goto L_0x0068
            long r7 = xd.b.d(r2)
            int r2 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r2 <= 0) goto L_0x0068
            androidx.lifecycle.f0<java.lang.Integer> r10 = r9.f70775j
            r1 = 12
        L_0x0060:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L_0x0064:
            r10.q(r1)
            return r0
        L_0x0068:
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L_0x007b
            long r1 = xd.b.d(r1)
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 <= 0) goto L_0x007b
            androidx.lifecycle.f0<java.lang.Integer> r10 = r9.f70775j
            r1 = 13
            goto L_0x0060
        L_0x007b:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r1 = r10.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = r1.getWanConnectType()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r2 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.IPV6_6RD
            r4 = 32
            if (r1 != r2) goto L_0x012c
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r1 = r10.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r1 = r1.getIpInfoBean()
            if (r1 != 0) goto L_0x0094
            return r0
        L_0x0094:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            java.lang.Boolean r5 = r1.getAutoConfig()
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L_0x00a1
            return r3
        L_0x00a1:
            java.lang.Integer r2 = r1.getIpv4MaskLength()
            if (r2 != 0) goto L_0x00a8
            return r0
        L_0x00a8:
            java.lang.Integer r2 = r1.getIpv4MaskLength()
            int r2 = r2.intValue()
            if (r2 < 0) goto L_0x012b
            java.lang.Integer r2 = r1.getIpv4MaskLength()
            int r2 = r2.intValue()
            if (r2 <= r4) goto L_0x00be
            goto L_0x012b
        L_0x00be:
            java.lang.Integer r2 = r1.getIp6rdPrefixLength()
            if (r2 != 0) goto L_0x00c5
            return r0
        L_0x00c5:
            java.lang.Integer r2 = r1.getIpv4MaskLength()
            if (r2 != 0) goto L_0x00cd
            r2 = r0
            goto L_0x00d5
        L_0x00cd:
            java.lang.Integer r2 = r1.getIpv4MaskLength()
            int r2 = r2.intValue()
        L_0x00d5:
            int r2 = r2 + r4
            java.lang.Integer r5 = r1.getIp6rdPrefixLength()
            int r5 = r5.intValue()
            if (r5 < r3) goto L_0x012b
            java.lang.Integer r5 = r1.getIp6rdPrefixLength()
            int r5 = r5.intValue()
            if (r5 <= r2) goto L_0x00eb
            goto L_0x012b
        L_0x00eb:
            java.lang.String r2 = r1.getIp6rdPrefix()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L_0x00f6
            return r0
        L_0x00f6:
            java.lang.String r2 = r1.getIp6rdPrefix()
            java.lang.String r5 = "/"
            boolean r5 = r2.contains(r5)
            if (r5 == 0) goto L_0x0103
            return r0
        L_0x0103:
            java.lang.String r5 = "[\\da-fA-F:]+"
            boolean r5 = r2.matches(r5)
            if (r5 != 0) goto L_0x010c
            return r0
        L_0x010c:
            java.lang.Integer r5 = r1.getIp6rdPrefixLength()
            boolean r2 = r9.K(r2, r5)
            if (r2 != 0) goto L_0x0117
            return r0
        L_0x0117:
            java.lang.String r2 = r1.getRelayIPv4Address()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L_0x012b
            java.lang.String r1 = r1.getRelayIPv4Address()
            boolean r1 = com.tplink.tpm5.component.more.wan.b.g(r1)
            if (r1 != 0) goto L_0x012c
        L_0x012b:
            return r0
        L_0x012c:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r1 = r10.getIPv6WanBean()
            boolean r1 = r1.isAutoDNS()
            if (r1 != 0) goto L_0x0185
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r1 = r10.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r1 = r1.getIpInfoBean()
            if (r1 != 0) goto L_0x0141
            return r0
        L_0x0141:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r1 = r10.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r1 = r1.getIpInfoBean()
            java.lang.String r1 = r1.getPrimaryDNS()
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r10 = r10.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r10 = r10.getIpInfoBean()
            java.lang.String r10 = r10.getSecondaryDNS()
            boolean r2 = vd.b.k(r1)
            if (r2 != 0) goto L_0x0165
            androidx.lifecycle.f0<java.lang.Integer> r10 = r9.f70775j
            r1 = 10
            goto L_0x0060
        L_0x0165:
            boolean r2 = android.text.TextUtils.isEmpty(r10)
            if (r2 != 0) goto L_0x0177
            boolean r2 = vd.b.k(r10)
            if (r2 != 0) goto L_0x0177
            androidx.lifecycle.f0<java.lang.Integer> r10 = r9.f70775j
            r1 = 11
            goto L_0x0060
        L_0x0177:
            boolean r10 = r1.equals(r10)
            if (r10 == 0) goto L_0x0185
            androidx.lifecycle.f0<java.lang.Integer> r10 = r9.f70775j
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            goto L_0x0064
        L_0x0185:
            return r3
        L_0x0186:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.viewmodel.a1.a0(com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean):boolean");
    }

    public void f0() {
        this.f70778m.n(null);
    }

    public void h0(Boolean bool) {
        this.f70777l.n(bool);
    }

    public void i0(Boolean bool) {
        this.f70779n.n(bool);
    }

    public void j0(IPv6InfoBean iPv6InfoBean) {
        this.f70780o = iPv6InfoBean;
    }

    public void l0(IPv6InfoBean iPv6InfoBean) {
        this.f70834e.E0(iPv6InfoBean.isEnable(), iPv6InfoBean.getIPv6WanBean(), iPv6InfoBean.getIPv6LanBean()).L0(new w0(this, iPv6InfoBean), new x0(this, iPv6InfoBean));
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        k0();
    }
}
