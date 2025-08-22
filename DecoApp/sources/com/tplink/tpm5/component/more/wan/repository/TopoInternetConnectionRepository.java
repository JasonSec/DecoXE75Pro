package com.tplink.tpm5.component.more.wan.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.tplink.apps.data.internet.wan.model.IPInfo;
import com.tplink.apps.data.internet.wan.model.IPTVInfo;
import com.tplink.apps.data.internet.wan.model.IPv4Info;
import com.tplink.apps.data.internet.wan.model.IPv4Lan;
import com.tplink.apps.data.internet.wan.model.IPv4Wan;
import com.tplink.apps.data.internet.wan.model.IPv6Info;
import com.tplink.apps.data.internet.wan.model.IPv6Lan;
import com.tplink.apps.data.internet.wan.model.IPv6Wan;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.MacClone;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.data.internet.wan.model.ServiceInfo;
import com.tplink.apps.data.internet.wan.model.UserInfo;
import com.tplink.apps.data.internet.wan.model.VlanInfo;
import com.tplink.apps.data.internet.wan.model.b;
import com.tplink.apps.data.internet.wan.model.d;
import com.tplink.apps.data.internet.wan.model.e;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.lan.repository.i;
import com.tplink.tpm5.component.more.wan.repository.bo.result.MultiWanInfoResult;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import gm.l;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v4.a;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b/\u00100J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\b\u0010\u0012\u001a\u00020\u0007H\u0016J\b\u0010\u0013\u001a\u00020\u0007H\u0016J\b\u0010\u0014\u001a\u00020\u0007H\u0016J\b\u0010\u0015\u001a\u00020\u0007H\u0016J\u0006\u0010\u0016\u001a\u00020\u0007R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R#\u0010 \u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR#\u0010%\u001a\n \u001c*\u0004\u0018\u00010!0!8BX\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$R#\u0010*\u001a\n \u001c*\u0004\u0018\u00010&0&8BX\u0002¢\u0006\f\n\u0004\b'\u0010\u001d\u001a\u0004\b(\u0010)R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030+8\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/tplink/tpm5/component/more/wan/repository/TopoInternetConnectionRepository;", "Lv4/a;", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/internet/wan/model/d;", "p", "Lcom/tplink/apps/data/internet/wan/model/IPv4Lan;", "K", "", "enable", "Lio/reactivex/a;", "i", "r", "Lkotlin/d1;", "L", "T", "E", "l", "u", "z", "P", "S", "q", "b", "Lcom/tplink/libtpnetwork/mesh/context/c;", "a", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/more/wan/repository/s;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "d0", "()Lcom/tplink/tpm5/component/more/wan/repository/s;", "mWanRepository", "Lcom/tplink/tpm5/component/more/workingmode/repository/j;", "c", "c0", "()Lcom/tplink/tpm5/component/more/workingmode/repository/j;", "mOperationModeRepository", "Lcom/tplink/tpm5/component/more/lan/repository/i;", "d", "b0", "()Lcom/tplink/tpm5/component/more/lan/repository/i;", "mLanRepository", "Landroidx/lifecycle/d0;", "e", "Landroidx/lifecycle/d0;", "mInternetLiveData", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public class TopoInternetConnectionRepository implements a {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c f70403a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f70404b = r.a(new TopoInternetConnectionRepository$mWanRepository$2(this));
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f70405c = r.a(new TopoInternetConnectionRepository$mOperationModeRepository$2(this));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f70406d = r.a(new TopoInternetConnectionRepository$mLanRepository$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final d0<d> f70407e;

    @Inject
    public TopoInternetConnectionRepository(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        this.f70403a = cVar;
        d0<d> d0Var = new d0<>();
        this.f70407e = d0Var;
        if (b()) {
            d0Var.r(d0().N(), new z(new l<MultiWanInfoResult, d1>(this) {
                final /* synthetic */ TopoInternetConnectionRepository this$0;

                {
                    this.this$0 = r1;
                }

                /* JADX WARNING: Code restructure failed: missing block: B:4:0x0009, code lost:
                    r1 = (r1 = r6.getWanInfo()).getIpv4Info();
                 */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final void a(com.tplink.tpm5.component.more.wan.repository.bo.result.MultiWanInfoResult r6) {
                    /*
                        r5 = this;
                        r0 = 0
                        if (r6 == 0) goto L_0x001a
                        com.tplink.tpm5.component.more.wan.repository.bo.MultiWanProfileBean r1 = r6.getWanInfo()
                        if (r1 == 0) goto L_0x001a
                        com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv4Result r1 = r1.getIpv4Info()
                        if (r1 == 0) goto L_0x001a
                        com.tplink.tpm5.component.more.wan.repository.TopoInternetConnectionRepository r2 = r5.this$0
                        com.tplink.libtpnetwork.mesh.context.c r2 = r2.f70403a
                        com.tplink.apps.data.internet.wan.model.b r1 = gj.a.d(r1, r2)
                        goto L_0x001b
                    L_0x001a:
                        r1 = r0
                    L_0x001b:
                        if (r6 == 0) goto L_0x0033
                        com.tplink.tpm5.component.more.wan.repository.bo.MultiWanProfileBean r6 = r6.getWanInfo()
                        if (r6 == 0) goto L_0x0033
                        com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv6Result r6 = r6.getIpv6Info()
                        if (r6 == 0) goto L_0x0033
                        com.tplink.tpm5.component.more.wan.repository.TopoInternetConnectionRepository r0 = r5.this$0
                        com.tplink.libtpnetwork.mesh.context.c r0 = r0.f70403a
                        com.tplink.apps.data.internet.wan.model.c r0 = gj.a.j(r6, r0)
                    L_0x0033:
                        r6 = 0
                        r2 = 1
                        if (r1 == 0) goto L_0x0077
                        com.tplink.tpm5.component.more.wan.repository.TopoInternetConnectionRepository r3 = r5.this$0
                        com.tplink.libtpnetwork.mesh.context.c r4 = r3.f70403a
                        boolean r4 = r4.W4()
                        r4 = r4 ^ r2
                        java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
                        r1.m(r4)
                        com.tplink.libtpnetwork.mesh.context.c r4 = r3.f70403a
                        boolean r4 = r4.X4()
                        if (r4 != 0) goto L_0x0060
                        com.tplink.libtpnetwork.mesh.context.c r4 = r3.f70403a
                        boolean r4 = r4.G()
                        if (r4 == 0) goto L_0x005e
                        goto L_0x0060
                    L_0x005e:
                        r4 = r6
                        goto L_0x0061
                    L_0x0060:
                        r4 = r2
                    L_0x0061:
                        java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
                        r1.o(r4)
                        com.tplink.libtpnetwork.mesh.context.c r3 = r3.f70403a
                        boolean r3 = r3.P()
                        java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                        r1.p(r3)
                    L_0x0077:
                        if (r0 == 0) goto L_0x00b6
                        com.tplink.tpm5.component.more.wan.repository.TopoInternetConnectionRepository r3 = r5.this$0
                        com.tplink.libtpnetwork.mesh.context.c r4 = r3.f70403a
                        boolean r4 = r4.Y4()
                        r4 = r4 ^ r2
                        java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
                        r0.o(r4)
                        com.tplink.libtpnetwork.mesh.context.c r4 = r3.f70403a
                        boolean r4 = r4.Z4()
                        if (r4 != 0) goto L_0x009f
                        com.tplink.libtpnetwork.mesh.context.c r4 = r3.f70403a
                        boolean r4 = r4.G()
                        if (r4 == 0) goto L_0x00a0
                    L_0x009f:
                        r6 = r2
                    L_0x00a0:
                        java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
                        r0.r(r6)
                        com.tplink.libtpnetwork.mesh.context.c r6 = r3.f70403a
                        boolean r6 = r6.P()
                        java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
                        r0.s(r6)
                    L_0x00b6:
                        com.tplink.tpm5.component.more.wan.repository.TopoInternetConnectionRepository r6 = r5.this$0
                        com.tplink.tpm5.component.more.lan.repository.i r6 = r6.b0()
                        io.reactivex.z r6 = r6.o()
                        r6.subscribe()
                        com.tplink.tpm5.component.more.wan.repository.TopoInternetConnectionRepository r6 = r5.this$0
                        androidx.lifecycle.d0 r6 = r6.f70407e
                        com.tplink.apps.data.internet.wan.model.d r2 = new com.tplink.apps.data.internet.wan.model.d
                        r2.<init>(r1, r0)
                        r6.n(r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.repository.TopoInternetConnectionRepository.AnonymousClass1.a(com.tplink.tpm5.component.more.wan.repository.bo.result.MultiWanInfoResult):void");
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((MultiWanInfoResult) obj);
                    return d1.f92397a;
                }
            }));
            d0Var.r(cVar.w(), new a0(new l<GenericNetwork, d1>(this) {
                final /* synthetic */ TopoInternetConnectionRepository this$0;

                {
                    this.this$0 = r1;
                }

                public final void a(@Nullable GenericNetwork genericNetwork) {
                    d dVar = (d) this.this$0.f70407e.f();
                    com.tplink.apps.data.internet.wan.model.c cVar = null;
                    b f10 = dVar != null ? dVar.f() : null;
                    d dVar2 = (d) this.this$0.f70407e.f();
                    if (dVar2 != null) {
                        cVar = dVar2.e();
                    }
                    d dVar3 = new d(f10, cVar);
                    this.this$0.b0().o().subscribe();
                    b f11 = dVar3.f();
                    if (f11 != null) {
                        f11.o(Boolean.valueOf(this.this$0.f70403a.G()));
                    }
                    com.tplink.apps.data.internet.wan.model.c e10 = dVar3.e();
                    if (e10 != null) {
                        e10.r(Boolean.valueOf(this.this$0.f70403a.G()));
                    }
                    this.this$0.f70407e.n(dVar3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((GenericNetwork) obj);
                    return d1.f92397a;
                }
            }));
        }
    }

    /* access modifiers changed from: private */
    public static final void W(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void X(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final i b0() {
        return (i) this.f70406d.getValue();
    }

    private final j c0() {
        return (j) this.f70405c.getValue();
    }

    private final s d0() {
        return (s) this.f70404b.getValue();
    }

    public boolean E() {
        return c0().v();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000f, code lost:
        r1 = r1.getLanIPBean();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.tplink.apps.data.internet.wan.model.IPv4Lan K() {
        /*
            r13 = this;
            com.tplink.apps.data.internet.wan.model.IPv4Lan r0 = new com.tplink.apps.data.internet.wan.model.IPv4Lan
            com.tplink.apps.data.internet.wan.model.IPInfo r11 = new com.tplink.apps.data.internet.wan.model.IPInfo
            com.tplink.tpm5.component.more.lan.repository.i r1 = r13.b0()
            com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult r1 = r1.p()
            r2 = 0
            if (r1 == 0) goto L_0x001b
            com.tplink.tpm5.component.more.lan.repository.bo.LanIPBean r1 = r1.getLanIPBean()
            if (r1 == 0) goto L_0x001b
            java.lang.String r1 = r1.getIp()
            r3 = r1
            goto L_0x001c
        L_0x001b:
            r3 = r2
        L_0x001c:
            com.tplink.tpm5.component.more.lan.repository.i r1 = r13.b0()
            com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult r1 = r1.p()
            if (r1 == 0) goto L_0x0032
            com.tplink.tpm5.component.more.lan.repository.bo.LanIPBean r1 = r1.getLanIPBean()
            if (r1 == 0) goto L_0x0032
            java.lang.String r1 = r1.getMask()
            r4 = r1
            goto L_0x0033
        L_0x0032:
            r4 = r2
        L_0x0033:
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 124(0x7c, float:1.74E-43)
            r12 = 0
            r1 = r11
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0.<init>(r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.repository.TopoInternetConnectionRepository.K():com.tplink.apps.data.internet.wan.model.IPv4Lan");
    }

    public void L() {
        d0().M().subscribe();
    }

    public boolean P() {
        return c0().y();
    }

    public boolean S() {
        return this.f70403a.a9();
    }

    public void T() {
    }

    public final boolean b() {
        return this.f70403a.e5();
    }

    @NotNull
    public io.reactivex.a i(boolean z10) {
        io.reactivex.a w10;
        String str;
        InternetMultiWanProfile n10;
        IPv4Info ipv4Info;
        if (b()) {
            MultiWanInfoResult S = d0().S();
            e p10 = S != null ? gj.a.p(S) : null;
            if (((p10 == null || (n10 = p10.n()) == null || (ipv4Info = n10.getIpv4Info()) == null) ? null : ipv4Info.getWanInfo()) == null) {
                w10 = io.reactivex.a.T(new Throwable("setIPv4PingEnable: Empty SourceBean"));
                str = "error(Throwable(\"setIPv4…able: Empty SourceBean\"))";
            } else {
                InternetMultiWanProfile n11 = p10.n();
                f0.m(n11);
                IPv4Info ipv4Info2 = n11.getIpv4Info();
                f0.m(ipv4Info2);
                IPv4Wan wanInfo = ipv4Info2.getWanInfo();
                f0.m(wanInfo);
                wanInfo.setEnablePing(Boolean.valueOf(z10));
                InternetMultiWanProfile n12 = p10.n();
                f0.m(n12);
                ProfileInfo profileInfo = n12.getProfileInfo();
                f0.m(profileInfo);
                InternetMultiWanProfile internetMultiWanProfile = new InternetMultiWanProfile(new ProfileInfo(profileInfo.getProfileId(), (String) null, (String) null, (String) null, 14, (u) null), (VlanInfo) null, (MacClone) null, (IPv4Info) null, (IPv6Info) null, (IPTVInfo) null, 62, (u) null);
                internetMultiWanProfile.setIpv4Info(new IPv4Info(wanInfo, (IPv4Lan) null, 2, (u) null));
                w10 = d0().t0(gj.a.r(internetMultiWanProfile));
                str = "mWanRepository.modifyInt…netMultiWanProfileBean())";
            }
        } else {
            w10 = io.reactivex.a.w();
            str = "complete()";
        }
        f0.o(w10, str);
        return w10;
    }

    public boolean l() {
        return c0().z();
    }

    @NotNull
    public LiveData<d> p() {
        return this.f70407e;
    }

    public boolean q() {
        return this.f70403a.H3();
    }

    @NotNull
    public io.reactivex.a r(boolean z10) {
        io.reactivex.a w10;
        String str;
        Boolean bool;
        InternetMultiWanProfile n10;
        if (b()) {
            MultiWanInfoResult S = d0().S();
            IPv6Wan iPv6Wan = null;
            e p10 = S != null ? gj.a.p(S) : null;
            if (z10) {
                IPv6Info ipv6Info = (p10 == null || (n10 = p10.n()) == null) ? null : n10.getIpv6Info();
                if (ipv6Info != null) {
                    iPv6Wan = ipv6Info.getWanInfo();
                }
                if (iPv6Wan != null) {
                    iPv6Wan = new IPv6Wan((String) null, (IPInfo) null, (String) null, (Boolean) null, (Boolean) null, (UserInfo) null, (Boolean) null, (ServiceInfo) null, 255, (u) null);
                    IPv6Wan wanInfo = ipv6Info.getWanInfo();
                    f0.m(wanInfo);
                    iPv6Wan.setWanConnectType(wanInfo.getWanConnectType());
                    IPv6Wan wanInfo2 = ipv6Info.getWanInfo();
                    f0.m(wanInfo2);
                    iPv6Wan.setAddressType(wanInfo2.getAddressType());
                    IPv6Wan wanInfo3 = ipv6Info.getWanInfo();
                    f0.m(wanInfo3);
                    bool = wanInfo3.isEnableAutoDNS();
                } else {
                    iPv6Wan = new IPv6Wan((String) null, (IPInfo) null, (String) null, (Boolean) null, (Boolean) null, (UserInfo) null, (Boolean) null, (ServiceInfo) null, 255, (u) null);
                    iPv6Wan.setWanConnectType("dynamic_ipv6");
                    iPv6Wan.setAddressType("stateful");
                    bool = Boolean.TRUE;
                }
                iPv6Wan.setEnableAutoDNS(bool);
            }
            f0.m(p10);
            InternetMultiWanProfile n11 = p10.n();
            f0.m(n11);
            ProfileInfo profileInfo = n11.getProfileInfo();
            f0.m(profileInfo);
            InternetMultiWanProfile internetMultiWanProfile = new InternetMultiWanProfile(new ProfileInfo(profileInfo.getProfileId(), (String) null, (String) null, (String) null, 14, (u) null), (VlanInfo) null, (MacClone) null, (IPv4Info) null, (IPv6Info) null, (IPTVInfo) null, 62, (u) null);
            internetMultiWanProfile.setIpv6Info(new IPv6Info(Boolean.valueOf(z10), iPv6Wan, (IPv6Lan) null, 4, (u) null));
            w10 = d0().t0(gj.a.r(internetMultiWanProfile));
            str = "mWanRepository.modifyInt…netMultiWanProfileBean())";
        } else {
            w10 = io.reactivex.a.w();
            str = "complete()";
        }
        f0.o(w10, str);
        return w10;
    }

    public boolean u() {
        return this.f70403a.d5();
    }

    public boolean z() {
        return this.f70403a.M4();
    }
}
