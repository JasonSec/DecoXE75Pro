package com.tplink.tpm5.component.network.device.view;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import gk.ho;
import sb.c;
import sb.d;

public class WanCableLowTipFragment extends TPModalBottomSheet {
    private static final String Y = "EXTRA_IS_GATEWAY";
    private c X;

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/network/device/view/WanCableLowTipFragment", "lambda$onContentViewCreated$0", new Object[]{view}))) {
            dismiss();
        }
    }

    public static WanCableLowTipFragment I2(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(Y, z10);
        WanCableLowTipFragment wanCableLowTipFragment = new WanCableLowTipFragment();
        wanCableLowTipFragment.setArguments(bundle);
        return wanCableLowTipFragment;
    }

    public void L1(@NonNull View view, @Nullable Bundle bundle) {
        Button button;
        int i10;
        super.L1(view, bundle);
        ho a10 = ho.a(view);
        if (getArguments() == null || getArguments().getBoolean(Y, true)) {
            a10.f82493f.setText(R.string.network_speed_check_title);
            a10.f82490c.setText(R.string.network_speed_check_tip1);
            a10.f82491d.setText(R.string.network_speed_check_tip2);
            a10.f82492e.setText(R.string.network_speed_check_tip3);
            button = a10.f82489b;
            i10 = R.string.common_done;
        } else {
            a10.f82493f.setText(R.string.ethernet_backhaul_speed_low_title);
            a10.f82490c.setText(R.string.ethernet_backhaul_speed_low_content_1);
            a10.f82491d.setText(R.string.ethernet_backhaul_speed_low_content_2);
            a10.f82492e.setVisibility(8);
            button = a10.f82489b;
            i10 = R.string.common_got_it_normal;
        }
        button.setText(i10);
        a10.f82489b.setOnClickListener(new p6(this));
        if (W0() != null) {
            W0().getStartOptionView().setImportantForAccessibility(2);
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        Boolean bool = Boolean.FALSE;
        U1(bool);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle));
        g2(Integer.valueOf(R.string.talkback_close));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_help));
        r2(bool);
        S1(Integer.valueOf(R.layout.sheet_device_diagnose_dismatch));
        super.onCreate(bundle);
    }
}
