package com.tplink.tpm5.component.quicksetup.view.fastswitch.step.switchguide.tip;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gk.ko;
import sb.c;
import sb.d;

public class DiffModeTipFragment extends BaseMvvmModalSheet<ko> {
    private c V1;

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/quicksetup/view/fastswitch/step/switchguide/tip/DiffModeTipFragment", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_help));
        r2(Boolean.FALSE);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_diff_mode_tip));
        P1(false);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        ((ko) this.Y).f83271d.setOnClickListener(new a(this));
        g.x(W0(), ((ko) this.Y).f83272e);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public ko G2(@NonNull View view, @Nullable Bundle bundle) {
        return ko.a(view);
    }
}
