package com.tplink.tpm5.component.quicksetup.view.tss.step.fap;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.fastswitch.step.setfap.MeshFastSwitchFapErrorFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.fastswitch.v;
import gk.zb;

public class MeshFastSwitchTssFapErrorFragment extends MeshFastSwitchFapErrorFragment {

    /* renamed from: z  reason: collision with root package name */
    protected static final String f78455z = "REPLACE_FAP_V2_ERROR_CODE";

    /* renamed from: y  reason: collision with root package name */
    private int f78456y;

    @NonNull
    public static MeshFastSwitchTssFapErrorFragment L1(int i10, b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(f78455z, i10);
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshFastSwitchTssFapErrorFragment meshFastSwitchTssFapErrorFragment = new MeshFastSwitchTssFapErrorFragment();
        meshFastSwitchTssFapErrorFragment.setArguments(bundle);
        return meshFastSwitchTssFapErrorFragment;
    }

    @NonNull
    public static MeshFastSwitchTssFapErrorFragment M1(boolean z10, boolean z11, boolean z12, b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("IS_CHECK_FAP_ENABLED_ERROR", z10);
        bundle.putBoolean("IS_SWITCH_FAP_ERROR", z11);
        bundle.putBoolean("IS_SWITCH_MODE_ERROR", z12);
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshFastSwitchTssFapErrorFragment meshFastSwitchTssFapErrorFragment = new MeshFastSwitchTssFapErrorFragment();
        meshFastSwitchTssFapErrorFragment.setArguments(bundle);
        return meshFastSwitchTssFapErrorFragment;
    }

    /* access modifiers changed from: protected */
    public void F1() {
        if (this.f77875o.G1()) {
            ((v) this.f77872l).U1(this.f77876p.b().getTssApDevice(), this.f77876p.b().getTssDeviceList());
        } else if (((v) this.f77872l).x1()) {
            ((v) this.f77872l).b1();
        } else {
            ((v) this.f77872l).S1(this.f77876p.b().getTssDeviceList());
        }
    }

    /* access modifiers changed from: protected */
    public void G1() {
        int i10;
        TPTextViewDrawable tPTextViewDrawable;
        int i11 = this.f78456y;
        if (i11 == -1001) {
            ((zb) this.f21616j).f86883c.setText(R.string.fast_switch_switch_fap_error_tip_1);
            ((zb) this.f21616j).f86886f.setText(R.string.fast_switch_switch_fap_error_tip_2);
            ((zb) this.f21616j).f86888h.setText(R.string.fast_switch_switch_fap_error_tip_3);
            tPTextViewDrawable = ((zb) this.f21616j).f86885e;
            i10 = R.string.fast_switch_switch_fap_error_tip_4;
        } else if (i11 != 1) {
            super.G1();
            return;
        } else {
            ((zb) this.f21616j).f86883c.setText(R.string.fast_switch_switch_fap_error_tip_1);
            ((zb) this.f21616j).f86886f.setText(R.string.fast_switch_found_no_deco_tip_2);
            ((zb) this.f21616j).f86888h.setText(R.string.fast_switch_switch_fap_error_tip_3);
            tPTextViewDrawable = ((zb) this.f21616j).f86885e;
            i10 = R.string.fast_switch_found_no_deco_tip_4;
        }
        tPTextViewDrawable.setText(i10);
    }

    /* access modifiers changed from: protected */
    public void t1() {
        super.t1();
        if (getArguments() != null && getArguments().containsKey(f78455z)) {
            this.f78456y = getArguments().getInt(f78455z);
        }
    }
}
