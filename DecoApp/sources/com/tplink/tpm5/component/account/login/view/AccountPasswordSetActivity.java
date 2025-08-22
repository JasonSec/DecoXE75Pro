package com.tplink.tpm5.component.account.login.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.PasswordTransformationMethod;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.w0;
import com.google.android.material.textfield.TextInputLayout;
import com.tplink.apps.design.view.CommonWebActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.g2;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.text.TPIndicatorTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.account.login.view.z;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.RegisterResultType;
import com.tplink.tpm5.component.analysis.bean.SignUpAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.functionusage.RegisterUsageLabel;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import com.tplink.tpm5.util.spannable.d;
import gk.h;
import gk.op;
import gk.qr;
import java.util.Objects;
import kotlin.d1;
import nk.b;
import of.h0;
import sb.c;

public class AccountPasswordSetActivity extends BaseActivity {
    private static final String V1 = "privacy_dialog_tag";

    /* renamed from: b2  reason: collision with root package name */
    private static c f58538b2 = null;

    /* renamed from: y1  reason: collision with root package name */
    public static final String f58539y1 = "signup_email";
    private final int Q = 8;
    private final int S = 32;
    private String W;
    private boolean X = true;
    private boolean Y = false;
    private boolean Z = false;
    /* access modifiers changed from: private */

    /* renamed from: b1  reason: collision with root package name */
    public boolean f58540b1 = false;
    /* access modifiers changed from: private */

    /* renamed from: i1  reason: collision with root package name */
    public h f58541i1;

    /* renamed from: v1  reason: collision with root package name */
    private h0 f58542v1;

    /* renamed from: x1  reason: collision with root package name */
    private c f58543x1;

    class a implements z.c {
        a() {
        }

        public void a(boolean z10, boolean z11) {
            boolean unused = AccountPasswordSetActivity.this.f58540b1 = z10 && z11;
            AccountPasswordSetActivity.this.f3();
        }

        public void b() {
            com.tplink.libtputility.platform.a.m(AccountPasswordSetActivity.this);
            if (AccountPasswordSetActivity.this.f58541i1.f82238b.isEnabled()) {
                AccountPasswordSetActivity.this.N2();
            }
        }

        public void c(boolean z10) {
            AccountPasswordSetActivity.this.f58541i1.f82238b.setEnabled(z10);
        }
    }

    private SpannableString H2() {
        return d.H().w(this, R.string.login_agree_app_tip, getString(R.string.about_item_title_terms), getString(R.string.about_item_title_privacy), true, b.r(this), b.u(this), new t(this), new u(this));
    }

    private void I2() {
        if (getIntent() != null) {
            this.W = getIntent().getStringExtra(f58539y1);
        }
    }

    private String J2() {
        String str = this.W;
        return (str == null || str.isEmpty()) ? "" : xd.a.r(this.W.toLowerCase());
    }

    private void K2(String str, String str2) {
        Intent intent = new Intent(this, CommonWebActivity.class);
        intent.putExtra("toolbar_title", str);
        intent.putExtra("url", str2);
        startActivity(intent);
    }

    private void L2() {
        Intent intent = new Intent(this, CheckMailboxActivity.class);
        intent.putExtra(m3.f58657b, this.W);
        intent.putExtra(m3.f58658c, 1);
        intent.putExtra(m3.f58660e, this.Z);
        intent.putExtra(m3.f58661f, PwdLUDSScoreUtil.r(this.f58541i1.f82241e.getText()).name().toLowerCase());
        startActivity(intent);
        finish();
    }

    private void M2(int i10) {
        String str;
        CoordinatorLayout coordinatorLayout;
        String str2;
        if (i10 != -21002) {
            if (i10 == -20623) {
                str = RegisterResultType.USER_ACTIVATED;
            } else if (i10 != -20621) {
                if (i10 == -20615) {
                    l3(RegisterResultType.PASSWORD_INVALID);
                    this.f58541i1.f82241e.setError(getString(R.string.sign_up_cloud_password_error, new Object[]{8, 32}));
                    coordinatorLayout = this.f58541i1.getRoot();
                    str2 = getString(R.string.sign_up_cloud_password_error, new Object[]{8, 32});
                } else if (i10 == -20602) {
                    l3(RegisterResultType.ACCOUNT_INACTIVATE);
                    g3(false);
                    return;
                } else if (i10 == -20200) {
                    l3(RegisterResultType.ADDRESS_INVALID);
                    coordinatorLayout = this.f58541i1.getRoot();
                    str2 = getString(R.string.account_signup_email_invalid);
                } else if (i10 != 0) {
                    TPSnackBar.p(this.f58541i1.getRoot(), getString(R.string.account_sign_up_fail_internet), new l()).m0();
                    l3(RegisterResultType.PASSWORD_INVALID);
                    return;
                } else {
                    L2();
                    return;
                }
                TPSnackBar.o(coordinatorLayout, str2);
                return;
            } else {
                str = RegisterResultType.ACCOUNT_EXIST;
            }
            l3(str);
            g3(true);
            return;
        }
        i3();
    }

    /* access modifiers changed from: private */
    public void N2() {
        this.f58541i1.f82241e.clearFocus();
        this.f58541i1.f82240d.clearFocus();
        this.f58541i1.f82238b.setInProgress(false);
        if (!xd.b.h(this.W) || !this.f58541i1.f82241e.getText().equals(this.f58541i1.f82240d.getText()) || !this.f58540b1) {
            this.f58541i1.f82238b.setEnabled(false);
            e3();
            return;
        }
        k3();
        if (!this.Y) {
            h3();
            return;
        }
        sk.c.k().v(a.b.f59262a, a.C0470a.f59143j, rd.b.a().z(new RegisterUsageLabel(J2())));
        this.f58542v1.F(this.W, this.f58541i1.f82241e.getText(), this.Z);
    }

    private void O2() {
        l2(R.string.signup_set_your_password);
        f3();
        ExtensionsKt.g(this.f58541i1.f82241e);
        ExtensionsKt.g(this.f58541i1.f82240d);
        new z().o(this.f58541i1.f82241e).C(this.f58541i1.f82240d).F(this.f58542v1.o(), this.W, true).G(new a()).m();
        this.f58541i1.f82238b.setOnClickListener(new i(this));
        if (this.f58541i1.f82240d.getEditText() != null) {
            this.f58541i1.f82240d.getEditText().setSingleLine();
            this.f58541i1.f82240d.getEditText().setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.f58541i1.f82240d.getEditText().setImeActionLabel(getString(R.string.common_sign_up), 6);
        }
        if (this.f58541i1.f82241e.getEditText() != null) {
            this.f58541i1.f82241e.getEditText().setSingleLine();
            this.f58541i1.f82241e.getEditText().setTransformationMethod(PasswordTransformationMethod.getInstance());
            if (!g.q(this)) {
                this.f58541i1.f82241e.getEditText().requestFocus();
                com.tplink.libtputility.platform.a.v(this);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(View view) {
        K2(getString(R.string.about_item_title_terms), com.tplink.tpm5.b.V);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(View view) {
        K2(getString(R.string.about_item_title_privacy), com.tplink.tpm5.b.P);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 R2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(View view) {
        if (this.f58543x1 == null) {
            this.f58543x1 = new c();
        }
        if (!this.f58543x1.b(sb.d.b("com/tplink/tpm5/component/account/login/view/AccountPasswordSetActivity", "lambda$initView$0", new Object[]{view}))) {
            com.tplink.libtputility.platform.a.m(this);
            N2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(boolean z10, View view) {
        if (this.f58543x1 == null) {
            this.f58543x1 = new c();
        }
        if (!this.f58543x1.b(sb.d.b("com/tplink/tpm5/component/account/login/view/AccountPasswordSetActivity", "lambda$showLoginAlertFrag$5", new Object[]{view}))) {
            if (z10) {
                Intent intent = new Intent(this, LoginActivity.class);
                intent.putExtra(m3.f58657b, this.W);
                startActivity(intent);
                p.t().o0(a.d.f59546k);
                finish();
                return;
            }
            this.f58542v1.D(this.W);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(boolean z10, TPModalBottomSheet tPModalBottomSheet, View view) {
        op a10 = op.a(view);
        a10.f84258d.setText(z10 ? R.string.account_existed_title : R.string.account_no_activated_title);
        a10.f84256b.setText(z10 ? String.format(getString(R.string.account_existed_tip), new Object[]{this.W}) : String.format(getString(R.string.account_no_activated_tip), new Object[]{this.W}));
        a10.f84257c.setText(z10 ? R.string.common_login : R.string.account_resend_email);
        a10.f84257c.setOnClickListener(new h(this, z10));
        tPModalBottomSheet.C0(a10.f84258d);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(CompoundButton compoundButton, boolean z10) {
        this.Z = z10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(TPModalBottomSheet tPModalBottomSheet, qr qrVar, View view) {
        if (this.f58543x1 == null) {
            this.f58543x1 = new c();
        }
        if (!this.f58543x1.b(sb.d.b("com/tplink/tpm5/component/account/login/view/AccountPasswordSetActivity", "lambda$showPrivacyDialog$11", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
            this.Y = qrVar.f84835c.isChecked();
            N2();
            sk.c.k().v(a.b.f59325y0, a.C0470a.N3, new SignUpAnalysisBean(Boolean.valueOf(qrVar.f84840h.isChecked())).toString());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String X2() {
        return g.s(getString(R.string.account_login_accept_privacy_policy), getString(R.string.common_required));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Y2() {
        return getString(R.string.account_login_subscribe_to_newsletter);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(TPModalBottomSheet tPModalBottomSheet, View view) {
        qr a10 = qr.a(view);
        a10.f84836d.setMovementMethod(d.H().I());
        a10.f84836d.setText(H2());
        a10.f84836d.setOnTouchListener(new d.u(new g(a10)));
        a10.f84837e.setEnabled(false);
        this.Z = !this.f58542v1.r();
        this.Y = false;
        a10.f84835c.setChecked(false);
        a10.f84840h.setChecked(this.Z);
        a10.f84835c.setOnCheckedChangeListener(new n(a10));
        a10.f84841i.setOnTouchListener(new d.u(new o(a10)));
        a10.f84840h.setOnCheckedChangeListener(new p(this));
        a10.f84837e.setOnClickListener(new q(this, tPModalBottomSheet, a10));
        com.tplink.design.util.accessibility.d r10 = g.g(a10.f84835c).r(new r(this));
        TPCheckbox tPCheckbox = a10.f84835c;
        Objects.requireNonNull(tPCheckbox);
        r10.i(new g2(tPCheckbox));
        com.tplink.design.util.accessibility.d r11 = g.g(a10.f84840h).r(new s(this));
        TPCheckbox tPCheckbox2 = a10.f84840h;
        Objects.requireNonNull(tPCheckbox2);
        r11.i(new g2(tPCheckbox2));
        tPModalBottomSheet.C0(a10.f84835c);
        g.g(a10.f84838f).t();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a3(qr qrVar, View view) {
        if (f58538b2 == null) {
            f58538b2 = new c();
        }
        if (!f58538b2.b(sb.d.b("com/tplink/tpm5/component/account/login/view/AccountPasswordSetActivity", "lambda$showPrivacyDialog$7", new Object[]{view}))) {
            qrVar.f84835c.performClick();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void c3(qr qrVar, View view) {
        if (f58538b2 == null) {
            f58538b2 = new c();
        }
        if (!f58538b2.b(sb.d.b("com/tplink/tpm5/component/account/login/view/AccountPasswordSetActivity", "lambda$showPrivacyDialog$9", new Object[]{view}))) {
            qrVar.f84840h.performClick();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(View view) {
        FeedBackWebActivity.g4(this);
        finish();
    }

    private void e3() {
        TextInputLayout textInputLayout;
        if (!this.f58541i1.f82241e.getText().equals(this.f58541i1.f82240d.getText()) && this.f58541i1.f82240d.getEditText() != null) {
            this.f58541i1.f82240d.getEditText().requestFocus();
            textInputLayout = this.f58541i1.f82240d;
        } else if (!this.f58540b1 && this.f58541i1.f82241e.getEditText() != null) {
            this.f58541i1.f82241e.getEditText().requestFocus();
            textInputLayout = this.f58541i1.f82241e;
        } else {
            return;
        }
        textInputLayout.getEditText().sendAccessibilityEvent(8);
    }

    /* access modifiers changed from: private */
    public void f3() {
        this.f58541i1.f82238b.setEnabled(xd.b.h(this.W) && this.f58541i1.f82241e.getText().equals(this.f58541i1.f82240d.getText()) && this.f58540b1);
    }

    private void g3(boolean z10) {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.svg_admin_head).K(true).z(false).m(R.drawable.mp_svg_cross_circle).j(R.string.talkback_close).f(R.layout.sheet_login_account_existed).g(new k(this, z10)).L(B0(), "account_existed_fragment");
    }

    private void h3() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).m(R.drawable.mp_svg_cross_circle).j(R.string.talkback_close).A(R.drawable.svg_document).z(false).f(R.layout.sheet_privacy_agreement).g(new v(this)).L(B0(), V1);
    }

    private void i3() {
        androidx.appcompat.app.c a10 = new x2.b(this).n(d.H().p(this, R.string.login_cloud_v2_email_resend_reach_limit, getString(R.string.common_technical_support), true, b.r(this), b.u(this), new j(this))).B(R.string.common_ok, (DialogInterface.OnClickListener) null).a();
        a10.show();
        TextView textView = (TextView) a10.findViewById(16908299);
        if (textView != null) {
            textView.setMovementMethod(d.H().I());
        }
    }

    /* access modifiers changed from: private */
    public void j3(Integer num) {
        if (num == null) {
            this.f58541i1.f82238b.setInProgress(true);
            this.X = false;
            return;
        }
        this.f58541i1.f82238b.setInProgress(false);
        this.X = true;
        M2(num.intValue());
    }

    private void k3() {
        sk.c.k().u(a.b.f59325y0, a.C0470a.O3);
    }

    private void l3(String str) {
        sk.c.k().v(a.b.f59262a, a.C0470a.f59150k, rd.b.a().z(new RegisterUsageLabel(J2(), str)));
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.X) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        h0 h0Var = (h0) new w0(this).a(h0.class);
        this.f58542v1 = h0Var;
        h0Var.p().j(this, new m(this));
        TPIndicatorTextField tPIndicatorTextField = this.f58541i1.f82241e;
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(this.f58542v1.s() ? 10 : 8);
        tPIndicatorTextField.setPlaceholderText(getString(R.string.password_least_placeholder_text, objArr));
        O2();
        DialogFragment dialogFragment = (DialogFragment) B0().s0(V1);
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        getWindow().addFlags(8192);
        h c10 = h.c(getLayoutInflater());
        this.f58541i1 = c10;
        setContentView((View) c10.getRoot());
        I2();
    }
}
