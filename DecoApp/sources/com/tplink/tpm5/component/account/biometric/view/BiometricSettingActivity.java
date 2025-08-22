package com.tplink.tpm5.component.account.biometric.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.biometric.BiometricPrompt;
import androidx.lifecycle.w0;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.biometric.viewmodel.g;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.h0;
import nk.b;
import td.a;

@RequiresApi(api = 23)
public class BiometricSettingActivity extends BaseActivity {
    private h0 Q;
    private g S;
    private boolean W = false;

    private void A2() {
        int p10 = this.S.p();
        if (p10 != -1) {
            if (p10 != 0) {
                if (p10 != 11) {
                    this.Q.f82245d.setActionChecked(false);
                    b.D(getString(R.string.common_failed), this.Q.getRoot());
                    return;
                }
            } else if (this.S.z()) {
                L2();
                return;
            } else {
                this.S.E();
                return;
            }
        }
        this.Q.f82245d.setActionChecked(false);
        N2();
    }

    private void B2() {
        this.W = ExtensionsKt.O(this);
        l2(R.string.biometric_fingerprint_login);
        this.Q.f82246e.setText(this.W ? R.string.biometric_fingerprint_description_tablet : R.string.biometric_fingerprint_description);
        this.Q.f82245d.setActionCheckedChangeListener(new j(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (z10) {
            A2();
        } else {
            M2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(DialogInterface dialogInterface, int i10) {
        this.S.E();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(DialogInterface dialogInterface, int i10) {
        this.Q.f82245d.setActionChecked(false);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(DialogInterface dialogInterface, int i10) {
        this.Q.f82245d.setActionChecked(false);
        this.S.w();
        p.t().Z();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(DialogInterface dialogInterface, int i10) {
        this.Q.f82245d.setActionChecked(true);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(DialogInterface dialogInterface, int i10) {
        startActivity(new Intent("android.settings.SETTINGS"));
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(Integer num) {
        a.c("BiometricSettingActivity: fingerprint status = " + num);
        boolean z10 = true;
        if (num == null) {
            this.Q.f82243b.setLoading(true);
            this.Q.f82244c.setVisibility(8);
            this.Q.f82246e.setVisibility(8);
            this.Q.f82243b.setVisibility(0);
            return;
        }
        this.Q.f82243b.setLoading(false);
        this.Q.f82244c.setVisibility(0);
        this.Q.f82246e.setVisibility(0);
        this.Q.f82243b.setVisibility(8);
        TPSingleLineItemView tPSingleLineItemView = this.Q.f82245d;
        if (num.intValue() != 1) {
            z10 = false;
        }
        tPSingleLineItemView.setActionChecked(z10);
    }

    private void L2() {
        new x2.b(this).d(false).K(getString(R.string.biometric_turn_on_touch_id_title, new Object[]{getString(R.string.biometric_fingerprint_login)})).m(this.W ? R.string.biometric_other_fingerprint_tablet : R.string.biometric_other_fingerprint).B(R.string.common_turn_on, new a(this)).r(R.string.common_cancel, new c(this)).O();
    }

    private void M2() {
        new x2.b(this).d(false).n(getString(R.string.biometric_turn_off_touch_id_title, new Object[]{getString(R.string.biometric_fingerprint_login)})).B(R.string.common_turn_off, new k(this)).r(R.string.common_cancel, new b(this)).O();
    }

    private void N2() {
        new x2.b(this).d(false).n(getString(this.W ? R.string.biometric_turn_on_touch_id_message_tablet : R.string.biometric_turn_on_touch_id_message, new Object[]{getString(R.string.biometric_your_fingerprint)})).B(R.string.common_go_to_settings, new h(this)).r(R.string.common_cancel, new i()).O();
    }

    private void O2() {
        new x2.b(this).d(false).m(R.string.biometric_limit_message).B(R.string.common_got_it_normal, new g()).O();
    }

    private void P2() {
        this.S.y().j(this, new d(this));
        this.S.i().j(this, new e(this));
        this.S.j().j(this, new f(this));
    }

    /* access modifiers changed from: private */
    public void y2(Integer num) {
        this.Q.f82245d.setActionChecked(false);
        if (num.intValue() == 7) {
            O2();
        }
    }

    /* access modifiers changed from: private */
    public void z2(BiometricPrompt.b bVar) {
        if (bVar == null || bVar.b() == null || bVar.b().a() == null) {
            b.D(getString(R.string.common_failed), this.Q.getRoot());
            this.Q.f82245d.setActionChecked(false);
            return;
        }
        this.S.D(bVar.b().a());
        this.Q.f82245d.setActionChecked(true);
        p.t().a0();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        g gVar = (g) new w0(this).a(g.class);
        this.S = gVar;
        gVar.o(this);
        B2();
        P2();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        int p10 = this.S.p();
        if (this.Q.f82245d.I() && p10 != 0) {
            a.c("BiometricSettingActivity: fingerprint changed = " + p10);
            this.Q.f82245d.setActionChecked(false);
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        h0 c10 = h0.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
