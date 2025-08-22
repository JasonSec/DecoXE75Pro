package com.tplink.tpm5.component.more.scaffold.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.util.spannable.SpanUtils;
import gk.sq;
import sb.c;
import sb.d;

public class NetworkErrorTipsFragment extends BaseMvvmModalSheet<sq> {
    private c V1;

    private void v3() {
        ((sq) this.Y).f85333b.setOnClickListener(new h0(this));
        SpanUtils.h(getContext(), ((sq) this.Y).f85337f, R.string.setting_network_error_tips4, getString(R.string.trouble_shooting_contact_us_title), new i0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/more/scaffold/view/NetworkErrorTipsFragment", "lambda$initView$0", new Object[]{view}))) {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3() {
        FeedBackWebActivity.g4(requireActivity());
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        r2(Boolean.FALSE);
        z2(true);
        u2(Integer.valueOf(R.drawable.svg_nav_help_highlight));
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle));
        g2(Integer.valueOf(R.string.common_close));
        S1(Integer.valueOf(R.layout.sheet_network_error_tip));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        v3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: u3 */
    public sq G2(@NonNull View view, @Nullable Bundle bundle) {
        return sq.a(view);
    }
}
