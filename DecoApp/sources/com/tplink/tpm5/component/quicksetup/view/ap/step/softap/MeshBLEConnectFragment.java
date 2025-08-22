package com.tplink.tpm5.component.quicksetup.view.ap.step.softap;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.t0;
import gk.hd;
import org.libpag.PAGView;

public class MeshBLEConnectFragment extends MeshConnectBaseFragment {

    class a implements PAGView.PAGViewListener {
        a() {
        }

        public void onAnimationCancel(PAGView pAGView) {
        }

        public void onAnimationEnd(PAGView pAGView) {
        }

        public void onAnimationRepeat(PAGView pAGView) {
            MeshBLEConnectFragment.this.w3();
            ((hd) MeshBLEConnectFragment.this.f21616j).f82410g.removeListener(this);
        }

        public void onAnimationStart(PAGView pAGView) {
        }

        public void onAnimationUpdate(PAGView pAGView) {
        }
    }

    @NonNull
    public static MeshBLEConnectFragment A3(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshBLEConnectFragment meshBLEConnectFragment = new MeshBLEConnectFragment();
        meshBLEConnectFragment.setArguments(bundle);
        return meshBLEConnectFragment;
    }

    private void B3() {
        new x2.b(requireContext()).m(R.string.quicksetup_no_bluetooth).B(R.string.common_ok, new c(this)).d(false).O();
    }

    private void C3() {
        new x2.b(requireContext()).m(R.string.quick_setup_switch_to_wifi_ob_notes).B(R.string.common_ok, new d(this)).r(R.string.common_cancel, new e(this)).d(false).O();
    }

    private void D3() {
        this.f77875o.r3();
        this.f77876p.b().setSwitchWiFi();
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
        }
        h();
    }

    private void v3() {
        if (((hd) this.f21616j).f82410g.getAnimationScale(requireContext()) == 0.0f) {
            w3();
        } else {
            ((hd) this.f21616j).f82410g.addListener(new a());
        }
    }

    /* access modifiers changed from: private */
    public void w3() {
        if (this.f77875o.P1()) {
            this.f77876p.b().setSwitchWiFiWithNoAnimate(true);
            D3();
            return;
        }
        C3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(DialogInterface dialogInterface, int i10) {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.s();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(DialogInterface dialogInterface, int i10) {
        D3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(DialogInterface dialogInterface, int i10) {
        c3(com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75237j);
    }

    /* access modifiers changed from: protected */
    public void Y2() {
        if (this.f77876p.b().isPreConnected()) {
            this.f77875o.g3();
            j3(this.f77875o.I0());
            return;
        }
        super.Y2();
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
            td.a.g("ble_error_code", str);
            char c10 = 65535;
            switch (str.hashCode()) {
                case -2125630477:
                    if (str.equals(t0.E4)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -631887848:
                    if (str.equals(com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75237j)) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -306531264:
                    if (str.equals("ERROR_CODE_LOCATION_OFF")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 74686622:
                    if (str.equals(com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75235h)) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 88957124:
                    if (str.equals(com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75234g)) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 778913008:
                    if (str.equals(com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75231d)) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 878721494:
                    if (str.equals("ERROR_CODE_NO_LOCATION_PERMISSION")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 1224381965:
                    if (str.equals(t0.S4)) {
                        c10 = 7;
                        break;
                    }
                    break;
                case 1226826596:
                    if (str.equals(com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75236i)) {
                        c10 = 8;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    ((hd) this.f21616j).f82408e.setText(R.string.onboarding_optimize_connect_to_deco_tip);
                    return;
                case 1:
                    C2();
                    return;
                case 2:
                    I2();
                    return;
                case 3:
                    z2();
                    return;
                case 4:
                    B3();
                    return;
                case 5:
                    D2();
                    return;
                case 6:
                    A2();
                    return;
                case 7:
                    v3();
                    return;
                case 8:
                    B2();
                    return;
                default:
                    return;
            }
        }
    }
}
