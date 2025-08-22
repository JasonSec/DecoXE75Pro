package com.tplink.tpm5.component.quicksetup.view.re.step.installguide.tip;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gk.lq;
import sb.c;
import sb.d;

public class MeshReOnboardingWifiInterferFragment extends BaseMvvmModalSheet<lq> {
    private c V1;

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/installguide/tip/MeshReOnboardingWifiInterferFragment", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        r2(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_info));
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle));
        g2(Integer.valueOf(R.string.talkback_close));
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        S1(Integer.valueOf(R.layout.sheet_mesh_re_onboarding_wifi_interfer));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        ((lq) this.Y).f83577b.setOnClickListener(new a(this));
        g.x(W0(), ((lq) this.Y).f83584i);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public lq G2(@NonNull View view, @Nullable Bundle bundle) {
        return lq.a(view);
    }
}
