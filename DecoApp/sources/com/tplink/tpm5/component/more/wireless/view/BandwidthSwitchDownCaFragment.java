package com.tplink.tpm5.component.more.wireless.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.device.viewmodel.f1;
import gk.gm;
import sb.c;
import sb.d;

public class BandwidthSwitchDownCaFragment extends BaseMvvmModalSheet<gm> {
    private f1 V1;

    /* renamed from: b2  reason: collision with root package name */
    private c f71065b2;

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(View view) {
        Intent intent;
        if (this.f71065b2 == null) {
            this.f71065b2 = new c();
        }
        if (!this.f71065b2.b(d.b("com/tplink/tpm5/component/more/wireless/view/BandwidthSwitchDownCaFragment", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            if (getActivity() != null) {
                if (this.V1.Z1()) {
                    intent = new Intent(getActivity(), ChannelWidthSwitchActivity.class);
                    intent.putExtra(ChannelWidthSwitchActivity.O2, 2);
                } else {
                    intent = new Intent(getActivity(), BandwidthSwitchSettingActivity.class);
                }
                startActivity(intent);
            }
            dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.svg_warning_circle));
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        S1(Integer.valueOf(R.layout.sheet_bandwidth_switch_down_ca));
        Z1(2132017965);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        f1 f1Var = (f1) new w0((a1) this, (w0.b) new i((Fragment) this)).a(f1.class);
        this.V1 = f1Var;
        n<Integer, Integer> L1 = f1Var.L1();
        if (((Integer) L1.f9452a).intValue() != 80 || ((Integer) L1.f9453b).intValue() <= 0) {
            ((gm) this.Y).f82197d.setText(getString(R.string.wireless_bandwidth_switch_ca_bandwidth_guide, ""));
        } else {
            ((gm) this.Y).f82197d.setText(getString(R.string.wireless_bandwidth_switch_ca_channel_guide, Integer.toString(((Integer) L1.f9453b).intValue())));
        }
        ((gm) this.Y).f82196c.setText(getString(R.string.wireless_bandwidth_switch_ca_content, getString(R.string.common_unit_mhz, 80)));
        ((gm) this.Y).f82195b.setText(getString(R.string.wireless_goto_target_channel_settings, getString(R.string.mp_hs_security_norton_security_5g)));
        ((gm) this.Y).f82195b.setOnClickListener(new e(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public gm G2(@NonNull View view, @Nullable Bundle bundle) {
        return gm.a(view);
    }
}
