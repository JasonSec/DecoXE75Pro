package com.tplink.tpm5.component.more.pp.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.feedback.view.CommonWebActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.util.spannable.d;
import gk.w2;
import x2.b;
import xh.g;

public class FingAuthorizationActivity extends BaseActivity<w2> {
    private g Q;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(DialogInterface dialogInterface, int i10) {
        ((w2) this.J).f86090e.getActionSwitch().setStateLoading(false);
        ((w2) this.J).f86090e.getActionSwitch().toggle();
        F2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(DialogInterface dialogInterface) {
        ((w2) this.J).f86090e.getActionSwitch().setStateLoading(false);
        ((w2) this.J).f86090e.getActionSwitch().toggle();
        F2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(DialogInterface dialogInterface, int i10) {
        this.Q.i(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(Boolean bool) {
        if (bool == null) {
            ((w2) this.J).f86090e.getActionSwitch().setStateLoading(true);
        } else {
            ((w2) this.J).f86090e.getActionSwitch().setStateLoading(false);
            ((w2) this.J).f86090e.setActionChecked(bool.booleanValue());
        }
        F2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(Boolean bool) {
        if (bool == null) {
            ((w2) this.J).f86090e.getActionSwitch().setStateLoading(true);
        } else {
            ((w2) this.J).f86090e.getActionSwitch().setStateLoading(false);
            if (!bool.booleanValue()) {
                ((w2) this.J).f86090e.getActionSwitch().toggle();
            }
        }
        F2();
    }

    private void F2() {
        if (com.tplink.design.util.accessibility.g.q(this)) {
            ((w2) this.J).f86090e.getActionSwitch().setClickable(false);
        }
    }

    private void G2() {
        new b(this).m(R.string.third_party_authorization_fing_disable_tip).r(R.string.common_cancel, new e(this)).x(new f(this)).B(R.string.advanced_notify_disable, new g(this)).O();
    }

    private void H2() {
        this.Q.j().j(this, new b(this));
        this.Q.k().j(this, new c(this));
    }

    private SpannableString v2() {
        return d.H().p(this, R.string.third_party_authorization_fing_pp_link, getString(R.string.about_item_title_privacy), true, nk.b.r(this), nk.b.u(this), new a(this));
    }

    private void w2() {
        Intent intent = new Intent(this, CommonWebActivity.class);
        intent.putExtra("toolbar_title", getString(R.string.about_item_title_privacy));
        intent.putExtra("url", com.tplink.tpm5.b.B);
        startActivity(intent);
    }

    private void x2() {
        l2(R.string.third_party_authorization_fing_title);
        if (this.Q.m()) {
            ((w2) this.J).f86092g.getRoot().setVisibility(0);
        }
        ((w2) this.J).f86089d.setVisibility(0);
        ((w2) this.J).f86090e.setActionCheckedChangeListener(new d(this));
        ((w2) this.J).f86088c.setText(v2());
        ((w2) this.J).f86088c.setMovementMethod(d.H().I());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        w2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.Q.m()) {
            ((w2) this.J).f86090e.getActionSwitch().setLoadingEnable(false);
            F2();
            ((w2) this.J).f86090e.setActionChecked(!z10);
            onPageReadOnly(((w2) this.J).getRoot());
        } else if (z10) {
            this.Q.i(true);
        } else {
            G2();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.Q = (g) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(g.class);
        x2();
        H2();
        this.Q.l();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: u2 */
    public w2 t1(@Nullable Bundle bundle) {
        return w2.c(getLayoutInflater());
    }
}
