package com.tplink.tpm5.component.more.ofdma.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.extensions.resource.ResourceStatus;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.ofdma.repository.bo.OfdmaBean;
import com.tplink.tpm5.component.more.ofdma.repository.bo.OfdmaMode;
import gk.t4;
import nk.b;
import org.slf4j.Marker;
import sb.d;
import th.c;

public class OfdmaActivity extends BaseActivity<t4> {
    private static final String Y = "EXTRA_MODE";
    private t4 Q;
    private c S;
    private g<Intent> W;
    private sb.c X;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        if (this.X == null) {
            this.X = new sb.c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/ofdma/view/OfdmaActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.S.k()) {
                onPageReadOnly(this.Q.getRoot());
                return;
            }
            Intent intent = new Intent(this, OfdmaModeActivity.class);
            intent.putExtra(Y, this.Q.f85429c.getContent().getText().equals(getString(R.string.ofdma_mode_ofdma)) ? "ofdma" : OfdmaMode.MUMIMO);
            this.W.b(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String B2() {
        String s10 = com.tplink.design.util.accessibility.g.s(this.Q.f85429c.getTitle().getText().toString(), this.Q.f85429c.getContent().getText().toString());
        return s10.replace(Marker.ANY_NON_NULL_MARKER, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.mp_report_and) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(DialogInterface dialogInterface, int i10) {
        w2(true);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(k kVar) {
        if (kVar == null) {
            J2((OfdmaBean) null);
            return;
        }
        if (kVar.e() != ResourceStatus.LOADING) {
            J2((OfdmaBean) kVar.c());
            this.Q.f85431e.getActionSwitch().setStateLoading(false);
        } else {
            this.Q.f85429c.setEnabled(false);
            this.Q.f85431e.F(true);
            this.Q.f85431e.getActionSwitch().setStateLoading(true);
        }
        this.Q.f85431e.getActionSwitch().setClickable(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            b.D(getString(R.string.common_failed), this.Q.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null && b10.hasExtra(Y)) {
            CharSequence text = this.Q.f85429c.getContent().getText();
            int i10 = R.string.ofdma_mode_ofdma;
            String str = text.equals(getString(R.string.ofdma_mode_ofdma)) ? "ofdma" : OfdmaMode.MUMIMO;
            String stringExtra = b10.getStringExtra(Y);
            if (!str.equals(stringExtra)) {
                this.S.e(stringExtra);
                TPTwoLineItemView tPTwoLineItemView = this.Q.f85429c;
                if (!"ofdma".equals(stringExtra)) {
                    i10 = R.string.ofdma_mode_mu_mimo;
                }
                tPTwoLineItemView.setContentText(i10);
            }
        }
    }

    private void H2() {
        new x2.b(this).d(false).J(R.string.ofdma_enable_title).m(R.string.ofdma_enable_message).B(R.string.advanced_notify_enable, new e(this)).r(R.string.common_cancel, new f()).O();
    }

    private void I2() {
        this.S.i().j(this, new g(this));
        this.S.g().j(this, new h(this));
    }

    private void J2(OfdmaBean ofdmaBean) {
        this.Q.f85429c.setEnabled(true);
        int i10 = 8;
        int i11 = R.string.ofdma_mode_mu_mimo;
        if (ofdmaBean == null) {
            this.Q.f85431e.setActionChecked(false);
            this.Q.f85429c.setContentText((int) R.string.ofdma_mode_mu_mimo);
            this.Q.f85430d.setVisibility(8);
            return;
        }
        this.Q.f85431e.setActionChecked(ofdmaBean.isEnable());
        TPTwoLineItemView tPTwoLineItemView = this.Q.f85429c;
        if ("ofdma".equals(ofdmaBean.getMode())) {
            i11 = R.string.ofdma_mode_ofdma;
        }
        tPTwoLineItemView.setContentText(i11);
        TPConstraintCardView tPConstraintCardView = this.Q.f85430d;
        if (ofdmaBean.isEnable()) {
            i10 = 0;
        }
        tPConstraintCardView.setVisibility(i10);
    }

    private void w2(boolean z10) {
        this.Q.f85429c.setEnabled(false);
        this.Q.f85431e.F(true);
        this.Q.f85431e.getActionSwitch().setStateLoading(true);
        this.Q.f85431e.getActionSwitch().setClickable(false);
        this.S.f(z10);
    }

    private void x2() {
        if (this.S.j()) {
            this.Q.f85431e.setActionChecked(false);
            H2();
            return;
        }
        w2(true);
    }

    private void y2() {
        l2(R.string.ofdma_mu_mimo);
        if (this.S.k()) {
            this.Q.f85428b.getRoot().setVisibility(0);
        }
        this.Q.f85429c.setEnabled(false);
        this.Q.f85431e.F(true);
        this.Q.f85431e.getActionSwitch().setStateLoading(true);
        this.Q.f85431e.setActionCheckedChangeListener(new b(this));
        this.Q.f85429c.setOnClickListener(new c(this));
        com.tplink.design.util.accessibility.g.g(this.Q.f85429c).r(new d(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.Q.f85431e.F(false);
            this.Q.f85431e.getActionSwitch().setClickable(false);
            if (this.S.k()) {
                onPageReadOnly(this.Q.getRoot());
                this.Q.f85431e.setActionChecked(!z10);
            } else if (z10) {
                x2();
            } else {
                w2(false);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (c) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(c.class);
        this.W = registerForActivityResult(new b.n(), new a(this));
        y2();
        I2();
        this.S.h();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: v2 */
    public t4 t1(@Nullable Bundle bundle) {
        t4 c10 = t4.c(getLayoutInflater());
        this.Q = c10;
        return c10;
    }
}
