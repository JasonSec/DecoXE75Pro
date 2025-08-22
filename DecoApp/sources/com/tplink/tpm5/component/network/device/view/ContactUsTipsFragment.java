package com.tplink.tpm5.component.network.device.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gk.x8;
import sb.c;
import sb.d;

public class ContactUsTipsFragment extends BaseMvvmModalSheet<x8> {
    private c V1;

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/network/device/view/ContactUsTipsFragment", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        C2(Integer.valueOf(R.string.trouble_shooting_contact_us_title));
        k2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.fragment_contact_us_tips));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        ((x8) this.Y).f86385d.setOnClickListener(new a(this));
        g.x(W0(), ((x8) this.Y).f86383b);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public x8 G2(@NonNull View view, @Nullable Bundle bundle) {
        return x8.a(view);
    }
}
