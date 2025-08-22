package com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.net.wifi.j;
import com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.DialType;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetComboBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetIPBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wificonnect.MeshWifiConnectFailedFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingNetBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.l;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.t0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.spannable.d;
import g7.b;
import gk.hd;
import gk.tn;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;
import sb.c;
import sb.d;

public abstract class MeshInternetDetectBaseFragment extends MeshOnboardingNetBaseFragment<hd, l> {

    /* renamed from: w  reason: collision with root package name */
    private static final String f76910w = "pag/onboarding/internetdetect/mesh_onboarding_internet_detect.pag";

    /* renamed from: x  reason: collision with root package name */
    protected static final int f76911x = 5;

    /* renamed from: y  reason: collision with root package name */
    protected static final long f76912y = 1000;

    /* renamed from: z  reason: collision with root package name */
    private static c f76913z;

    /* renamed from: t  reason: collision with root package name */
    protected hd f76914t;

    /* renamed from: u  reason: collision with root package name */
    protected int f76915u = 0;

    /* renamed from: v  reason: collision with root package name */
    protected MeshInfoBean f76916v;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f76917a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType[] r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f76917a = r0
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.SLAAC     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f76917a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.DHCPV6     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f76917a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.RDNSS     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.MeshInternetDetectBaseFragment.a.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    private MeshTemplateErrorPageFragment.a D5(@NonNull String str) {
        return new MeshTemplateErrorPageFragment.a().A(G5(str)).B(true, new c0(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_1)).l(q5(), new d0(this)).n(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_3)).o(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_4)).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new e0(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new f0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D6(View view) {
        W8(51);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D7(View view) {
        X8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        N8();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E8(View view) {
        X8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        W8(51);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        N8();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        N8();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        N8();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K7(View view) {
        W8(49);
    }

    private void K8(int i10) {
        if (i10 != -2008) {
            e9();
        } else {
            A1(new MeshTemplateErrorPageFragment.a().A(a.d.f59634y3).B(true, new a(this)).x(getString(R.string.trouble_shooting_ipv6_not_connected)).e(getString(R.string.trouble_shooting_do_the_following)).f(s5(R.string.trouble_shooting_ipv6_6rd_set_param_manually, getString(R.string.trouble_shooting_ipv6_6rd_params), new o0(this))).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new z0(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new k1(this)).a());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L6(View view) {
        X8(51);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    private String M5() {
        return Objects.equals(this.f77875o.g0(), 1) ? l6() ? a.d.Z1 : a.d.f59489a2 : l6() ? a.d.T1 : a.d.U1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    private void M8() {
        if (this.f77873m.isPoE()) {
            A1(new MeshTemplateErrorPageFragment.a().A(l6() ? a.d.f59519f2 : a.d.f59525g2).B(true, new y3(this)).x(getString(R.string.onboarding_optimize_router_unplugged_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_router_unplugged_tip7)).k(getString(R.string.onboarding_optimize_router_unplugged_tip6)).n(getString(R.string.onboarding_optimize_router_unplugged_tip8)).d(R.drawable.svg_poe_switch_unplugged).z(getString(R.string.common_try_again), new l(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new w(this)).a());
        } else {
            b9();
        }
    }

    private int N5() {
        OnboardingDeviceModel onboardingDeviceModel = this.f77873m;
        return onboardingDeviceModel == null ? R.drawable.svg_lan_modem_unplugged : onboardingDeviceModel.getModemUnpluggedRes();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        X8(51);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    private String O5() {
        return this.f77873m.isSupportCombo() ? l6() ? a.d.f59507d2 : a.d.f59513e2 : l6() ? a.d.X1 : a.d.Y1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    private MeshTemplateErrorPageFragment.a P5(@NonNull String str) {
        QsWanBean wanBean = this.f77876p.b().getWanBean();
        if (wanBean == null || wanBean.getUserInfo() == null || TextUtils.isEmpty(wanBean.getUserInfo().getUsername())) {
            return new MeshTemplateErrorPageFragment.a().A(T5(str)).B(true, new m1(this)).x(getString(R.string.onboarding_optimize_pppoe_error_title, getString(A5(str)))).e(getString(R.string.trouble_shooting_do_the_following)).f(s5(R.string.onboarding_optimize_pppoe_error_tip_1, getString(R.string.onboarding_optimize_pppoe_error_tip_2), new n1(this)));
        }
        return new MeshTemplateErrorPageFragment.a().A(Q5(str)).B(true, new o1(this)).x(getString(R.string.onboarding_optimize_pppoe_error_title, getString(A5(str)))).e(getString(R.string.trouble_shooting_do_the_following)).f(r5(R.string.onboarding_optimize_pppoe_error_tip_3, getString(A5(str)))).b(getString(R.string.common_username), wanBean.getUserInfo().getUsername()).b(getString(R.string.common_password), wanBean.getUserInfo().getPassword()).c(getString(R.string.common_edit), new p1(this)).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        N8();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    private void P8(int i10) {
        MeshTemplateErrorPageFragment.a z10;
        String string;
        MeshTemplateErrorPageFragment.b y0Var;
        if (-2142 == i10) {
            z10 = new MeshTemplateErrorPageFragment.a().A(w5(i10)).B(true, new q0(this)).x(getString(R.string.trouble_shooting_ipv6_dns_addr_get_fail)).e(getString(R.string.trouble_shooting_do_the_following)).f(s5(R.string.trouble_shooting_ipv6_set_dns_addr_manually, getString(R.string.trouble_shooting_ipv6_dns_address), new r0(this))).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new s0(this));
            string = getString(R.string.quicksetup_common_contact_us_problem);
            y0Var = new t0(this);
        } else {
            QsWanBean wanBean = this.f77876p.b().getWanBean();
            z10 = new MeshTemplateErrorPageFragment.a().A(w5(i10)).B(true, new u0(this)).x(getString(R.string.trouble_shooting_ipv6_not_connected)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_1)).l(q5(), new v0(this)).n(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_3)).o(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_4)).p(r5(R.string.trouble_shooting_ipv6_check_assigned_type, getString(z5((wanBean == null || wanBean.getIpv6() == null) ? null : wanBean.getIpv6().getLanAssignedType())))).q(s5(R.string.onboarding_optimize_dynamic_ip_error_tip_8, getString(R.string.advanced_ipv6_assigned_type_title), new w0(this))).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new x0(this));
            string = getString(R.string.quicksetup_common_contact_us_problem);
            y0Var = new y0(this);
        }
        A1(z10.C(string, y0Var).a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    private void Q8(@NonNull String str) {
        QsWanBean wanBean = this.f77876p.b().getWanBean();
        MeshTemplateErrorPageFragment.a C = new MeshTemplateErrorPageFragment.a().B(true, new n2(this)).x(getString(R.string.trouble_shooting_ipv6_not_connected)).e(getString(R.string.trouble_shooting_do_the_following)).f(r5(R.string.trouble_shooting_ipv6_check_assigned_type, getString(z5((wanBean == null || wanBean.getIpv6() == null) ? null : wanBean.getIpv6().getLanAssignedType())))).g(s5(R.string.onboarding_optimize_dynamic_ip_error_tip_8, getString(R.string.advanced_ipv6_assigned_type_title), new o2(this))).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new p2(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new q2(this));
        C.A(t5(str));
        A1(C.a());
    }

    private MeshTemplateErrorPageFragment.a R5(@NonNull String str) {
        return new MeshTemplateErrorPageFragment.a().A(S5(str)).B(true, new y(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_1)).l(q5(), new z(this)).n(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_3)).o(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_4)).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new a0(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new b0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S6() {
        this.f77875o.y3(this.f77876p.b().isWifiSaved());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public void S8(String str) {
        if (str != null) {
            td.a.g("internet_detect_error_code", str);
            char c10 = 65535;
            switch (str.hashCode()) {
                case -2037935840:
                    if (str.equals(j.f75282d)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1957422987:
                    if (str.equals(t0.M5)) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -1723770409:
                    if (str.equals(j.f75287i)) {
                        c10 = 2;
                        break;
                    }
                    break;
                case -1462794385:
                    if (str.equals(t0.G5)) {
                        c10 = 3;
                        break;
                    }
                    break;
                case -419979801:
                    if (str.equals(j.f75285g)) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 1687382475:
                    if (str.equals(t0.M4)) {
                        c10 = 5;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    M2();
                    return;
                case 1:
                    H2();
                    return;
                case 2:
                    if (this.f77875o.L1()) {
                        c6();
                        return;
                    }
                    break;
                case 3:
                    if (this.f77875o.L1()) {
                        G2();
                        return;
                    }
                    break;
                case 4:
                    L2(false);
                    return;
                case 5:
                    E2();
                    return;
                default:
                    return;
            }
            K2(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T6(Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            ((l) this.f77872l).m(this.f77875o.B0());
            ((l) this.f77872l).g(this.f77874n);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U7(View view) {
        W8(49);
    }

    private MeshTemplateErrorPageFragment.a V5(@NonNull String str) {
        QsWanBean wanBean = this.f77876p.b().getWanBean();
        if (wanBean == null || wanBean.getIpv6() == null || wanBean.getIpv6().getUserInfoBean() == null || TextUtils.isEmpty(wanBean.getIpv6().getUserInfoBean().getUsername())) {
            return new MeshTemplateErrorPageFragment.a().A(a.d.f59622w3).B(true, new z2(this)).x(getString(R.string.onboarding_optimize_pppoe_error_title, getString(A5(str)))).e(getString(R.string.trouble_shooting_do_the_following)).f(s5(R.string.onboarding_optimize_pppoe_error_tip_1, getString(R.string.onboarding_optimize_pppoe_error_tip_2), new a3(this)));
        }
        return new MeshTemplateErrorPageFragment.a().A(a.d.f59616v3).B(true, new b3(this)).x(getString(R.string.onboarding_optimize_pppoe_error_title, getString(A5(str)))).e(getString(R.string.trouble_shooting_do_the_following)).f(r5(R.string.onboarding_optimize_pppoe_error_tip_3, getString(A5(str)))).b(getString(R.string.common_username), wanBean.getIpv6().getUserInfoBean().getUsername()).b(getString(R.string.common_password), wanBean.getIpv6().getUserInfoBean().getPassword()).c(getString(R.string.common_edit), new d3(this)).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V6(View view) {
        X8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    private MeshTemplateErrorPageFragment.a W5() {
        return new MeshTemplateErrorPageFragment.a().A(a.d.f59604t3).B(true, new j2(this)).x(getString(R.string.trouble_shooting_ipv6_not_connected)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_1)).l(q5(), new k2(this)).n(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_3)).o(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_4)).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new l2(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new m2(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    private String X5() {
        return this.f77873m.isSupportCombo() ? l6() ? a.d.f59495b2 : a.d.f59501c2 : l6() ? a.d.V1 : a.d.W1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    private void X8(int i10) {
        this.f77875o.E2();
        W8(i10);
    }

    private int Y5() {
        OnboardingDeviceModel onboardingDeviceModel = this.f77873m;
        return onboardingDeviceModel == null ? R.drawable.svg_lan_router_unplugged : onboardingDeviceModel.getRouterUnpluggedRes();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        N8();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        N8();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z7(View view) {
        W8(51);
    }

    private String a6(@NonNull String str) {
        return "v6_plus".equals(str) ? a.d.H2 : a.d.J2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    private void a9(boolean z10, int i10) {
        A1((z10 ? W5() : (i10 == -2002 || i10 == -2001) ? V5("pppoev6") : new MeshTemplateErrorPageFragment.a().A(a.d.f59610u3).B(true, new g0(this)).x(getString(R.string.trouble_shooting_ipv6_not_connected)).e(getString(R.string.trouble_shooting_do_the_following)).f(r5(R.string.onboarding_optimize_dynamic_ip_error_tip_7, getString(R.string.advanced_pppoe))).g(s5(R.string.onboarding_optimize_dynamic_ip_error_tip_8, getString(R.string.advanced_internet_connection_type), new h0(this))).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new i0(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new j0(this))).a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    private void b9() {
        MeshTemplateErrorPageFragment.b bVar;
        String str;
        MeshTemplateErrorPageFragment.a aVar;
        if (Objects.equals(this.f77875o.g0(), 1)) {
            if (this.f77875o.y1()) {
                aVar = new MeshTemplateErrorPageFragment.a().A(M5()).B(true, new l3(this)).x(getString(R.string.onboarding_ethernet_not_connected)).e(getString(R.string.quicksetup_no_wan_make_sure)).j(getString(R.string.onboarding_optimize_router_unplugged_tip1)).k(getString(R.string.onboarding_optimize_router_unplugged_tip2)).n(getString(R.string.onboarding_optimize_router_unplugged_tip3)).o(getString(R.string.onboarding_optimize_router_unplugged_tip4)).p(getString(R.string.quicksetup_combo_not_connect)).d(R.drawable.svg_sfp_port_modem_unplugged).z(getString(R.string.common_try_again), new v3(this));
                str = getString(R.string.quicksetup_common_contact_us_problem);
                bVar = new w3(this);
            } else if (this.f77875o.z1()) {
                aVar = new MeshTemplateErrorPageFragment.a().A(X5()).B(true, new x3(this)).x(getString(R.string.onboarding_ethernet_not_connected)).e(getString(R.string.quicksetup_no_wan_make_sure)).j(getString(R.string.onboarding_optimize_router_unplugged_tip9)).k(getString(R.string.onboarding_optimize_router_unplugged_tip12)).n(getString(R.string.onboarding_optimize_router_unplugged_tip3)).o(getString(R.string.onboarding_optimize_router_unplugged_tip4)).p(getString(R.string.quicksetup_combo_not_connect)).d(R.drawable.svg_sfp_port_router_unplugged).z(getString(R.string.common_try_again), new b(this));
                str = getString(R.string.quicksetup_common_contact_us_problem);
                bVar = new c(this);
            } else {
                aVar = new MeshTemplateErrorPageFragment.a().A(O5()).B(true, new d(this)).x(getString(R.string.onboarding_optimize_router_unplugged_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.quicksetup_no_wan_no_modem)).n(getString(R.string.onboarding_optimize_router_unplugged_tip3)).o(getString(R.string.onboarding_optimize_router_unplugged_tip4)).p(getString(R.string.quicksetup_combo_not_connect)).d(R.drawable.svg_sfp_port_ethernet_outlet_unplugged).z(getString(R.string.common_try_again), new e(this));
                str = getString(R.string.quicksetup_common_contact_us_problem);
                bVar = new f(this);
            }
        } else if (this.f77875o.y1()) {
            aVar = new MeshTemplateErrorPageFragment.a().A(M5()).B(true, new g(this)).x(getString(R.string.onboarding_ethernet_not_connected)).e(getString(R.string.quicksetup_no_wan_make_sure)).j(getString(R.string.onboarding_optimize_router_unplugged_tip1)).n(getString(R.string.quicksetup_no_wan_modem)).p(getString(R.string.onboarding_optimize_router_unplugged_tip5)).d(N5()).z(getString(R.string.common_try_again), new m3(this));
            str = getString(R.string.quicksetup_common_contact_us_problem);
            bVar = new o3(this);
        } else if (this.f77875o.z1()) {
            aVar = new MeshTemplateErrorPageFragment.a().A(X5()).B(true, new p3(this)).x(getString(R.string.onboarding_ethernet_not_connected)).e(getString(R.string.quicksetup_no_wan_make_sure)).j(getString(R.string.onboarding_optimize_router_unplugged_tip9)).n(getString(R.string.onboarding_optimize_router_unplugged_tip10)).p(getString(R.string.onboarding_optimize_router_unplugged_tip11)).d(Y5()).z(getString(R.string.common_try_again), new q3(this));
            str = getString(R.string.quicksetup_common_contact_us_problem);
            bVar = new r3(this);
        } else {
            aVar = new MeshTemplateErrorPageFragment.a().A(O5()).B(true, new s3(this)).x(getString(R.string.onboarding_optimize_router_unplugged_title)).e(getString(R.string.quicksetup_no_wan_no_modem)).d(y5()).z(getString(R.string.common_try_again), new t3(this));
            str = getString(R.string.quicksetup_common_contact_us_problem);
            bVar = new u3(this);
        }
        A1(aVar.C(str, bVar).a());
    }

    private void c6() {
        String str;
        String str2 = "";
        if (this.f77876p.b().getMasterResult() == null || this.f77876p.b().getMasterResult().getWireless() == null) {
            str = str2;
        } else {
            QsWirelessBean wireless = this.f77876p.b().getMasterResult().getWireless();
            String ssid = wireless.getSsid() == null ? str2 : wireless.getSsid();
            if (wireless.getPassword() != null) {
                str2 = wireless.getPassword();
            }
            str = str2;
            str2 = ssid;
        }
        if (this.f77877q != null) {
            MeshWifiConnectFailedFragment k32 = MeshWifiConnectFailedFragment.k3(str2, str);
            k32.l3(new l1(this));
            this.f77877q.g(k32, k32.getClass().getName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d8(View view) {
        X8(49);
    }

    private void d9(@NonNull String str) {
        QsWanBean wanBean = this.f77876p.b().getWanBean();
        A1(new MeshTemplateErrorPageFragment.a().A(a6(str)).B(true, new k0(this)).x(getString(R.string.trouble_shooting_ipv6_not_connected)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_1)).l(q5(), new l0(this)).n(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_3)).o(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_4)).p(r5(R.string.trouble_shooting_ipv6_check_assigned_type, getString(z5((wanBean == null || wanBean.getIpv6() == null) ? null : wanBean.getIpv6().getLanAssignedType())))).q(s5(R.string.onboarding_optimize_dynamic_ip_error_tip_8, getString(R.string.advanced_ipv6_assigned_type_title), new m0(this))).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new n0(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new p0(this)).a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public void f6(k<InternetBean> kVar) {
        InternetComboBean internetComboBean;
        MeshInfoBean meshInfoBean;
        this.f77875o.V2(0);
        if (kVar == null || kVar.c() == null) {
            meshInfoBean = this.f76916v;
            internetComboBean = null;
        } else {
            meshInfoBean = this.f76916v;
            internetComboBean = kVar.c().getCombo();
        }
        meshInfoBean.setInternetComboBean(internetComboBean);
        if (kVar == null || !kVar.j()) {
            sk.c.k().v(a.b.f59301n, a.C0470a.V, a.c.Q1);
            V8();
            return;
        }
        H8(kVar.c());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void f7(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f76913z == null) {
            f76913z = new c();
        }
        if (!f76913z.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/internetdetect/MeshInternetDetectBaseFragment", "lambda$showConnectModemGuideFragment$122", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    private void f9() {
        if (this.f77875o.A1() && l6() && this.f77875o.H1() && this.f76916v.getDeviceVersion() < 1) {
            this.f77875o.l3(false);
        } else if (!l6() && this.f77875o.H1()) {
            this.f77875o.l3(false);
        }
    }

    /* access modifiers changed from: private */
    public void g6(k<Boolean> kVar) {
        if (kVar == null || !kVar.j()) {
            I8();
            return;
        }
        this.f77875o.i3(false);
        QsWanBean wanBean = this.f77876p.b().getWanBean();
        p5("dynamic_ip".equals(wanBean == null ? null : wanBean.getDialType()) ? 5 : 20);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void g7(TPModalBottomSheet tPModalBottomSheet, View view) {
        tn a10 = tn.a(view);
        a10.f85534b.setOnClickListener(new n(tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f85538f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public void h6(k<Boolean> kVar) {
        if (kVar == null || !kVar.j()) {
            I8();
            return;
        }
        this.f77875o.i3(false);
        p5(5);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h7(View view) {
        W8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        N8();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public void m6() {
        if (this.f77877q != null) {
            this.f77876p.b().setMeshInfoBean(this.f76916v);
            this.f77877q.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        N8();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    private void o5() {
        this.f77875o.z3();
        InternetBean s02 = this.f77875o.s0();
        if (s02 == null || (!InternetBean.LinkStatus.PLUGGED.equals(s02.getLinkStatus()) && this.f77876p.b().getAppOnboardingMode() != EnumOperationMode.MODE_DSL_MODEM)) {
            p5((long) this.f77875o.n0());
        } else {
            H8(s02);
        }
        this.f77875o.I2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        W8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r6(View view) {
        W8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s7(View view) {
        X8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    private String t5(@NonNull String str) {
        str.hashCode();
        return !str.equals(DialType.IPV6_6RD) ? !str.equals("6to4") ? a.d.f59592r3 : a.d.f59598s3 : a.d.f59628x3;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        W8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        N8();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    private String w5(int i10) {
        return -2142 == i10 ? a.d.S2 : a.d.R2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        N8();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x7(View view) {
        X8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    private int y5() {
        OnboardingDeviceModel onboardingDeviceModel = this.f77873m;
        return onboardingDeviceModel == null ? R.drawable.svg_lan_ethernet_outlet_unplugged : onboardingDeviceModel.getEthernetOutletUnpluggedRes();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z6(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        W8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z7(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z8(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        W8(51);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int A5(@androidx.annotation.NonNull java.lang.String r2) {
        /*
            r1 = this;
            int r0 = r2.hashCode()
            switch(r0) {
                case -2081758056: goto L_0x00b9;
                case -1322525251: goto L_0x00ae;
                case -1011595271: goto L_0x00a4;
                case -520995594: goto L_0x0099;
                case -365495994: goto L_0x008f;
                case -285428441: goto L_0x0084;
                case 109850: goto L_0x0079;
                case 3269186: goto L_0x006f;
                case 3447932: goto L_0x0065;
                case 106882114: goto L_0x005b;
                case 106882118: goto L_0x0050;
                case 313284348: goto L_0x0045;
                case 1238769324: goto L_0x0039;
                case 1242019229: goto L_0x002d;
                case 1496580591: goto L_0x0021;
                case 1504766824: goto L_0x0015;
                case 2125908816: goto L_0x0009;
                default: goto L_0x0007;
            }
        L_0x0007:
            goto L_0x00c3
        L_0x0009:
            java.lang.String r0 = "map_e_ipv6_option"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 8
            goto L_0x00c4
        L_0x0015:
            java.lang.String r0 = "ds_lite_xpass"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 14
            goto L_0x00c4
        L_0x0021:
            java.lang.String r0 = "ds_lite_other"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 12
            goto L_0x00c4
        L_0x002d:
            java.lang.String r0 = "map_e_ocn"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 9
            goto L_0x00c4
        L_0x0039:
            java.lang.String r0 = "ds_lite_v6_connect"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 15
            goto L_0x00c4
        L_0x0045:
            java.lang.String r0 = "map_e_v6_plus"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 7
            goto L_0x00c4
        L_0x0050:
            java.lang.String r0 = "pppoe"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 1
            goto L_0x00c4
        L_0x005b:
            java.lang.String r0 = "pppoa"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 0
            goto L_0x00c4
        L_0x0065:
            java.lang.String r0 = "pptp"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 5
            goto L_0x00c4
        L_0x006f:
            java.lang.String r0 = "l2tp"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 4
            goto L_0x00c4
        L_0x0079:
            java.lang.String r0 = "ocn"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 10
            goto L_0x00c4
        L_0x0084:
            java.lang.String r0 = "dynamic_ip"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 16
            goto L_0x00c4
        L_0x008f:
            java.lang.String r0 = "pppoev6"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 2
            goto L_0x00c4
        L_0x0099:
            java.lang.String r0 = "ds_lite_transix"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 13
            goto L_0x00c4
        L_0x00a4:
            java.lang.String r0 = "v6_plus"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 6
            goto L_0x00c4
        L_0x00ae:
            java.lang.String r0 = "dslite"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 11
            goto L_0x00c4
        L_0x00b9:
            java.lang.String r0 = "static_ip"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 3
            goto L_0x00c4
        L_0x00c3:
            r2 = -1
        L_0x00c4:
            switch(r2) {
                case 0: goto L_0x00ff;
                case 1: goto L_0x00fb;
                case 2: goto L_0x00fb;
                case 3: goto L_0x00f7;
                case 4: goto L_0x00f3;
                case 5: goto L_0x00ef;
                case 6: goto L_0x00eb;
                case 7: goto L_0x00e7;
                case 8: goto L_0x00e3;
                case 9: goto L_0x00df;
                case 10: goto L_0x00db;
                case 11: goto L_0x00d7;
                case 12: goto L_0x00d7;
                case 13: goto L_0x00d3;
                case 14: goto L_0x00cf;
                case 15: goto L_0x00cb;
                default: goto L_0x00c7;
            }
        L_0x00c7:
            r2 = 2131951933(0x7f13013d, float:1.9540294E38)
            return r2
        L_0x00cb:
            r2 = 2131953403(0x7f1306fb, float:1.9543276E38)
            return r2
        L_0x00cf:
            r2 = 2131953404(0x7f1306fc, float:1.9543278E38)
            return r2
        L_0x00d3:
            r2 = 2131953402(0x7f1306fa, float:1.9543274E38)
            return r2
        L_0x00d7:
            r2 = 2131952006(0x7f130186, float:1.9540443E38)
            return r2
        L_0x00db:
            r2 = 2131952013(0x7f13018d, float:1.9540457E38)
            return r2
        L_0x00df:
            r2 = 2131953408(0x7f130700, float:1.9543286E38)
            return r2
        L_0x00e3:
            r2 = 2131953407(0x7f1306ff, float:1.9543284E38)
            return r2
        L_0x00e7:
            r2 = 2131953410(0x7f130702, float:1.954329E38)
            return r2
        L_0x00eb:
            r2 = 2131952020(0x7f130194, float:1.954047E38)
            return r2
        L_0x00ef:
            r2 = 2131958793(0x7f131c09, float:1.9554208E38)
            return r2
        L_0x00f3:
            r2 = 2131952011(0x7f13018b, float:1.9540453E38)
            return r2
        L_0x00f7:
            r2 = 2131952131(0x7f130203, float:1.9540696E38)
            return r2
        L_0x00fb:
            r2 = 2131952117(0x7f1301f5, float:1.9540668E38)
            return r2
        L_0x00ff:
            r2 = 2131959097(0x7f131d39, float:1.9554825E38)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.MeshInternetDetectBaseFragment.A5(java.lang.String):int");
    }

    /* access modifiers changed from: protected */
    public MeshTemplateErrorPageFragment.a B5(@NonNull String str) {
        QsWanBean wanBean = this.f77876p.b().getWanBean();
        return new MeshTemplateErrorPageFragment.a().A(L5(str)).B(true, new e3(this)).x(getString(R.string.onboarding_optimize_l2tp_error_title, getString(R.string.advanced_vpn_server))).e(getString(R.string.trouble_shooting_do_the_following)).f(getString(R.string.onboarding_optimize_l2tp_error_tip_1, getString(A5(str)))).b(getString(R.string.advanced_vpn_server), (wanBean == null || wanBean.getUserInfo() == null) ? "" : wanBean.getUserInfo().getVpnServer()).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new f3(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new g3(this));
    }

    /* access modifiers changed from: protected */
    public MeshTemplateErrorPageFragment.a C5(@NonNull String str) {
        MeshTemplateErrorPageFragment.a f10;
        QsWanBean wanBean = this.f77876p.b().getWanBean();
        if (wanBean == null || wanBean.getUserInfo() == null || TextUtils.isEmpty(wanBean.getUserInfo().getUsername())) {
            f10 = new MeshTemplateErrorPageFragment.a().A(I5(str)).B(true, new b2(this)).x(getString(R.string.onboarding_optimize_pppoe_error_title, getString(A5(str)))).e(getString(R.string.trouble_shooting_do_the_following)).f(s5(R.string.onboarding_optimize_pppoe_error_tip_1, getString(R.string.onboarding_optimize_pppoe_error_tip_2), new c2(this)));
        } else {
            f10 = new MeshTemplateErrorPageFragment.a().A(F5(str)).B(true, new d2(this)).x(getString(R.string.onboarding_optimize_pppoe_error_title, getString(A5(str)))).e(getString(R.string.trouble_shooting_do_the_following)).f(getString(R.string.onboarding_optimize_pppoe_error_tip_3, getString(A5(str)))).b(getString(R.string.common_username), wanBean.getUserInfo().getUsername()).b(getString(R.string.common_password), wanBean.getUserInfo().getPassword()).c(getString(R.string.common_edit), new e2(this));
        }
        return f10.h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5));
    }

    /* access modifiers changed from: protected */
    public MeshTemplateErrorPageFragment.a E5(@NonNull String str) {
        QsWanBean wanBean = this.f77876p.b().getWanBean();
        String str2 = "";
        MeshTemplateErrorPageFragment.a b10 = new MeshTemplateErrorPageFragment.a().A(K5(str)).B(true, new t(this)).x(getString(R.string.onboarding_optimize_l2tp_error_title, getString(R.string.onboarding_optimize_l2tp_error_tip_2))).e(getString(R.string.trouble_shooting_do_the_following)).f(getString(R.string.onboarding_optimize_static_ip_error_tip_1)).b(getString(R.string.advanced_ip), (wanBean == null || wanBean.getIpInfo() == null) ? str2 : wanBean.getIpInfo().getIp()).b(getString(R.string.advanced_subnet_mask), (wanBean == null || wanBean.getIpInfo() == null) ? str2 : wanBean.getIpInfo().getMask()).b(getString(R.string.advanced_default_gateway), (wanBean == null || wanBean.getIpInfo() == null) ? str2 : wanBean.getIpInfo().getGateway()).b(getString(R.string.advanced_primary_dns), (wanBean == null || wanBean.getIpInfo() == null) ? str2 : wanBean.getIpInfo().getDns1());
        String string = getString(R.string.advanced_alternate_dns);
        if (!(wanBean == null || wanBean.getIpInfo() == null)) {
            str2 = wanBean.getIpInfo().getDns2();
        }
        return b10.b(string, str2).c(getString(R.string.common_edit), new u(this)).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new v(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new x(this));
    }

    /* access modifiers changed from: protected */
    public String F5(@NonNull String str) {
        return "pptp".equals(str) ? a.d.f59562m3 : a.d.f59520f3;
    }

    /* access modifiers changed from: protected */
    public String G5(@NonNull String str) {
        return "pptp".equals(str) ? a.d.f59550k3 : a.d.f59508d3;
    }

    /* access modifiers changed from: protected */
    public String H5(@NonNull String str) {
        return "pptp".equals(str) ? a.d.f59580p3 : a.d.f59538i3;
    }

    /* access modifiers changed from: protected */
    public abstract void H8(InternetBean internetBean);

    /* access modifiers changed from: protected */
    public String I5(@NonNull String str) {
        return "pptp".equals(str) ? a.d.f59568n3 : a.d.f59526g3;
    }

    /* access modifiers changed from: protected */
    public abstract void I8();

    /* access modifiers changed from: protected */
    public String J5(@NonNull String str) {
        return "pptp".equals(str) ? a.d.f59556l3 : a.d.f59514e3;
    }

    /* access modifiers changed from: protected */
    public abstract void J8();

    /* access modifiers changed from: protected */
    public String K5(@NonNull String str) {
        return "pptp".equals(str) ? a.d.f59586q3 : a.d.f59544j3;
    }

    /* access modifiers changed from: protected */
    public String L5(@NonNull String str) {
        return "pptp".equals(str) ? a.d.f59574o3 : a.d.f59532h3;
    }

    /* access modifiers changed from: protected */
    public void L8() {
        A1(new MeshTemplateErrorPageFragment.a().A(l6() ? a.d.f59627x2 : a.d.f59633y2).B(true, new h3(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_1)).l(q5(), new i3(this)).n(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_3)).o(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_4)).p(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).q(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_6)).z(getString(R.string.common_try_again), new j3(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new k3(this)).a());
    }

    /* access modifiers changed from: protected */
    public void N8() {
        new TPModalBottomSheet.Builder().z(false).A(R.drawable.mp_svg_nav_info).m(R.drawable.mp_svg_cross_circle_surface).j(R.string.talkback_close).f(R.layout.sheet_connect_modem_guide).u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).g(new q1()).L(getChildFragmentManager(), "ConnectModemGuideFragment");
    }

    /* access modifiers changed from: protected */
    public void O8(@NonNull String str, boolean z10) {
        MeshTemplateErrorPageFragment.a aVar;
        MeshTemplateErrorPageFragment.a aVar2;
        MeshTemplateErrorPageFragment.b bVar;
        String str2;
        QsWanBean wanBean = this.f77876p.b().getWanBean();
        boolean z11 = false;
        boolean z12 = DialType.DS_LITE_TRANSIX.equals(str) || DialType.DS_LITE_XPASS.equals(str) || DialType.DS_LITE_V6_CONNECT.equals(str);
        CharSequence r52 = z12 ? r5(R.string.onboarding_optimize_dynamic_ip_error_tip_7, getString(A5(str))) : v5(str);
        if (wanBean != null && "auto".equals(wanBean.getAftrType())) {
            z11 = true;
        }
        CharSequence s52 = (z12 || z11) ? s5(R.string.onboarding_optimize_dslite_error_tip_3, getString(R.string.advanced_internet_connection_type), new a1(this)) : getString(R.string.onboarding_optimize_dslite_error_tip_2);
        if (z10) {
            aVar2 = aVar.B(true, new b1(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_1)).l(q5(), new c1(this)).n(r52).o(s52).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new d1(this));
            str2 = getString(R.string.quicksetup_common_contact_us_problem);
            bVar = new e1(this);
        } else {
            aVar = new MeshTemplateErrorPageFragment.a();
            aVar2 = aVar.B(true, new f1(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_1)).l(q5(), new g1(this)).n(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_3)).o(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_4)).p(r52).q(s52).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new h1(this));
            str2 = getString(R.string.quicksetup_common_contact_us_problem);
            bVar = new i1(this);
        }
        MeshTemplateErrorPageFragment.a C = aVar2.C(str2, bVar);
        if (!z12 && wanBean != null && !TextUtils.isEmpty(wanBean.getAftrName())) {
            C.b(getString(R.string.advanced_ipv4_ds_lite_aftr_name), wanBean.getAftrName()).c(getString(R.string.common_edit), new j1(this));
        }
        C.A(x5(z10, z11));
        A1(C.a());
    }

    /* access modifiers changed from: protected */
    public String Q5(@NonNull String str) {
        return "pppoa".equals(str) ? a.d.f59496b3 : a.d.X2;
    }

    /* access modifiers changed from: protected */
    public void R8(@NonNull String str, boolean z10) {
        String str2;
        MeshTemplateErrorPageFragment.a aVar;
        MeshTemplateErrorPageFragment.b bVar;
        if (z10) {
            aVar = new MeshTemplateErrorPageFragment.a().A(u5(str, true)).B(true, new r1(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_1)).l(q5(), new s1(this)).n(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_3)).o(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_4)).p(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).q(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_6)).z(getString(R.string.common_try_again), new t1(this));
            str2 = getString(R.string.quicksetup_common_contact_us_problem);
            bVar = new u1(this);
        } else {
            aVar = new MeshTemplateErrorPageFragment.a().A(u5(str, false)).B(true, new w1(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_1)).l(q5(), new x1(this)).n(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_3)).o(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_4)).p(r5(R.string.onboarding_optimize_dynamic_ip_error_tip_7, getString(A5(str)))).q(s5(R.string.onboarding_optimize_dynamic_ip_error_tip_8, getString(R.string.advanced_internet_connection_type), new y1(this))).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new z1(this));
            str2 = getString(R.string.quicksetup_common_contact_us_problem);
            bVar = new a2(this);
        }
        A1(aVar.C(str2, bVar).a());
    }

    /* access modifiers changed from: protected */
    public String S5(@NonNull String str) {
        return "pppoa".equals(str) ? a.d.Z2 : a.d.V2;
    }

    /* access modifiers changed from: protected */
    public String T5(@NonNull String str) {
        return "pppoa".equals(str) ? a.d.f59502c3 : a.d.Y2;
    }

    /* access modifiers changed from: protected */
    public void T8(String str, boolean z10, int i10) {
        if (i10 == -2131) {
            U8();
        } else if (str != null) {
            d6(str, z10, i10);
        } else {
            R8("dynamic_ip", false);
        }
    }

    /* access modifiers changed from: protected */
    public String U5(@NonNull String str) {
        return "pppoa".equals(str) ? a.d.f59490a3 : a.d.W2;
    }

    /* access modifiers changed from: protected */
    public void U8() {
        A1(new MeshTemplateErrorPageFragment.a().A(a.d.E2).B(true, new f2(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.quicksetup_hathway_ip_failed_hint)).z(getString(R.string.common_try_again), new h2(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new i2(this)).a());
    }

    /* access modifiers changed from: protected */
    public void V8() {
        this.f76915u = 0;
        if (this.f77874n == EnumOperationMode.MODE_AP) {
            M8();
        } else {
            b9();
        }
    }

    /* access modifiers changed from: protected */
    public abstract void W8(int i10);

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0094, code lost:
        r6 = r6.C(r7, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0099, code lost:
        r6 = E5(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x009e, code lost:
        r6 = new com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment.a().A(H5(r6)).B(true, new com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.s2(r5)).x(getString(com.tplink.tpm5.R.string.onboarding_optimize_l2tp_error_title, getString(com.tplink.tpm5.R.string.onboarding_optimize_l2tp_error_tip_2))).e(getString(com.tplink.tpm5.R.string.trouble_shooting_do_the_following)).f(getString(com.tplink.tpm5.R.string.trouble_shooting_configure_static_ip)).h(getString(com.tplink.tpm5.R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(com.tplink.tpm5.R.string.common_try_again), new com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.t2(r5));
        r7 = getString(com.tplink.tpm5.R.string.quicksetup_common_contact_us_problem);
        r8 = new com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.u2(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x00fd, code lost:
        r6 = B5(r6);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Y8(@androidx.annotation.NonNull java.lang.String r6, boolean r7, int r8) {
        /*
            r5 = this;
            if (r7 == 0) goto L_0x0008
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r6 = r5.D5(r6)
            goto L_0x0106
        L_0x0008:
            r7 = -2121(0xfffffffffffff7b7, float:NaN)
            if (r8 == r7) goto L_0x0102
            r7 = -2111(0xfffffffffffff7c1, float:NaN)
            if (r8 == r7) goto L_0x0102
            r7 = 2131959010(0x7f131ce2, float:1.9554648E38)
            r0 = 2131953298(0x7f130692, float:1.9543063E38)
            r1 = 2131958260(0x7f1319f4, float:1.9553127E38)
            r2 = 2131960425(0x7f132269, float:1.9557518E38)
            r3 = 1
            switch(r8) {
                case -2125: goto L_0x00fd;
                case -2124: goto L_0x009e;
                case -2123: goto L_0x0099;
                default: goto L_0x0020;
            }
        L_0x0020:
            switch(r8) {
                case -2115: goto L_0x00fd;
                case -2114: goto L_0x009e;
                case -2113: goto L_0x0099;
                default: goto L_0x0023;
            }
        L_0x0023:
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r8 = new com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a
            r8.<init>()
            java.lang.String r4 = r5.J5(r6)
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r8 = r8.A(r4)
            com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.v2 r4 = new com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.v2
            r4.<init>(r5)
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r8 = r8.B(r3, r4)
            r3 = 2131960485(0x7f1322a5, float:1.955764E38)
            java.lang.String r3 = r5.getString(r3)
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r8 = r8.x(r3)
            java.lang.String r2 = r5.getString(r2)
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r8 = r8.e(r2)
            int r6 = r5.A5(r6)
            java.lang.String r6 = r5.getString(r6)
            r2 = 2131958262(0x7f1319f6, float:1.9553131E38)
            java.lang.CharSequence r6 = r5.r5(r2, r6)
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r6 = r8.f(r6)
            r8 = 2131951960(0x7f130158, float:1.954035E38)
            java.lang.String r8 = r5.getString(r8)
            com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.w2 r2 = new com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.w2
            r2.<init>(r5)
            r3 = 2131958263(0x7f1319f7, float:1.9553133E38)
            java.lang.CharSequence r8 = r5.s5(r3, r8, r2)
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r6 = r6.g(r8)
            java.lang.String r8 = r5.getString(r1)
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r6 = r6.h(r8)
            java.lang.String r8 = r5.getString(r0)
            com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.x2 r0 = new com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.x2
            r0.<init>(r5)
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r6 = r6.z(r8, r0)
            java.lang.String r7 = r5.getString(r7)
            com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.y2 r8 = new com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.y2
            r8.<init>(r5)
        L_0x0094:
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r6 = r6.C(r7, r8)
            goto L_0x0106
        L_0x0099:
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r6 = r5.E5(r6)
            goto L_0x0106
        L_0x009e:
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r8 = new com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a
            r8.<init>()
            java.lang.String r6 = r5.H5(r6)
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r6 = r8.A(r6)
            com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.s2 r8 = new com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.s2
            r8.<init>(r5)
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r6 = r6.B(r3, r8)
            java.lang.Object[] r8 = new java.lang.Object[r3]
            r3 = 2131958273(0x7f131a01, float:1.9553154E38)
            java.lang.String r3 = r5.getString(r3)
            r4 = 0
            r8[r4] = r3
            r3 = 2131958274(0x7f131a02, float:1.9553156E38)
            java.lang.String r8 = r5.getString(r3, r8)
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r6 = r6.x(r8)
            java.lang.String r8 = r5.getString(r2)
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r6 = r6.e(r8)
            r8 = 2131960402(0x7f132252, float:1.9557472E38)
            java.lang.String r8 = r5.getString(r8)
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r6 = r6.f(r8)
            java.lang.String r8 = r5.getString(r1)
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r6 = r6.h(r8)
            java.lang.String r8 = r5.getString(r0)
            com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.t2 r0 = new com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.t2
            r0.<init>(r5)
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r6 = r6.z(r8, r0)
            java.lang.String r7 = r5.getString(r7)
            com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.u2 r8 = new com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.u2
            r8.<init>(r5)
            goto L_0x0094
        L_0x00fd:
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r6 = r5.B5(r6)
            goto L_0x0106
        L_0x0102:
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment$a r6 = r5.C5(r6)
        L_0x0106:
            com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment r6 = r6.a()
            r5.A1(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.MeshInternetDetectBaseFragment.Y8(java.lang.String, boolean, int):void");
    }

    /* access modifiers changed from: protected */
    public String Z5(@NonNull String str) {
        return "ipoa".equals(str) ? a.d.U2 : a.d.T2;
    }

    /* access modifiers changed from: protected */
    public void Z8(@NonNull String str, boolean z10, int i10) {
        A1((z10 ? R5(str) : (i10 == -2105 || i10 == -2101) ? P5(str) : new MeshTemplateErrorPageFragment.a().A(U5(str)).B(true, new h(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_1)).l(q5(), new i(this)).n(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_3)).o(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_4)).p(r5(R.string.onboarding_optimize_dynamic_ip_error_tip_7, getString(A5(str)))).q(s5(R.string.onboarding_optimize_dynamic_ip_error_tip_8, getString(R.string.advanced_internet_connection_type), new j(this))).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new k(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new m(this))).a());
    }

    /* access modifiers changed from: protected */
    public void b6() {
        this.f77875o.d3(true);
        if (this.f77875o.A1()) {
            this.f77875o.l3(true);
        }
        if (l6() || !"online".equals(this.f76916v.getMasterInternetStatus())) {
            m6();
            return;
        }
        ((hd) this.f21616j).f82408e.setText(R.string.quicksetup_create_new_network_online);
        this.f21617k.postDelayed(new n3(this), 1000);
    }

    /* access modifiers changed from: protected */
    public void c2(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment) {
        this.f77875o.y3(this.f77876p.b().isWifiSaved());
    }

    /* access modifiers changed from: protected */
    public void c9(@NonNull String str) {
        QsWanBean wanBean = this.f77876p.b().getWanBean();
        MeshTemplateErrorPageFragment.a e10 = new MeshTemplateErrorPageFragment.a().A(Z5(str)).B(true, new v1(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following));
        Object[] objArr = new Object[1];
        objArr[0] = getString("static_ip".equals(str) ? R.string.advanced_static_ip : R.string.quicksetup_ip_setting_ipoa);
        MeshTemplateErrorPageFragment.a f10 = e10.f(getString(R.string.onboarding_optimize_static_ip_error_tip_1, objArr));
        String str2 = "";
        MeshTemplateErrorPageFragment.a b10 = f10.b(getString(R.string.advanced_ip), (wanBean == null || wanBean.getIpInfo() == null) ? str2 : wanBean.getIpInfo().getIp()).b(getString(R.string.advanced_subnet_mask), (wanBean == null || wanBean.getIpInfo() == null) ? str2 : wanBean.getIpInfo().getMask()).b(getString(R.string.advanced_default_gateway), (wanBean == null || wanBean.getIpInfo() == null) ? str2 : wanBean.getIpInfo().getGateway()).b(getString(R.string.advanced_primary_dns), (wanBean == null || wanBean.getIpInfo() == null) ? str2 : wanBean.getIpInfo().getDns1());
        String string = getString(R.string.advanced_alternate_dns);
        if (!(wanBean == null || wanBean.getIpInfo() == null)) {
            str2 = wanBean.getIpInfo().getDns2();
        }
        A1(b10.b(string, str2).c(getString(R.string.common_edit), new g2(this)).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new r2(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new c3(this)).a());
    }

    /* access modifiers changed from: protected */
    public void d2(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment) {
        this.f77875o.y3(false);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d6(@androidx.annotation.NonNull java.lang.String r4, boolean r5, int r6) {
        /*
            r3 = this;
            int r0 = r4.hashCode()
            r1 = 1
            java.lang.String r2 = "6rd"
            switch(r0) {
                case -2081758056: goto L_0x00f6;
                case -1380801655: goto L_0x00eb;
                case -1322525251: goto L_0x00e0;
                case -1011595271: goto L_0x00d6;
                case -520995594: goto L_0x00cb;
                case -365495994: goto L_0x00c0;
                case -285428441: goto L_0x00b5;
                case 55528: goto L_0x00ac;
                case 109850: goto L_0x00a2;
                case 1723683: goto L_0x0097;
                case 3239225: goto L_0x008b;
                case 3269186: goto L_0x007f;
                case 3447932: goto L_0x0073;
                case 106882114: goto L_0x0068;
                case 106882118: goto L_0x005d;
                case 313284348: goto L_0x0052;
                case 581178855: goto L_0x0046;
                case 1238769324: goto L_0x003a;
                case 1242019229: goto L_0x002f;
                case 1496580591: goto L_0x0023;
                case 1504766824: goto L_0x0017;
                case 2125908816: goto L_0x000c;
                default: goto L_0x000a;
            }
        L_0x000a:
            goto L_0x0100
        L_0x000c:
            java.lang.String r0 = "map_e_ipv6_option"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 3
            goto L_0x0101
        L_0x0017:
            java.lang.String r0 = "ds_lite_xpass"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 14
            goto L_0x0101
        L_0x0023:
            java.lang.String r0 = "ds_lite_other"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 12
            goto L_0x0101
        L_0x002f:
            java.lang.String r0 = "map_e_ocn"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 4
            goto L_0x0101
        L_0x003a:
            java.lang.String r0 = "ds_lite_v6_connect"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 15
            goto L_0x0101
        L_0x0046:
            java.lang.String r0 = "dynamic_ipv6"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 16
            goto L_0x0101
        L_0x0052:
            java.lang.String r0 = "map_e_v6_plus"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 2
            goto L_0x0101
        L_0x005d:
            java.lang.String r0 = "pppoe"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 5
            goto L_0x0101
        L_0x0068:
            java.lang.String r0 = "pppoa"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 6
            goto L_0x0101
        L_0x0073:
            java.lang.String r0 = "pptp"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 10
            goto L_0x0101
        L_0x007f:
            java.lang.String r0 = "l2tp"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 9
            goto L_0x0101
        L_0x008b:
            java.lang.String r0 = "ipoa"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 8
            goto L_0x0101
        L_0x0097:
            java.lang.String r0 = "6to4"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 17
            goto L_0x0101
        L_0x00a2:
            java.lang.String r0 = "ocn"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = r1
            goto L_0x0101
        L_0x00ac:
            boolean r0 = r4.equals(r2)
            if (r0 == 0) goto L_0x0100
            r0 = 20
            goto L_0x0101
        L_0x00b5:
            java.lang.String r0 = "dynamic_ip"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 21
            goto L_0x0101
        L_0x00c0:
            java.lang.String r0 = "pppoev6"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 19
            goto L_0x0101
        L_0x00cb:
            java.lang.String r0 = "ds_lite_transix"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 13
            goto L_0x0101
        L_0x00d6:
            java.lang.String r0 = "v6_plus"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 0
            goto L_0x0101
        L_0x00e0:
            java.lang.String r0 = "dslite"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 11
            goto L_0x0101
        L_0x00eb:
            java.lang.String r0 = "bridge"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 18
            goto L_0x0101
        L_0x00f6:
            java.lang.String r0 = "static_ip"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 7
            goto L_0x0101
        L_0x0100:
            r0 = -1
        L_0x0101:
            switch(r0) {
                case 0: goto L_0x0137;
                case 1: goto L_0x0137;
                case 2: goto L_0x0137;
                case 3: goto L_0x0137;
                case 4: goto L_0x0137;
                case 5: goto L_0x0133;
                case 6: goto L_0x0133;
                case 7: goto L_0x012f;
                case 8: goto L_0x012f;
                case 9: goto L_0x012b;
                case 10: goto L_0x012b;
                case 11: goto L_0x011a;
                case 12: goto L_0x011a;
                case 13: goto L_0x011a;
                case 14: goto L_0x011a;
                case 15: goto L_0x011a;
                case 16: goto L_0x0116;
                case 17: goto L_0x0116;
                case 18: goto L_0x0116;
                case 19: goto L_0x0112;
                case 20: goto L_0x0108;
                default: goto L_0x0104;
            }
        L_0x0104:
            r3.R8(r4, r5)
            goto L_0x013e
        L_0x0108:
            if (r6 != r1) goto L_0x010e
            r3.Q8(r2)
            goto L_0x013e
        L_0x010e:
            r3.K8(r6)
            goto L_0x013e
        L_0x0112:
            r3.a9(r5, r6)
            goto L_0x013e
        L_0x0116:
            r3.Q8(r4)
            goto L_0x013e
        L_0x011a:
            r0 = -2141(0xfffffffffffff7a3, float:NaN)
            if (r0 == r6) goto L_0x0127
            r0 = -2142(0xfffffffffffff7a2, float:NaN)
            if (r0 != r6) goto L_0x0123
            goto L_0x0127
        L_0x0123:
            r3.O8(r4, r5)
            goto L_0x013e
        L_0x0127:
            r3.P8(r6)
            goto L_0x013e
        L_0x012b:
            r3.Y8(r4, r5, r6)
            goto L_0x013e
        L_0x012f:
            r3.c9(r4)
            goto L_0x013e
        L_0x0133:
            r3.Z8(r4, r5, r6)
            goto L_0x013e
        L_0x0137:
            r0 = -2152(0xfffffffffffff798, float:NaN)
            if (r0 != r6) goto L_0x0104
            r3.d9(r4)
        L_0x013e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.MeshInternetDetectBaseFragment.d6(java.lang.String, boolean, int):void");
    }

    /* access modifiers changed from: protected */
    public void e6(InternetIPBean internetIPBean, InternetIPBean internetIPBean2) {
        int i10;
        String str;
        String str2;
        sk.c k10;
        String str3;
        if (internetIPBean != null && !"online".equals(internetIPBean.getInetStatus())) {
            i10 = internetIPBean.getErrorCode();
            str2 = internetIPBean.getDialStatus();
            str = internetIPBean.getConnectType();
        } else if (internetIPBean2 == null || "online".equals(internetIPBean2.getInetStatus())) {
            str2 = null;
            str = null;
            i10 = 0;
        } else {
            int errorCode = internetIPBean2.getErrorCode();
            str2 = internetIPBean2.getDialStatus();
            String connectType = internetIPBean2.getConnectType();
            i10 = errorCode;
            str = connectType;
        }
        if ("connected".equals(str2)) {
            T8(str, true, i10);
            return;
        }
        if ("disconnected".equals(str2)) {
            this.f76915u = 0;
            T8(str, false, i10);
            k10 = sk.c.k();
            str3 = a.c.V1 + i10;
        } else if ("connecting".equals(str2)) {
            int i11 = this.f76915u;
            if (i11 < 3) {
                this.f76915u = i11 + 1;
                p5(5);
            } else {
                this.f76915u = 0;
                T8(str, false, i10);
            }
            k10 = sk.c.k();
            str3 = a.c.X1;
        } else {
            this.f76915u = 0;
            p5(5);
            return;
        }
        k10.v(a.b.f59301n, a.C0470a.V, str3);
    }

    /* access modifiers changed from: protected */
    public void e9() {
        m6();
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        k6();
        i6();
        j6();
    }

    /* access modifiers changed from: protected */
    public void i6() {
        g.g(((hd) this.f21616j).f82408e).t();
        T t10 = this.f21616j;
        g.x(((hd) t10).f82415l.f22378b, ((hd) t10).f82408e);
    }

    /* access modifiers changed from: protected */
    public void j6() {
        if (getContext() != null) {
            PAGFile R = ExtensionsKt.R(getContext(), f76910w);
            R.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), q1())));
            ((hd) this.f21616j).f82410g.setComposition(R);
            ((hd) this.f21616j).f82410g.setRepeatCount(0);
            b bVar = this.f21617k;
            PAGView pAGView = ((hd) this.f21616j).f82410g;
            Objects.requireNonNull(pAGView);
            bVar.post(new com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a(pAGView));
        }
    }

    /* access modifiers changed from: protected */
    public void k6() {
        TPTextView tPTextView;
        boolean l62 = l6();
        int i10 = R.string.quicksetup_testing_internet;
        if (!l62 || (this.f77875o.A1() && l6())) {
            tPTextView = ((hd) this.f21616j).f82408e;
        } else if (this.f76916v.getOnBoardingVersion() >= 2) {
            TPTextView tPTextView2 = ((hd) this.f21616j).f82408e;
            if (!this.f77875o.A1()) {
                i10 = R.string.quicksetup_deco_connection_type;
            }
            tPTextView2.setText(i10);
            return;
        } else {
            tPTextView = ((hd) this.f21616j).f82408e;
            i10 = R.string.quicksetup_create_new_network_connecting_internet;
        }
        tPTextView.setText(getString(i10));
    }

    /* access modifiers changed from: protected */
    public boolean l6() {
        return OnboardingStep.INTERNET_DETECT.equals(this.f77876p.a());
    }

    /* access modifiers changed from: protected */
    /* renamed from: n5 */
    public hd q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        hd d10 = hd.d(layoutInflater, viewGroup, false);
        this.f76914t = d10;
        return d10;
    }

    /* access modifiers changed from: protected */
    public void p5(long j10) {
        if (!this.f77875o.s1()) {
            return;
        }
        if (j10 > 0) {
            ((l) this.f77872l).j(this.f77874n, j10);
        } else {
            ((l) this.f77872l).g(this.f77874n);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public CharSequence q5() {
        if (getContext() == null) {
            return null;
        }
        return com.tplink.tpm5.util.spannable.d.H().z(getContext(), getString(R.string.onboarding_optimize_dynamic_ip_error_tip_2), R.drawable.mp_ad_svg_help_highlight_clickable, false, 14, 14, (d.s) null);
    }

    /* access modifiers changed from: protected */
    public Class<l> r1() {
        return l.class;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public CharSequence r5(@StringRes int i10, String str) {
        if (getContext() == null) {
            return null;
        }
        return com.tplink.tpm5.util.spannable.d.H().e(getContext(), i10, str, 16);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public CharSequence s5(@StringRes int i10, String str, d.s sVar) {
        if (getContext() == null) {
            return null;
        }
        return com.tplink.tpm5.util.spannable.d.H().p(getContext(), i10, str, false, nk.b.s(getContext()), nk.b.v(getContext()), sVar);
    }

    /* access modifiers changed from: protected */
    public void t1() {
        ((l) this.f77872l).m(this.f77875o.B0());
        this.f76916v = this.f77876p.b().getMeshInfoBean();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((hd) this.f21616j).f82415l.f22378b);
        ((hd) this.f21616j).f82415l.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((hd) this.f21616j).f82415l.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        if (!Boolean.TRUE.equals(this.f77875o.L0().f())) {
            f9();
            if (l6()) {
                o5();
            } else {
                p5(0);
            }
        } else if (this.f77875o.s1()) {
            J8();
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String u5(@androidx.annotation.NonNull java.lang.String r6, boolean r7) {
        /*
            r5 = this;
            int r0 = r6.hashCode()
            r1 = 4
            r2 = 3
            r3 = 2
            r4 = 1
            switch(r0) {
                case -1011595271: goto L_0x003e;
                case -285428441: goto L_0x0034;
                case 109850: goto L_0x002a;
                case 313284348: goto L_0x0020;
                case 1242019229: goto L_0x0016;
                case 2125908816: goto L_0x000c;
                default: goto L_0x000b;
            }
        L_0x000b:
            goto L_0x0048
        L_0x000c:
            java.lang.String r0 = "map_e_ipv6_option"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0048
            r6 = r3
            goto L_0x0049
        L_0x0016:
            java.lang.String r0 = "map_e_ocn"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0048
            r6 = r1
            goto L_0x0049
        L_0x0020:
            java.lang.String r0 = "map_e_v6_plus"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0048
            r6 = r4
            goto L_0x0049
        L_0x002a:
            java.lang.String r0 = "ocn"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0048
            r6 = r2
            goto L_0x0049
        L_0x0034:
            java.lang.String r0 = "dynamic_ip"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0048
            r6 = 5
            goto L_0x0049
        L_0x003e:
            java.lang.String r0 = "v6_plus"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0048
            r6 = 0
            goto L_0x0049
        L_0x0048:
            r6 = -1
        L_0x0049:
            if (r6 == 0) goto L_0x0063
            if (r6 == r4) goto L_0x0063
            if (r6 == r3) goto L_0x0063
            if (r6 == r2) goto L_0x005b
            if (r6 == r1) goto L_0x005b
            if (r7 == 0) goto L_0x0058
            java.lang.String r6 = "OnBoardingOptBadDHCP"
            goto L_0x005a
        L_0x0058:
            java.lang.String r6 = "OnBoardingOptBadDHCPNoIP"
        L_0x005a:
            return r6
        L_0x005b:
            if (r7 == 0) goto L_0x0060
            java.lang.String r6 = "OnBoardingOptBadOCN"
            goto L_0x0062
        L_0x0060:
            java.lang.String r6 = "OnBoardingOptBadOCNNoIP"
        L_0x0062:
            return r6
        L_0x0063:
            if (r7 == 0) goto L_0x0068
            java.lang.String r6 = "OnBoardingOptBadV6Plus"
            goto L_0x006a
        L_0x0068:
            java.lang.String r6 = "OnBoardingOptBadV6PlusNoIP"
        L_0x006a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.MeshInternetDetectBaseFragment.u5(java.lang.String, boolean):java.lang.String");
    }

    /* access modifiers changed from: protected */
    @Nullable
    public CharSequence v5(@NonNull String str) {
        if (getContext() == null) {
            return null;
        }
        return com.tplink.tpm5.util.spannable.d.H().u(getContext(), R.string.onboarding_optimize_dslite_error_tip_4, getString(A5(str)), getString(R.string.advanced_ipv4_ds_lite_aftr_name), true, nk.b.s(getContext()), nk.b.v(getContext()), nk.b.s(getContext()), nk.b.v(getContext()), 1, 1, (d.s) null, (d.s) null);
    }

    /* access modifiers changed from: protected */
    public String x5(boolean z10, boolean z11) {
        return z11 ? z10 ? "OnBoardingOptBadDSLiteWithAftr" : "OnBoardingOptBadDSLite" : z10 ? "OnBoardingOptBadDSLiteNoIPWithAftr" : "OnBoardingOptBadDSLiteNoIP";
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((l) this.f77872l).h().j(getViewLifecycleOwner(), new o(this));
        this.f77875o.p0().j(getViewLifecycleOwner(), new p(this));
        this.f77875o.Q0().j(getViewLifecycleOwner(), new q(this));
        this.f77875o.S0().j(getViewLifecycleOwner(), new r(this));
        this.f77875o.J0().j(getViewLifecycleOwner(), new s(this));
    }

    /* access modifiers changed from: protected */
    public int z5(EnumWanAssignedType enumWanAssignedType) {
        if (enumWanAssignedType == null) {
            return R.string.advanced_ipv6_assigned_type_nd_proxy;
        }
        int i10 = a.f76917a[enumWanAssignedType.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? R.string.advanced_ipv6_assigned_type_nd_proxy : R.string.advanced_ipv6_assigned_type_slaac_rdnss : R.string.advanced_ipv6_assigned_type_dhcp_v6 : R.string.advanced_ipv6_assigned_type_slaac_stateless_dhcp;
    }
}
