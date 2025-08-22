package com.tplink.tpm5.component.account.security.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.security.bean.OperationType;
import gk.nq;
import sb.c;
import sb.d;

public class TurnOffConfirmFragment extends BaseMvvmModalSheet<nq> {
    private c V1;

    /* access modifiers changed from: private */
    public /* synthetic */ void v3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/account/security/view/TurnOffConfirmFragment", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            VerifyAccountFragment.Z3(OperationType.TURN_OFF_2FA).show(getParentFragmentManager(), VerifyAccountFragment.class.getName());
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/account/security/view/TurnOffConfirmFragment", "lambda$subscribeViewModel$1", new Object[]{view}))) {
            dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_mfa_guide));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        ((nq) this.Y).f83966f.setOnClickListener(new q1(this));
        ((nq) this.Y).f83962b.setOnClickListener(new r1(this));
        g.g(((nq) this.Y).f83965e).t();
        g.x(W0(), ((nq) this.Y).f83965e);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: u3 */
    public nq G2(@NonNull View view, @Nullable Bundle bundle) {
        return nq.a(view);
    }
}
