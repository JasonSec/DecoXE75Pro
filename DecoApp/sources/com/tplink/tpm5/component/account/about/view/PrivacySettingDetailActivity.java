package com.tplink.tpm5.component.account.about.view;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.about.viewmodel.g;
import com.tplink.tpm5.component.core.i;
import gk.j5;
import nk.b;

public class PrivacySettingDetailActivity extends BaseActivity {
    private j5 Q;
    private g S;

    /* access modifiers changed from: private */
    public void r2(Boolean bool) {
        if (bool != null) {
            this.Q.f82845d.getActionSwitch().setStateLoading(false);
            this.Q.f82845d.getActionSwitch().setClickable(false);
            if (!Boolean.TRUE.equals(bool)) {
                TPSingleLineItemView tPSingleLineItemView = this.Q.f82845d;
                tPSingleLineItemView.setActionChecked(!tPSingleLineItemView.I());
                b.D(getString(R.string.common_failed), this.Q.getRoot());
            }
        }
    }

    private void s2() {
        this.Q.f82843b.setActionChecked(this.S.m());
        this.Q.f82843b.setActionCheckedChangeListener(new x(this));
        this.Q.f82845d.setActionCheckedChangeListener(new y(this));
        this.Q.f82845d.getActionSwitch().setStateLoading(true);
        this.Q.f82845d.getActionSwitch().setClickable(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(CompoundButton compoundButton, boolean z10, boolean z11) {
        this.S.t(z10, this.Q.f82845d.I());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.Q.f82845d.getActionSwitch().setStateLoading(true);
            this.Q.f82845d.getActionSwitch().setClickable(false);
            this.S.h(z10);
            this.S.w(this.Q.f82843b.I(), z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(Boolean bool) {
        this.Q.f82845d.getActionSwitch().setStateLoading(false);
        this.Q.f82845d.getActionSwitch().setClickable(false);
        this.Q.f82845d.setActionChecked(bool.booleanValue());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        g gVar = (g) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(g.class);
        this.S = gVar;
        gVar.i();
        this.S.j().j(this, new v(this));
        this.S.k().j(this, new w(this));
        s2();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        j5 c10 = j5.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        l2(R.string.user_experience_title);
    }
}
