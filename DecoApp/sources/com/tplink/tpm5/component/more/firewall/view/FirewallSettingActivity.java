package com.tplink.tpm5.component.more.firewall.view;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.layout.TPView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.firewall.repository.bo.FirewallBean;
import com.tplink.tpm5.component.more.firewall.viewmodel.b;
import com.tplink.tpm5.widget.AppBarStateChangeListener;
import gk.z2;
import sb.c;
import sb.d;

public class FirewallSettingActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public z2 Q;
    private b S;
    private c W;

    private void t2() {
        if (this.S.g()) {
            this.Q.f86814k.getRoot().setVisibility(0);
        }
        this.Q.f86816m.getContent().setSingleLine(false);
        this.Q.f86816m.setActionCheckedChangeListener(new a(this));
        this.Q.f86807d.getContent().setSingleLine(false);
        this.Q.f86807d.setActionCheckedChangeListener(new b(this));
        this.Q.f86805b.setOnClickListener(new c(this));
        this.Q.f86808e.e(new AppBarStateChangeListener() {
            public void onStateChanged(AppBarLayout appBarLayout, AppBarStateChangeListener.State state, int i10) {
                FirewallSettingActivity.this.Q.f86811h.setAlpha(1.0f - (((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange())));
            }
        });
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.S.g()) {
            onPageReadOnly(this.Q.getRoot());
            this.Q.f86816m.setActionChecked(!z10);
            return;
        }
        this.S.i(new FirewallBean(z10, this.Q.f86807d.I()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.S.g()) {
            onPageReadOnly(this.Q.getRoot());
            this.Q.f86807d.setActionChecked(!z10);
            return;
        }
        this.S.i(new FirewallBean(this.Q.f86816m.I(), z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/firewall/view/FirewallSettingActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.S.g()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                this.S.i(new FirewallBean(true, true));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            nk.b.D(getString(R.string.common_save_failed), this.Q.getRoot());
        }
    }

    private void y2() {
        this.S.f().j(this, new d(this));
        this.S.d().j(this, new e(this));
    }

    /* access modifiers changed from: private */
    public void z2(k<FirewallBean> kVar) {
        TPView tPView;
        ImageView imageView;
        int i10;
        FirewallBean c10 = kVar != null ? kVar.c() : null;
        int i11 = R.drawable.mp_color_primary_high_contrast_bg;
        if (c10 == null || c10.getStatus().equals(FirewallBean.EnumFirewallStatusType.ENABLE)) {
            this.Q.f86807d.setActionChecked(true);
            this.Q.f86816m.setActionChecked(true);
            this.Q.f86805b.setVisibility(8);
            this.Q.f86813j.setText(R.string.firewall_status_protection_enable);
            imageView = this.Q.f86812i;
            i10 = R.mipmap.ic_security_shield_normal;
        } else {
            this.Q.f86816m.setActionChecked(c10.isSpiFirewallEnable());
            this.Q.f86807d.setActionChecked(c10.isDosProtectionEnable());
            this.Q.f86805b.setVisibility(0);
            if (c10.getStatus().equals(FirewallBean.EnumFirewallStatusType.DISABLE)) {
                this.Q.f86813j.setText(R.string.firewall_status_protection_disabled);
                this.Q.f86812i.setImageResource(R.mipmap.ic_security_shield_disabled);
                this.Q.f86809f.setBackgroundResource(R.drawable.shape_rect_disabled_bg);
                tPView = this.Q.f86809f;
                i11 = R.drawable.shape_rect_disabled_high_contrast_bg;
                tPView.setBackgroundResourceHighContrast(i11);
            }
            this.Q.f86813j.setText(R.string.firewall_status_protection_limit);
            imageView = this.Q.f86812i;
            i10 = R.mipmap.ic_security_shield_limited;
        }
        imageView.setImageResource(i10);
        this.Q.f86809f.setBackgroundResource(R.drawable.mp_shape_rect_enable_bg);
        tPView = this.Q.f86809f;
        tPView.setBackgroundResourceHighContrast(i11);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (b) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(b.class);
        y2();
        t2();
        this.S.e();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        z2 c10 = z2.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
