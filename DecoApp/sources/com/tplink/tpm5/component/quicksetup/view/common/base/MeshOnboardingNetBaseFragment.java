package com.tplink.tpm5.component.quicksetup.view.common.base;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.libtpwifi.l;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.connectguide.MeshManuallyGuideFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.tip.LedGuideTipFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.softap.ISPOnboardingProblemFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment;
import com.tplink.tpm5.component.quicksetup.view.common.error.MeshBleOffFragment;
import com.tplink.tpm5.component.quicksetup.view.common.error.MeshBlePermissionOffFragment;
import com.tplink.tpm5.component.quicksetup.view.common.error.MeshLocationOffFragment;
import com.tplink.tpm5.component.quicksetup.view.common.error.MeshLocationPermissionOffFragment;
import com.tplink.tpm5.component.quicksetup.view.common.error.MeshWifiOffFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.spannable.d;
import gk.ts;
import nk.b;
import t1.c;

public abstract class MeshOnboardingNetBaseFragment<T extends c, V extends a> extends MeshOnboardingBaseFragment<T, V> {

    /* renamed from: s  reason: collision with root package name */
    private static sb.c f77878s;

    /* renamed from: r  reason: collision with root package name */
    private sb.c f77879r;

    private void J2() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_nav_cross).x(R.string.talkback_close).f(R.layout.sheet_system_connect_to_wifi).g(new d()).L(getChildFragmentManager(), "TPModalBottomSheet");
    }

    @Nullable
    private CharSequence X1() {
        if (getContext() == null) {
            return null;
        }
        return d.H().p(getContext(), R.string.onboarding_no_find_deco_tip_5, getString(R.string.onboarding_no_find_deco_tip_6), false, b.s(getContext()), b.v(getContext()), new n(this));
    }

    private void Z1() {
        MeshManuallyGuideFragment e32 = MeshManuallyGuideFragment.e3(this.f77876p);
        e32.g3(new q(this));
        A1(e32);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f2(View view) {
        if (this.f77877q != null) {
            this.f77876p.b().setSwitchBle();
            this.f77877q.Z(this.f77876p);
        }
        this.f77875o.P2();
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2(View view) {
        if (this.f77877q != null) {
            this.f77876p.b().setSwitchWiFi();
            this.f77877q.Z(this.f77876p);
        }
        this.f77875o.r3();
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h2(View view) {
        a2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i2(View view) {
        a2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2(View view) {
        a2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m2(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n2(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(View view) {
        if (this.f77879r == null) {
            this.f77879r = new sb.c();
        }
        if (!this.f77879r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/common/base/MeshOnboardingNetBaseFragment", "lambda$showISPOnBoardingProblemFragment$19", new Object[]{view}))) {
            if (this.f77875o.C1()) {
                this.f77875o.d3(false);
                h();
                return;
            }
            p();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        p1();
        c2(meshTemplateErrorPageFragment);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        p1();
        ExtensionsKt.w(getActivity());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void s2(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f77878s == null) {
            f77878s = new sb.c();
        }
        if (!f77878s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/common/base/MeshOnboardingNetBaseFragment", "lambda$showSystemConnectToWifiSheet$5", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void t2(TPModalBottomSheet tPModalBottomSheet, View view) {
        ts a10 = ts.a(view);
        a10.f85559b.setOnClickListener(new u(tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f85560c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        p1();
        d2(meshTemplateErrorPageFragment);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        F2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        Z1();
    }

    /* access modifiers changed from: protected */
    public void A2() {
        if (this.f77877q != null) {
            this.f77877q.g(new MeshLocationPermissionOffFragment(), MeshLocationPermissionOffFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: protected */
    public void B2() {
        A1(new MeshTemplateErrorPageFragment.a().A(a.d.S1).x(getString(R.string.quicksetup_no_pair_m5)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.quicksetup_no_find_m5_move_your_phone_closer)).n(getString(R.string.quicksetup_bluetooth_fail_off_pair)).p(getString(R.string.onboarding_app_update_note)).r(getString(R.string.quicksetup_no_find_m5_restart_your_aria)).h(getString(R.string.quicksetup_isp_connot_find_deco_tips2)).z(getString(R.string.common_try_again), new e(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new f(this)).a());
    }

    /* access modifiers changed from: protected */
    public void C2() {
        A1(new MeshTemplateErrorPageFragment.a().A(a.d.R1).x(getString(R.string.onboarding_no_find_deco)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_make_sure_power_on_tip_1)).n(getString(R.string.onboarding_no_find_deco_tip_2)).p(getString(R.string.onboarding_optimize_ble_error_tip)).r(getString(R.string.onboarding_app_update_note)).t(getString(R.string.onboarding_restart_yout_deco_tip_4)).v(X1()).h(getString(R.string.quicksetup_isp_connot_find_deco_tips2)).z(getString(R.string.common_try_again), new j(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new k(this)).a());
    }

    /* access modifiers changed from: protected */
    public void D2() {
        if (this.f77877q != null) {
            this.f77877q.g(new MeshBleOffFragment(), MeshBleOffFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: protected */
    public void E2() {
        ISPOnboardingProblemFragment H1 = ISPOnboardingProblemFragment.H1(this.f77876p, this.f77875o.C1());
        H1.I1(new c(this));
        A1(H1);
    }

    /* access modifiers changed from: protected */
    public void F2() {
        new LedGuideTipFragment().show(getChildFragmentManager(), LedGuideTipFragment.class.getSimpleName());
    }

    /* access modifiers changed from: protected */
    public void G2() {
        A1(new MeshTemplateErrorPageFragment.a().A(a.d.C2).x(getString(R.string.onboarding_optimize_connect_wifi_failed_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(Y1(true)).k(getString(R.string.quicksetup_failed_to_connect_wifi_step_two)).n(getString(R.string.onboarding_optimize_turn_off_cellular_data)).p(getString(R.string.onboarding_no_network_tip_3)).z(getString(R.string.common_try_again), new b(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new m(this)).a());
    }

    /* access modifiers changed from: protected */
    public void H2() {
        A1(new MeshTemplateErrorPageFragment.a().A(a.d.C2).x(getString(R.string.onboarding_optimize_connect_local_connect_update_app_title)).e(getString(R.string.onboarding_optimize_connect_local_connect_update_app_tip_1)).d(R.drawable.svg_update_app).z(getString(R.string.common_upgrade_now), new v(this)).a());
    }

    /* access modifiers changed from: protected */
    public void I2() {
        if (this.f77877q != null) {
            this.f77877q.g(new MeshLocationOffFragment(), MeshLocationOffFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: protected */
    public void K2(boolean z10) {
        A1(new MeshTemplateErrorPageFragment.a().A(a.d.P1).x(getString(R.string.onboarding_optimize_connect_wifi_failed_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(Y1(false)).k(getString(R.string.quicksetup_failed_to_connect_wifi_step_two)).n(getString(R.string.onboarding_optimize_turn_off_cellular_data)).p(getString(R.string.onboarding_no_network_tip_3)).r(z10 ? getString(R.string.onboarding_app_update_note) : null).z(getString(R.string.common_try_again), new o(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new p(this)).a());
    }

    /* access modifiers changed from: protected */
    public void L2(boolean z10) {
        A1(new MeshTemplateErrorPageFragment.a().A(z10 ? a.d.M1 : a.d.L1).x(getString(R.string.onboarding_no_find_deco)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.quicksetup_connot_find_deco_step_one)).m(getString(R.string.quicksetup_create_new_network_led_meet), new r(this)).n(getString(R.string.onboarding_optimize_wifi_find_fail_tip_2)).p(getString(R.string.onboarding_no_network_tip_3)).r(getString(R.string.onboarding_app_update_note)).t(getString(R.string.onboarding_optimize_restart_device_tip)).h(getString(R.string.quicksetup_isp_connot_find_deco_tips2)).i(z10 ? W1() : null).z(getString(R.string.common_try_again), new s(this)).C(getString(R.string.onboarding_optimize_connect_deco_wifi_manually), new t(this)).y(false).a());
    }

    /* access modifiers changed from: protected */
    public void M2() {
        if (this.f77877q != null) {
            this.f77877q.g(new MeshWifiOffFragment(), MeshWifiOffFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: protected */
    public void N2() {
        if (l.s().B()) {
            z0();
        } else {
            a2();
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public CharSequence W1() {
        if (getContext() == null) {
            return null;
        }
        return d.H().p(getContext(), R.string.onboarding_optimize_use_ble_tip_1, getString(R.string.onboarding_optimize_use_ble_tip_2), false, b.s(getContext()), b.v(getContext()), new l(this));
    }

    /* access modifiers changed from: protected */
    public CharSequence Y1(boolean z10) {
        if (z10) {
            String str = "";
            if (!(this.f77876p.b().getMasterResult() == null || this.f77876p.b().getMasterResult().getWireless() == null)) {
                QsWirelessBean wireless = this.f77876p.b().getMasterResult().getWireless();
                if (wireless.getSsid() != null) {
                    str = wireless.getSsid();
                }
            }
            return d.H().u(requireContext(), R.string.onboarding_optimize_local_connect_failed, getString(R.string.quicksetup_failed_to_connect_wifi_settings), str, true, b.s(requireContext()), b.v(requireContext()), b.s(requireContext()), b.v(requireContext()), 0, 1, new g(this), (d.s) null);
        }
        String U0 = this.f77875o.U0();
        if (TextUtils.isEmpty(U0)) {
            return d.H().p(requireContext(), R.string.onboarding_no_connect_wifi_tip_1, getString(R.string.quicksetup_failed_to_connect_wifi_settings), true, b.s(requireContext()), b.v(requireContext()), new h(this));
        }
        d H = d.H();
        Context requireContext = requireContext();
        String string = getString(R.string.quicksetup_failed_to_connect_wifi_settings);
        if (com.tplink.libtpwifi.d.f57313a.equals(U0)) {
            U0 = getString(R.string.quicksetup_deco_name);
        }
        return H.u(requireContext, R.string.onboarding_no_connect_wifi_include_ssid_tip_1, string, U0, false, b.s(requireContext()), b.v(requireContext()), b.s(requireContext()), b.v(requireContext()), 0, 1, new i(this), (d.s) null);
    }

    /* access modifiers changed from: protected */
    public void a2() {
        try {
            l.s().w(getActivity());
        } catch (ActivityNotFoundException unused) {
            J2();
        }
    }

    /* access modifiers changed from: protected */
    public void b2(@NonNull g<Intent> gVar) {
        try {
            gVar.b(new Intent("android.settings.WIFI_SETTINGS"));
        } catch (ActivityNotFoundException unused) {
            J2();
        }
    }

    /* access modifiers changed from: protected */
    public void c2(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment) {
        h();
    }

    /* access modifiers changed from: protected */
    public void d2(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment) {
        h();
    }

    /* access modifiers changed from: protected */
    public void e2() {
        h();
    }

    /* access modifiers changed from: protected */
    public void z2() {
        if (this.f77877q != null) {
            this.f77877q.g(new MeshBlePermissionOffFragment(), MeshBlePermissionOffFragment.class.getSimpleName());
        }
    }
}
