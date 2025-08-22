package com.tplink.tpm5.component.more.scaffold.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.g0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationComponentBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean;
import com.tplink.tpm5.component.more.backhaul.repository.bo.BackhaulOptimizationBean;
import com.tplink.tpm5.component.more.backhaul.repository.bo.DedicatedBackhaulBean;
import com.tplink.tpm5.component.more.bandwidthenhance.repository.bo.BandwidthEnhanceBean;
import com.tplink.tpm5.component.more.beamforming.repository.bo.BeamformingBean;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean;
import com.tplink.tpm5.component.more.ddns.repopsitory.f;
import com.tplink.tpm5.component.more.dmz.repository.bo.DMZSetting;
import com.tplink.tpm5.component.more.doh.repository.bo.DohSettingBean;
import com.tplink.tpm5.component.more.easymesh.repository.bo.EasyMeshInfoBean;
import com.tplink.tpm5.component.more.firewall.repository.bo.FirewallBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshInfoBean;
import com.tplink.tpm5.component.more.iptv.repository.bo.IPTVBean;
import com.tplink.tpm5.component.more.macclone.repository.bo.MacCloneBean;
import com.tplink.tpm5.component.more.ofdma.repository.bo.OfdmaBean;
import com.tplink.tpm5.component.more.preamblepuncturing.repository.bo.PreamblePuncturingBean;
import com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean;
import com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent;
import com.tplink.tpm5.component.more.smartantenna.repository.bo.CoverageTypeBean;
import com.tplink.tpm5.component.more.smartdhcp.repository.bo.SmartDHCPBean;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbServerInfoBean;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbSettingBean;
import com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineListResult;
import com.tplink.tpm5.component.more.usb.repository.bo.result.UsbDeviceListResult;
import com.tplink.tpm5.component.more.usb.repository.o;
import com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean;
import com.tplink.tpm5.component.more.vlan.repository.bo.results.IPTVMultiWanInfoResult;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.WorkingModeBean;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public class e0 extends h {
    private final g0<k<Boolean>> A;
    private final g0<k<BeamformingBean>> B;
    private final g0<k<OfdmaBean>> C;
    private final g0<k<CoverageTypeBean>> D;
    private final g0<k<WorkingModeBean>> E;
    private final g0<k<BackhaulOptimizationBean>> F;

    /* renamed from: e  reason: collision with root package name */
    private final f f64830e;

    /* renamed from: f  reason: collision with root package name */
    private final j f64831f;

    /* renamed from: g  reason: collision with root package name */
    private final o f64832g;

    /* renamed from: h  reason: collision with root package name */
    private com.tplink.tpm5.component.more.afc.repository.h f64833h;

    /* renamed from: i  reason: collision with root package name */
    private final Map<MoreFunctionComponent, AdvancedSettingItemBean> f64834i = new HashMap();

    /* renamed from: j  reason: collision with root package name */
    private final d0<List<AdvancedSettingItemBean>> f64835j;

    /* renamed from: k  reason: collision with root package name */
    private final g0<k<VlanBean>> f64836k;

    /* renamed from: l  reason: collision with root package name */
    private final g0<k<DedicatedBackhaulBean>> f64837l;

    /* renamed from: m  reason: collision with root package name */
    private final g0<k<PreamblePuncturingBean>> f64838m;

    /* renamed from: n  reason: collision with root package name */
    private final g0<k<IPTVBean>> f64839n;

    /* renamed from: o  reason: collision with root package name */
    private final g0<k<MacCloneBean>> f64840o;

    /* renamed from: p  reason: collision with root package name */
    private final g0<k<BandwidthEnhanceBean>> f64841p;

    /* renamed from: q  reason: collision with root package name */
    private final g0<k<DDNSSettingBean>> f64842q;

    /* renamed from: r  reason: collision with root package name */
    private final g0<k<DMZSetting>> f64843r;

    /* renamed from: s  reason: collision with root package name */
    private final g0<IPTVMultiWanInfoResult> f64844s;

    /* renamed from: t  reason: collision with root package name */
    private final g0<k<DohSettingBean>> f64845t;

    /* renamed from: u  reason: collision with root package name */
    private final g0<k<WirelessInfoBean>> f64846u;

    /* renamed from: v  reason: collision with root package name */
    private final g0<k<FirewallBean>> f64847v;

    /* renamed from: w  reason: collision with root package name */
    private final g0<HybridMeshInfoBean> f64848w;

    /* renamed from: x  reason: collision with root package name */
    private final g0<k<SmartDHCPBean>> f64849x;

    /* renamed from: y  reason: collision with root package name */
    private final g0<k<EasyMeshInfoBean>> f64850y;

    /* renamed from: z  reason: collision with root package name */
    private final g0<AfcSettingBean> f64851z;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f64852a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.tplink.tpm5.component.more.firewall.repository.bo.FirewallBean$EnumFirewallStatusType[] r0 = com.tplink.tpm5.component.more.firewall.repository.bo.FirewallBean.EnumFirewallStatusType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f64852a = r0
                com.tplink.tpm5.component.more.firewall.repository.bo.FirewallBean$EnumFirewallStatusType r1 = com.tplink.tpm5.component.more.firewall.repository.bo.FirewallBean.EnumFirewallStatusType.LIMITED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f64852a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.more.firewall.repository.bo.FirewallBean$EnumFirewallStatusType r1 = com.tplink.tpm5.component.more.firewall.repository.bo.FirewallBean.EnumFirewallStatusType.DISABLE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.viewmodel.e0.a.<clinit>():void");
        }
    }

    public e0(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<List<AdvancedSettingItemBean>> d0Var = new d0<>();
        this.f64835j = d0Var;
        this.f64836k = new l(this);
        this.f64837l = new d(this);
        this.f64838m = new h(this);
        this.f64839n = new i(this);
        this.f64840o = new j(this);
        this.f64841p = new k(this);
        this.f64842q = new m(this);
        this.f64843r = new n(this);
        this.f64844s = new o(this);
        this.f64845t = new p(this);
        this.f64846u = new w(this);
        this.f64847v = new x(this);
        this.f64848w = new y(this);
        this.f64849x = new z(this);
        this.f64850y = new a0(this);
        this.f64851z = new b0(this);
        this.A = new c0(this);
        this.B = new d0(this);
        this.C = new b(this);
        this.D = new c(this);
        this.E = new e(this);
        this.F = new f(this);
        this.f64830e = (f) t.a(this.f60585c, f.class);
        this.f64831f = (j) t.a(this.f60585c, j.class);
        this.f64832g = (o) t.a(this.f60585c, o.class);
        this.f64833h = (com.tplink.tpm5.component.more.afc.repository.h) t.a(this.f60585c, com.tplink.tpm5.component.more.afc.repository.h.class);
        d0Var.r(this.f60585c.w(), new g(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A0(k kVar) {
        if (this.f60585c.y6()) {
            X(kVar);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B0(k kVar) {
        if (this.f60585c.M7()) {
            Z(kVar);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C0(k kVar) {
        if (this.f60585c.D6()) {
            c0(kVar);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D0(k kVar) {
        if (this.f60585c.x1()) {
            I(kVar);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E0(k kVar) {
        if (this.f60585c.I8()) {
            b0(kVar == null ? null : (VlanBean) kVar.c());
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F0(k kVar) {
        if (this.f60585c.K2()) {
            O(kVar);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    private void G(AfcSettingBean afcSettingBean) {
        int i10 = (afcSettingBean == null || !afcSettingBean.isEnable()) ? R.string.common_off : R.string.common_on;
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
        MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.AFC;
        map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.CONTROL, moreFunctionComponent, i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G0(k kVar) {
        if (this.f60585c.b7()) {
            Y(kVar);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    private void H(k<WirelessInfoBean> kVar) {
        WirelessBandBean bandOn2G4 = (kVar == null || kVar.c() == null) ? null : kVar.c().getBandOn2G4();
        int i10 = (bandOn2G4 == null || bandOn2G4.getAmazonFFS() == null || !bandOn2G4.getAmazonFFS().isEnable()) ? R.string.common_disabled : R.string.common_enabled;
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
        MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.AMAZON_FFS;
        map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.IP, moreFunctionComponent, i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H0(UsbDeviceListResult usbDeviceListResult) throws Exception {
        O0();
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0061  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void I(com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.backhaul.repository.bo.BackhaulOptimizationBean> r5) {
        /*
            r4 = this;
            java.lang.String r0 = "wireless_link_up"
            if (r5 == 0) goto L_0x0015
            java.lang.Object r1 = r5.c()
            if (r1 == 0) goto L_0x0015
            java.lang.Object r5 = r5.c()
            com.tplink.tpm5.component.more.backhaul.repository.bo.BackhaulOptimizationBean r5 = (com.tplink.tpm5.component.more.backhaul.repository.bo.BackhaulOptimizationBean) r5
            java.lang.String r5 = r5.getMode()
            goto L_0x0016
        L_0x0015:
            r5 = r0
        L_0x0016:
            int r1 = r5.hashCode()
            r2 = 3005871(0x2dddaf, float:4.212122E-39)
            r3 = 1
            if (r1 == r2) goto L_0x003d
            r2 = 1346877791(0x5047b95f, float:1.34032579E10)
            if (r1 == r2) goto L_0x0035
            r0 = 1563897446(0x5d372e66, float:8.2497498E17)
            if (r1 == r0) goto L_0x002b
            goto L_0x0047
        L_0x002b:
            java.lang.String r0 = "wireless_link_down"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0047
            r5 = r3
            goto L_0x0048
        L_0x0035:
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0047
            r5 = 0
            goto L_0x0048
        L_0x003d:
            java.lang.String r0 = "auto"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0047
            r5 = 2
            goto L_0x0048
        L_0x0047:
            r5 = -1
        L_0x0048:
            r0 = 2131952271(0x7f13028f, float:1.954098E38)
            if (r5 == 0) goto L_0x0055
            if (r5 == r3) goto L_0x0053
            r5 = 2131953267(0x7f130673, float:1.9543E38)
            goto L_0x0058
        L_0x0053:
            r5 = r0
            goto L_0x0058
        L_0x0055:
            r5 = 2131952276(0x7f130294, float:1.954099E38)
        L_0x0058:
            com.tplink.libtpnetwork.mesh.context.c r1 = r4.f60585c
            boolean r1 = r1.M2()
            if (r1 == 0) goto L_0x0061
            goto L_0x0062
        L_0x0061:
            r0 = r5
        L_0x0062:
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r5 = r4.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.BACKHAUL_OPTIMIZATION
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r2 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r3 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.LAN
            r2.<init>(r3, r1, r0)
            r5.put(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.viewmodel.e0.I(com.tplink.apps.extensions.resource.k):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I0(UsbSettingBean usbSettingBean) throws Exception {
        O0();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void J(com.tplink.tpm5.component.more.workingmode.repository.bo.WorkingModeBean r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L_0x00a0
            com.tplink.libtpnetwork.mesh.context.c r0 = r6.f60585c
            boolean r0 = r0.B6()
            if (r0 != 0) goto L_0x000c
            goto L_0x00a0
        L_0x000c:
            boolean r0 = r6.h0()
            if (r0 == 0) goto L_0x0013
            return
        L_0x0013:
            java.util.List r0 = r7.getBackupList()
            java.util.Iterator r0 = r0.iterator()
        L_0x001b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00a0
            java.lang.Object r1 = r0.next()
            com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean r1 = (com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean) r1
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r2 = r7.getMode()
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r3 = r1.getMode()
            if (r2 == r3) goto L_0x0032
            goto L_0x001b
        L_0x0032:
            boolean r2 = r1.isEnable()
            if (r2 == 0) goto L_0x003c
            r2 = 2131953091(0x7f1305c3, float:1.9542643E38)
            goto L_0x003f
        L_0x003c:
            r2 = 2131953077(0x7f1305b5, float:1.9542615E38)
        L_0x003f:
            java.lang.String r3 = r1.getType()
            r3.hashCode()
            int r4 = r3.hashCode()
            r5 = -1
            switch(r4) {
                case 107485: goto L_0x0065;
                case 624328591: goto L_0x005a;
                case 1951085147: goto L_0x004f;
                default: goto L_0x004e;
            }
        L_0x004e:
            goto L_0x006f
        L_0x004f:
            java.lang.String r4 = "dsl_lte"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0058
            goto L_0x006f
        L_0x0058:
            r5 = 2
            goto L_0x006f
        L_0x005a:
            java.lang.String r4 = "mobile_5g"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0063
            goto L_0x006f
        L_0x0063:
            r5 = 1
            goto L_0x006f
        L_0x0065:
            java.lang.String r4 = "lte"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x006e
            goto L_0x006f
        L_0x006e:
            r5 = 0
        L_0x006f:
            switch(r5) {
                case 0: goto L_0x0094;
                case 1: goto L_0x0085;
                case 2: goto L_0x0073;
                default: goto L_0x0072;
            }
        L_0x0072:
            goto L_0x001b
        L_0x0073:
            boolean r1 = r6.g0(r1)
            if (r1 == 0) goto L_0x001b
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r1 = r6.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r3 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.BACKUP_DSL_LTE
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r4 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r5 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.IP
            r4.<init>(r5, r3, r2)
            goto L_0x0090
        L_0x0085:
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r1 = r6.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r3 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.BACKUP_NR
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r4 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r5 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.IP
            r4.<init>(r5, r3, r2)
        L_0x0090:
            r1.put(r3, r4)
            goto L_0x001b
        L_0x0094:
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r1 = r6.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r3 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.BACKUP_LTE
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r4 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r5 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.IP
            r4.<init>(r5, r3, r2)
            goto L_0x0090
        L_0x00a0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.viewmodel.e0.J(com.tplink.tpm5.component.more.workingmode.repository.bo.WorkingModeBean):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J0(TimeMachineListResult timeMachineListResult) throws Exception {
        O0();
    }

    private void K(k<BandwidthEnhanceBean> kVar) {
        int i10 = (kVar == null || kVar.c() == null || !kVar.c().isEnableHt160()) ? R.string.common_disabled : R.string.common_enabled;
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
        MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.BANDWIDTH_ENHANCE;
        map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.LAN, moreFunctionComponent, i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K0(UsbDeviceListResult usbDeviceListResult) throws Exception {
        O0();
    }

    private void L(k<BeamformingBean> kVar) {
        int i10 = (kVar == null || kVar.c() == null || kVar.c().isEnable()) ? R.string.common_enabled : R.string.common_disabled;
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
        MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.BEAMFORMING;
        map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.CONTROL, moreFunctionComponent, i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L0(UsbServerInfoBean usbServerInfoBean) throws Exception {
        O0();
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0067  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void M(com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean> r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto L_0x000a
            java.lang.Object r7 = r7.c()
            com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean r7 = (com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean) r7
            goto L_0x000b
        L_0x000a:
            r7 = r0
        L_0x000b:
            if (r7 == 0) goto L_0x001f
            boolean r1 = r7.isDdnsEnable()
            if (r1 == 0) goto L_0x001f
            boolean r0 = r7.isApChanged()
            com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSInfoBean r7 = r7.getDDNSInfo()
            r5 = r0
            r0 = r7
            r7 = r5
            goto L_0x0020
        L_0x001f:
            r7 = 0
        L_0x0020:
            r1 = -1
            if (r0 == 0) goto L_0x0059
            boolean r2 = r0.isDdnsStatus()
            if (r2 == 0) goto L_0x0059
            java.lang.String r2 = r0.getConnectionStatus()
            if (r2 == 0) goto L_0x003f
            java.lang.String r2 = "connecting"
            java.lang.String r3 = r0.getConnectionStatus()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x003f
            r7 = 2131953503(0x7f13075f, float:1.9543479E38)
            goto L_0x005c
        L_0x003f:
            java.lang.String r2 = r0.getConnectionStatus()
            if (r2 == 0) goto L_0x0055
            java.lang.String r2 = "fail"
            java.lang.String r3 = r0.getConnectionStatus()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0055
            r7 = 2131953063(0x7f1305a7, float:1.9542586E38)
            goto L_0x005c
        L_0x0055:
            if (r7 != 0) goto L_0x0059
            r7 = r1
            goto L_0x005c
        L_0x0059:
            r7 = 2131953077(0x7f1305b5, float:1.9542615E38)
        L_0x005c:
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r2 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r3 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.IP
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r4 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.DDNS
            r2.<init>(r3, r4, r7)
            if (r7 != r1) goto L_0x006e
            java.lang.String r7 = r0.getDomainName()
            r2.j(r7)
        L_0x006e:
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r7 = r6.f64834i
            r7.put(r4, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.viewmodel.e0.M(com.tplink.apps.extensions.resource.k):void");
    }

    private void N(k<DMZSetting> kVar) {
        int i10 = (kVar == null || kVar.c() == null || !kVar.c().isEnable()) ? R.string.common_disabled : R.string.common_enabled;
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
        MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.DMZ;
        map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.IP, moreFunctionComponent, i10));
    }

    /* access modifiers changed from: private */
    public void N0(WorkingModeBean workingModeBean) {
        if (workingModeBean == null) {
            return;
        }
        if (workingModeBean.getBackupList() != null || this.f60585c.B6()) {
            BackupBean backupBean = null;
            for (BackupBean next : workingModeBean.getBackupList()) {
                if (workingModeBean.getMode() == next.getMode() && (BackupBean.BackupType.MOBILE_5G.equals(next.getType()) || "lte".equals(next.getType()))) {
                    backupBean = next;
                }
            }
            if (backupBean != null && backupBean.isEnable() && backupBean.getBackupComponentSet().contains(EnumComponent.FIXED_WAN_PORT)) {
                p.t().h0(this.f60585c.z(), backupBean.getFixedWanPort() != null && backupBean.getFixedWanPort().intValue() >= 0, this.f60585c.r());
            }
        }
    }

    private void O(k<DedicatedBackhaulBean> kVar) {
        int i10;
        if (!(kVar == null || kVar.c() == null)) {
            Boolean bool = Boolean.TRUE;
            if (bool.equals(kVar.c().getEnable5g2()) || bool.equals(kVar.c().getEnable6g())) {
                i10 = R.string.common_enabled;
                Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
                MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.DEDICATED_BACKHAUL;
                map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.LAN, moreFunctionComponent, i10));
            }
        }
        i10 = R.string.common_disabled;
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map2 = this.f64834i;
        MoreFunctionComponent moreFunctionComponent2 = MoreFunctionComponent.DEDICATED_BACKHAUL;
        map2.put(moreFunctionComponent2, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.LAN, moreFunctionComponent2, i10));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineListResult} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: com.tplink.tpm5.component.more.usb.repository.bo.UsbServerInfoBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineListResult} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: com.tplink.tpm5.component.more.usb.repository.bo.UsbServerInfoBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineListResult} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: com.tplink.tpm5.component.more.usb.repository.bo.UsbServerInfoBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v53, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineListResult} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineListResult} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineListResult} */
    /* JADX WARNING: type inference failed for: r1v3, types: [com.tplink.tpm5.component.more.usb.repository.bo.UsbServerInfoBean] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void O0() {
        /*
            r9 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r9.f60585c
            boolean r0 = r0.C8()
            r1 = 0
            if (r0 == 0) goto L_0x00bf
            com.tplink.libtpnetwork.mesh.context.c r0 = r9.f60585c
            boolean r0 = r0.j7()
            if (r0 == 0) goto L_0x00bf
            com.tplink.tpm5.component.more.usb.repository.o r0 = r9.f64832g
            androidx.lifecycle.LiveData r0 = r0.y()
            java.lang.Object r0 = r0.f()
            if (r0 == 0) goto L_0x0043
            com.tplink.tpm5.component.more.usb.repository.o r0 = r9.f64832g
            androidx.lifecycle.LiveData r0 = r0.y()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            java.lang.Object r0 = r0.c()
            if (r0 == 0) goto L_0x0043
            com.tplink.tpm5.component.more.usb.repository.o r0 = r9.f64832g
            androidx.lifecycle.LiveData r0 = r0.y()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            java.lang.Object r0 = r0.c()
            com.tplink.tpm5.component.more.usb.repository.bo.result.UsbDeviceListResult r0 = (com.tplink.tpm5.component.more.usb.repository.bo.result.UsbDeviceListResult) r0
            r5 = r0
            goto L_0x0044
        L_0x0043:
            r5 = r1
        L_0x0044:
            com.tplink.tpm5.component.more.usb.repository.o r0 = r9.f64832g
            androidx.lifecycle.LiveData r0 = r0.B()
            java.lang.Object r0 = r0.f()
            if (r0 == 0) goto L_0x0076
            com.tplink.tpm5.component.more.usb.repository.o r0 = r9.f64832g
            androidx.lifecycle.LiveData r0 = r0.B()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            java.lang.Object r0 = r0.c()
            if (r0 == 0) goto L_0x0076
            com.tplink.tpm5.component.more.usb.repository.o r0 = r9.f64832g
            androidx.lifecycle.LiveData r0 = r0.B()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            java.lang.Object r0 = r0.c()
            com.tplink.tpm5.component.more.usb.repository.bo.UsbSettingBean r0 = (com.tplink.tpm5.component.more.usb.repository.bo.UsbSettingBean) r0
            r7 = r0
            goto L_0x0077
        L_0x0076:
            r7 = r1
        L_0x0077:
            com.tplink.tpm5.component.more.usb.repository.o r0 = r9.f64832g
            androidx.lifecycle.LiveData r0 = r0.u()
            java.lang.Object r0 = r0.f()
            if (r0 == 0) goto L_0x00a8
            com.tplink.tpm5.component.more.usb.repository.o r0 = r9.f64832g
            androidx.lifecycle.LiveData r0 = r0.u()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            java.lang.Object r0 = r0.c()
            if (r0 == 0) goto L_0x00a8
            com.tplink.tpm5.component.more.usb.repository.o r0 = r9.f64832g
            androidx.lifecycle.LiveData r0 = r0.u()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            java.lang.Object r0 = r0.c()
            r1 = r0
            com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineListResult r1 = (com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineListResult) r1
        L_0x00a8:
            r8 = r1
            if (r5 == 0) goto L_0x00be
            if (r7 == 0) goto L_0x00be
            if (r8 != 0) goto L_0x00b0
            goto L_0x00be
        L_0x00b0:
            com.tplink.tpm5.component.analysis.p r2 = com.tplink.tpm5.component.analysis.p.t()
            com.tplink.libtpnetwork.mesh.context.c r0 = r9.f60585c
            java.lang.String r3 = r0.z()
            r4 = 1
            r6 = 0
            goto L_0x013e
        L_0x00be:
            return
        L_0x00bf:
            com.tplink.libtpnetwork.mesh.context.c r0 = r9.f60585c
            boolean r0 = r0.E8()
            if (r0 == 0) goto L_0x0142
            com.tplink.tpm5.component.more.usb.repository.o r0 = r9.f64832g
            androidx.lifecycle.LiveData r0 = r0.y()
            java.lang.Object r0 = r0.f()
            if (r0 == 0) goto L_0x00f9
            com.tplink.tpm5.component.more.usb.repository.o r0 = r9.f64832g
            androidx.lifecycle.LiveData r0 = r0.y()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            java.lang.Object r0 = r0.c()
            if (r0 == 0) goto L_0x00f9
            com.tplink.tpm5.component.more.usb.repository.o r0 = r9.f64832g
            androidx.lifecycle.LiveData r0 = r0.y()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            java.lang.Object r0 = r0.c()
            com.tplink.tpm5.component.more.usb.repository.bo.result.UsbDeviceListResult r0 = (com.tplink.tpm5.component.more.usb.repository.bo.result.UsbDeviceListResult) r0
            r5 = r0
            goto L_0x00fa
        L_0x00f9:
            r5 = r1
        L_0x00fa:
            com.tplink.tpm5.component.more.usb.repository.o r0 = r9.f64832g
            androidx.lifecycle.LiveData r0 = r0.t()
            java.lang.Object r0 = r0.f()
            if (r0 == 0) goto L_0x012b
            com.tplink.tpm5.component.more.usb.repository.o r0 = r9.f64832g
            androidx.lifecycle.LiveData r0 = r0.t()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            java.lang.Object r0 = r0.c()
            if (r0 == 0) goto L_0x012b
            com.tplink.tpm5.component.more.usb.repository.o r0 = r9.f64832g
            androidx.lifecycle.LiveData r0 = r0.t()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            java.lang.Object r0 = r0.c()
            r1 = r0
            com.tplink.tpm5.component.more.usb.repository.bo.UsbServerInfoBean r1 = (com.tplink.tpm5.component.more.usb.repository.bo.UsbServerInfoBean) r1
        L_0x012b:
            r6 = r1
            if (r5 == 0) goto L_0x0142
            if (r6 != 0) goto L_0x0131
            goto L_0x0142
        L_0x0131:
            com.tplink.tpm5.component.analysis.p r2 = com.tplink.tpm5.component.analysis.p.t()
            com.tplink.libtpnetwork.mesh.context.c r0 = r9.f60585c
            java.lang.String r3 = r0.z()
            r4 = 0
            r7 = 0
            r8 = 0
        L_0x013e:
            r2.o1(r3, r4, r5, r6, r7, r8)
        L_0x0142:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.viewmodel.e0.O0():void");
    }

    private void P(k<DohSettingBean> kVar) {
        int i10 = (kVar == null || kVar.c() == null || !kVar.c().isEnable()) ? R.string.common_disabled : R.string.common_enabled;
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
        MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.DOH_DOT;
        map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.IP, moreFunctionComponent, i10));
    }

    private void Q(k<EasyMeshInfoBean> kVar) {
        int i10 = (kVar == null || kVar.c() == null || !kVar.c().isEnable()) ? R.string.common_disabled : R.string.common_enabled;
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
        MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.EASY_MESH;
        map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.CONTROL, moreFunctionComponent, i10));
    }

    private void R(Boolean bool) {
        int i10 = (bool == null || !bool.booleanValue()) ? R.string.common_disabled : R.string.common_enabled;
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
        MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.FAST_ROAMING;
        map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.CONTROL, moreFunctionComponent, i10));
    }

    private void S(k<FirewallBean> kVar) {
        FirewallBean c10 = kVar != null ? kVar.c() : null;
        int i10 = R.string.common_enabled;
        if (c10 != null) {
            int i11 = a.f64852a[c10.getStatus().ordinal()];
            if (i11 == 1) {
                i10 = R.string.common_limited;
            } else if (i11 == 2) {
                i10 = R.string.common_disabled;
            }
        }
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
        MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.FIREWALL;
        map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.IP, moreFunctionComponent, i10));
    }

    private void T(HybridMeshInfoBean hybridMeshInfoBean) {
        int i10 = (hybridMeshInfoBean == null || !hybridMeshInfoBean.getEnable().booleanValue()) ? R.string.common_disabled : R.string.common_enabled;
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
        MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.HYBRID_MESH;
        map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.IP, moreFunctionComponent, i10));
    }

    private void U(k<IPTVBean> kVar) {
        int i10 = (kVar == null || kVar.c() == null || !kVar.c().isEnable()) ? R.string.common_disabled : R.string.common_enabled;
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
        MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.IPTV;
        map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.IP, moreFunctionComponent, i10));
    }

    private void V(IPTVMultiWanInfoResult iPTVMultiWanInfoResult) {
        int i10 = (iPTVMultiWanInfoResult == null || !iPTVMultiWanInfoResult.isEnable()) ? R.string.common_disabled : R.string.common_enabled;
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
        MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.IPTV_MULTIWAN;
        map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.IP, moreFunctionComponent, i10));
    }

    private void W(k<MacCloneBean> kVar) {
        int i10 = (kVar == null || kVar.c() == null || !kVar.c().isEnable()) ? R.string.common_disabled : R.string.common_enabled;
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
        MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.MAC_CLONE;
        map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.IP, moreFunctionComponent, i10));
    }

    private void X(k<OfdmaBean> kVar) {
        int i10 = (kVar == null || kVar.c() == null || kVar.c().isEnable()) ? R.string.common_enabled : R.string.common_disabled;
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
        MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.OFDMA;
        map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.CONTROL, moreFunctionComponent, i10));
    }

    private void Y(k<PreamblePuncturingBean> kVar) {
        int i10 = (kVar == null || kVar.c() == null || !kVar.c().isEnable()) ? R.string.common_disabled : R.string.common_enabled;
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
        MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.PREAMBLE_PUNCTURING;
        map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.LAN, moreFunctionComponent, i10));
    }

    private void Z(k<CoverageTypeBean> kVar) {
        CoverageTypeBean c10 = kVar != null ? kVar.c() : null;
        int i10 = R.string.advanced_ipv6_address_type_auto;
        if (c10 != null) {
            String coverageType = c10.getCoverageType();
            coverageType.hashCode();
            if (coverageType.equals("vertical")) {
                i10 = R.string.smart_antenna_vertical_polarization;
            } else if (coverageType.equals("horizontal")) {
                i10 = R.string.smart_antenna_horizontal_polarization;
            }
        }
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
        MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.SMART_ANTENNA;
        map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.CONTROL, moreFunctionComponent, i10));
    }

    private void a0(k<SmartDHCPBean> kVar) {
        int i10 = (kVar == null || kVar.c() == null || !kVar.c().isEnable()) ? R.string.common_disabled : R.string.common_enabled;
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
        MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.SMART_DHCP;
        map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.LAN, moreFunctionComponent, i10));
    }

    private void b0(VlanBean vlanBean) {
        AdvancedSettingItemBean advancedSettingItemBean;
        MoreFunctionComponent moreFunctionComponent;
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map;
        int i10 = (vlanBean == null || (!vlanBean.getEnable().booleanValue() && (vlanBean.getIptvEnable() == null || !vlanBean.getIptvEnable().booleanValue()))) ? R.string.common_disabled : R.string.common_enabled;
        if (this.f60585c.J8(3)) {
            this.f64834i.remove(MoreFunctionComponent.VLAN);
            map = this.f64834i;
            moreFunctionComponent = MoreFunctionComponent.IPTV_VLAN;
            advancedSettingItemBean = new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.IP, moreFunctionComponent, i10);
        } else {
            this.f64834i.remove(MoreFunctionComponent.IPTV_VLAN);
            map = this.f64834i;
            moreFunctionComponent = MoreFunctionComponent.VLAN;
            advancedSettingItemBean = new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.IP, moreFunctionComponent, i10);
        }
        map.put(moreFunctionComponent, advancedSettingItemBean);
    }

    private void c0(k<WorkingModeBean> kVar) {
        EnumOperationMode enumOperationMode = null;
        WorkingModeBean c10 = kVar != null ? kVar.c() : null;
        if (c10 != null) {
            enumOperationMode = c10.getMode();
        }
        EnumOperationMode enumOperationMode2 = EnumOperationMode.MODE_ROUTER;
        int i10 = R.string.working_mode_wifi_router;
        if (enumOperationMode2 != enumOperationMode) {
            if (EnumOperationMode.MODE_AP == enumOperationMode) {
                i10 = R.string.working_mode_ap;
            } else {
                EnumOperationMode enumOperationMode3 = EnumOperationMode.MODE_MOBILE_5G;
                if (enumOperationMode3 == enumOperationMode) {
                    i10 = R.string.working_mode_5g;
                } else {
                    EnumOperationMode enumOperationMode4 = EnumOperationMode.MODE_LTE;
                    if (enumOperationMode4 == enumOperationMode) {
                        i10 = R.string.working_mode_lte;
                    } else if (EnumOperationMode.MODE_DSL_MODEM == enumOperationMode) {
                        i10 = R.string.working_mode_dsl;
                    } else if (EnumOperationMode.MODE_MOBILE_BRIDGE == enumOperationMode) {
                        boolean J1 = this.f60585c.J1();
                        i10 = R.string.advanced_bridge_ipv6;
                        if (!(!J1 || c10 == null || c10.getModeList() == null)) {
                            if (c10.getModeList().contains(enumOperationMode3)) {
                                i10 = R.string.working_mode_nr_bridge;
                            } else if (c10.getModeList().contains(enumOperationMode4)) {
                                i10 = R.string.working_mode_lte_bridge;
                            }
                        }
                    }
                }
            }
        }
        Map<MoreFunctionComponent, AdvancedSettingItemBean> map = this.f64834i;
        MoreFunctionComponent moreFunctionComponent = MoreFunctionComponent.WORKING_MODE;
        map.put(moreFunctionComponent, new AdvancedSettingItemBean(AdvancedSettingItemBean.SettingCategory.NETWORK, moreFunctionComponent, i10));
        J(c10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x03be  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x03de  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x03f7  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0412  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x042b  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0446  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x045f  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0496  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x04b6  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x04cf  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x04e8  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x0505  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x0522  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0539  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x0554  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x056d  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x0588  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x05a1  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x05bc  */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x05d5  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0184  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x019d  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x01ae  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x01ce  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x01e7  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0208  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0221  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0232  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x024f  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x026c  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0285  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x02a0  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x02b9  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x02d4  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x02ed  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x032a  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0340  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0360  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0379  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0394  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x03ad  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void f0() {
        /*
            r5 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r5.f60585c
            com.tplink.apps.network.repo.g r0 = com.tplink.libtpnetwork.mesh.context.base.t.c(r0)
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r1 = r5.f64834i
            r1.clear()
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.D6()
            if (r1 == 0) goto L_0x0030
            com.tplink.tpm5.component.more.workingmode.repository.j r1 = r5.f64831f
            androidx.lifecycle.LiveData r1 = r1.u()
            java.lang.Object r1 = r1.f()
            com.tplink.apps.extensions.resource.k r1 = (com.tplink.apps.extensions.resource.k) r1
            r5.c0(r1)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r1 = r5.f64835j
            com.tplink.tpm5.component.more.workingmode.repository.j r2 = r5.f64831f
            androidx.lifecycle.LiveData r2 = r2.u()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.workingmode.repository.bo.WorkingModeBean>> r3 = r5.E
            r1.r(r2, r3)
            goto L_0x003b
        L_0x0030:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r1 = r5.f64835j
            com.tplink.tpm5.component.more.workingmode.repository.j r2 = r5.f64831f
            androidx.lifecycle.LiveData r2 = r2.u()
            r1.s(r2)
        L_0x003b:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.o3()
            if (r1 == 0) goto L_0x0061
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.O()
            if (r1 != 0) goto L_0x0053
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.N()
            if (r1 == 0) goto L_0x0061
        L_0x0053:
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r1 = r5.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r2 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.DSL_QUICK_SETUP
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r3 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r4 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.NETWORK
            r3.<init>(r4, r2)
            r1.put(r2, r3)
        L_0x0061:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.d5()
            if (r1 == 0) goto L_0x0089
            boolean r1 = r5.h0()
            if (r1 == 0) goto L_0x007b
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r1 = r5.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r2 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.MULTI_BACKUP
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r3 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r4 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.IP
            r3.<init>(r4, r2)
            goto L_0x0086
        L_0x007b:
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r1 = r5.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r2 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.INTERNET_BACKUP
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r3 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r4 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.IP
            r3.<init>(r4, r2)
        L_0x0086:
            r1.put(r2, r3)
        L_0x0089:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.p2()
            if (r1 == 0) goto L_0x009f
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r1 = r5.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r2 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.COMBO_PORT
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r3 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r4 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.NETWORK
            r3.<init>(r4, r2)
            r1.put(r2, r3)
        L_0x009f:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.M3()
            if (r1 == 0) goto L_0x00b5
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r1 = r5.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r2 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.WAN_PORT
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r3 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r4 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.IP
            r3.<init>(r4, r2)
            r1.put(r2, r3)
        L_0x00b5:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.o7()
            if (r1 == 0) goto L_0x00cb
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r1 = r5.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r2 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.ROUTE_STATIC
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r3 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r4 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.IP
            r3.<init>(r4, r2)
            r1.put(r2, r3)
        L_0x00cb:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.A2()
            if (r1 == 0) goto L_0x00e1
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r1 = r5.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r2 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.DSL_SETTING
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r3 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r4 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.IP
            r3.<init>(r4, r2)
            r1.put(r2, r3)
        L_0x00e1:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.vlan.repository.k> r2 = com.tplink.tpm5.component.more.vlan.repository.k.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r1 = r0.a(r1, r2)
            com.tplink.tpm5.component.more.vlan.repository.k r1 = (com.tplink.tpm5.component.more.vlan.repository.k) r1
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.Q4()
            if (r2 == 0) goto L_0x010c
            androidx.lifecycle.LiveData r2 = r1.w()
            java.lang.Object r2 = r2.f()
            com.tplink.tpm5.component.more.vlan.repository.bo.results.IPTVMultiWanInfoResult r2 = (com.tplink.tpm5.component.more.vlan.repository.bo.results.IPTVMultiWanInfoResult) r2
            r5.V(r2)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.w()
            androidx.lifecycle.g0<com.tplink.tpm5.component.more.vlan.repository.bo.results.IPTVMultiWanInfoResult> r3 = r5.f64844s
        L_0x0108:
            r2.r(r1, r3)
            goto L_0x016a
        L_0x010c:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r3 = r1.w()
            r2.s(r3)
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.I8()
            if (r2 == 0) goto L_0x0130
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r2 = r1.B()
            r5.b0(r2)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.C()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean>> r3 = r5.f64836k
            r2.r(r1, r3)
            goto L_0x0139
        L_0x0130:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.C()
            r2.s(r1)
        L_0x0139:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.iptv.repository.c> r2 = com.tplink.tpm5.component.more.iptv.repository.c.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r1 = r0.a(r1, r2)
            com.tplink.tpm5.component.more.iptv.repository.c r1 = (com.tplink.tpm5.component.more.iptv.repository.c) r1
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.T4()
            if (r2 == 0) goto L_0x0161
            androidx.lifecycle.LiveData r2 = r1.j()
            java.lang.Object r2 = r2.f()
            com.tplink.apps.extensions.resource.k r2 = (com.tplink.apps.extensions.resource.k) r2
            r5.U(r2)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.j()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.iptv.repository.bo.IPTVBean>> r3 = r5.f64839n
            goto L_0x0108
        L_0x0161:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.j()
            r2.s(r1)
        L_0x016a:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.macclone.repository.e> r2 = com.tplink.tpm5.component.more.macclone.repository.e.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r1 = r0.a(r1, r2)
            com.tplink.tpm5.component.more.macclone.repository.e r1 = (com.tplink.tpm5.component.more.macclone.repository.e) r1
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.a6()
            if (r2 == 0) goto L_0x019d
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.e5()
            if (r2 != 0) goto L_0x019d
            androidx.lifecycle.LiveData r2 = r1.l()
            java.lang.Object r2 = r2.f()
            com.tplink.apps.extensions.resource.k r2 = (com.tplink.apps.extensions.resource.k) r2
            r5.W(r2)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.l()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.macclone.repository.bo.MacCloneBean>> r3 = r5.f64840o
            r2.r(r1, r3)
            goto L_0x01a6
        L_0x019d:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.l()
            r2.s(r1)
        L_0x01a6:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.T7()
            if (r1 == 0) goto L_0x01bc
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r1 = r5.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r2 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.SPEED_NEGOTIATION
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r3 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r4 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.IP
            r3.<init>(r4, r2)
            r1.put(r2, r3)
        L_0x01bc:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.firewall.repository.d> r2 = com.tplink.tpm5.component.more.firewall.repository.d.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r1 = r0.a(r1, r2)
            com.tplink.tpm5.component.more.firewall.repository.d r1 = (com.tplink.tpm5.component.more.firewall.repository.d) r1
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.J3()
            if (r2 == 0) goto L_0x01e7
            androidx.lifecycle.LiveData r2 = r1.i()
            java.lang.Object r2 = r2.f()
            com.tplink.apps.extensions.resource.k r2 = (com.tplink.apps.extensions.resource.k) r2
            r5.S(r2)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.i()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.firewall.repository.bo.FirewallBean>> r3 = r5.f64847v
            r2.r(r1, r3)
            goto L_0x01f0
        L_0x01e7:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.i()
            r2.s(r1)
        L_0x01f0:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.hybridmesh.repository.g> r2 = com.tplink.tpm5.component.more.hybridmesh.repository.g.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r1 = r0.a(r1, r2)
            com.tplink.tpm5.component.more.hybridmesh.repository.g r1 = (com.tplink.tpm5.component.more.hybridmesh.repository.g) r1
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.M4()
            if (r2 == 0) goto L_0x0221
            boolean r2 = r5.h0()
            if (r2 != 0) goto L_0x0221
            androidx.lifecycle.LiveData r2 = r1.Z()
            java.lang.Object r2 = r2.f()
            com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshInfoBean r2 = (com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshInfoBean) r2
            r5.T(r2)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.Z()
            androidx.lifecycle.g0<com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshInfoBean> r3 = r5.f64848w
            r2.r(r1, r3)
            goto L_0x022a
        L_0x0221:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.Z()
            r2.s(r1)
        L_0x022a:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.w2()
            if (r1 == 0) goto L_0x024f
            com.tplink.tpm5.component.more.ddns.repopsitory.f r1 = r5.f64830e
            androidx.lifecycle.LiveData r1 = r1.k()
            java.lang.Object r1 = r1.f()
            com.tplink.apps.extensions.resource.k r1 = (com.tplink.apps.extensions.resource.k) r1
            r5.M(r1)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r1 = r5.f64835j
            com.tplink.tpm5.component.more.ddns.repopsitory.f r2 = r5.f64830e
            androidx.lifecycle.LiveData r2 = r2.k()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean>> r3 = r5.f64842q
            r1.r(r2, r3)
            goto L_0x025a
        L_0x024f:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r1 = r5.f64835j
            com.tplink.tpm5.component.more.ddns.repopsitory.f r2 = r5.f64830e
            androidx.lifecycle.LiveData r2 = r2.k()
            r1.s(r2)
        L_0x025a:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.dmz.repository.e> r2 = com.tplink.tpm5.component.more.dmz.repository.e.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r1 = r0.a(r1, r2)
            com.tplink.tpm5.component.more.dmz.repository.e r1 = (com.tplink.tpm5.component.more.dmz.repository.e) r1
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.y2()
            if (r2 == 0) goto L_0x0285
            androidx.lifecycle.LiveData r2 = r1.j()
            java.lang.Object r2 = r2.f()
            com.tplink.apps.extensions.resource.k r2 = (com.tplink.apps.extensions.resource.k) r2
            r5.N(r2)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.j()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.dmz.repository.bo.DMZSetting>> r3 = r5.f64843r
            r2.r(r1, r3)
            goto L_0x028e
        L_0x0285:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.j()
            r2.s(r1)
        L_0x028e:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.doh.repository.h> r2 = com.tplink.tpm5.component.more.doh.repository.h.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r1 = r0.a(r1, r2)
            com.tplink.tpm5.component.more.doh.repository.h r1 = (com.tplink.tpm5.component.more.doh.repository.h) r1
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.e3()
            if (r2 == 0) goto L_0x02b9
            androidx.lifecycle.LiveData r2 = r1.n()
            java.lang.Object r2 = r2.f()
            com.tplink.apps.extensions.resource.k r2 = (com.tplink.apps.extensions.resource.k) r2
            r5.P(r2)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.n()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.doh.repository.bo.DohSettingBean>> r3 = r5.f64845t
            r2.r(r1, r3)
            goto L_0x02c2
        L_0x02b9:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.n()
            r2.s(r1)
        L_0x02c2:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository> r2 = com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r1 = r0.a(r1, r2)
            com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository r1 = (com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository) r1
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.b1()
            if (r2 == 0) goto L_0x02ed
            androidx.lifecycle.LiveData r2 = r1.p0()
            java.lang.Object r2 = r2.f()
            com.tplink.apps.extensions.resource.k r2 = (com.tplink.apps.extensions.resource.k) r2
            r5.H(r2)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.p0()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean>> r3 = r5.f64846u
            r2.r(r1, r3)
            goto L_0x02f6
        L_0x02ed:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.p0()
            r2.s(r1)
        L_0x02f6:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.M1()
            if (r1 != 0) goto L_0x0314
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.J1()
            if (r1 == 0) goto L_0x0322
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_MOBILE_BRIDGE
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r2 = r2.F0()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0322
        L_0x0314:
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r1 = r5.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r2 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.BRIDGE_PORT
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r3 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r4 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.LAN
            r3.<init>(r4, r2)
            r1.put(r2, r3)
        L_0x0322:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.T5()
            if (r1 == 0) goto L_0x0338
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r1 = r5.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r2 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.LAN_IP
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r3 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r4 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.LAN
            r3.<init>(r4, r2)
            r1.put(r2, r3)
        L_0x0338:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.b3()
            if (r1 == 0) goto L_0x034e
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r1 = r5.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r2 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.DHCP
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r3 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r4 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.LAN
            r3.<init>(r4, r2)
            r1.put(r2, r3)
        L_0x034e:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.backhaul.repository.f> r2 = com.tplink.tpm5.component.more.backhaul.repository.f.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r1 = r0.a(r1, r2)
            com.tplink.tpm5.component.more.backhaul.repository.f r1 = (com.tplink.tpm5.component.more.backhaul.repository.f) r1
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.x1()
            if (r2 == 0) goto L_0x0379
            androidx.lifecycle.LiveData r2 = r1.j()
            java.lang.Object r2 = r2.f()
            com.tplink.apps.extensions.resource.k r2 = (com.tplink.apps.extensions.resource.k) r2
            r5.I(r2)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.j()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.backhaul.repository.bo.BackhaulOptimizationBean>> r3 = r5.F
            r2.r(r1, r3)
            goto L_0x0382
        L_0x0379:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.j()
            r2.s(r1)
        L_0x0382:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.smartdhcp.repository.e> r2 = com.tplink.tpm5.component.more.smartdhcp.repository.e.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r1 = r0.a(r1, r2)
            com.tplink.tpm5.component.more.smartdhcp.repository.e r1 = (com.tplink.tpm5.component.more.smartdhcp.repository.e) r1
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.N7()
            if (r2 == 0) goto L_0x03ad
            androidx.lifecycle.LiveData r2 = r1.k()
            java.lang.Object r2 = r2.f()
            com.tplink.apps.extensions.resource.k r2 = (com.tplink.apps.extensions.resource.k) r2
            r5.a0(r2)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.k()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.smartdhcp.repository.bo.SmartDHCPBean>> r3 = r5.f64849x
            r2.r(r1, r3)
            goto L_0x03b6
        L_0x03ad:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.k()
            r2.s(r1)
        L_0x03b6:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.P4()
            if (r1 == 0) goto L_0x03cc
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r1 = r5.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r2 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.ADDRESS_RESERVATION
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r3 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r4 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.LAN
            r3.<init>(r4, r2)
            r1.put(r2, r3)
        L_0x03cc:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.backhaul.repository.k> r2 = com.tplink.tpm5.component.more.backhaul.repository.k.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r1 = r0.a(r1, r2)
            com.tplink.tpm5.component.more.backhaul.repository.k r1 = (com.tplink.tpm5.component.more.backhaul.repository.k) r1
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.K2()
            if (r2 == 0) goto L_0x03f7
            androidx.lifecycle.LiveData r2 = r1.i()
            java.lang.Object r2 = r2.f()
            com.tplink.apps.extensions.resource.k r2 = (com.tplink.apps.extensions.resource.k) r2
            r5.O(r2)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.i()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.backhaul.repository.bo.DedicatedBackhaulBean>> r3 = r5.f64837l
            r2.r(r1, r3)
            goto L_0x0400
        L_0x03f7:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.i()
            r2.s(r1)
        L_0x0400:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.bandwidthenhance.repository.e> r2 = com.tplink.tpm5.component.more.bandwidthenhance.repository.e.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r1 = r0.a(r1, r2)
            com.tplink.tpm5.component.more.bandwidthenhance.repository.e r1 = (com.tplink.tpm5.component.more.bandwidthenhance.repository.e) r1
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.A1()
            if (r2 == 0) goto L_0x042b
            androidx.lifecycle.LiveData r2 = r1.k()
            java.lang.Object r2 = r2.f()
            com.tplink.apps.extensions.resource.k r2 = (com.tplink.apps.extensions.resource.k) r2
            r5.K(r2)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.k()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.bandwidthenhance.repository.bo.BandwidthEnhanceBean>> r3 = r5.f64841p
            r2.r(r1, r3)
            goto L_0x0434
        L_0x042b:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.k()
            r2.s(r1)
        L_0x0434:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.preamblepuncturing.repository.d> r2 = com.tplink.tpm5.component.more.preamblepuncturing.repository.d.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r1 = r0.a(r1, r2)
            com.tplink.tpm5.component.more.preamblepuncturing.repository.d r1 = (com.tplink.tpm5.component.more.preamblepuncturing.repository.d) r1
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.b7()
            if (r2 == 0) goto L_0x045f
            androidx.lifecycle.LiveData r2 = r1.h()
            java.lang.Object r2 = r2.f()
            com.tplink.apps.extensions.resource.k r2 = (com.tplink.apps.extensions.resource.k) r2
            r5.Y(r2)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.h()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.preamblepuncturing.repository.bo.PreamblePuncturingBean>> r3 = r5.f64838m
            r2.r(r1, r3)
            goto L_0x0468
        L_0x045f:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.h()
            r2.s(r1)
        L_0x0468:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.E8()
            if (r1 != 0) goto L_0x0480
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.j7()
            if (r1 == 0) goto L_0x048e
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.C8()
            if (r1 == 0) goto L_0x048e
        L_0x0480:
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r1 = r5.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r2 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.USB_SHARING
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r3 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r4 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.CONTROL
            r3.<init>(r4, r2)
            r1.put(r2, r3)
        L_0x048e:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.Q6()
            if (r1 == 0) goto L_0x04a4
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r1 = r5.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r2 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.PIN_MANAGEMENT
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r3 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r4 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.CONTROL
            r3.<init>(r4, r2)
            r1.put(r2, r3)
        L_0x04a4:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.easymesh.repository.d> r2 = com.tplink.tpm5.component.more.easymesh.repository.d.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r1 = r0.a(r1, r2)
            com.tplink.tpm5.component.more.easymesh.repository.d r1 = (com.tplink.tpm5.component.more.easymesh.repository.d) r1
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.x3()
            if (r2 == 0) goto L_0x04cf
            androidx.lifecycle.LiveData r2 = r1.h()
            java.lang.Object r2 = r2.f()
            com.tplink.apps.extensions.resource.k r2 = (com.tplink.apps.extensions.resource.k) r2
            r5.Q(r2)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.h()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.easymesh.repository.bo.EasyMeshInfoBean>> r3 = r5.f64850y
            r2.r(r1, r3)
            goto L_0x04d8
        L_0x04cf:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.h()
            r2.s(r1)
        L_0x04d8:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.U0()
            if (r1 == 0) goto L_0x0505
            com.tplink.tpm5.component.more.afc.repository.h r1 = r5.f64833h
            boolean r1 = r1.r()
            if (r1 == 0) goto L_0x0505
            com.tplink.tpm5.component.more.afc.repository.h r1 = r5.f64833h
            androidx.lifecycle.LiveData r1 = r1.m()
            java.lang.Object r1 = r1.f()
            com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean r1 = (com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean) r1
            r5.G(r1)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r1 = r5.f64835j
            com.tplink.tpm5.component.more.afc.repository.h r2 = r5.f64833h
            androidx.lifecycle.LiveData r2 = r2.m()
            androidx.lifecycle.g0<com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean> r3 = r5.f64851z
            r1.r(r2, r3)
            goto L_0x0510
        L_0x0505:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r1 = r5.f64835j
            com.tplink.tpm5.component.more.afc.repository.h r2 = r5.f64833h
            androidx.lifecycle.LiveData r2 = r2.m()
            r1.s(r2)
        L_0x0510:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.roaming.repository.e> r2 = com.tplink.tpm5.component.more.roaming.repository.e.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r1 = r0.a(r1, r2)
            com.tplink.tpm5.component.more.roaming.repository.e r1 = (com.tplink.tpm5.component.more.roaming.repository.e) r1
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.O0()
            if (r2 == 0) goto L_0x0539
            boolean r2 = r1.k()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r5.R(r2)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.j()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<java.lang.Boolean>> r3 = r5.A
            r2.r(r1, r3)
            goto L_0x0542
        L_0x0539:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.j()
            r2.s(r1)
        L_0x0542:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.beamforming.repository.e> r2 = com.tplink.tpm5.component.more.beamforming.repository.e.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r1 = r0.a(r1, r2)
            com.tplink.tpm5.component.more.beamforming.repository.e r1 = (com.tplink.tpm5.component.more.beamforming.repository.e) r1
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.G1()
            if (r2 == 0) goto L_0x056d
            androidx.lifecycle.LiveData r2 = r1.k()
            java.lang.Object r2 = r2.f()
            com.tplink.apps.extensions.resource.k r2 = (com.tplink.apps.extensions.resource.k) r2
            r5.L(r2)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.k()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.beamforming.repository.bo.BeamformingBean>> r3 = r5.B
            r2.r(r1, r3)
            goto L_0x0576
        L_0x056d:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.k()
            r2.s(r1)
        L_0x0576:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.ofdma.repository.d> r2 = com.tplink.tpm5.component.more.ofdma.repository.d.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r1 = r0.a(r1, r2)
            com.tplink.tpm5.component.more.ofdma.repository.d r1 = (com.tplink.tpm5.component.more.ofdma.repository.d) r1
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.y6()
            if (r2 == 0) goto L_0x05a1
            androidx.lifecycle.LiveData r2 = r1.i()
            java.lang.Object r2 = r2.f()
            com.tplink.apps.extensions.resource.k r2 = (com.tplink.apps.extensions.resource.k) r2
            r5.X(r2)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.i()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.ofdma.repository.bo.OfdmaBean>> r3 = r5.C
            r2.r(r1, r3)
            goto L_0x05aa
        L_0x05a1:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r2 = r5.f64835j
            androidx.lifecycle.LiveData r1 = r1.i()
            r2.s(r1)
        L_0x05aa:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.smartantenna.repository.MeshSmartAntennaRepository> r2 = com.tplink.tpm5.component.more.smartantenna.repository.MeshSmartAntennaRepository.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r0 = r0.a(r1, r2)
            com.tplink.tpm5.component.more.smartantenna.repository.MeshSmartAntennaRepository r0 = (com.tplink.tpm5.component.more.smartantenna.repository.MeshSmartAntennaRepository) r0
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.M7()
            if (r1 == 0) goto L_0x05d5
            androidx.lifecycle.LiveData r1 = r0.j()
            java.lang.Object r1 = r1.f()
            com.tplink.apps.extensions.resource.k r1 = (com.tplink.apps.extensions.resource.k) r1
            r5.Z(r1)
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r1 = r5.f64835j
            androidx.lifecycle.LiveData r0 = r0.j()
            androidx.lifecycle.g0<com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.smartantenna.repository.bo.CoverageTypeBean>> r2 = r5.D
            r1.r(r0, r2)
            goto L_0x05de
        L_0x05d5:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r1 = r5.f64835j
            androidx.lifecycle.LiveData r0 = r0.j()
            r1.s(r0)
        L_0x05de:
            com.tplink.libtpnetwork.mesh.context.c r0 = r5.f60585c
            boolean r0 = r0.X6()
            if (r0 != 0) goto L_0x05f6
            com.tplink.libtpnetwork.mesh.context.c r0 = r5.f60585c
            boolean r0 = r0.I7()
            if (r0 != 0) goto L_0x05f6
            com.tplink.libtpnetwork.mesh.context.c r0 = r5.f60585c
            boolean r0 = r0.u8()
            if (r0 == 0) goto L_0x0604
        L_0x05f6:
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r0 = r5.f64834i
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r1 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.NAT_FORWARDING
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean r2 = new com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean
            com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean$SettingCategory r3 = com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean.SettingCategory.CONTROL
            r2.<init>(r3, r1)
            r0.put(r1, r2)
        L_0x0604:
            androidx.lifecycle.d0<java.util.List<com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean>> r0 = r5.f64835j
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.Map<com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent, com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean> r2 = r5.f64834i
            java.util.Collection r2 = r2.values()
            r1.<init>(r2)
            r0.q(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.viewmodel.e0.f0():void");
    }

    private boolean g0(BackupBean backupBean) {
        if (backupBean.getBackupComponentList() == null) {
            return false;
        }
        for (NegotiationComponentBean componentId : backupBean.getBackupComponentList()) {
            if (componentId.getComponentId().equals(EnumComponent.DSL_LTE_BACKUP)) {
                return true;
            }
        }
        return false;
    }

    private boolean h0() {
        return this.f64831f.z();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List j0(GenericNetwork genericNetwork) {
        ArrayList arrayList = new ArrayList();
        if (this.f60585c.X6()) {
            arrayList.add(MoreFunctionComponent.PORT_FORWARDING);
        }
        if (this.f60585c.I7()) {
            arrayList.add(MoreFunctionComponent.SIP_ALG);
        }
        if (this.f60585c.u8()) {
            arrayList.add(MoreFunctionComponent.UPNP);
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0(GenericNetwork genericNetwork) {
        f0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(k kVar) {
        if (this.f60585c.T4()) {
            U(kVar);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(k kVar) {
        if (this.f60585c.a6() && !this.f60585c.e5()) {
            W(kVar);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(k kVar) {
        if (this.f60585c.A1()) {
            K(kVar);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o0(k kVar) {
        if (this.f60585c.w2()) {
            M(kVar);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0(k kVar) {
        if (this.f60585c.y2()) {
            N(kVar);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0(IPTVMultiWanInfoResult iPTVMultiWanInfoResult) {
        if (this.f60585c.Q4()) {
            V(iPTVMultiWanInfoResult);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r0(k kVar) {
        if (this.f60585c.e3()) {
            P(kVar);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s0(k kVar) {
        if (this.f60585c.b1()) {
            H(kVar);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t0(k kVar) {
        if (this.f60585c.J3()) {
            S(kVar);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u0(HybridMeshInfoBean hybridMeshInfoBean) {
        if (this.f60585c.M4() && !h0()) {
            T(hybridMeshInfoBean);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v0(k kVar) {
        if (this.f60585c.N7()) {
            a0(kVar);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w0(k kVar) {
        if (this.f60585c.x3()) {
            Q(kVar);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x0(AfcSettingBean afcSettingBean) {
        if (this.f64833h == null) {
            this.f64833h = (com.tplink.tpm5.component.more.afc.repository.h) t.a(this.f60585c, com.tplink.tpm5.component.more.afc.repository.h.class);
        }
        if (this.f60585c.U0() && this.f64833h.r()) {
            G(afcSettingBean);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y0(k kVar) {
        if (this.f60585c.O0()) {
            R(kVar == null ? null : (Boolean) kVar.c());
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z0(k kVar) {
        if (this.f60585c.G1()) {
            L(kVar);
            this.f64835j.q(new ArrayList(this.f64834i.values()));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00f8  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x015a  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0173  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x018c  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x01a5  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x01c6  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x01fe  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0232  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x024b  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x027d  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0296  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x02af  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x02c8  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x02e1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void M0() {
        /*
            r4 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r4.f60585c
            com.tplink.apps.network.repo.g r0 = com.tplink.libtpnetwork.mesh.context.base.t.c(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.D6()
            if (r2 == 0) goto L_0x0025
            com.tplink.tpm5.component.more.workingmode.repository.j r2 = r4.f64831f
            io.reactivex.z r2 = r2.t()
            com.tplink.tpm5.component.more.scaffold.viewmodel.q r3 = new com.tplink.tpm5.component.more.scaffold.viewmodel.q
            r3.<init>(r4)
            io.reactivex.z r2 = r2.doOnNext(r3)
            r1.add(r2)
        L_0x0025:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.Q4()
            java.lang.Class<com.tplink.tpm5.component.more.vlan.repository.k> r3 = com.tplink.tpm5.component.more.vlan.repository.k.class
            if (r2 == 0) goto L_0x003f
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.vlan.repository.k r2 = (com.tplink.tpm5.component.more.vlan.repository.k) r2
            io.reactivex.z r2 = r2.v()
        L_0x003b:
            r1.add(r2)
            goto L_0x0054
        L_0x003f:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.I8()
            if (r2 == 0) goto L_0x0054
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.vlan.repository.k r2 = (com.tplink.tpm5.component.more.vlan.repository.k) r2
            io.reactivex.z r2 = r2.A()
            goto L_0x003b
        L_0x0054:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.T4()
            if (r2 == 0) goto L_0x006d
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.iptv.repository.c> r3 = com.tplink.tpm5.component.more.iptv.repository.c.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.iptv.repository.c r2 = (com.tplink.tpm5.component.more.iptv.repository.c) r2
            io.reactivex.z r2 = r2.i()
            r1.add(r2)
        L_0x006d:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.a6()
            if (r2 == 0) goto L_0x008e
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.e5()
            if (r2 != 0) goto L_0x008e
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.macclone.repository.e> r3 = com.tplink.tpm5.component.more.macclone.repository.e.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.macclone.repository.e r2 = (com.tplink.tpm5.component.more.macclone.repository.e) r2
            io.reactivex.z r2 = r2.k()
            r1.add(r2)
        L_0x008e:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.J3()
            if (r2 == 0) goto L_0x00a7
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.firewall.repository.d> r3 = com.tplink.tpm5.component.more.firewall.repository.d.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.firewall.repository.d r2 = (com.tplink.tpm5.component.more.firewall.repository.d) r2
            io.reactivex.z r2 = r2.h()
            r1.add(r2)
        L_0x00a7:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.M4()
            if (r2 == 0) goto L_0x00c6
            boolean r2 = r4.h0()
            if (r2 != 0) goto L_0x00c6
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.hybridmesh.repository.g> r3 = com.tplink.tpm5.component.more.hybridmesh.repository.g.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.hybridmesh.repository.g r2 = (com.tplink.tpm5.component.more.hybridmesh.repository.g) r2
            io.reactivex.z r2 = r2.X()
            r1.add(r2)
        L_0x00c6:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.w2()
            if (r2 == 0) goto L_0x00d7
            com.tplink.tpm5.component.more.ddns.repopsitory.f r2 = r4.f64830e
            io.reactivex.z r2 = r2.j()
            r1.add(r2)
        L_0x00d7:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.y2()
            if (r2 == 0) goto L_0x00f0
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.dmz.repository.e> r3 = com.tplink.tpm5.component.more.dmz.repository.e.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.dmz.repository.e r2 = (com.tplink.tpm5.component.more.dmz.repository.e) r2
            io.reactivex.z r2 = r2.k()
            r1.add(r2)
        L_0x00f0:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.e3()
            if (r2 == 0) goto L_0x0109
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.doh.repository.h> r3 = com.tplink.tpm5.component.more.doh.repository.h.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.doh.repository.h r2 = (com.tplink.tpm5.component.more.doh.repository.h) r2
            io.reactivex.z r2 = r2.m()
            r1.add(r2)
        L_0x0109:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.T5()
            java.lang.Class<com.tplink.tpm5.component.more.lan.repository.i> r3 = com.tplink.tpm5.component.more.lan.repository.i.class
            if (r2 == 0) goto L_0x0122
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.lan.repository.i r2 = (com.tplink.tpm5.component.more.lan.repository.i) r2
            io.reactivex.z r2 = r2.o()
            r1.add(r2)
        L_0x0122:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.b3()
            if (r2 == 0) goto L_0x0139
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.lan.repository.i r2 = (com.tplink.tpm5.component.more.lan.repository.i) r2
            io.reactivex.z r2 = r2.n()
            r1.add(r2)
        L_0x0139:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.x1()
            if (r2 == 0) goto L_0x0152
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.backhaul.repository.f> r3 = com.tplink.tpm5.component.more.backhaul.repository.f.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.backhaul.repository.f r2 = (com.tplink.tpm5.component.more.backhaul.repository.f) r2
            io.reactivex.z r2 = r2.k()
            r1.add(r2)
        L_0x0152:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.N7()
            if (r2 == 0) goto L_0x016b
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.smartdhcp.repository.e> r3 = com.tplink.tpm5.component.more.smartdhcp.repository.e.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.smartdhcp.repository.e r2 = (com.tplink.tpm5.component.more.smartdhcp.repository.e) r2
            io.reactivex.z r2 = r2.j()
            r1.add(r2)
        L_0x016b:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.K2()
            if (r2 == 0) goto L_0x0184
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.backhaul.repository.k> r3 = com.tplink.tpm5.component.more.backhaul.repository.k.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.backhaul.repository.k r2 = (com.tplink.tpm5.component.more.backhaul.repository.k) r2
            io.reactivex.z r2 = r2.j()
            r1.add(r2)
        L_0x0184:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.A1()
            if (r2 == 0) goto L_0x019d
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.bandwidthenhance.repository.e> r3 = com.tplink.tpm5.component.more.bandwidthenhance.repository.e.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.bandwidthenhance.repository.e r2 = (com.tplink.tpm5.component.more.bandwidthenhance.repository.e) r2
            io.reactivex.z r2 = r2.j()
            r1.add(r2)
        L_0x019d:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.b7()
            if (r2 == 0) goto L_0x01b6
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.preamblepuncturing.repository.d> r3 = com.tplink.tpm5.component.more.preamblepuncturing.repository.d.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.preamblepuncturing.repository.d r2 = (com.tplink.tpm5.component.more.preamblepuncturing.repository.d) r2
            io.reactivex.z r2 = r2.i()
            r1.add(r2)
        L_0x01b6:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.C8()
            if (r2 == 0) goto L_0x01fe
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.j7()
            if (r2 == 0) goto L_0x01fe
            com.tplink.tpm5.component.more.usb.repository.o r2 = r4.f64832g
            io.reactivex.z r2 = r2.w()
            com.tplink.tpm5.component.more.scaffold.viewmodel.r r3 = new com.tplink.tpm5.component.more.scaffold.viewmodel.r
            r3.<init>(r4)
            io.reactivex.z r2 = r2.doOnNext(r3)
            r1.add(r2)
            com.tplink.tpm5.component.more.usb.repository.o r2 = r4.f64832g
            io.reactivex.z r2 = r2.A()
            com.tplink.tpm5.component.more.scaffold.viewmodel.s r3 = new com.tplink.tpm5.component.more.scaffold.viewmodel.s
            r3.<init>(r4)
            io.reactivex.z r2 = r2.doOnNext(r3)
            r1.add(r2)
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.r8()
            if (r2 == 0) goto L_0x022a
            com.tplink.tpm5.component.more.usb.repository.o r2 = r4.f64832g
            io.reactivex.z r2 = r2.v()
            com.tplink.tpm5.component.more.scaffold.viewmodel.t r3 = new com.tplink.tpm5.component.more.scaffold.viewmodel.t
            r3.<init>(r4)
            goto L_0x0223
        L_0x01fe:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.E8()
            if (r2 == 0) goto L_0x022a
            com.tplink.tpm5.component.more.usb.repository.o r2 = r4.f64832g
            io.reactivex.z r2 = r2.x()
            com.tplink.tpm5.component.more.scaffold.viewmodel.u r3 = new com.tplink.tpm5.component.more.scaffold.viewmodel.u
            r3.<init>(r4)
            io.reactivex.z r2 = r2.doOnNext(r3)
            r1.add(r2)
            com.tplink.tpm5.component.more.usb.repository.o r2 = r4.f64832g
            io.reactivex.z r2 = r2.z()
            com.tplink.tpm5.component.more.scaffold.viewmodel.v r3 = new com.tplink.tpm5.component.more.scaffold.viewmodel.v
            r3.<init>(r4)
        L_0x0223:
            io.reactivex.z r2 = r2.doOnNext(r3)
            r1.add(r2)
        L_0x022a:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.o7()
            if (r2 == 0) goto L_0x0243
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.routestatic.repository.g> r3 = com.tplink.tpm5.component.more.routestatic.repository.g.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.routestatic.repository.g r2 = (com.tplink.tpm5.component.more.routestatic.repository.g) r2
            io.reactivex.z r2 = r2.l()
            r1.add(r2)
        L_0x0243:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.A2()
            if (r2 == 0) goto L_0x025c
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.dslsetting.repository.e> r3 = com.tplink.tpm5.component.more.dslsetting.repository.e.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.dslsetting.repository.e r2 = (com.tplink.tpm5.component.more.dslsetting.repository.e) r2
            io.reactivex.z r2 = r2.i()
            r1.add(r2)
        L_0x025c:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.U0()
            if (r2 == 0) goto L_0x0275
            com.tplink.tpm5.component.more.afc.repository.h r2 = r4.f64833h
            boolean r2 = r2.r()
            if (r2 == 0) goto L_0x0275
            com.tplink.tpm5.component.more.afc.repository.h r2 = r4.f64833h
            io.reactivex.z r2 = r2.l()
            r1.add(r2)
        L_0x0275:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.O0()
            if (r2 == 0) goto L_0x028e
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.roaming.repository.e> r3 = com.tplink.tpm5.component.more.roaming.repository.e.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.roaming.repository.e r2 = (com.tplink.tpm5.component.more.roaming.repository.e) r2
            io.reactivex.z r2 = r2.i()
            r1.add(r2)
        L_0x028e:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.G1()
            if (r2 == 0) goto L_0x02a7
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.beamforming.repository.e> r3 = com.tplink.tpm5.component.more.beamforming.repository.e.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.beamforming.repository.e r2 = (com.tplink.tpm5.component.more.beamforming.repository.e) r2
            io.reactivex.z r2 = r2.j()
            r1.add(r2)
        L_0x02a7:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.y6()
            if (r2 == 0) goto L_0x02c0
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.ofdma.repository.d> r3 = com.tplink.tpm5.component.more.ofdma.repository.d.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.ofdma.repository.d r2 = (com.tplink.tpm5.component.more.ofdma.repository.d) r2
            io.reactivex.z r2 = r2.h()
            r1.add(r2)
        L_0x02c0:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.M7()
            if (r2 == 0) goto L_0x02d9
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.smartantenna.repository.MeshSmartAntennaRepository> r3 = com.tplink.tpm5.component.more.smartantenna.repository.MeshSmartAntennaRepository.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r2 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.smartantenna.repository.MeshSmartAntennaRepository r2 = (com.tplink.tpm5.component.more.smartantenna.repository.MeshSmartAntennaRepository) r2
            io.reactivex.z r2 = r2.k()
            r1.add(r2)
        L_0x02d9:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            boolean r2 = r2.y3()
            if (r2 == 0) goto L_0x02f2
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.ecomode.advanced.repository.m> r3 = com.tplink.tpm5.component.more.ecomode.advanced.repository.m.class
            com.tplink.apps.network.repo.TmpNetworkBaseRepository r0 = r0.a(r2, r3)
            com.tplink.tpm5.component.more.ecomode.advanced.repository.m r0 = (com.tplink.tpm5.component.more.ecomode.advanced.repository.m) r0
            io.reactivex.z r0 = r0.v()
            r1.add(r0)
        L_0x02f2:
            r0 = 2
            io.reactivex.z r0 = io.reactivex.z.mergeDelayError(r1, (int) r0)
            r0.subscribe()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.viewmodel.e0.M0():void");
    }

    public LiveData<List<AdvancedSettingItemBean>> d0() {
        return this.f64835j;
    }

    public LiveData<List<MoreFunctionComponent>> e0() {
        return r0.b(this.f60585c.w(), new a(this));
    }

    public boolean i0() {
        return this.f60585c.e9() && "band24_off".equals(this.f60585c.J0());
    }
}
