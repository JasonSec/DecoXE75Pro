package com.tplink.tpm5.component.more.fixedwanport.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.FixedWanPortBean;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.WanPortType;
import com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.z;
import hh.o;
import nk.b;
import sb.c;
import sb.d;

public class AutoWanPortActivity extends BaseActivity {
    private z Q;
    private o S;
    private c W;

    /* access modifiers changed from: private */
    public void A2(Boolean bool) {
        if (bool != null) {
            this.Q.f86773e.getActionSwitch().setStateLoading(false);
            K2();
            this.Q.f86776h.setEnabled(this.S.F());
            if (!bool.booleanValue()) {
                b.D(getString(R.string.common_failed), this.Q.getRoot());
                return;
            }
            return;
        }
        this.Q.f86773e.getActionSwitch().setStateLoading(true);
        this.Q.f86776h.setEnabled(false);
        K2();
    }

    private void B2() {
        l2(R.string.advanced_fixed_wan_port);
        this.Q.f86776h.setOnClickListener(new e(this));
        this.Q.f86773e.setActionCheckedChangeListener(new f(this));
        L2(2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/fixedwanport/view/AutoWanPortActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.S.C()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                M2(4);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.S.C()) {
            onPageReadOnly(this.Q.getRoot());
            this.Q.f86773e.F(false);
            this.Q.f86773e.setActionChecked(!z10);
        } else if (z10) {
            z2();
        } else {
            this.Q.f86773e.setActionChecked(true);
            FixedWanPortBean f10 = this.S.u().f();
            if (f10 == null || f10.getLinkedPortValue() < 0) {
                M2(3);
            } else {
                this.S.W(WanPortType.FIXED, f10.getLinkedPortValue());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String E2(int i10) {
        if (this.S.D()) {
            return getString(R.string.wan_port_ada_ports_horizontal_position_tip, new Object[]{Integer.valueOf(i10), x2(i10)});
        }
        return getString(R.string.wan_port_ada_ports_vertical_position_tip, new Object[]{Integer.valueOf(i10), x2(i10)});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2() {
        this.Q.f86773e.getActionSwitch().setStateLoading(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(DialogInterface dialogInterface, int i10) {
        this.S.V("auto");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(DialogInterface dialogInterface, int i10) {
        this.Q.f86773e.setActionChecked(false);
        this.Q.f86773e.getActionSwitch().setStateLoading(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(Boolean bool) {
        P2(bool != null && bool.booleanValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(View view) {
        ExtensionsKt.w(this);
    }

    private void K2() {
        if (g.q(this)) {
            this.Q.f86773e.getActionSwitch().setClickable(false);
        }
    }

    private void L2(int i10) {
        g.g(this.Q.f86780l).r(new b(this, i10));
    }

    private void M2(int i10) {
        FixedWanPortFragment R3 = FixedWanPortFragment.R3(i10);
        R3.show(B0(), FixedWanPortFragment.class.getName());
        R3.U3(new j(this));
    }

    private void N2() {
        x2.b D0 = new x2.b(this).J(R.string.fixed_wan_port_backup_alert_title);
        Object[] objArr = new Object[1];
        objArr[0] = getString(BackupBean.BackupType.MOBILE_5G.equals(this.S.r()) ? R.string.working_mode_backup_5g : R.string.working_mode_backup_lte);
        D0.n(getString(R.string.fixed_wan_port_backup_alert_tip, objArr)).B(R.string.common_confirm, new c(this)).r(R.string.common_cancel, new d(this)).d(false).O();
    }

    private void O2() {
        this.S.u().j(this, new g(this));
        this.S.z().j(this, new h(this));
        this.S.y().j(this, new i(this));
    }

    private void P2(boolean z10) {
        int i10;
        TextView textView;
        int i11 = 0;
        if (this.S.C()) {
            this.Q.f86779k.getRoot().setVisibility(0);
            this.Q.f86778j.setVisibility(8);
            this.Q.f86774f.setVisibility(0);
            return;
        }
        this.Q.f86779k.getRoot().setVisibility(8);
        this.Q.f86778j.setVisibility(z10 ? 8 : 0);
        if (this.S.E()) {
            this.Q.f86778j.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.advanced_feature_local_connection_un_support_tdp_ver_hint, getString(R.string.common_update_now), true, b.r(this), b.u(this), new a(this)));
            this.Q.f86778j.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        } else {
            if (this.S.G()) {
                textView = this.Q.f86778j;
                i10 = R.string.advanced_feature_disable_hint;
            } else {
                textView = this.Q.f86778j;
                i10 = R.string.advanced_feature_manager_disable_hint;
            }
            textView.setText(i10);
        }
        this.Q.f86776h.setEnabled(z10);
        this.Q.f86773e.setEnabled(z10);
        this.Q.f86773e.setEnabled(z10);
        TPConstraintCardView tPConstraintCardView = this.Q.f86774f;
        if (!z10) {
            i11 = 8;
        }
        tPConstraintCardView.setVisibility(i11);
    }

    /* access modifiers changed from: private */
    public void Q2(FixedWanPortBean fixedWanPortBean) {
        if (fixedWanPortBean != null) {
            int i10 = 0;
            this.Q.f86773e.getActionSwitch().setStateLoading(false);
            int size = fixedWanPortBean.getPortList() == null ? 2 : fixedWanPortBean.getPortList().size();
            this.Q.f86780l.setImageResource(this.S.w(size));
            String y22 = y2(fixedWanPortBean.getFixedWanPortValue(), size);
            this.Q.f86781m.setContentText(y22);
            this.Q.f86772d.setText(getString(R.string.fixed_wan_port_auto_wan_port_notice, new Object[]{y22}));
            this.Q.f86773e.setActionChecked(!WanPortType.FIXED.equals(fixedWanPortBean.getWanPortType()));
            ConstraintLayout constraintLayout = this.Q.f86775g;
            if (!WanPortType.FIXED.equals(fixedWanPortBean.getWanPortType())) {
                i10 = 8;
            }
            constraintLayout.setVisibility(i10);
            L2(size);
        }
    }

    private String x2(int i10) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (i11 < i10) {
            int i12 = i11 + 1;
            sb2.append(getString(R.string.iptv_port_select_title, new Object[]{Integer.valueOf(i12)}));
            if (i11 < i10 - 1) {
                sb2.append(", ");
            }
            i11 = i12;
        }
        return sb2.toString();
    }

    private String y2(int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            return null;
        }
        return getString(R.string.iptv_port_select_title, new Object[]{Integer.valueOf(i10 + 1)});
    }

    private void z2() {
        if (this.S.A()) {
            N2();
        } else {
            this.S.V("auto");
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (o) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(o.class);
        B2();
        O2();
        this.S.t();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        z c10 = z.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
