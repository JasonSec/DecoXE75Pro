package com.tplink.tpm5.component.account.security.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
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
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.cloud.bean.mfa.result.MfaResult;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.login.view.LoginActivity;
import com.tplink.tpm5.component.account.security.bean.OperationType;
import com.tplink.tpm5.component.account.security.viewmodel.f;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import gk.b4;
import kotlin.d1;
import sb.c;
import sb.d;

public class LoginSecurityActivity extends BaseMvvmActivity<b4> {
    private f M;
    private g<Intent> P;
    private g<Intent> Q;
    private c S;

    private void A2(String str) {
        VerifyAccountFragment.Z3(str).show(B0(), VerifyAccountFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public void B2(Boolean bool) {
        ((b4) this.J).f80666p.setVisibility(8);
        if (Boolean.TRUE.equals(bool)) {
            ((b4) this.J).f80663m.setLoading(false);
            ((b4) this.J).f80663m.setBlankLabelVisibility(true);
            ((b4) this.J).f80663m.setBlankActionTextVisibility(true);
            ((b4) this.J).f80663m.setBlankImage((int) R.mipmap.mp_ill_list_client_empty);
            ((b4) this.J).f80663m.setBlankLabel((int) R.string.mfa_load_function_fail);
            ((b4) this.J).f80663m.setBlankActionText((int) R.string.common_tap_to_retry);
            return;
        }
        ((b4) this.J).f80663m.setLoading(true);
        ((b4) this.J).f80663m.setBlankImage((Drawable) null);
        ((b4) this.J).f80663m.setBlankLabelVisibility(false);
        ((b4) this.J).f80663m.setBlankActionTextVisibility(false);
    }

    /* access modifiers changed from: private */
    public void C2(MfaResult mfaResult) {
        ((b4) this.J).f80666p.setVisibility(0);
        ((b4) this.J).f80663m.setLoading(false);
        ((b4) this.J).f80663m.setVisibility(8);
        ((b4) this.J).f80671u.setVisibility(0);
        if (mfaResult == null || !mfaResult.getMfaFeatureEnabled().booleanValue()) {
            ((b4) this.J).f80669s.setActionChecked(false);
            ((b4) this.J).f80672v.setVisibility(8);
            ((b4) this.J).f80660j.setVisibility(0);
            return;
        }
        ((b4) this.J).f80669s.setActionChecked(true);
        ((b4) this.J).f80672v.setVisibility(0);
        ((b4) this.J).f80660j.setVisibility(8);
        if (mfaResult.getMfaEmail() != null) {
            ((b4) this.J).f80655e.setTitleText(mfaResult.getMfaEmail());
        }
    }

    /* access modifiers changed from: private */
    public void D2(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            V2();
        }
    }

    private void E2() {
        com.tplink.design.util.accessibility.g.g(((b4) this.J).f80659i).t();
        com.tplink.design.util.accessibility.g.g(((b4) this.J).f80654d).t();
        com.tplink.design.util.accessibility.g.g(((b4) this.J).f80655e).q(R.string.common_learn_more, getString(R.string.common_learn_more), new p(this));
        com.tplink.design.util.accessibility.g.g(((b4) this.J).f80665o).t();
    }

    private void F2() {
        View.OnClickListener onClickListener;
        View view;
        setTitle(R.string.mfa_login_security);
        ((b4) this.J).f80666p.setVisibility(8);
        ((b4) this.J).f80663m.setLoading(true);
        ((b4) this.J).f80669s.setActionCheckedChangeListener(new n(this));
        ((b4) this.J).f80658h.setOnClickListener(new w(this));
        if (com.tplink.design.util.accessibility.g.q(this)) {
            view = ((b4) this.J).f80655e;
            onClickListener = new x(this);
        } else {
            ((b4) this.J).f80655e.getContent().setOnClickListener(new y(this));
            view = ((b4) this.J).f80655e.getEndIcon();
            onClickListener = new z(this);
        }
        view.setOnClickListener(onClickListener);
        this.P = registerForActivityResult(new b.n(), new a0(this));
        ((b4) this.J).f80667q.setOnClickListener(new b0(this));
        ((b4) this.J).f80661k.setOnClickListener(new c0(this));
        this.Q = registerForActivityResult(new b.n(), new d0(this));
        ((b4) this.J).f80662l.setOnClickListener(new o(this));
        ((b4) this.J).f80663m.setBlankActionClickListener(new v(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 G2() {
        y2();
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            ((b4) this.J).f80669s.setActionChecked(!z10);
            if (!PlatformUtils.t(this)) {
                U2();
            } else if (z10) {
                A2(OperationType.TURN_ON_2FA);
            } else {
                new TurnOffConfirmFragment().show(B0(), TurnOffConfirmFragment.class.getName());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(View view) {
        if (this.S == null) {
            this.S = new c();
        }
        if (!this.S.b(d.b("com/tplink/tpm5/component/account/security/view/LoginSecurityActivity", "lambda$initView$1", new Object[]{view}))) {
            z2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(View view) {
        if (this.S == null) {
            this.S = new c();
        }
        if (!this.S.b(d.b("com/tplink/tpm5/component/account/security/view/LoginSecurityActivity", "lambda$initView$10", new Object[]{view}))) {
            this.M.z();
            B2(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        if (this.S == null) {
            this.S = new c();
        }
        if (!this.S.b(d.b("com/tplink/tpm5/component/account/security/view/LoginSecurityActivity", "lambda$initView$2", new Object[]{view}))) {
            A2(OperationType.CHANGE_EMAIL);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(View view) {
        if (this.S == null) {
            this.S = new c();
        }
        if (!this.S.b(d.b("com/tplink/tpm5/component/account/security/view/LoginSecurityActivity", "lambda$initView$3", new Object[]{view}))) {
            A2(OperationType.CHANGE_EMAIL);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(View view) {
        if (this.S == null) {
            this.S = new c();
        }
        if (!this.S.b(d.b("com/tplink/tpm5/component/account/security/view/LoginSecurityActivity", "lambda$initView$4", new Object[]{view}))) {
            y2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(ActivityResult activityResult) {
        if (activityResult.c() == -1 && activityResult.b() != null) {
            ((b4) this.J).f80667q.setContentText(activityResult.b().getStringExtra("num"));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(View view) {
        if (this.S == null) {
            this.S = new c();
        }
        if (!this.S.b(d.b("com/tplink/tpm5/component/account/security/view/LoginSecurityActivity", "lambda$initView$6", new Object[]{view}))) {
            if (PlatformUtils.t(this)) {
                this.P.b(new Intent(this, TrustedDevicesActivity.class));
            } else {
                U2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(View view) {
        if (this.S == null) {
            this.S = new c();
        }
        if (!this.S.b(d.b("com/tplink/tpm5/component/account/security/view/LoginSecurityActivity", "lambda$initView$7", new Object[]{view}))) {
            if (PlatformUtils.t(this)) {
                Intent intent = new Intent(this, LoginHistoryActivity.class);
                intent.putExtra("MfaFeatureEnabled", true);
                startActivity(intent);
                return;
            }
            U2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            VerifyAccountFragment.Z3(OperationType.TURN_ON_2FA).show(B0(), VerifyAccountFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(View view) {
        if (this.S == null) {
            this.S = new c();
        }
        if (!this.S.b(d.b("com/tplink/tpm5/component/account/security/view/LoginSecurityActivity", "lambda$initView$9", new Object[]{view}))) {
            if (PlatformUtils.t(this)) {
                Intent intent = new Intent(this, LoginHistoryActivity.class);
                intent.putExtra("MfaFeatureEnabled", false);
                this.Q.b(intent);
                return;
            }
            U2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(DialogInterface dialogInterface, int i10) {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(32768);
        startActivity(intent);
        p.t().o0(a.d.f59564n);
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(Integer num) {
        ((b4) this.J).f80667q.setContentText(String.valueOf(num));
    }

    private void U2() {
        nk.b.D(getString(R.string.internet_unavailable_notice), ((b4) this.J).getRoot());
    }

    private void V2() {
        if (!isFinishing() && !isDestroyed()) {
            new x2.b(this).d(false).m(R.string.login_cloud_v2_expired).B(R.string.common_ok, new q(this)).O();
        }
    }

    private void W2() {
        this.M.v().j(this, new r(this));
        this.M.s().j(this, new s(this));
        this.M.u().j(this, new t(this));
        this.M.w().j(this, new u(this));
    }

    private void y2() {
        UserGuideSheetFragment.B3(false).show(B0(), UserGuideSheetFragment.class.getSimpleName());
    }

    private void z2() {
        UserGuideSheetFragment.B3(true).show(B0(), UserGuideSheetFragment.class.getSimpleName());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.M = (f) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((FragmentActivity) this)).a(f.class);
        F2();
        E2();
        W2();
        this.M.z();
    }

    /* access modifiers changed from: protected */
    public void onRestart() {
        super.onRestart();
        this.M.z();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: x2 */
    public b4 t1(@Nullable Bundle bundle) {
        return b4.c(getLayoutInflater());
    }
}
