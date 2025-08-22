package com.tplink.tpm5.component.network.client.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlRandomMacActivity;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gk.hn;
import sb.c;
import sb.d;

public class ClientRandomMacGuideFragment extends BaseMvvmModalSheet<hn> {
    private c V1;

    private void A3() {
        startActivity(new Intent(requireContext(), ParentControlRandomMacActivity.class));
    }

    private void w3() {
        ((hn) this.Y).f82481c.setOnClickListener(new m6(this));
        ((hn) this.Y).f82484f.setOnClickListener(new n6(this));
        g.g(((hn) this.Y).f82481c).g().r(new o6(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/network/client/view/ClientRandomMacGuideFragment", "lambda$initView$0", new Object[]{view}))) {
            A3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/network/client/view/ClientRandomMacGuideFragment", "lambda$initView$1", new Object[]{view}))) {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String z3() {
        return ((hn) this.Y).f82480b.getText().toString();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.svg_client_random_mac_info));
        r2(Boolean.FALSE);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle));
        g2(Integer.valueOf(R.string.common_close));
        S1(Integer.valueOf(R.layout.sheet_client_random_mac_guide));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        w3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: v3 */
    public hn G2(@NonNull View view, @Nullable Bundle bundle) {
        return hn.a(view);
    }
}
