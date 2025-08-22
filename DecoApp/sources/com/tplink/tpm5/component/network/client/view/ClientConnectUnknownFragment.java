package com.tplink.tpm5.component.network.client.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import gk.t8;
import sb.c;
import sb.d;

public class ClientConnectUnknownFragment extends BaseMvvmModalSheet<t8> {
    private c V1;

    private void u3() {
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        k2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        g2(Integer.valueOf(R.string.common_close));
        u2(Integer.valueOf(R.mipmap.ic_question));
        r2(Boolean.FALSE);
        S1(Integer.valueOf(R.layout.fragment_client_connect_unknown));
    }

    private void v3() {
        ((t8) this.Y).f85454b.setOnClickListener(new y1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/network/client/view/ClientConnectUnknownFragment", "lambda$initView$0", new Object[]{view}))) {
            dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        v3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public t8 G2(@NonNull View view, @Nullable Bundle bundle) {
        return t8.a(view);
    }
}
