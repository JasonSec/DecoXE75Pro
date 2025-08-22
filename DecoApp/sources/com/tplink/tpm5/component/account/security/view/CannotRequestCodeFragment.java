package com.tplink.tpm5.component.account.security.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gk.tm;
import sb.c;
import sb.d;

public class CannotRequestCodeFragment extends BaseMvvmModalSheet<tm> {

    /* renamed from: i2  reason: collision with root package name */
    private static final int f58783i2 = 24;

    /* renamed from: v2  reason: collision with root package name */
    private static final String f58784v2 = "EXTRA_WAIT_TIME";
    private int V1;

    /* renamed from: b2  reason: collision with root package name */
    private c f58785b2;

    private void u3() {
        g.g(((tm) this.Y).f85531d).t();
        g.x(W0(), ((tm) this.Y).f85531d);
    }

    private void v3() {
        if (getArguments() != null) {
            this.V1 = getArguments().getInt(f58784v2, 1);
        }
        if (this.V1 <= 1) {
            ((tm) this.Y).f85529b.setText(R.string.mfa_request_limit_description_1);
        } else {
            ((tm) this.Y).f85529b.setText(getString(R.string.mfa_request_limit_description, 24));
        }
        ((tm) this.Y).f85532e.setOnClickListener(new c(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(View view) {
        if (this.f58785b2 == null) {
            this.f58785b2 = new c();
        }
        if (!this.f58785b2.b(d.b("com/tplink/tpm5/component/account/security/view/CannotRequestCodeFragment", "lambda$initView$0", new Object[]{view}))) {
            dismiss();
        }
    }

    @NonNull
    public static CannotRequestCodeFragment x3(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt(f58784v2, i10);
        CannotRequestCodeFragment cannotRequestCodeFragment = new CannotRequestCodeFragment();
        cannotRequestCodeFragment.setArguments(bundle);
        return cannotRequestCodeFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_cannot_request_code));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        v3();
        u3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public tm G2(@NonNull View view, @Nullable Bundle bundle) {
        return tm.a(view);
    }
}
