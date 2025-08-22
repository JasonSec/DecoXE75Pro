package com.tplink.tpm5.component.more.pin.view;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.pin.viewmodel.g;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.d5;
import nk.b;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class PinManagementActivity extends BaseActivity {
    private boolean Q = false;
    private g S;
    private d5 W;
    private c X;

    /* access modifiers changed from: private */
    public void A2(Boolean bool) {
        if (bool == null || bool.booleanValue()) {
            this.W.f81233d.getActionSwitch().setStateLoading(false);
            return;
        }
        this.W.f81233d.getActionSwitch().setStateLoading(false);
        b.D(getString(R.string.common_failed), this.W.getRoot());
    }

    private void B2() {
        l2(R.string.advanced_pin_management_title);
        this.W.f81238i.getActionSwitch().setOnUserCheckedChangeListener(new o(this));
        this.W.f81233d.getActionSwitch().setOnUserCheckedChangeListener(new p(this));
        this.W.f81235f.setOnClickListener(new q(this));
        this.W.f81245p.setOnClickListener(new r(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.S.p()) {
            onPageReadOnly(this.W.getRoot());
            this.W.f81238i.setActionChecked(!z10);
            this.W.f81238i.getActionSwitch().setLoadingEnable(false);
            return;
        }
        this.W.f81238i.getActionSwitch().setStateLoading(true);
        K2(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.S.p()) {
            onPageReadOnly(this.W.getRoot());
            this.W.f81238i.setActionChecked(!z10);
            this.W.f81233d.getActionSwitch().setLoadingEnable(false);
            return;
        }
        this.S.x(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/pin/view/PinManagementActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.S.p()) {
                onPageReadOnly(this.W.getRoot());
            } else {
                x2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/pin/view/PinManagementActivity", "lambda$initView$3", new Object[]{view}))) {
            if (this.S.p()) {
                onPageReadOnly(this.W.getRoot());
            } else {
                y2(this.Q);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(Boolean bool) {
        M2(bool != null && bool.booleanValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(View view) {
        ExtensionsKt.w(this);
    }

    private void J2() {
        this.S.m();
    }

    private void L2() {
        this.S.k().j(this, new l(this));
        this.S.l().j(this, new m(this));
        this.S.i().j(this, new n(this));
    }

    private void M2(boolean z10) {
        int i10;
        TextView textView;
        int i11 = 0;
        if (this.S.p()) {
            this.W.f81231b.getRoot().setVisibility(0);
            this.W.f81240k.setVisibility(8);
            return;
        }
        this.W.f81231b.getRoot().setVisibility(8);
        if (this.S.n()) {
            this.W.f81240k.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.advanced_feature_local_connection_un_support_tdp_ver_hint, getString(R.string.common_update_now), true, b.r(this), b.u(this), new j(this)));
            this.W.f81240k.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        } else {
            if (this.S.q()) {
                textView = this.W.f81240k;
                i10 = R.string.advanced_feature_disable_hint;
            } else {
                textView = this.W.f81240k;
                i10 = R.string.advanced_feature_manager_disable_hint;
            }
            textView.setText(i10);
        }
        TextView textView2 = this.W.f81240k;
        if (z10) {
            i11 = 8;
        }
        textView2.setVisibility(i11);
        this.W.f81235f.setEnabled(z10);
        this.W.f81245p.setClickable(z10);
        this.W.f81244o.getTitle().setEnabled(z10);
        this.W.f81238i.setEnabled(z10);
        this.W.f81233d.setEnabled(z10);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void N2(com.tplink.tpm5.component.more.pin.repository.bo.PinSettingsBean r8) {
        /*
            r7 = this;
            if (r8 == 0) goto L_0x00bb
            r0 = 0
            r7.Q = r0
            java.lang.String r1 = r8.getSimStatus()
            int r2 = r1.hashCode()
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            switch(r2) {
                case -1040305831: goto L_0x0051;
                case -434863723: goto L_0x0047;
                case -284840886: goto L_0x003d;
                case -174483918: goto L_0x0033;
                case -21437972: goto L_0x0029;
                case 108386723: goto L_0x001f;
                case 1539358404: goto L_0x0015;
                default: goto L_0x0014;
            }
        L_0x0014:
            goto L_0x005b
        L_0x0015:
            java.lang.String r2 = "puk_lock"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x005b
            r1 = r4
            goto L_0x005c
        L_0x001f:
            java.lang.String r2 = "ready"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x005b
            r1 = r0
            goto L_0x005c
        L_0x0029:
            java.lang.String r2 = "blocked"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x005b
            r1 = r3
            goto L_0x005c
        L_0x0033:
            java.lang.String r2 = "pin_verified"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x005b
            r1 = r6
            goto L_0x005c
        L_0x003d:
            java.lang.String r2 = "unknown"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x005b
            r1 = 6
            goto L_0x005c
        L_0x0047:
            java.lang.String r2 = "pin_lock"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x005b
            r1 = r5
            goto L_0x005c
        L_0x0051:
            java.lang.String r2 = "no_sim"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x005b
            r1 = 5
            goto L_0x005c
        L_0x005b:
            r1 = -1
        L_0x005c:
            if (r1 == 0) goto L_0x00b8
            if (r1 == r6) goto L_0x00a3
            if (r1 == r5) goto L_0x0097
            if (r1 == r4) goto L_0x0083
            if (r1 == r3) goto L_0x0071
            r8 = 2131953465(0x7f130739, float:1.9543402E38)
            java.lang.String r8 = r7.getString(r8)
            r1 = 2131953466(0x7f13073a, float:1.9543404E38)
            goto L_0x007b
        L_0x0071:
            r8 = 2131959160(0x7f131d78, float:1.9554953E38)
            java.lang.String r8 = r7.getString(r8)
            r1 = 2131953464(0x7f130738, float:1.95434E38)
        L_0x007b:
            java.lang.String r1 = r7.getString(r1)
            r7.O2(r8, r1, r6, r0)
            goto L_0x00bb
        L_0x0083:
            r7.Q = r6
            r8 = 2131953470(0x7f13073e, float:1.9543412E38)
            java.lang.String r8 = r7.getString(r8)
            r0 = 2131953471(0x7f13073f, float:1.9543414E38)
            java.lang.String r0 = r7.getString(r0)
            r7.O2(r8, r0, r6, r6)
            goto L_0x00bb
        L_0x0097:
            r8 = 2131953468(0x7f13073c, float:1.9543408E38)
            java.lang.String r8 = r7.getString(r8)
            r1 = 0
            r7.O2(r8, r1, r0, r6)
            goto L_0x00bb
        L_0x00a3:
            java.lang.Boolean r1 = r8.getAutoUnlock()
            if (r1 == 0) goto L_0x00b4
            java.lang.Boolean r8 = r8.getAutoUnlock()
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x00b4
            r0 = r6
        L_0x00b4:
            r7.Q2(r0)
            goto L_0x00bb
        L_0x00b8:
            r7.P2()
        L_0x00bb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.pin.view.PinManagementActivity.N2(com.tplink.tpm5.component.more.pin.repository.bo.PinSettingsBean):void");
    }

    private void O2(String str, String str2, boolean z10, boolean z11) {
        this.W.f81241l.setContentText(str);
        this.W.f81243n.setText(str2);
        int i10 = 0;
        this.W.f81243n.setVisibility(z10 ? 0 : 8);
        TPConstraintCardView tPConstraintCardView = this.W.f81245p;
        if (!z11 || !this.S.o()) {
            i10 = 8;
        }
        tPConstraintCardView.setVisibility(i10);
        this.W.f81237h.setVisibility(8);
        this.W.f81239j.setVisibility(8);
        this.W.f81232c.setVisibility(8);
        this.W.f81234e.setVisibility(8);
        this.W.f81236g.setVisibility(8);
    }

    private void P2() {
        this.W.f81241l.setContentText((int) R.string.cpe_profile_sim_status_pin_free);
        this.W.f81237h.setVisibility(0);
        this.W.f81239j.setVisibility(0);
        this.W.f81243n.setVisibility(8);
        this.W.f81232c.setVisibility(8);
        this.W.f81234e.setVisibility(8);
        this.W.f81236g.setVisibility(8);
        this.W.f81245p.setVisibility(8);
        this.W.f81238i.getActionSwitch().setChecked(false);
    }

    private void Q2(boolean z10) {
        this.W.f81241l.setContentText((int) R.string.cpe_profile_sim_status_pin_verified);
        this.W.f81237h.setVisibility(0);
        this.W.f81239j.setVisibility(0);
        this.W.f81232c.setVisibility(0);
        this.W.f81234e.setVisibility(0);
        this.W.f81236g.setVisibility(0);
        this.W.f81243n.setVisibility(8);
        this.W.f81245p.setVisibility(8);
        this.W.f81238i.getActionSwitch().setChecked(true);
        this.W.f81233d.getActionSwitch().setChecked(z10);
    }

    /* access modifiers changed from: protected */
    public void K2(boolean z10) {
        PinVerifyFragment a42 = PinVerifyFragment.a4(z10);
        a42.b4(new k(this, z10));
        a42.show(B0(), PinVerifyFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.S = (g) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(w2());
        L2();
        J2();
        B2();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        d5 c10 = d5.c(getLayoutInflater());
        this.W = c10;
        setContentView((View) c10.getRoot());
    }

    /* access modifiers changed from: protected */
    public Class<? extends g> w2() {
        return g.class;
    }

    /* access modifiers changed from: protected */
    public void x2() {
        K1(ChangePinActivity.class);
    }

    /* access modifiers changed from: protected */
    public void y2(boolean z10) {
        PinVerifyFragment.Y3(z10 ? 3 : 2, -1).show(B0(), PinVerifyFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    /* renamed from: z2 */
    public void G2(boolean z10, boolean z11) {
        if (z10) {
            this.W.f81238i.getActionSwitch().setChecked(!z11);
        }
    }
}
