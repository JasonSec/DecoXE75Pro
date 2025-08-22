package com.tplink.tpm5.component.account.about.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.design.view.CommonWebActivity;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.b;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.about.viewmodel.g;
import com.tplink.tpm5.component.core.i;
import gk.i5;
import sb.c;
import sb.d;

public class PrivacySettingActivity extends BaseActivity {
    private i5 Q;
    private c S;

    private void r2() {
        Intent intent = new Intent(this, CommonWebActivity.class);
        intent.putExtra("toolbar_title", getString(R.string.user_experience_title));
        intent.putExtra("url", b.X);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(View view) {
        r2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(View view) {
        if (this.S == null) {
            this.S = new c();
        }
        if (!this.S.b(d.b("com/tplink/tpm5/component/account/about/view/PrivacySettingActivity", "lambda$bindView$1", new Object[]{view}))) {
            K1(DeleteAccountWebActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        if (this.S == null) {
            this.S = new c();
        }
        if (!this.S.b(d.b("com/tplink/tpm5/component/account/about/view/PrivacySettingActivity", "lambda$bindView$2", new Object[]{view}))) {
            K1(PrivacySettingDetailActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void v2(g gVar, CompoundButton compoundButton, boolean z10, boolean z11) {
        gVar.u(z10);
        com.tplink.tpm5.component.account.iac.g.v(z10 ^ true ? 1 : 0);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        g gVar = (g) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(g.class);
        boolean n10 = gVar.n();
        int i10 = 0;
        this.Q.f82582d.setVisibility(n10 ? 0 : 8);
        TPSingleLineItemView tPSingleLineItemView = this.Q.f82583e;
        if (n10) {
            i10 = 8;
        }
        tPSingleLineItemView.setVisibility(i10);
        if (!n10) {
            this.Q.f82583e.setActionChecked(gVar.m());
            this.Q.f82583e.setActionCheckedChangeListener(new r(gVar));
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        i5 c10 = i5.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        l2(R.string.about_item_title_privacy_setting);
        this.Q.f82584f.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.about_privacy_setting_notice_new, getString(R.string.user_experience_policy), true, nk.b.r(this), nk.b.u(this), new s(this)));
        this.Q.f82584f.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        this.Q.f82580b.setOnClickListener(new t(this));
        this.Q.f82582d.setOnClickListener(new u(this));
    }
}
