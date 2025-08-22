package com.tplink.tpm5.component.quicksetup.view.ap.step.connectguide;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gk.co;
import sb.c;
import sb.d;

public class ManuallyConnectGuideTipFragment extends BaseMvvmModalSheet<co> {
    private c V1;

    private void u3() {
        g.x(W0(), ((co) this.Y).f81108i);
    }

    private void v3() {
        ((co) this.Y).f81108i.setText(R.string.dashboard_inet_status_arias_offline);
        ((co) this.Y).f81107h.setVisibility(0);
        ((co) this.Y).f81102c.setText(R.string.quicksetup_connot_find_deco_step_one);
        ((co) this.Y).f81103d.setText(R.string.quicksetup_connot_find_deco_step_two);
        ((co) this.Y).f81104e.setText(R.string.onboarding_no_network_tip_3);
        ((co) this.Y).f81105f.setText(R.string.ocr_connect_wifi_guide_tip);
        ((co) this.Y).f81106g.setVisibility(8);
        ((co) this.Y).f81101b.setText(R.string.common_got_it_normal);
        ((co) this.Y).f81101b.setOnClickListener(new a(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/connectguide/ManuallyConnectGuideTipFragment", "lambda$initView$0", new Object[]{view}))) {
            dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.mp_svg_warning_ring_error));
        z2(true);
        r2(Boolean.FALSE);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(R.string.talkback_close));
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        S1(Integer.valueOf(R.layout.sheet_dashboard_error_tip));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        v3();
        u3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public co G2(@NonNull View view, @Nullable Bundle bundle) {
        return co.a(view);
    }
}
