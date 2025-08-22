package com.tplink.tpm5.component.more.scaffold.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.repo.g;
import com.tplink.cloud.repository.f;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.result.NegotiationResult;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.m;
import com.tplink.tpm5.component.more.managers.repository.l;
import com.tplink.tpm5.component.more.report.tm.repository.bo.MonthlyReportMgrBean;
import com.tplink.tpm5.component.more.report.tm.repository.d;
import com.tplink.tpm5.component.more.roaming.repository.e;
import com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsOverviewResult;
import com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository;
import com.tplink.tpm5.component.more.wan.repository.s;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Triple;
import org.jetbrains.annotations.NotNull;

public class n0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final s1 f64870e;

    /* renamed from: f  reason: collision with root package name */
    private final c0 f64871f;

    /* renamed from: g  reason: collision with root package name */
    private final TCAccountRepository f64872g;

    /* renamed from: h  reason: collision with root package name */
    private final MeshVPNClientRepository f64873h;

    /* renamed from: i  reason: collision with root package name */
    private final f0<Boolean> f64874i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final d0<Boolean> f64875j;

    /* renamed from: k  reason: collision with root package name */
    private final f0<Boolean> f64876k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f64877l;

    public n0(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<Boolean> d0Var = new d0<>();
        this.f64875j = d0Var;
        this.f64876k = new f0<>();
        this.f64877l = false;
        this.f64872g = (TCAccountRepository) f.c(this.f60585c.g()).a(TCAccountRepository.class);
        s1 s1Var = (s1) t.a(this.f60585c, s1.class);
        this.f64870e = s1Var;
        this.f64871f = (c0) t.a(this.f60585c, c0.class);
        this.f64873h = (MeshVPNClientRepository) t.a(this.f60585c, MeshVPNClientRepository.class);
        d0Var.r(this.f60585c.w(), new h0(this));
        d0Var.r(s1Var.e0(), new i0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(Throwable th2) throws Exception {
        if ((th2 instanceof TPGeneralNetworkException) && ((TPGeneralNetworkException) th2).getErrCode() == -3222) {
            this.f64875j.n(Boolean.TRUE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List L(GenericNetwork genericNetwork) {
        ArrayList arrayList = new ArrayList();
        if (this.f60585c.h8()) {
            arrayList.add(MoreFunctionComponent.SYSTEM_TIME);
        }
        if (this.f60585c.y8()) {
            arrayList.add(MoreFunctionComponent.FIRMWARE);
        }
        if (this.f60585c.W2()) {
            arrayList.add(MoreFunctionComponent.REBOOT_DECO);
        }
        if (this.f60585c.k7() && this.f60585c.W2()) {
            arrayList.add(MoreFunctionComponent.REBOOT_SCHEDULE);
        }
        if (this.f60585c.W1()) {
            arrayList.add(MoreFunctionComponent.FING_PRIVACY_POLICY);
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Triple M(GenericNetwork genericNetwork) {
        List<Integer> m10 = m();
        return new Triple(m10, l(m10), k(m10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(Boolean bool) throws Exception {
        this.f64873h.D0(bool.booleanValue());
        this.f64876k.n(Boolean.valueOf(this.f64873h.e0() && I()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(GenericNetwork genericNetwork) {
        n();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(k kVar) {
        if (kVar != null && kVar.c() != null && ((NegotiationResult) kVar.c()).getComponentList() != null && !((NegotiationResult) kVar.c()).getComponentList().isEmpty()) {
            this.f64875j.n(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(SmsOverviewResult smsOverviewResult) throws Exception {
        f0<Boolean> f0Var;
        Boolean bool;
        if (smsOverviewResult == null || smsOverviewResult.getUnreadMessages() <= 0) {
            f0Var = this.f64874i;
            bool = Boolean.FALSE;
        } else {
            f0Var = this.f64874i;
            bool = Boolean.TRUE;
        }
        f0Var.n(bool);
    }

    /* access modifiers changed from: private */
    public void Z() {
        g c10 = t.c(this.f60585c);
        if (this.f60585c.m6() || this.f60585c.n6() || this.f60585c.s1()) {
            d dVar = (d) c10.a(this.f60585c, d.class);
            if (!(dVar.k().f() == null || dVar.k().f().c() == null)) {
                p.t().v3(this.f60585c, ((MonthlyReportMgrBean) dVar.k().f().c()).isEnable());
            }
        }
        Class cls = MeshWirelessRepository.class;
        if (this.f60585c.u9()) {
            MeshWirelessRepository meshWirelessRepository = (MeshWirelessRepository) c10.a(this.f60585c, cls);
            if (!(meshWirelessRepository.p0().f() == null || meshWirelessRepository.p0().f().c() == null)) {
                p.t().J2(this.f60585c, ((WirelessInfoBean) meshWirelessRepository.p0().f().c()).isGuestEnable());
            }
        }
        if (this.f60585c.l9()) {
            MeshWirelessRepository meshWirelessRepository2 = (MeshWirelessRepository) c10.a(this.f60585c, cls);
            if (!(meshWirelessRepository2.p0().f() == null || meshWirelessRepository2.p0().f().c() == null || ((WirelessInfoBean) meshWirelessRepository2.p0().f().c()).getWirelessGuest6G() == null)) {
                p.t().H2(this.f60585c, ((WirelessInfoBean) meshWirelessRepository2.p0().f().c()).getWirelessGuest6G().isEnable());
            }
        }
        if (this.f60585c.b9()) {
            s sVar = (s) c10.a(this.f60585c, s.class);
            if (sVar.D() != null && sVar.I() != null && sVar.G() != null && sVar.L() != null) {
                p.t().Q3(this.f60585c, sVar.D(), sVar.I(), sVar.G(), sVar.L());
            }
        }
    }

    private List<MoreFunctionComponent> k(List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        if (!list.contains(20) && this.f60585c.y3()) {
            arrayList.add(MoreFunctionComponent.ECO_MODE_ADVANCED);
        }
        if (!list.contains(21) && this.f60585c.B3()) {
            arrayList.add(MoreFunctionComponent.ECO_MODE);
        }
        if (!this.f60585c.Q0() && !this.f60585c.h6()) {
            arrayList.add(MoreFunctionComponent.CONNECTION_ALERTS);
        }
        if (!this.f60585c.h6() && this.f60585c.b6()) {
            arrayList.add(MoreFunctionComponent.MANAGER);
        }
        if (this.f60585c.P5()) {
            arrayList.add(MoreFunctionComponent.LED);
        }
        if (this.f60585c.D3()) {
            arrayList.add(MoreFunctionComponent.EXT_ANTENNAS);
        }
        if (this.f60585c.y8() || this.f60585c.h8() || this.f60585c.W2()) {
            arrayList.add(MoreFunctionComponent.SYSTEM);
        }
        if (this.f60585c.X5()) {
            arrayList.add(MoreFunctionComponent.LOCATION_OPTIMIZE);
        }
        if (this.f60585c.T6() || this.f60585c.F6()) {
            arrayList.add(MoreFunctionComponent.POE_MOUNTING);
        }
        if (this.f64877l && !list.contains(23)) {
            arrayList.add(MoreFunctionComponent.DISCOVER);
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0134, code lost:
        if (r4.contains(9) == false) goto L_0x0149;
     */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x020e  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x021b  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0177  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x017d  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01c3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent> l(java.util.List<java.lang.Integer> r4) {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.u9()
            if (r1 == 0) goto L_0x0037
            r1 = 16
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r1 = r4.contains(r1)
            if (r1 != 0) goto L_0x001e
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.WIFI
            r0.add(r1)
        L_0x001e:
            r1 = 17
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r1 = r4.contains(r1)
            if (r1 != 0) goto L_0x0037
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.U3()
            if (r1 == 0) goto L_0x0037
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.GUEST_NETWORK
            r0.add(r1)
        L_0x0037:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.q9()
            if (r1 == 0) goto L_0x0044
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.IOT_NETWORK
            r0.add(r1)
        L_0x0044:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.W8()
            if (r1 == 0) goto L_0x0051
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.WPS
            r0.add(r1)
        L_0x0051:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.X0()
            if (r1 == 0) goto L_0x006a
            r1 = 12
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r1 = r4.contains(r1)
            if (r1 != 0) goto L_0x006a
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.ALEXA_VOICE_SERVICE
            r0.add(r1)
        L_0x006a:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.Q7()
            if (r1 == 0) goto L_0x0083
            r1 = 13
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r1 = r4.contains(r1)
            if (r1 != 0) goto L_0x0083
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.SMS
            r0.add(r1)
        L_0x0083:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.q8()
            if (r1 == 0) goto L_0x00a4
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.U8()
            if (r1 != 0) goto L_0x00a4
            r1 = 14
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r1 = r4.contains(r1)
            if (r1 != 0) goto L_0x00a4
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.VOICE_MAIL
            r0.add(r1)
        L_0x00a4:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.I6()
            if (r1 == 0) goto L_0x00bd
            r1 = 15
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r1 = r4.contains(r1)
            if (r1 != 0) goto L_0x00bd
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.PAIR
            r0.add(r1)
        L_0x00bd:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.U1()
            if (r1 == 0) goto L_0x00cb
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.INTERNET_CONNECTION_CELLULAR
        L_0x00c7:
            r0.add(r1)
            goto L_0x00f3
        L_0x00cb:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.b9()
            if (r1 == 0) goto L_0x00e8
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.W4()
            if (r1 == 0) goto L_0x00e3
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.Y4()
            if (r1 != 0) goto L_0x00e8
        L_0x00e3:
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.INTERNET_CONNECTION_ROUTER
            r0.add(r1)
        L_0x00e8:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.j6()
            if (r1 == 0) goto L_0x00f3
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.INTERNET_CONNECTION_CPE
            goto L_0x00c7
        L_0x00f3:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.U1()
            if (r1 == 0) goto L_0x0100
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.INTERNET_CELLULAR_WAN
            r0.add(r1)
        L_0x0100:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.g3()
            if (r1 == 0) goto L_0x011a
            r1 = 11
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r1 = r4.contains(r1)
            if (r1 != 0) goto L_0x0163
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.QOS_DPI
        L_0x0116:
            r0.add(r1)
            goto L_0x0163
        L_0x011a:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.d7()
            r2 = 9
            if (r1 == 0) goto L_0x0137
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.B1()
            if (r1 == 0) goto L_0x0163
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            boolean r1 = r4.contains(r1)
            if (r1 != 0) goto L_0x0163
            goto L_0x0149
        L_0x0137:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.B1()
            if (r1 == 0) goto L_0x014c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            boolean r1 = r4.contains(r1)
            if (r1 != 0) goto L_0x014c
        L_0x0149:
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.BAND_WIDTH
            goto L_0x0116
        L_0x014c:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.j1()
            if (r1 == 0) goto L_0x0163
            r1 = 10
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r1 = r4.contains(r1)
            if (r1 != 0) goto L_0x0163
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.QOS_AVIRA
            goto L_0x0116
        L_0x0163:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.d9()
            r2 = 22
            if (r1 == 0) goto L_0x017d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            boolean r1 = r4.contains(r1)
            if (r1 != 0) goto L_0x017d
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.WHITELIST
        L_0x0179:
            r0.add(r1)
            goto L_0x019e
        L_0x017d:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.I1()
            if (r1 == 0) goto L_0x019e
            r1 = 19
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r1 = r4.contains(r1)
            if (r1 != 0) goto L_0x019e
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            boolean r1 = r4.contains(r1)
            if (r1 != 0) goto L_0x019e
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.BLOCKLIST
            goto L_0x0179
        L_0x019e:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.c2()
            if (r1 == 0) goto L_0x01bb
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.h1()
            if (r1 == 0) goto L_0x01b6
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.v1()
            if (r1 != 0) goto L_0x01bb
        L_0x01b6:
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.CLIENT_ISOLATION
            r0.add(r1)
        L_0x01bb:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.q8()
            if (r1 == 0) goto L_0x01c8
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.TELEPHONY
            r0.add(r1)
        L_0x01c8:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.S1()
            if (r1 == 0) goto L_0x01e9
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.u2()
            if (r1 == 0) goto L_0x01e9
            r1 = 18
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r1 = r4.contains(r1)
            if (r1 != 0) goto L_0x01e9
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.USAGE
            r0.add(r1)
        L_0x01e9:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.t6()
            if (r1 == 0) goto L_0x0206
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.v1()
            if (r1 != 0) goto L_0x0206
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.k1()
            if (r1 != 0) goto L_0x0206
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.NETWORK_OPTIMIZATION
            r0.add(r1)
        L_0x0206:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.v1()
            if (r1 == 0) goto L_0x0213
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.NETWORK_PERFORMANCE_OPTIMIZATION
            r0.add(r1)
        L_0x0213:
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.X7()
            if (r1 == 0) goto L_0x024d
            com.tplink.libtpnetwork.mesh.context.c r1 = r3.f60585c
            boolean r1 = r1.s2()
            r2 = 8
            if (r1 == 0) goto L_0x0235
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            boolean r1 = r4.contains(r1)
            if (r1 != 0) goto L_0x0235
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r4 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.CONNECTIVITY_CHECK
        L_0x0231:
            r0.add(r4)
            goto L_0x024d
        L_0x0235:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            boolean r1 = r4.contains(r1)
            if (r1 != 0) goto L_0x024d
            r1 = 7
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r4 = r4.contains(r1)
            if (r4 != 0) goto L_0x024d
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r4 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.SPEED_TEST
            goto L_0x0231
        L_0x024d:
            com.tplink.libtpnetwork.mesh.context.c r4 = r3.f60585c
            boolean r4 = r4.O8()
            if (r4 != 0) goto L_0x025d
            com.tplink.libtpnetwork.mesh.context.c r4 = r3.f60585c
            boolean r4 = r4.T8()
            if (r4 == 0) goto L_0x0262
        L_0x025d:
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r4 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.VPN_FUNCTION
            r0.add(r4)
        L_0x0262:
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r4 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.ADVANCED
            r0.add(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.viewmodel.n0.l(java.util.List):java.util.List");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00b3, code lost:
        if (r4.f60585c.B1() != false) goto L_0x00be;
     */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0147  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x015c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List<java.lang.Integer> m() {
        /*
            r4 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 6
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.k6()
            r2 = 4
            if (r1 == 0) goto L_0x001f
            r1 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L_0x001b:
            r0.add(r1)
            goto L_0x002c
        L_0x001f:
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.l6()
            if (r1 == 0) goto L_0x002c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            goto L_0x001b
        L_0x002c:
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.Y3()
            if (r1 == 0) goto L_0x0044
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.r1()
            if (r1 == 0) goto L_0x0044
            r1 = 5
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
        L_0x0044:
            boolean r1 = r4.f64877l
            if (r1 == 0) goto L_0x0051
            r1 = 23
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
        L_0x0051:
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.t3()
            if (r1 == 0) goto L_0x0074
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.X7()
            if (r1 == 0) goto L_0x0074
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.s2()
            if (r1 == 0) goto L_0x006c
            r1 = 8
            goto L_0x006d
        L_0x006c:
            r1 = 7
        L_0x006d:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
        L_0x0074:
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.y3()
            if (r1 == 0) goto L_0x0086
            r1 = 20
        L_0x007e:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            goto L_0x0091
        L_0x0086:
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.B3()
            if (r1 == 0) goto L_0x0091
            r1 = 21
            goto L_0x007e
        L_0x0091:
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.g3()
            if (r1 == 0) goto L_0x00a3
            r1 = 11
        L_0x009b:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L_0x009f:
            r0.add(r1)
            goto L_0x00ce
        L_0x00a3:
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.d7()
            r3 = 9
            if (r1 == 0) goto L_0x00b6
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.B1()
            if (r1 == 0) goto L_0x00ce
            goto L_0x00be
        L_0x00b6:
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.B1()
            if (r1 == 0) goto L_0x00c3
        L_0x00be:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            goto L_0x009f
        L_0x00c3:
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.j1()
            if (r1 == 0) goto L_0x00ce
            r1 = 10
            goto L_0x009b
        L_0x00ce:
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.d9()
            if (r1 == 0) goto L_0x00e0
            r1 = 22
        L_0x00d8:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            goto L_0x00eb
        L_0x00e0:
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.I1()
            if (r1 == 0) goto L_0x00eb
            r1 = 19
            goto L_0x00d8
        L_0x00eb:
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.X0()
            if (r1 == 0) goto L_0x00fc
            r1 = 12
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
        L_0x00fc:
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.Q7()
            if (r1 == 0) goto L_0x010d
            r1 = 13
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
        L_0x010d:
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.S1()
            if (r1 == 0) goto L_0x0126
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.u2()
            if (r1 == 0) goto L_0x0126
            r1 = 18
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
        L_0x0126:
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.q8()
            if (r1 == 0) goto L_0x013f
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.U8()
            if (r1 != 0) goto L_0x013f
            r1 = 14
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
        L_0x013f:
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.I6()
            if (r1 == 0) goto L_0x0150
            r1 = 15
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
        L_0x0150:
            int r1 = r0.size()
            r3 = 0
            if (r1 <= r2) goto L_0x015c
            java.util.List r0 = r0.subList(r3, r2)
            return r0
        L_0x015c:
            int r1 = r0.size()
            int r1 = r1 % 2
            if (r1 == 0) goto L_0x016e
            int r1 = r0.size()
            int r1 = r1 + -1
            java.util.List r0 = r0.subList(r3, r1)
        L_0x016e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.viewmodel.n0.m():java.util.List");
    }

    private void n() {
        if (this.f60585c.H()) {
            this.f64870e.Y0().doOnError(new l0(this)).subscribe();
        } else {
            this.f64875j.n(Boolean.FALSE);
        }
    }

    public boolean A() {
        return this.f60585c.m1();
    }

    public boolean B() {
        return this.f60585c.v1();
    }

    public boolean C() {
        return this.f60585c.q2();
    }

    public boolean D() {
        return this.f60585c.r2();
    }

    public boolean E() {
        return this.f60585c.S2();
    }

    public boolean F() {
        return this.f64872g.m5();
    }

    public boolean G() {
        return this.f60585c.k4();
    }

    public boolean H() {
        return this.f60585c.P();
    }

    public boolean I() {
        return this.f64873h.f0(getApplication());
    }

    public boolean J() {
        return this.f60585c.e9() && "band24_off".equals(this.f60585c.J0());
    }

    public void R() {
        Object t10;
        g c10 = t.c(this.f60585c);
        ArrayList arrayList = new ArrayList();
        if (this.f60585c.O0()) {
            arrayList.add(((e) c10.a(this.f60585c, e.class)).i());
        }
        if (this.f60585c.G1()) {
            arrayList.add(((com.tplink.tpm5.component.more.beamforming.repository.e) c10.a(this.f60585c, com.tplink.tpm5.component.more.beamforming.repository.e.class)).j());
        }
        if (this.f60585c.I7()) {
            arrayList.add(((com.tplink.tpm5.component.more.sip.repository.e) c10.a(this.f60585c, com.tplink.tpm5.component.more.sip.repository.e.class)).j());
        }
        if (this.f60585c.T4()) {
            arrayList.add(((com.tplink.tpm5.component.more.iptv.repository.c) c10.a(this.f60585c, com.tplink.tpm5.component.more.iptv.repository.c.class)).i());
        }
        if (this.f60585c.m6() || this.f60585c.n6() || this.f60585c.s1()) {
            arrayList.add(((d) c10.a(this.f60585c, d.class)).j().d1());
        }
        if (this.f60585c.D6()) {
            arrayList.add(((j) c10.a(this.f60585c, j.class)).t());
        }
        if (this.f60585c.u8()) {
            arrayList.add(((com.tplink.tpm5.component.more.upnp.repository.e) c10.a(this.f60585c, com.tplink.tpm5.component.more.upnp.repository.e.class)).j());
        }
        if (this.f60585c.N7()) {
            arrayList.add(((com.tplink.tpm5.component.more.smartdhcp.repository.e) c10.a(this.f60585c, com.tplink.tpm5.component.more.smartdhcp.repository.e.class)).j());
        }
        if (this.f60585c.D3()) {
            arrayList.add(((com.tplink.tpm5.component.more.antenas.repository.d) c10.a(this.f60585c, com.tplink.tpm5.component.more.antenas.repository.d.class)).getAntennaSwitchResult());
        }
        if (this.f60585c.u9()) {
            arrayList.add(((MeshWirelessRepository) c10.a(this.f60585c, MeshWirelessRepository.class)).n0());
        }
        if (this.f60585c.y3()) {
            arrayList.add(((m) c10.a(this.f60585c, m.class)).v());
        }
        if (this.f60585c.B3()) {
            arrayList.add(((com.tplink.tpm5.component.more.ecomode.general.repository.e) c10.a(this.f60585c, com.tplink.tpm5.component.more.ecomode.general.repository.e.class)).i());
        }
        if (this.f60585c.b6()) {
            l lVar = (l) c10.a(this.f60585c, l.class);
            if (this.f60585c.d6()) {
                t10 = lVar.v();
            } else if (lVar.r() == null) {
                t10 = lVar.t();
            }
            arrayList.add(t10);
        }
        if (this.f60585c.U1()) {
            arrayList.add(((s) c10.a(this.f60585c, s.class)).A());
        }
        z.mergeDelayError(arrayList, 1).doFinally(new j0(this)).subscribe();
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00b7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void S() {
        /*
            r4 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            com.tplink.apps.network.repo.g r1 = com.tplink.libtpnetwork.mesh.context.base.t.c(r1)
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.Q7()
            if (r2 == 0) goto L_0x002d
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.sms.repository.w> r3 = com.tplink.tpm5.component.more.sms.repository.w.class
            com.tplink.libtpnetwork.mesh.context.base.d r2 = com.tplink.libtpnetwork.mesh.context.base.t.a(r2, r3)
            com.tplink.tpm5.component.more.sms.repository.w r2 = (com.tplink.tpm5.component.more.sms.repository.w) r2
            io.reactivex.z r2 = r2.P()
            com.tplink.tpm5.component.more.scaffold.viewmodel.g0 r3 = new com.tplink.tpm5.component.more.scaffold.viewmodel.g0
            r3.<init>(r4)
            io.reactivex.z r2 = r2.doOnNext(r3)
            r0.add(r2)
        L_0x002d:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.d9()
            java.lang.Class<com.tplink.tpm5.component.network.client.repository.k0> r3 = com.tplink.tpm5.component.network.client.repository.k0.class
            if (r2 == 0) goto L_0x004e
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r1.a(r2, r3)
            com.tplink.tpm5.component.network.client.repository.k0 r2 = (com.tplink.tpm5.component.network.client.repository.k0) r2
            io.reactivex.z r3 = r2.k0()
            r0.add(r3)
            io.reactivex.z r2 = r2.t0()
        L_0x004a:
            r0.add(r2)
            goto L_0x0063
        L_0x004e:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.I1()
            if (r2 == 0) goto L_0x0063
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r1.a(r2, r3)
            com.tplink.tpm5.component.network.client.repository.k0 r2 = (com.tplink.tpm5.component.network.client.repository.k0) r2
            io.reactivex.z r2 = r2.k0()
            goto L_0x004a
        L_0x0063:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.k7()
            if (r2 == 0) goto L_0x0084
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.W2()
            if (r2 == 0) goto L_0x0084
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.rebootschedule.repository.c> r3 = com.tplink.tpm5.component.more.rebootschedule.repository.c.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r1.a(r2, r3)
            com.tplink.tpm5.component.more.rebootschedule.repository.c r2 = (com.tplink.tpm5.component.more.rebootschedule.repository.c) r2
            io.reactivex.z r2 = r2.i()
            r0.add(r2)
        L_0x0084:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.h8()
            if (r2 == 0) goto L_0x009d
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.systemtime.repository.c> r3 = com.tplink.tpm5.component.more.systemtime.repository.c.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r1.a(r2, r3)
            com.tplink.tpm5.component.more.systemtime.repository.c r2 = (com.tplink.tpm5.component.more.systemtime.repository.c) r2
            io.reactivex.z r2 = r2.g()
            r0.add(r2)
        L_0x009d:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.e5()
            java.lang.Class<com.tplink.tpm5.component.more.wan.repository.s> r3 = com.tplink.tpm5.component.more.wan.repository.s.class
            if (r2 == 0) goto L_0x00b7
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r1.a(r2, r3)
            com.tplink.tpm5.component.more.wan.repository.s r2 = (com.tplink.tpm5.component.more.wan.repository.s) r2
            io.reactivex.z r2 = r2.M()
            r0.add(r2)
            goto L_0x00ce
        L_0x00b7:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.b9()
            if (r2 == 0) goto L_0x00ce
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r1.a(r2, r3)
            com.tplink.tpm5.component.more.wan.repository.s r2 = (com.tplink.tpm5.component.more.wan.repository.s) r2
            java.util.List r2 = r2.U()
            r0.addAll(r2)
        L_0x00ce:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.m6()
            if (r2 != 0) goto L_0x00e6
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.n6()
            if (r2 != 0) goto L_0x00e6
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.s1()
            if (r2 == 0) goto L_0x00fb
        L_0x00e6:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.report.tm.repository.d> r3 = com.tplink.tpm5.component.more.report.tm.repository.d.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r1 = r1.a(r2, r3)
            com.tplink.tpm5.component.more.report.tm.repository.d r1 = (com.tplink.tpm5.component.more.report.tm.repository.d) r1
            io.reactivex.a r1 = r1.j()
            io.reactivex.z r1 = r1.d1()
            r0.add(r1)
        L_0x00fb:
            r1 = 2
            io.reactivex.z r0 = io.reactivex.z.mergeDelayError(r0, (int) r1)
            r0.subscribe()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.viewmodel.n0.S():void");
    }

    public void T(boolean z10) {
        this.f64873h.v0(z10);
        if (z10) {
            this.f64876k.n(Boolean.valueOf(this.f64873h.e0() && I()));
        }
    }

    public void U(boolean z10) {
        this.f64872g.u5(z10);
    }

    public void V() {
        this.f64872g.v5();
    }

    public void W(boolean z10) {
        this.f64877l = z10;
        this.f60585c.G9();
    }

    public void X() {
        this.f64876k.n(Boolean.FALSE);
        this.f64873h.C0();
    }

    public void Y(MoreFunctionComponent moreFunctionComponent) {
        if (moreFunctionComponent.getTrackerLabel() != null) {
            sk.c.k().v(a.b.f59289j, "ActionEntry", moreFunctionComponent.getTrackerLabel(this.f60585c));
        }
    }

    public List<GenericDevice> o() {
        ArrayList arrayList = new ArrayList();
        GenericDevice genericDevice = null;
        for (GenericDevice next : this.f60585c.i()) {
            if (!this.f60585c.t3() || next.getDeviceId() == null || !next.getDeviceId().equals(this.f60585c.r0())) {
                arrayList.add(next);
            } else {
                genericDevice = next;
            }
        }
        Collections.sort(arrayList);
        if (genericDevice != null) {
            arrayList.add(0, genericDevice);
        }
        return arrayList;
    }

    public void p() {
        this.f64871f.O().subscribe();
    }

    public LiveData<Boolean> q() {
        return this.f64872g.Y4();
    }

    public LiveData<Boolean> r() {
        return this.f64872g.c5();
    }

    public String s() {
        return this.f60585c.B();
    }

    public LiveData<Boolean> t() {
        return this.f64875j;
    }

    public int u() {
        return this.f64872g.e5();
    }

    public LiveData<Boolean> v() {
        return this.f64874i;
    }

    public LiveData<List<MoreFunctionComponent>> w() {
        return r0.b(this.f60585c.w(), new m0(this));
    }

    public LiveData<Triple<List<Integer>, List<MoreFunctionComponent>, List<MoreFunctionComponent>>> x() {
        return r0.b(this.f60585c.w(), new k0(this));
    }

    public void y() {
        this.f64873h.Z().subscribeOn(b.d()).doOnNext(new f0(this)).subscribe();
    }

    public LiveData<Boolean> z() {
        return this.f64876k;
    }
}
