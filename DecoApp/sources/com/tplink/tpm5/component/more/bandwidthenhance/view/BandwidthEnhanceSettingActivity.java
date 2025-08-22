package com.tplink.tpm5.component.more.bandwidthenhance.view;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.switchmaterial.TPSwitch;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import gg.e;
import gk.m;
import nk.b;
import org.jetbrains.annotations.Nullable;

public class BandwidthEnhanceSettingActivity extends BaseActivity {
    private m Q;
    private e S;

    /* access modifiers changed from: private */
    public void q2(Boolean bool) {
        boolean z10;
        TPSwitch actionSwitch;
        if (bool == null) {
            actionSwitch = this.Q.f83614b.getActionSwitch();
            z10 = true;
        } else {
            z10 = false;
            if (bool.booleanValue()) {
                actionSwitch = this.Q.f83614b.getActionSwitch();
            } else {
                this.Q.f83614b.getActionSwitch().setStateLoading(false);
                this.Q.f83614b.getActionSwitch().setChecked(this.S.l());
                b.D(getString(R.string.common_save_failed), this.Q.getRoot());
                return;
            }
        }
        actionSwitch.setStateLoading(z10);
    }

    private void r2() {
        l2(R.string.advanced_bandwidth_enhance_title);
        if (this.S.k()) {
            this.Q.f83616d.getRoot().setVisibility(0);
        }
        this.Q.f83614b.getActionSwitch().setOnUserCheckedChangeListener(new c(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.S.k()) {
            onPageReadOnly(this.Q.getRoot());
            this.Q.f83614b.setActionChecked(!z10);
            this.Q.f83614b.getActionSwitch().setLoadingEnable(false);
            return;
        }
        this.S.g(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(Boolean bool) {
        this.Q.f83614b.getActionSwitch().setChecked(bool != null && bool.booleanValue());
    }

    private void u2() {
        this.S.j().j(this, new a(this));
        this.S.i().j(this, new b(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.S = (e) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(e.class);
        r2();
        u2();
        this.S.h();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        m c10 = m.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
