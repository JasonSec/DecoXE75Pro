package com.tplink.tpm5.component.more.preamblepuncturing.view;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.preamblepuncturing.repository.bo.PreamblePuncturingBean;
import gk.h5;
import kotlin.d1;
import yh.d;

public class PreamblePuncturingActivity extends BaseActivity {
    private h5 Q;
    private d S;

    private void r2() {
        m2(getString(R.string.preamble_puncturing_title));
        if (this.S.i()) {
            this.Q.f82332c.getRoot().setVisibility(0);
        }
        this.Q.f82331b.setActionCheckedChangeListener(new d(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.S.i()) {
            onPageReadOnly(this.Q.getRoot());
            this.Q.f82331b.setActionChecked(!z10);
            return;
        }
        this.S.m(new PreamblePuncturingBean(z10));
        this.Q.f82331b.getActionSwitch().setStateLoading(true);
        this.Q.f82331b.getActionSwitch().setClickable(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(k kVar) {
        this.Q.f82331b.setActionChecked((kVar == null || kVar.c() == null || !((PreamblePuncturingBean) kVar.c()).isEnable()) ? false : true);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 u2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(Boolean bool) {
        if (bool != null) {
            if (!bool.booleanValue()) {
                TPSnackBar.p(this.Q.getRoot(), getString(R.string.common_failed), new a());
            }
            this.Q.f82331b.getActionSwitch().setStateLoading(false);
            this.Q.f82331b.getActionSwitch().setClickable(false);
        }
    }

    private void w2() {
        this.S.f().j(this, new b(this));
        this.S.h().j(this, new c(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (d) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(d.class);
        r2();
        w2();
        this.S.g();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        h5 c10 = h5.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
