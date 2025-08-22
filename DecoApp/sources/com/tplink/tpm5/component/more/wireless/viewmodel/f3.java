package com.tplink.tpm5.component.more.wireless.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.extensions.resource.k;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.WirelessEncryptionModeAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.m;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessSpecBean;
import com.tplink.tpm5.component.more.wireless.repository.e;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.Objects;
import java.util.regex.Pattern;
import rd.b;

public abstract class f3 extends h {
    public static final int A = 2;
    public static final int B = 3;
    public static final int C = 4;
    public static final int D = 5;
    public static final int E = 6;
    public static final int F = -2;
    public static final int G = -3;
    public static final int H = -4;
    public static final int I = -5;
    public static final int J = -6;
    public static final int K = -8;
    public static final int L = -9;
    public static final int M = -10;
    public static final int P = -11;
    public static final int Q = -12;
    public static final int S = -13;
    public static final int W = -14;
    public static final int X = -15;
    public static final int Y = -16;

    /* renamed from: u  reason: collision with root package name */
    public static final String f71747u = "wifi_module";

    /* renamed from: v  reason: collision with root package name */
    public static final String f71748v = "guest_module";

    /* renamed from: w  reason: collision with root package name */
    public static final String f71749w = "mode";

    /* renamed from: x  reason: collision with root package name */
    public static final String f71750x = "wpa3_switch";

    /* renamed from: y  reason: collision with root package name */
    public static final String f71751y = "https://www.tp-link.com/support/faq/2317/?app=deco";

    /* renamed from: z  reason: collision with root package name */
    public static final int f71752z = 1;

    /* renamed from: e  reason: collision with root package name */
    protected final MeshWirelessRepository f71753e = ((MeshWirelessRepository) t.a(this.f60585c, MeshWirelessRepository.class));

    /* renamed from: f  reason: collision with root package name */
    private final e f71754f = ((e) t.a(this.f60585c, e.class));

    /* renamed from: g  reason: collision with root package name */
    protected final m f71755g;

    /* renamed from: h  reason: collision with root package name */
    protected final d0<WirelessInfoBean> f71756h;

    /* renamed from: i  reason: collision with root package name */
    protected final SingleLiveEvent2<Integer> f71757i = new SingleLiveEvent2<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<EcoModeAdvancedBean> f71758j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    protected boolean f71759k = false;

    /* renamed from: l  reason: collision with root package name */
    protected boolean f71760l = false;

    /* renamed from: m  reason: collision with root package name */
    protected String f71761m = d.d();

    /* renamed from: n  reason: collision with root package name */
    protected WirelessSpecBean.EnumWirelessPswStrength f71762n = WirelessSpecBean.EnumWirelessPswStrength.NORMAL;

    /* renamed from: o  reason: collision with root package name */
    protected int f71763o = 14;

    /* renamed from: p  reason: collision with root package name */
    protected int f71764p = 63;

    /* renamed from: q  reason: collision with root package name */
    protected boolean f71765q = false;

    /* renamed from: r  reason: collision with root package name */
    private boolean f71766r = false;

    /* renamed from: s  reason: collision with root package name */
    private boolean f71767s = false;

    /* renamed from: t  reason: collision with root package name */
    private boolean f71768t = false;

    public f3(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<WirelessInfoBean> d0Var = new d0<>();
        this.f71756h = d0Var;
        m mVar = (m) t.a(this.f60585c, m.class);
        this.f71755g = mVar;
        if (Q()) {
            d0Var.r(mVar.w(), new b3(this));
        }
    }

    private int A() {
        return H() ? R.string.wireless_brazil_none_encrypt_tip : i0() ? R.string.wireless_none_password_onz_warning_tip_new : R.string.wireless_encryption_none_tip_new;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005d, code lost:
        return x(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x006d, code lost:
        r3 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x006e, code lost:
        r4 = r3;
        r3 = r6;
        r6 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0079, code lost:
        return new android.util.Pair<>(r3, r6);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.util.Pair<java.lang.String, java.lang.String> C(int r6) {
        /*
            r5 = this;
            com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository r0 = r5.f71753e
            androidx.lifecycle.LiveData r0 = r0.p0()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            if (r0 == 0) goto L_0x001c
            java.lang.Object r1 = r0.c()
            if (r1 != 0) goto L_0x0015
            goto L_0x001c
        L_0x0015:
            java.lang.Object r0 = r0.c()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r0 = (com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean) r0
            goto L_0x0021
        L_0x001c:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r0 = new com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean
            r0.<init>()
        L_0x0021:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r1 = r0.getAnyWirelessGuest()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r2 = r0.getWirelessGuest6G()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessIoTBean r0 = r0.getAnyWirelessIoT()
            r3 = 0
            switch(r6) {
                case 1: goto L_0x0072;
                case 2: goto L_0x005e;
                case 3: goto L_0x0058;
                case 4: goto L_0x0048;
                case 5: goto L_0x0038;
                case 6: goto L_0x0033;
                default: goto L_0x0031;
            }
        L_0x0031:
            r6 = r3
            goto L_0x0074
        L_0x0033:
            android.util.Pair r6 = r5.y()
            return r6
        L_0x0038:
            if (r0 != 0) goto L_0x003c
            r6 = r3
            goto L_0x0040
        L_0x003c:
            java.lang.String r6 = r0.getPassword()
        L_0x0040:
            if (r0 != 0) goto L_0x0043
            goto L_0x006e
        L_0x0043:
            java.lang.String r0 = r0.getEncryptionMode()
            goto L_0x006d
        L_0x0048:
            if (r2 != 0) goto L_0x004c
            r6 = r3
            goto L_0x0050
        L_0x004c:
            java.lang.String r6 = r2.getPassword()
        L_0x0050:
            if (r2 != 0) goto L_0x0053
            goto L_0x006e
        L_0x0053:
            java.lang.String r0 = r2.getEncryptionMode()
            goto L_0x006d
        L_0x0058:
            r6 = 1
        L_0x0059:
            android.util.Pair r6 = r5.x(r6)
            return r6
        L_0x005e:
            if (r1 != 0) goto L_0x0062
            r6 = r3
            goto L_0x0066
        L_0x0062:
            java.lang.String r6 = r1.getPassword()
        L_0x0066:
            if (r1 != 0) goto L_0x0069
            goto L_0x006e
        L_0x0069:
            java.lang.String r0 = r1.getEncryptionMode()
        L_0x006d:
            r3 = r0
        L_0x006e:
            r4 = r3
            r3 = r6
            r6 = r4
            goto L_0x0074
        L_0x0072:
            r6 = 0
            goto L_0x0059
        L_0x0074:
            android.util.Pair r0 = new android.util.Pair
            r0.<init>(r3, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.viewmodel.f3.C(int):android.util.Pair");
    }

    private boolean P() {
        if (!Q()) {
            return false;
        }
        return M();
    }

    /* access modifiers changed from: private */
    public void p(k<EcoModeAdvancedBean> kVar) {
        if (kVar != null && kVar.c() != null) {
            this.f71758j.n(kVar.c());
        }
    }

    /* access modifiers changed from: private */
    public void u0(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        if (!this.f71768t && wirelessBandwidthSwitchBean != null) {
            this.f71768t = true;
            p.t().q0(wirelessBandwidthSwitchBean);
        }
    }

    /* access modifiers changed from: private */
    public void v0(WirelessMloInfoBean wirelessMloInfoBean) {
        if (!this.f71767s && wirelessMloInfoBean != null) {
            this.f71767s = true;
            if (f71747u.equals(v())) {
                p.t().C2((Boolean) null, (Boolean) null, Boolean.valueOf(wirelessMloInfoBean.isEnable()));
            }
        }
    }

    /* access modifiers changed from: private */
    public void w0(WirelessInfoBean wirelessInfoBean) {
        if (!this.f71766r && wirelessInfoBean != null) {
            boolean z10 = true;
            this.f71766r = true;
            sk.c.k().v(a.b.f59295l, a.C0470a.L1, b.a().z(new WirelessEncryptionModeAnalysisBean(wirelessInfoBean)));
            WirelessGuestBean wirelessGuestBean = null;
            if (f71747u.equals(v())) {
                p t10 = p.t();
                if (!wirelessInfoBean.isWirelessHostBand2G4Enable() && !wirelessInfoBean.isWirelessHostBand5GEnable()) {
                    z10 = false;
                }
                t10.C2(Boolean.valueOf(z10), Boolean.valueOf(wirelessInfoBean.isWirelessHostBand6GEnable()), (Boolean) null);
            } else if (f71748v.equals(v())) {
                WirelessGuestBean guest = wirelessInfoBean.getBandOn2G4() == null ? null : wirelessInfoBean.getBandOn2G4().getGuest();
                if (wirelessInfoBean.getBandOn6G() != null) {
                    wirelessGuestBean = wirelessInfoBean.getBandOn6G().getGuest();
                }
                p.t().z2(guest, wirelessGuestBean, wirelessInfoBean.isWirelessGuestBand5GEnable());
            }
        }
    }

    public int B(boolean z10, String str) {
        if (this.f71759k && this.f71760l) {
            return this.f71764p;
        }
        if (z10) {
            return 63;
        }
        if (Pattern.compile("^([0-9a-fA-F])+$").matcher(str).matches()) {
            return 64;
        }
        Pattern.compile("^([A-Za-z0-9`~!@#$\\\\%^&*()-=_+\\[\\]{};:'\"|/?.,<> ])+$").matcher(str).matches();
        return 63;
    }

    public LiveData<WirelessInfoBean> D() {
        return this.f71756h;
    }

    public void E() {
        this.f71753e.n0().subscribe(new c3(this));
        if (g0()) {
            this.f71753e.r0().subscribe(new d3(this));
        }
        if (this.f60585c.D1(2)) {
            this.f71754f.i().subscribe(new e3(this));
        }
    }

    public LiveData<k<WirelessMloInfoBean>> F() {
        return this.f71753e.s0();
    }

    public String G() {
        TCAccountBean d10 = this.f60585c.g().d();
        String nickName = d10.getNickName();
        if (TextUtils.isEmpty(nickName)) {
            nickName = d10.getUserName();
        }
        return TextUtils.isEmpty(nickName) ? d10.getCloudUserName() : nickName;
    }

    public boolean H() {
        return ExtensionsKt.D(this.f60585c.g(), getApplication());
    }

    public boolean I() {
        return ExtensionsKt.I(this.f60585c.g(), getApplication());
    }

    /* access modifiers changed from: protected */
    public boolean J(boolean z10, String str) {
        return (f71750x.equals(str) && z10) || "wpa3+wpa2".equals(str) || "wpa3".equals(str);
    }

    public boolean K() {
        return this.f60585c.K2();
    }

    public boolean L() {
        return this.f60585c.t3();
    }

    public boolean M() {
        return R() ? N() : O();
    }

    public boolean N() {
        EcoModeAdvancedBean f10 = r().f();
        return f10 != null && f10.isEcoAutoL2OrL3();
    }

    public boolean O() {
        EcoModeAdvancedBean f10 = r().f();
        return f10 != null && Boolean.TRUE.equals(f10.getActive()) && f10.getPowerModeBean() != null && ("low_power".equals(f10.getPowerModeBean().getType()) || "super_low_power".equals(f10.getPowerModeBean().getType()));
    }

    public boolean Q() {
        return this.f60585c.y3();
    }

    public boolean R() {
        return this.f60585c.z3();
    }

    public boolean S() {
        return this.f60585c.P3();
    }

    public boolean T() {
        return this.f60585c.t9() || this.f60585c.T3();
    }

    public boolean U() {
        return this.f60585c.t9() || this.f60585c.u4();
    }

    public boolean V() {
        return this.f60585c.t4();
    }

    public boolean W() {
        return (g0() && !h0()) || (!g0() && o0());
    }

    public boolean X() {
        return (g0() && !h0()) || (!g0() && o0() && !K());
    }

    public boolean Y() {
        return this.f60585c.v5();
    }

    public boolean Z() {
        return this.f71760l;
    }

    public boolean a0() {
        return !c0();
    }

    public boolean b0() {
        return this.f60585c.z9() && !this.f60585c.o9();
    }

    public boolean c0() {
        return this.f71759k;
    }

    public boolean d0() {
        return j0() || P();
    }

    public boolean e0() {
        return q0() || b0();
    }

    public boolean f0() {
        return this.f71765q;
    }

    /* access modifiers changed from: protected */
    public boolean g(boolean z10, String str, String str2, boolean z11) {
        SingleLiveEvent2<Integer> singleLiveEvent2;
        int i10;
        if (b0() && TextUtils.isEmpty(str) && "owe".equals(str2) && !this.f60585c.s9() && !z10 && z11) {
            singleLiveEvent2 = this.f71757i;
            i10 = -10;
        } else if ("none".equals(str2) || "owe".equals(str2) || f71750x.equals(str2) || !TextUtils.isEmpty(str)) {
            return true;
        } else {
            singleLiveEvent2 = this.f71757i;
            i10 = -4;
        }
        singleLiveEvent2.q(Integer.valueOf(i10));
        return false;
    }

    public boolean g0() {
        return this.f60585c.b8();
    }

    public boolean h(String str, boolean z10, String str2) {
        return z10 ? j(str, str2) : k(str, str2);
    }

    public boolean h0() {
        return this.f60585c.c8();
    }

    public boolean i(String str, boolean z10, String str2, int i10) {
        int i11;
        SingleLiveEvent2<Integer> singleLiveEvent2;
        if (!H()) {
            return h(str, z10, str2);
        }
        Pair<String, String> C2 = C(i10);
        String str3 = (String) C2.first;
        String str4 = (String) C2.second;
        if ("none".equals(str4) || "owe".equals(str4) || f71750x.equals(str4) || str3 == null) {
            str3 = "";
        }
        if ("none".equals(str2) || "owe".equals(str2) || f71750x.equals(str2) || str == null) {
            str = "";
        }
        if (!str3.equals(str) || (!Objects.equals(str4, str2) && TextUtils.isEmpty(str))) {
            return h(str, z10, str2);
        }
        if (!z10 || TextUtils.isEmpty(str) || (!str.endsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR) && !str.startsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR))) {
            singleLiveEvent2 = this.f71757i;
            i11 = -15;
        } else {
            singleLiveEvent2 = this.f71757i;
            i11 = -16;
        }
        singleLiveEvent2.q(Integer.valueOf(i11));
        return true;
    }

    public boolean i0() {
        return this.f60585c.U8();
    }

    public boolean j(String str, String str2) {
        boolean J2 = J(true, str2);
        boolean z10 = false;
        if (!"none".equals(str2) && !"owe".equals(str2) && !f71750x.equals(str2) && TextUtils.isEmpty(str)) {
            this.f71757i.q(-4);
            return false;
        } else if (!TextUtils.isEmpty(str) && str.length() > B(J2, str)) {
            this.f71757i.q(-8);
            return false;
        } else if (str != null && this.f71760l && d.q(str)) {
            this.f71757i.q(-5);
            return false;
        } else if (this.f71759k && this.f71760l && !TextUtils.isEmpty(str) && !str.matches(this.f71761m) && !d.p(str)) {
            this.f71757i.q(-5);
            return false;
        } else if (!TextUtils.isEmpty(str) && str.length() <= 63 && !Pattern.compile("^([A-Za-z0-9`~!@#$\\\\%^&*()-=_+\\[\\]{};:'\"|/?.,<> ])+$").matcher(str).matches()) {
            this.f71757i.q(-5);
            return false;
        } else if ((!this.f71760l || !this.f71759k || (!TextUtils.isEmpty(str) && str.length() >= w())) && (TextUtils.isEmpty(str) || str.length() >= 8)) {
            if ((this.f71759k && (TextUtils.isEmpty(str) || str.length() < 12)) || (!TextUtils.isEmpty(str) && str.length() < 8)) {
                this.f71757i.q(-4);
                return false;
            } else if (!TextUtils.isEmpty(str) && Pattern.compile("^([A-Za-z0-9`~!@#$\\\\%^&*()-=_+\\[\\]{};:'\"|/?.,<> ])+$").matcher(str).matches() && str.length() < 8) {
                this.f71757i.q(-4);
                return false;
            } else if (this.f71759k && this.f71760l && !str.matches(this.f71761m) && d.p(str)) {
                this.f71757i.q(Integer.valueOf(s.a.f56606y0));
                return false;
            } else if (this.f71759k && !d.o(str)) {
                this.f71757i.q(Integer.valueOf(s.a.f56606y0));
                return false;
            } else if (!H() || d.i(str)) {
                if (!TextUtils.isEmpty(str) && (str.endsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR) || str.startsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR))) {
                    this.f71757i.q(-16);
                    z10 = true;
                }
                if (!z10) {
                    this.f71757i.q(-15);
                }
                return true;
            } else {
                this.f71757i.q(Integer.valueOf(s.a.f56606y0));
                return false;
            }
        } else if (str == null) {
            return true;
        } else {
            this.f71757i.q(-4);
            return false;
        }
    }

    public boolean j0() {
        return this.f60585c.e9() && ("band24_on".equals(this.f60585c.J0()) || "band24_off".equals(this.f60585c.J0()));
    }

    public boolean k(String str, String str2) {
        int i10;
        SingleLiveEvent2<Integer> singleLiveEvent2;
        boolean J2 = J(true, str2);
        if (TextUtils.isEmpty(str) || str.length() <= B(J2, str)) {
            i10 = -5;
            if ((str == null || !this.f71760l || !d.q(str)) && ((!this.f71759k || !this.f71760l || TextUtils.isEmpty(str) || str.matches(this.f71761m) || d.p(str)) && (TextUtils.isEmpty(str) || str.length() > 63 || Pattern.compile("^([A-Za-z0-9`~!@#$\\\\%^&*()-=_+\\[\\]{};:'\"|/?.,<> ])+$").matcher(str).matches()))) {
                this.f71757i.q(-15);
                return true;
            }
            singleLiveEvent2 = this.f71757i;
        } else {
            singleLiveEvent2 = this.f71757i;
            i10 = -8;
        }
        singleLiveEvent2.q(Integer.valueOf(i10));
        return false;
    }

    public boolean k0() {
        return this.f60585c.i9();
    }

    public boolean l(String str, boolean z10, int i10) {
        return z10 ? m(str, i10) : n(str);
    }

    public boolean l0() {
        return this.f60585c.j9();
    }

    public boolean m(String str, int i10) {
        SingleLiveEvent2<Integer> singleLiveEvent2;
        int i11;
        boolean z10 = false;
        if (TextUtils.isEmpty(str)) {
            singleLiveEvent2 = this.f71757i;
            i11 = -2;
        } else if (!TextUtils.isEmpty(str) && !vd.b.q(str)) {
            singleLiveEvent2 = this.f71757i;
            i11 = -3;
        } else if (str.startsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
            singleLiveEvent2 = this.f71757i;
            i11 = -9;
        } else if (!o(str, i10)) {
            singleLiveEvent2 = this.f71757i;
            i11 = s.a.f56609z0;
        } else {
            if (str.endsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
                this.f71757i.q(-13);
                z10 = true;
            }
            if (!z10) {
                this.f71757i.q(-14);
            }
            return true;
        }
        singleLiveEvent2.q(Integer.valueOf(i11));
        return false;
    }

    public boolean m0() {
        return this.f71753e.B0();
    }

    public boolean n(String str) {
        SingleLiveEvent2<Integer> singleLiveEvent2;
        int i10;
        if (!TextUtils.isEmpty(str) && !vd.b.q(str)) {
            singleLiveEvent2 = this.f71757i;
            i10 = -3;
        } else if (str.startsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
            singleLiveEvent2 = this.f71757i;
            i10 = -9;
        } else {
            this.f71757i.q(-14);
            return true;
        }
        singleLiveEvent2.q(Integer.valueOf(i10));
        return false;
    }

    public boolean n0() {
        return this.f71753e.A0();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0066, code lost:
        if (r9.equals(r2.getSsid()) != false) goto L_0x00ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0072, code lost:
        if (r9.equals(r3.getSsid()) != false) goto L_0x00ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007e, code lost:
        if (r9.equals(r4.getSsid()) != false) goto L_0x00ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x008a, code lost:
        if (r9.equals(r5.getSsid()) != false) goto L_0x00ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0096, code lost:
        if (r9.equals(r1.getSsid()) != false) goto L_0x00ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00a3, code lost:
        if (r9.equals(r2.getSsid()) != false) goto L_0x00ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00af, code lost:
        if (r9.equals(r3.getSsid()) != false) goto L_0x00ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00bb, code lost:
        if (r9.equals(r0.getSsid()) != false) goto L_0x00ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00c7, code lost:
        if (r9.equals(r1.getSsid()) != false) goto L_0x00ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00d4, code lost:
        if (r9.equals(r4.getSsid()) != false) goto L_0x00ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00e0, code lost:
        if (r9.equals(r5.getSsid()) != false) goto L_0x00ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00ec, code lost:
        if (r9.equals(r0.getSsid()) != false) goto L_0x00ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00ee, code lost:
        r6 = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean o(java.lang.String r9, int r10) {
        /*
            r8 = this;
            com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository r0 = r8.f71753e
            androidx.lifecycle.LiveData r0 = r0.p0()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository r1 = r8.f71753e
            androidx.lifecycle.LiveData r1 = r1.s0()
            java.lang.Object r1 = r1.f()
            com.tplink.apps.extensions.resource.k r1 = (com.tplink.apps.extensions.resource.k) r1
            if (r0 == 0) goto L_0x0028
            java.lang.Object r2 = r0.c()
            if (r2 != 0) goto L_0x0021
            goto L_0x0028
        L_0x0021:
            java.lang.Object r0 = r0.c()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r0 = (com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean) r0
            goto L_0x002d
        L_0x0028:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r0 = new com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean
            r0.<init>()
        L_0x002d:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r2 = r0.getAnyWirelessHost()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r3 = r0.getWirelessHost6G()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r4 = r0.getAnyWirelessGuest()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r5 = r0.getWirelessGuest6G()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessIoTBean r0 = r0.getAnyWirelessIoT()
            if (r1 == 0) goto L_0x0054
            java.lang.Object r6 = r1.c()
            if (r6 == 0) goto L_0x0054
            java.lang.Object r1 = r1.c()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean r1 = (com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean) r1
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloBean r1 = r1.getMlo()
            goto L_0x0055
        L_0x0054:
            r1 = 0
        L_0x0055:
            r6 = 0
            r7 = 1
            switch(r10) {
                case 1: goto L_0x00ca;
                case 2: goto L_0x0099;
                case 3: goto L_0x00ca;
                case 4: goto L_0x0099;
                case 5: goto L_0x005c;
                case 6: goto L_0x00ca;
                default: goto L_0x005a;
            }
        L_0x005a:
            goto L_0x00f0
        L_0x005c:
            if (r2 == 0) goto L_0x0068
            java.lang.String r10 = r2.getSsid()
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L_0x00ef
        L_0x0068:
            if (r3 == 0) goto L_0x0074
            java.lang.String r10 = r3.getSsid()
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L_0x00ef
        L_0x0074:
            if (r4 == 0) goto L_0x0080
            java.lang.String r10 = r4.getSsid()
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L_0x00ef
        L_0x0080:
            if (r5 == 0) goto L_0x008c
            java.lang.String r10 = r5.getSsid()
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L_0x00ef
        L_0x008c:
            if (r1 == 0) goto L_0x00ee
            java.lang.String r10 = r1.getSsid()
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x00ef
            goto L_0x00ee
        L_0x0099:
            if (r2 == 0) goto L_0x00a5
            java.lang.String r10 = r2.getSsid()
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L_0x00ef
        L_0x00a5:
            if (r3 == 0) goto L_0x00b1
            java.lang.String r10 = r3.getSsid()
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L_0x00ef
        L_0x00b1:
            if (r0 == 0) goto L_0x00bd
            java.lang.String r10 = r0.getSsid()
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L_0x00ef
        L_0x00bd:
            if (r1 == 0) goto L_0x00ee
            java.lang.String r10 = r1.getSsid()
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x00ef
            goto L_0x00ee
        L_0x00ca:
            if (r4 == 0) goto L_0x00d6
            java.lang.String r10 = r4.getSsid()
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L_0x00ef
        L_0x00d6:
            if (r5 == 0) goto L_0x00e2
            java.lang.String r10 = r5.getSsid()
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L_0x00ef
        L_0x00e2:
            if (r0 == 0) goto L_0x00ee
            java.lang.String r10 = r0.getSsid()
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x00ef
        L_0x00ee:
            r6 = r7
        L_0x00ef:
            r7 = r6
        L_0x00f0:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.viewmodel.f3.o(java.lang.String, int):boolean");
    }

    public boolean o0() {
        return this.f60585c.l9();
    }

    public boolean p0() {
        return this.f60585c.m9();
    }

    public String q() {
        return ((this.f60585c.h9() || OnboardingDeviceModel.fromModelOrDefault(this.f60585c.r()).isWifi7SeriesDevice()) && s(false).contains("wpa3+wpa2")) ? "wpa3+wpa2" : "wpa2";
    }

    public boolean q0() {
        return this.f60585c.o9();
    }

    public LiveData<EcoModeAdvancedBean> r() {
        return this.f71758j;
    }

    public boolean r0() {
        return this.f71753e.K0();
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0051  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<java.lang.String> s(boolean r5) {
        /*
            r4 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            boolean r1 = r4.b0()
            java.lang.String r2 = "wpa2+wpa"
            java.lang.String r3 = "owe"
            if (r1 == 0) goto L_0x0018
            if (r5 != 0) goto L_0x0018
            r0.add(r2)
            r0.add(r3)
            return r0
        L_0x0018:
            java.lang.String r1 = "wpa3"
            if (r5 == 0) goto L_0x0023
            r0.add(r1)
            r0.add(r3)
            goto L_0x0056
        L_0x0023:
            boolean r5 = r4.q0()
            java.lang.String r3 = "wpa2"
            if (r5 == 0) goto L_0x003d
            r0.add(r3)
            r0.add(r2)
            boolean r5 = r4.t0()
            if (r5 == 0) goto L_0x004b
            r0.add(r1)
            java.lang.String r5 = "wpa3+wpa2"
            goto L_0x0048
        L_0x003d:
            boolean r5 = r4.t0()
            if (r5 == 0) goto L_0x004b
            r0.add(r3)
            java.lang.String r5 = "wpa3_switch"
        L_0x0048:
            r0.add(r5)
        L_0x004b:
            boolean r5 = r4.a0()
            if (r5 == 0) goto L_0x0056
            java.lang.String r5 = "none"
            r0.add(r5)
        L_0x0056:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.viewmodel.f3.s(boolean):java.util.List");
    }

    public boolean s0(String str) {
        return "wpa3+wpa2".equals(str) || "wpa3".equals(str) || "owe".equals(str) || f71750x.equals(str);
    }

    public int t(String str) {
        if (str == null) {
            return R.string.wireless_encryption_simple_wpa2;
        }
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1020489334:
                if (str.equals("wpa3+wpa2")) {
                    c10 = 0;
                    break;
                }
                break;
            case 110461:
                if (str.equals("owe")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3387192:
                if (str.equals("none")) {
                    c10 = 2;
                    break;
                }
                break;
            case 3655819:
                if (str.equals("wpa3")) {
                    c10 = 3;
                    break;
                }
                break;
            case 381799463:
                if (str.equals("wpa2+wpa")) {
                    c10 = 4;
                    break;
                }
                break;
            case 1655064936:
                if (str.equals(f71750x)) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return R.string.wireless_encryption_simple_wpa3_wpa2;
            case 1:
                return R.string.wireless_encryption_simple_owe;
            case 2:
                return R.string.wireless_encryption_simple_none;
            case 3:
            case 5:
                return R.string.wireless_encryption_simple_wpa3;
            case 4:
                return R.string.wireless_encryption_simple_wpa2_wpa;
            default:
                return R.string.wireless_encryption_simple_wpa2;
        }
    }

    public boolean t0() {
        return this.f60585c.z9();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int u(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "wpa2"
            if (r7 != 0) goto L_0x0005
            r7 = r0
        L_0x0005:
            int r1 = r7.hashCode()
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r1) {
                case -1020489334: goto L_0x0041;
                case 110461: goto L_0x0037;
                case 3387192: goto L_0x002d;
                case 3655818: goto L_0x0025;
                case 3655819: goto L_0x001b;
                case 381799463: goto L_0x0011;
                default: goto L_0x0010;
            }
        L_0x0010:
            goto L_0x004b
        L_0x0011:
            java.lang.String r0 = "wpa2+wpa"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x004b
            r7 = 0
            goto L_0x004c
        L_0x001b:
            java.lang.String r0 = "wpa3"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x004b
            r7 = r5
            goto L_0x004c
        L_0x0025:
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x004b
            r7 = 5
            goto L_0x004c
        L_0x002d:
            java.lang.String r0 = "none"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x004b
            r7 = r2
            goto L_0x004c
        L_0x0037:
            java.lang.String r0 = "owe"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x004b
            r7 = r3
            goto L_0x004c
        L_0x0041:
            java.lang.String r0 = "wpa3+wpa2"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x004b
            r7 = r4
            goto L_0x004c
        L_0x004b:
            r7 = -1
        L_0x004c:
            if (r7 == 0) goto L_0x0075
            if (r7 == r5) goto L_0x0071
            if (r7 == r4) goto L_0x006d
            if (r7 == r3) goto L_0x005f
            if (r7 == r2) goto L_0x005a
            r7 = 2131961175(0x7f132557, float:1.955904E38)
            goto L_0x0078
        L_0x005a:
            int r7 = r6.A()
            goto L_0x0078
        L_0x005f:
            boolean r7 = r6.H()
            if (r7 == 0) goto L_0x0069
            r7 = 2131961139(0x7f132533, float:1.9558966E38)
            goto L_0x0078
        L_0x0069:
            r7 = 2131961183(0x7f13255f, float:1.9559056E38)
            goto L_0x0078
        L_0x006d:
            r7 = 2131961181(0x7f13255d, float:1.9559052E38)
            goto L_0x0078
        L_0x0071:
            r7 = 2131961177(0x7f132559, float:1.9559044E38)
            goto L_0x0078
        L_0x0075:
            r7 = 2131961176(0x7f132558, float:1.9559042E38)
        L_0x0078:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.viewmodel.f3.u(java.lang.String):int");
    }

    /* access modifiers changed from: protected */
    public String v() {
        return null;
    }

    public int w() {
        return this.f71763o;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0030, code lost:
        if (r3 == null) goto L_0x0046;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0044, code lost:
        if (r3 == null) goto L_0x0046;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.util.Pair<java.lang.String, java.lang.String> x(boolean r3) {
        /*
            r2 = this;
            com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository r0 = r2.f71753e
            androidx.lifecycle.LiveData r0 = r0.p0()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            if (r0 == 0) goto L_0x001c
            java.lang.Object r1 = r0.c()
            if (r1 != 0) goto L_0x0015
            goto L_0x001c
        L_0x0015:
            java.lang.Object r0 = r0.c()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r0 = (com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean) r0
            goto L_0x0021
        L_0x001c:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r0 = new com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean
            r0.<init>()
        L_0x0021:
            r1 = 0
            if (r3 == 0) goto L_0x0038
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r3 = r0.getWirelessHost6G()
            if (r3 != 0) goto L_0x002c
            r0 = r1
            goto L_0x0030
        L_0x002c:
            java.lang.String r0 = r3.getPassword()
        L_0x0030:
            if (r3 != 0) goto L_0x0033
            goto L_0x0046
        L_0x0033:
            java.lang.String r1 = r3.getEncryptionMode()
            goto L_0x0046
        L_0x0038:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r3 = r0.getAnyWirelessHost()
            if (r3 != 0) goto L_0x0040
            r0 = r1
            goto L_0x0044
        L_0x0040:
            java.lang.String r0 = r3.getPassword()
        L_0x0044:
            if (r3 != 0) goto L_0x0033
        L_0x0046:
            android.util.Pair r3 = new android.util.Pair
            r3.<init>(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.viewmodel.f3.x(boolean):android.util.Pair");
    }

    public Pair<String, String> y() {
        k f10 = this.f71753e.s0().f();
        String str = null;
        WirelessMloBean mlo = (f10 == null || f10.c() == null) ? null : ((WirelessMloInfoBean) f10.c()).getMlo();
        String password = mlo == null ? null : mlo.getPassword();
        if (mlo != null) {
            str = mlo.getEncryptionMode();
        }
        return new Pair<>(password, str);
    }

    public LiveData<Integer> z() {
        return this.f71757i;
    }
}
