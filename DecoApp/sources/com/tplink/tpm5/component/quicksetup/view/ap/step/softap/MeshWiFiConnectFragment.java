package com.tplink.tpm5.component.quicksetup.view.ap.step.softap;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import b.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.net.wifi.j;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.t0;
import com.tplink.tpm5.util.spannable.d;
import gk.hd;
import nk.b;

public class MeshWiFiConnectFragment extends MeshConnectBaseFragment {

    /* renamed from: z  reason: collision with root package name */
    private static final int f77173z = 3;

    /* renamed from: x  reason: collision with root package name */
    private g<Intent> f77174x;

    /* renamed from: y  reason: collision with root package name */
    private MeshTemplateErrorPageFragment f77175y;

    private SpannableString A3() {
        return d.H().p(requireContext(), R.string.onboarding_optimize_multi_ssid_found_tip, getString(R.string.quicksetup_failed_to_connect_wifi_settings), false, b.s(requireContext()), b.v(requireContext()), new l(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(View view) {
        b2(this.f77174x);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(ActivityResult activityResult) {
        this.f77175y.F2(getString(R.string.quicksetup_connect_same_ssid_failed_hint_m4_button), new o(this));
        if (this.f77875o.u1()) {
            h();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        b2(this.f77174x);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        F2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    @NonNull
    public static MeshWiFiConnectFragment L3(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshWiFiConnectFragment meshWiFiConnectFragment = new MeshWiFiConnectFragment();
        meshWiFiConnectFragment.setArguments(bundle);
        return meshWiFiConnectFragment;
    }

    private void N3() {
        MeshTemplateErrorPageFragment a10 = new MeshTemplateErrorPageFragment.a().A(a.d.O1).x(getString(R.string.quicksetup_connect_same_ssid_failed_title_m4)).e(A3()).d(R.mipmap.ill_onboarding_qr_code).z(getString(R.string.connect_wifi_guide_go_to_connect), new n(this)).a();
        this.f77175y = a10;
        A1(a10);
    }

    private void O3() {
        MeshTemplateErrorPageFragment.b bVar;
        String str;
        MeshTemplateErrorPageFragment.a aVar;
        if (this.f77876p.b().isConnectedWifiModified()) {
            aVar = new MeshTemplateErrorPageFragment.a().A(a.d.N1).x(getString(R.string.onboarding_optimize_connect_wifi_failed_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(Y1(false)).k(getString(R.string.quicksetup_failed_to_connect_wifi_step_two)).n(getString(R.string.onboarding_optimize_turn_off_cellular_data)).p(getString(R.string.onboarding_no_network_tip_3)).r(getString(R.string.onboarding_app_update_note)).z(getString(R.string.common_try_again), new q(this));
            str = getString(R.string.quicksetup_common_contact_us_problem);
            bVar = new r(this);
        } else {
            aVar = new MeshTemplateErrorPageFragment.a().A(a.d.N1).x(getString(R.string.onboarding_optimize_connect_wifi_failed_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.quicksetup_connot_find_deco_step_one)).m(getString(R.string.quicksetup_create_new_network_led_meet), new s(this)).n(Y1(false)).o(getString(R.string.quicksetup_failed_to_connect_wifi_step_two)).p(getString(R.string.onboarding_optimize_turn_off_cellular_data)).r(getString(R.string.onboarding_no_network_tip_3)).t(getString(R.string.onboarding_app_update_note)).z(getString(R.string.common_try_again), new t(this));
            str = getString(R.string.quicksetup_common_contact_us_problem);
            bVar = new u(this);
        }
        A1(aVar.C(str, bVar).a());
    }

    /* access modifiers changed from: protected */
    public void K2(boolean z10) {
        if (this.f77876p.b().getOcrAnalyzeResult() != null) {
            O3();
        } else {
            super.K2(z10);
        }
    }

    /* access modifiers changed from: protected */
    public void L2(boolean z10) {
        if (this.f77876p.b().isConnectedWifiModified()) {
            A1(new MeshTemplateErrorPageFragment.a().A(a.d.L1).x(getString(R.string.onboarding_no_find_deco)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_wifi_find_fail_tip_2)).n(getString(R.string.onboarding_no_network_tip_3)).p(getString(R.string.onboarding_app_update_note)).r(getString(R.string.onboarding_optimize_restart_device_tip)).h(getString(R.string.quicksetup_isp_connot_find_deco_tips2)).i(z10 ? W1() : null).z(getString(R.string.common_try_again), new p(this)).a());
        } else {
            super.L2(z10);
        }
    }

    /* access modifiers changed from: protected */
    public boolean M3() {
        return this.f77875o.O0() >= 3;
    }

    /* access modifiers changed from: protected */
    public void Y2() {
        if (this.f77876p.b().getPreScanResult() != null && this.f77876p.b().getPreScanResult().size() > 1) {
            N3();
            this.f77876p.b().clearPreScanResult();
            com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.Z(this.f77876p);
            }
        } else if (this.f77876p.b().isPreConnected()) {
            this.f77875o.g3();
            j3(this.f77875o.I0());
        } else {
            super.Y2();
        }
    }

    /* access modifiers changed from: protected */
    public void Z2() {
        if (this.f77876p.b().isPreConnected()) {
            b3();
        } else {
            super.Z2();
        }
    }

    /* access modifiers changed from: protected */
    public void c3(String str) {
        if (str != null) {
            td.a.g("wifi_error_code", str);
            char c10 = 65535;
            switch (str.hashCode()) {
                case -2125630477:
                    if (str.equals(t0.E4)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -2037935840:
                    if (str.equals(j.f75282d)) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -1957422987:
                    if (str.equals(t0.M5)) {
                        c10 = 2;
                        break;
                    }
                    break;
                case -1723770409:
                    if (str.equals(j.f75287i)) {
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
                case -306531264:
                    if (str.equals("ERROR_CODE_LOCATION_OFF")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 174634393:
                    if (str.equals(j.f75286h)) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 878721494:
                    if (str.equals("ERROR_CODE_NO_LOCATION_PERMISSION")) {
                        c10 = 7;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    ((hd) this.f21616j).f82408e.setText(R.string.onboarding_optimize_connect_to_deco_tip);
                    return;
                case 1:
                    M2();
                    return;
                case 2:
                    H2();
                    return;
                case 3:
                    K2(true);
                    return;
                case 4:
                    this.f77875o.N3();
                    L2(M3());
                    return;
                case 5:
                    I2();
                    return;
                case 6:
                    N3();
                    return;
                case 7:
                    A2();
                    return;
                default:
                    return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void t1() {
        super.t1();
        this.f77174x = registerForActivityResult(new b.n(), new m(this));
    }
}
