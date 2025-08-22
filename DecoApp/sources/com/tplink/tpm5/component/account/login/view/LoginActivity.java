package com.tplink.tpm5.component.account.login.view;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.biometric.BiometricPrompt;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.apps.design.media.z;
import com.tplink.apps.network.manager.exception.LoginErrResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.account.guide.view.LoginGuideContainerActivity;
import com.tplink.tpm5.component.account.security.view.CannotRequestCodeFragment;
import com.tplink.tpm5.component.account.security.view.LoginVerificationCodeFragment;
import com.tplink.tpm5.component.account.security.viewmodel.p;
import com.tplink.tpm5.component.account.welcome.view.WelcomeActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.AppLaunchTrace;
import com.tplink.tpm5.component.analysis.bean.BiometricAnalysisBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.ij;
import gk.op;
import gk.z3;
import gm.l;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.d1;
import of.i;
import of.o;
import org.jetbrains.annotations.Nullable;

public class LoginActivity extends BaseActivity {

    /* renamed from: v2  reason: collision with root package name */
    private static final long f58564v2 = 100;

    /* renamed from: w2  reason: collision with root package name */
    private static final String f58565w2 = "email";
    /* access modifiers changed from: private */
    public final AtomicInteger Q = new AtomicInteger(0);
    private String S = "";
    /* access modifiers changed from: private */
    public z3 V1;
    private g<Intent> W;
    private boolean X = true;
    private o Y;
    private i Z;

    /* renamed from: b1  reason: collision with root package name */
    private p f58566b1;

    /* renamed from: b2  reason: collision with root package name */
    private final Runnable f58567b2 = new a();

    /* renamed from: i1  reason: collision with root package name */
    private Snackbar f58568i1 = null;

    /* renamed from: i2  reason: collision with root package name */
    private sb.c f58569i2;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f58570v1 = false;

    /* renamed from: x1  reason: collision with root package name */
    private boolean f58571x1 = false;

    /* renamed from: y1  reason: collision with root package name */
    private ij f58572y1 = null;

    class a implements Runnable {
        a() {
        }

        public void run() {
            if (LoginActivity.this.Q.get() < 3) {
                LoginActivity.this.V1.f86820c.setEnabled(false);
                TPIndeterminateProgressButton tPIndeterminateProgressButton = LoginActivity.this.V1.f86820c;
                LoginActivity loginActivity = LoginActivity.this;
                tPIndeterminateProgressButton.setDefaultText((CharSequence) loginActivity.getString(R.string.login_fail_singapore_symbol, new Object[]{loginActivity.getString(R.string.common_login), String.valueOf(3 - LoginActivity.this.Q.getAndIncrement())}));
                LoginActivity.this.M.postDelayed(this, 1000);
                return;
            }
            LoginActivity.this.Q.set(0);
            LoginActivity.this.V1.f86820c.setEnabled(true);
            LoginActivity.this.V1.f86820c.setDefaultText((CharSequence) LoginActivity.this.getString(R.string.common_login));
            LoginActivity.this.M.removeCallbacks(this);
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            TPInnerErrorTextField tPInnerErrorTextField;
            String str;
            LoginActivity.this.V1.f86822e.setVisibility(8);
            if (editable.toString().length() > 64) {
                tPInnerErrorTextField = LoginActivity.this.V1.f86821d;
                str = LoginActivity.this.getString(R.string.common_invalid_format);
            } else {
                tPInnerErrorTextField = LoginActivity.this.V1.f86821d;
                str = null;
            }
            tPInnerErrorTextField.setError((CharSequence) str);
            LoginActivity.this.V1.f86820c.setEnabled(LoginActivity.this.B4());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class c implements TextWatcher {
        c() {
        }

        public void afterTextChanged(Editable editable) {
            TPInnerErrorTextField tPInnerErrorTextField;
            String str;
            LoginActivity.this.V1.f86822e.setVisibility(8);
            if (TextUtils.isEmpty(editable.toString()) || (editable.toString().length() <= 32 && xd.b.k(editable.toString()))) {
                tPInnerErrorTextField = LoginActivity.this.V1.f86828k;
                str = null;
            } else {
                tPInnerErrorTextField = LoginActivity.this.V1.f86828k;
                str = LoginActivity.this.getString(R.string.common_invalid_format);
            }
            tPInnerErrorTextField.setError((CharSequence) str);
            LoginActivity.this.V1.f86820c.setEnabled(LoginActivity.this.B4());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class d extends View.AccessibilityDelegate {
        d() {
        }

        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            super.performAccessibilityAction(view, i10, bundle);
            return false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(View view, boolean z10) {
        String str;
        TPInnerErrorTextField tPInnerErrorTextField;
        if (!z10) {
            if (TextUtils.isEmpty(this.V1.f86821d.getText()) || A4()) {
                tPInnerErrorTextField = this.V1.f86821d;
                str = null;
            } else {
                tPInnerErrorTextField = this.V1.f86821d;
                str = getString(R.string.common_invalid_format);
            }
            tPInnerErrorTextField.setError((CharSequence) str);
            this.V1.f86820c.setEnabled(B4());
        }
    }

    private boolean A4() {
        return xd.b.h(this.V1.f86821d.getText().trim());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(View view) {
        if (this.f58569i2 == null) {
            this.f58569i2 = new sb.c();
        }
        if (!this.f58569i2.b(sb.d.b("com/tplink/tpm5/component/account/login/view/LoginActivity", "lambda$initView$10", new Object[]{view}))) {
            finish();
        }
    }

    /* access modifiers changed from: private */
    public boolean B4() {
        return !TextUtils.isEmpty(this.V1.f86821d.getText()) && this.V1.f86821d.getError() == null && !TextUtils.isEmpty(this.V1.f86828k.getText()) && this.V1.f86828k.getError() == null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(ViewStub viewStub, View view) {
        ij a10 = ij.a(view);
        this.f58572y1 = a10;
        a10.f82712g.setText(this.Z.x().getCloudUserName());
        String string = getString(R.string.biometric_login_title, new Object[]{getString(R.string.biometric_fingerprint)});
        this.f58572y1.f82708c.setDefaultText((CharSequence) com.tplink.tpm5.util.spannable.d.H().y(this, string, R.drawable.svg_fingerprint, true));
        this.f58572y1.f82708c.setContentDescription(string);
        this.f58572y1.f82708c.setOnClickListener(new w1(this));
        this.f58572y1.f82711f.setOnClickListener(new x1(this));
        this.f58572y1.f82710e.setOnClickListener(new y1(this));
        this.f58572y1.f82707b.setOnClickListener(new z1(this));
    }

    private boolean C4() {
        return xd.b.l(this.V1.f86828k.getText());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view, boolean z10) {
        String str;
        TPInnerErrorTextField tPInnerErrorTextField;
        if (!z10) {
            if (TextUtils.isEmpty(this.V1.f86828k.getText()) || C4()) {
                tPInnerErrorTextField = this.V1.f86828k;
                str = null;
            } else {
                tPInnerErrorTextField = this.V1.f86828k;
                str = getString(R.string.common_invalid_format);
            }
            tPInnerErrorTextField.setError((CharSequence) str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean E3(TextView textView, int i10, KeyEvent keyEvent) {
        String str;
        TPInnerErrorTextField tPInnerErrorTextField;
        if (6 != i10 || !B4()) {
            return false;
        }
        if (C4()) {
            tPInnerErrorTextField = this.V1.f86828k;
            str = null;
        } else {
            tPInnerErrorTextField = this.V1.f86828k;
            str = getString(R.string.common_invalid_format);
        }
        tPInnerErrorTextField.setError((CharSequence) str);
        this.V1.f86820c.setEnabled(B4());
        if (!B4()) {
            return false;
        }
        p3();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(View view) {
        if (this.f58569i2 == null) {
            this.f58569i2 = new sb.c();
        }
        if (!this.f58569i2.b(sb.d.b("com/tplink/tpm5/component/account/login/view/LoginActivity", "lambda$initView$4", new Object[]{view}))) {
            sk.c.k().u(a.b.f59265b, a.C0470a.f59227v);
            K1(CreateIdActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.f58569i2 == null) {
            this.f58569i2 = new sb.c();
        }
        if (!this.f58569i2.b(sb.d.b("com/tplink/tpm5/component/account/login/view/LoginActivity", "lambda$initView$5", new Object[]{view}))) {
            n3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(View view) {
        if (this.f58569i2 == null) {
            this.f58569i2 = new sb.c();
        }
        if (!this.f58569i2.b(sb.d.b("com/tplink/tpm5/component/account/login/view/LoginActivity", "lambda$initView$6", new Object[]{view}))) {
            this.Z.H();
            com.tplink.tpm5.component.analysis.p.t().Y();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(View view) {
        if (this.f58569i2 == null) {
            this.f58569i2 = new sb.c();
        }
        if (!this.f58569i2.b(sb.d.b("com/tplink/tpm5/component/account/login/view/LoginActivity", "lambda$initView$7", new Object[]{view}))) {
            this.Z.H();
            sk.c.k().v(a.b.H0, a.C0470a.f59113e4, new BiometricAnalysisBean().toString());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(View view) {
        if (this.f58569i2 == null) {
            this.f58569i2 = new sb.c();
        }
        if (!this.f58569i2.b(sb.d.b("com/tplink/tpm5/component/account/login/view/LoginActivity", "lambda$initView$8", new Object[]{view}))) {
            this.V1.f86829l.setVisibility(0);
            this.V1.f86823f.setVisibility(8);
            if (this.V1.f86821d.getEditText() != null) {
                this.V1.f86821d.getEditText().requestFocus();
                this.V1.f86821d.getEditText().setSelection(this.V1.f86821d.getText().length());
                com.tplink.libtputility.platform.a.v(this);
            }
            sk.c.k().u(a.b.H0, a.C0470a.f59120f4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(View view) {
        if (this.f58569i2 == null) {
            this.f58569i2 = new sb.c();
        }
        if (!this.f58569i2.b(sb.d.b("com/tplink/tpm5/component/account/login/view/LoginActivity", "lambda$initView$9", new Object[]{view}))) {
            K1(CreateIdActivity.class);
            sk.c.k().u(a.b.H0, a.C0470a.f59143j);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3() {
        if (this.V1.f86826i.getVisibility() == 8) {
            this.V1.f86826i.setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean M3(Runnable runnable, int i10, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            boolean z10 = true;
            if (action == 1) {
                this.M.removeCallbacks(runnable);
                if (motionEvent.getEventTime() - motionEvent.getDownTime() < ((long) i10)) {
                    z10 = false;
                }
                this.f58571x1 = z10;
                p3();
            } else if (action == 3) {
                this.M.removeCallbacks(runnable);
                if (this.V1.f86826i.getVisibility() == 0) {
                    this.V1.f86826i.setVisibility(8);
                }
            }
        } else {
            this.M.removeCallbacks(runnable);
            this.M.postDelayed(runnable, (long) i10);
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(DialogInterface dialogInterface, int i10) {
        n3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(String str, TPModalBottomSheet tPModalBottomSheet, View view) {
        if (this.f58569i2 == null) {
            this.f58569i2 = new sb.c();
        }
        if (!this.f58569i2.b(sb.d.b("com/tplink/tpm5/component/account/login/view/LoginActivity", "lambda$showAccountNeedActivateDialog$32", new Object[]{view}))) {
            this.Y.v(str);
            Intent intent = new Intent(this, CheckMailboxActivity.class);
            intent.putExtra(m3.f58657b, str);
            startActivity(intent);
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(String str, TPModalBottomSheet tPModalBottomSheet, View view) {
        op a10 = op.a(view);
        a10.f84258d.setText(R.string.account_no_activated_title);
        a10.f84256b.setText(String.format(getString(R.string.account_no_activated_tip), new Object[]{str}));
        a10.f84257c.setText(R.string.account_resend_email);
        a10.f84257c.setOnClickListener(new d2(this, str, tPModalBottomSheet));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(DialogInterface dialogInterface, int i10) {
        Intent intent = new Intent(this, CreateIdActivity.class);
        intent.putExtra(m3.f58657b, this.V1.f86821d.getText().trim());
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(DialogInterface dialogInterface, int i10) {
        n3();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 S3(TPSnackBar.a aVar) {
        aVar.Q(-2);
        aVar.U(true);
        aVar.D(Integer.valueOf(R.drawable.mp_svg_nav_cross_secondary));
        return d1.f92397a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(DialogInterface dialogInterface, int i10) {
        ExtensionsKt.w(this);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U3(DialogInterface dialogInterface, int i10) {
        FeedBackWebActivity.g4(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(DialogInterface dialogInterface, int i10) {
        FeedBackWebActivity.g4(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(TCAccountBean tCAccountBean) {
        if (tCAccountBean != null) {
            this.f58570v1 = false;
            this.Y.u(tCAccountBean.getCloudUserName(), tCAccountBean.getPassword(), false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(Integer num) {
        g4(false);
        if (num.intValue() == 7) {
            new x2.b(this).m(R.string.biometric_limit_message).B(R.string.common_got_it_normal, new t1()).O();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(BiometricPrompt.b bVar) {
        if (bVar == null || bVar.b() == null || bVar.b().a() == null) {
            g4(false);
            nk.b.D(getString(R.string.login_failed_to_login), this.V1.getRoot());
            return;
        }
        String g10 = this.Z.g(bVar.b().a(), this.Z.x().getPassword());
        this.f58570v1 = true;
        this.Y.u(this.Z.x().getCloudUserName(), g10, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4() {
        this.Y.x();
        m3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            new z.a(this).b(new c3(this)).c(new d3(this)).a();
        } else {
            m3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4(Boolean bool) {
        if (!Boolean.TRUE.equals(bool)) {
            return;
        }
        if (this.Y.p()) {
            j3();
        } else {
            v4();
        }
    }

    private void f4() {
        TPInnerErrorTextField tPInnerErrorTextField;
        if (!A4() && this.V1.f86821d.getEditText() != null) {
            this.V1.f86821d.getEditText().requestFocus();
            tPInnerErrorTextField = this.V1.f86821d;
        } else if (!C4() && this.V1.f86828k.getEditText() != null) {
            this.V1.f86828k.getEditText().requestFocus();
            tPInnerErrorTextField = this.V1.f86828k;
        } else {
            return;
        }
        tPInnerErrorTextField.getEditText().sendAccessibilityEvent(8);
    }

    private void g4(boolean z10) {
        if (this.f58572y1 != null && this.V1.f86823f.getVisibility() == 0) {
            this.f58572y1.f82708c.setInProgress(z10);
            this.f58572y1.f82711f.setEnabled(!z10);
            this.f58572y1.f82710e.setEnabled(!z10);
        }
    }

    private boolean h3() {
        if (A4() && C4()) {
            return true;
        }
        p4();
        if (!this.Y.q()) {
            return false;
        }
        this.M.postDelayed(this.f58567b2, 0);
        return false;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void h4() {
        this.V1.f86820c.setAccessibilityDelegate(new d());
        this.V1.f86820c.setOnTouchListener(new r2(this, new q2(this), 3000));
    }

    private void i3() {
        if (getIntent() != null) {
            this.S = getIntent().getStringExtra(m3.f58657b);
        }
    }

    private void i4(LoginErrResult loginErrResult) {
        x2.b bVar;
        if (loginErrResult == null) {
            bVar = new x2.b(this).m(R.string.account_locked_notice).B(R.string.common_ok, (DialogInterface.OnClickListener) null);
        } else {
            bVar = new x2.b(this).n(getString(R.string.login_cloud_v2_account_lock_tip, new Object[]{Integer.valueOf(loginErrResult.getLockedMinute())})).B(R.string.login_forget_psw_notice, new z2(this)).r(R.string.common_ok, (DialogInterface.OnClickListener) null);
        }
        bVar.O();
    }

    /* access modifiers changed from: private */
    public void j3() {
        if (z.B(this)) {
            m3();
        } else {
            this.Y.g();
        }
    }

    private void j4() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).h(false).A(R.drawable.svg_admin_head).z(false).m(R.drawable.mp_svg_cross_circle).j(R.string.talkback_close).f(R.layout.sheet_login_account_existed).g(new a2(this, this.V1.f86821d.getText().trim())).L(B0(), "account_existed_fragment");
    }

    private void k3(String str, String str2) {
        LoginCaptchaCheckFragment I3 = LoginCaptchaCheckFragment.I3(str);
        I3.K3(new u1(this, str, str2));
        I3.show(B0(), LoginActivity.class.getName());
    }

    private void k4() {
        new x2.b(this).m(R.string.account_unregistered_notice).B(R.string.common_sign_up, new v1(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void l3() {
        this.f58566b1.G();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f58566b1.j());
        arrayList.add(this.Z.z(this.V1.f86821d.getText().trim()));
        this.f58566b1.k(arrayList);
    }

    private void l4(int i10, LoginErrResult loginErrResult) {
        if (loginErrResult == null) {
            nk.b.D(getString(R.string.login_failed_to_login), this.V1.getRoot());
            return;
        }
        if (i10 == 6) {
            if (loginErrResult.getFailedAttempts() == 10) {
                m4(loginErrResult.getLockedMinute());
                return;
            } else if (loginErrResult.getFailedAttempts() > 6) {
                n4(loginErrResult.getRemainAttempts(), loginErrResult.getFailedAttempts(), loginErrResult.getLockedMinute());
                return;
            }
        } else if (loginErrResult.getFailedAttempts() == 5) {
            i4(loginErrResult);
            return;
        } else if (loginErrResult.getFailedAttempts() > 3) {
            t4(loginErrResult.getRemainAttempts(), loginErrResult.getFailedAttempts(), loginErrResult.getLockedMinute());
            return;
        }
        p4();
    }

    /* access modifiers changed from: private */
    public void m3() {
        Intent intent = new Intent(this, LoginGuideContainerActivity.class);
        z4(intent);
        startActivity(intent);
    }

    private void m4(int i10) {
        new x2.b(this).n(getString(R.string.login_local_singapore_lock_touch_limit_tip, new Object[]{jk.a.r(this, i10)})).B(R.string.login_forget_psw_notice, new s1(this)).r(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void n3() {
        sk.c.k().u(a.b.f59265b, a.C0470a.f59185p);
        this.W.b(new Intent(this, AccountPasswordResetActivity.class));
    }

    private void n4(int i10, int i11, int i12) {
        x2.b bVar = new x2.b(this);
        bVar.n(getString(R.string.login_cloud_password_input_attempts_remaining_tip, new Object[]{Integer.valueOf(i10)}) + "\n" + getString(R.string.login_cloud_v2_password_input_attempts_tip, new Object[]{Integer.valueOf(i11 + i10), Integer.valueOf(i12)})).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void o3() {
        LoginVerificationCodeFragment.C4(this.V1.f86821d.getText().trim(), this.V1.f86828k.getText().trim(), this.Y.k().getMfaProcessId(), this.Y.k().getMfaEmail(), this.f58571x1).show(B0(), LoginVerificationCodeFragment.class.getName());
    }

    private void o4(int i10) {
        CannotRequestCodeFragment.x3(i10).show(B0(), CannotRequestCodeFragment.class.getName());
    }

    private void p3() {
        sk.c.k().u(a.b.f59265b, a.C0470a.f59199r);
        y4();
        int i10 = 8;
        if (!PlatformUtils.t(this)) {
            s4();
            this.V1.f86826i.setVisibility(8);
            if (this.Y.q()) {
                this.M.postDelayed(this.f58567b2, 0);
            }
        } else if (h3()) {
            ImageView imageView = this.V1.f86826i;
            if (this.f58571x1) {
                i10 = 0;
            }
            imageView.setVisibility(i10);
            com.tplink.libtputility.platform.a.m(this);
            this.f58570v1 = false;
            this.Y.u(this.V1.f86821d.getText().trim(), this.V1.f86828k.getText(), this.f58571x1);
        }
    }

    private void p4() {
        this.V1.f86829l.setVisibility(0);
        this.V1.f86822e.setVisibility(0);
        this.V1.f86820c.setEnabled(false);
        if (this.Z != null && this.f58570v1) {
            this.V1.f86830m.setVisibility(8);
            this.V1.f86827j.setVisibility(0);
            this.V1.f86823f.setVisibility(8);
            this.f58568i1 = TPSnackBar.p(this.V1.getRoot(), getString(R.string.biometric_password_login_toast), new b3());
            this.Z.F();
        }
        f4();
    }

    /* access modifiers changed from: private */
    public void q3(Integer num) {
        g7.b bVar;
        long j10;
        Runnable runnable;
        int i10;
        if (num == null) {
            this.V1.f86820c.setInProgress(true);
            g4(true);
            this.X = false;
            return;
        }
        if (!(num.intValue() == 0 || num.intValue() == 5)) {
            this.V1.f86826i.setVisibility(8);
        }
        LoginErrResult k10 = this.Y.k();
        td.a.g("handleLoginResult", String.valueOf(num));
        int intValue = num.intValue();
        if (intValue == -23029) {
            k3(this.V1.f86821d.getText().trim(), this.V1.f86828k.getText());
        } else if (intValue == -23003) {
            K1(AppUpgrade2FaActivity.class);
        } else if (intValue == -21001) {
            o4(1);
        } else if (intValue != -20677) {
            if (intValue == -20615) {
                i10 = R.string.wireless_psw_invalid;
            } else if (intValue == -20200) {
                i10 = R.string.account_signup_email_invalid;
            } else if (intValue == -20004) {
                u4();
            } else if (intValue != -10306) {
                if (!(intValue == 0 || intValue == 13)) {
                    if (intValue == -20662) {
                        o4(24);
                    } else if (intValue == -20661) {
                        i4(k10);
                    } else if (intValue == 3) {
                        s4();
                    } else if (!(intValue == 4 || intValue == 5)) {
                        if (intValue != 6) {
                            switch (intValue) {
                                case -20602:
                                    j4();
                                    break;
                                case -20601:
                                    break;
                                case -20600:
                                    k4();
                                    break;
                                default:
                                    i10 = R.string.login_failed_to_login;
                                    break;
                            }
                        } else if (this.Y.f()) {
                            r4();
                        }
                        l4(num.intValue(), k10);
                    }
                }
                l3();
            } else {
                w4();
            }
            nk.b.D(getString(i10), this.V1.getRoot());
        } else {
            o3();
        }
        if (t3(num.intValue())) {
            this.X = true;
            if (this.Y.q()) {
                bVar = this.M;
                runnable = this.f58567b2;
                j10 = 0;
            } else {
                bVar = this.M;
                runnable = new o2(this);
                j10 = f58564v2;
            }
            bVar.postDelayed(runnable, j10);
        }
    }

    /* access modifiers changed from: private */
    public void q4(TCAccountBean tCAccountBean) {
        if (tCAccountBean != null) {
            if (TextUtils.isEmpty(this.S) && !TextUtils.isEmpty(tCAccountBean.getCloudUserName()) && !"test@tp-link.net".equals(tCAccountBean.getCloudUserName())) {
                this.V1.f86821d.setText(tCAccountBean.getCloudUserName());
                EditText editText = this.V1.f86821d.getEditText();
                Objects.requireNonNull(editText);
                editText.setSelection(this.V1.f86821d.getText().length());
            }
            if (!TextUtils.isEmpty(tCAccountBean.getPassword())) {
                this.V1.f86828k.setText(tCAccountBean.getPassword());
                EditText editText2 = this.V1.f86828k.getEditText();
                Objects.requireNonNull(editText2);
                editText2.setSelection(this.V1.f86828k.getText().length());
            }
        }
    }

    /* access modifiers changed from: private */
    public void r3(Integer num) {
        CoordinatorLayout b10;
        String string;
        l lVar;
        td.a.c("LoginActivity: fingerprint status = " + num);
        if (num == null) {
            nk.b.D(getString(R.string.login_failed_to_login), this.V1.getRoot());
            return;
        }
        if (num.intValue() == 1) {
            com.tplink.libtputility.platform.a.m(this);
            this.V1.f86829l.setVisibility(8);
            this.V1.f86823f.setVisibility(0);
            this.V1.f86830m.setVisibility(0);
            this.V1.f86827j.setVisibility(8);
        } else {
            if (this.V1.f86821d.getEditText() != null) {
                this.V1.f86821d.getEditText().requestFocus();
                this.V1.f86821d.getEditText().setSelection(this.V1.f86821d.getText().length());
                com.tplink.libtputility.platform.a.v(this);
            }
            this.V1.f86829l.setVisibility(0);
            this.V1.f86823f.setVisibility(8);
            this.V1.f86830m.setVisibility(8);
            this.V1.f86827j.setVisibility(0);
        }
        if (num.intValue() == 2) {
            b10 = this.V1.getRoot();
            string = getString(R.string.biometric_password_changed);
            new n2
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00b2: CONSTRUCTOR  (r1v7 ? I:com.tplink.tpm5.component.account.login.view.n2) =  call: com.tplink.tpm5.component.account.login.view.n2.<init>():void type: CONSTRUCTOR in method: com.tplink.tpm5.component.account.login.view.LoginActivity.r3(java.lang.Integer):void, dex: classes5.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:256)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:211)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:204)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:318)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.util.ArrayList.forEach(ArrayList.java:1259)
                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v7 ?
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:620)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	... 38 more
                */
            /*
                this = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "LoginActivity: fingerprint status = "
                r0.append(r1)
                r0.append(r6)
                java.lang.String r0 = r0.toString()
                td.a.c(r0)
                if (r6 != 0) goto L_0x0027
                r6 = 2131954767(0x7f130c4f, float:1.9546043E38)
                java.lang.String r6 = r5.getString(r6)
                gk.z3 r0 = r5.V1
                androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r0.getRoot()
                nk.b.D(r6, r0)
                return
            L_0x0027:
                int r0 = r6.intValue()
                r1 = 1
                r2 = 8
                r3 = 0
                if (r0 != r1) goto L_0x0051
                com.tplink.libtputility.platform.a.m(r5)
                gk.z3 r0 = r5.V1
                androidx.core.widget.NestedScrollView r0 = r0.f86829l
                r0.setVisibility(r2)
                gk.z3 r0 = r5.V1
                android.view.ViewStub r0 = r0.f86823f
                r0.setVisibility(r3)
                gk.z3 r0 = r5.V1
                com.tplink.design.button.TPUnderlineButton r0 = r0.f86830m
                r0.setVisibility(r3)
                gk.z3 r0 = r5.V1
                com.tplink.design.button.TPUnderlineButton r0 = r0.f86827j
                r0.setVisibility(r2)
                goto L_0x009c
            L_0x0051:
                gk.z3 r0 = r5.V1
                com.tplink.design.text.TPInnerErrorTextField r0 = r0.f86821d
                android.widget.EditText r0 = r0.getEditText()
                if (r0 == 0) goto L_0x0080
                gk.z3 r0 = r5.V1
                com.tplink.design.text.TPInnerErrorTextField r0 = r0.f86821d
                android.widget.EditText r0 = r0.getEditText()
                r0.requestFocus()
                gk.z3 r0 = r5.V1
                com.tplink.design.text.TPInnerErrorTextField r0 = r0.f86821d
                android.widget.EditText r0 = r0.getEditText()
                gk.z3 r4 = r5.V1
                com.tplink.design.text.TPInnerErrorTextField r4 = r4.f86821d
                java.lang.String r4 = r4.getText()
                int r4 = r4.length()
                r0.setSelection(r4)
                com.tplink.libtputility.platform.a.v(r5)
            L_0x0080:
                gk.z3 r0 = r5.V1
                androidx.core.widget.NestedScrollView r0 = r0.f86829l
                r0.setVisibility(r3)
                gk.z3 r0 = r5.V1
                android.view.ViewStub r0 = r0.f86823f
                r0.setVisibility(r2)
                gk.z3 r0 = r5.V1
                com.tplink.design.button.TPUnderlineButton r0 = r0.f86830m
                r0.setVisibility(r2)
                gk.z3 r0 = r5.V1
                com.tplink.design.button.TPUnderlineButton r0 = r0.f86827j
                r0.setVisibility(r3)
            L_0x009c:
                int r0 = r6.intValue()
                r2 = 2
                if (r0 != r2) goto L_0x00bc
                gk.z3 r6 = r5.V1
                androidx.coordinatorlayout.widget.CoordinatorLayout r6 = r6.getRoot()
                r0 = 2131952369(0x7f1302f1, float:1.9541179E38)
                java.lang.String r0 = r5.getString(r0)
                com.tplink.tpm5.component.account.login.view.n2 r1 = new com.tplink.tpm5.component.account.login.view.n2
                r1.<init>()
            L_0x00b5:
                com.google.android.material.snackbar.Snackbar r6 = com.tplink.design.snackbar.TPSnackBar.p(r6, r0, r1)
                r5.f58568i1 = r6
                goto L_0x00e1
            L_0x00bc:
                int r6 = r6.intValue()
                r0 = 3
                if (r6 != r0) goto L_0x00e1
                gk.z3 r6 = r5.V1
                androidx.coordinatorlayout.widget.CoordinatorLayout r6 = r6.getRoot()
                java.lang.Object[] r0 = new java.lang.Object[r1]
                r1 = 2131952359(0x7f1302e7, float:1.9541159E38)
                java.lang.String r1 = r5.getString(r1)
                r0[r3] = r1
                r1 = 2131952378(0x7f1302fa, float:1.9541197E38)
                java.lang.String r0 = r5.getString(r1, r0)
                com.tplink.tpm5.component.account.login.view.p2 r1 = new com.tplink.tpm5.component.account.login.view.p2
                r1.<init>()
                goto L_0x00b5
            L_0x00e1:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.account.login.view.LoginActivity.r3(java.lang.Integer):void");
        }

        private void r4() {
            new x2.b(this).J(R.string.dashboard_local_connection_update_deco_app_dialog_title).m(R.string.onboarding_optimize_connect_local_connect_update_app_tip_1).B(R.string.common_upgrade_now, new g3(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).d(false).a().show();
        }

        private void s3() {
            l2(R.string.app_slogan);
            i2(R.drawable.mp_svg_nav_cross);
            k2(R.string.talkback_close);
            this.V1.f86820c.setEnabled(B4());
            if (!TextUtils.isEmpty(this.S)) {
                this.V1.f86821d.setText(this.S);
            }
            this.W = registerForActivityResult(new b.n(), new b2(this));
            if (this.V1.f86821d.getEditText() != null) {
                this.V1.f86821d.getEditText().setSingleLine();
                this.V1.f86821d.getEditText().setImeOptions(5);
                this.V1.f86821d.T(new c2(this));
            }
            ExtensionsKt.f(this.V1.f86828k);
            if (this.V1.f86828k.getEditText() != null) {
                this.V1.f86828k.getEditText().setSingleLine();
                this.V1.f86828k.getEditText().setImeOptions(6);
                this.V1.f86828k.getEditText().setImeActionLabel(getString(R.string.common_login), 6);
                this.V1.f86828k.getEditText().setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.V1.f86828k.T(new e2(this));
                this.V1.f86828k.getEditText().setOnEditorActionListener(new f2(this));
            }
            this.V1.f86827j.setOnClickListener(new g2(this));
            this.V1.f86824g.setOnClickListener(new h2(this));
            this.V1.f86821d.V(new b());
            this.V1.f86828k.V(new c());
            h4();
            this.V1.f86830m.setOnClickListener(new i2(this));
            this.V1.f86823f.setOnInflateListener(new j2(this));
            this.V1.f86830m.setText(getString(R.string.biometric_login_title, new Object[]{getString(R.string.biometric_fingerprint)}));
        }

        private void s4() {
            nk.b.D(getString(R.string.internet_error_login_failed_toast), this.V1.getRoot());
        }

        private boolean t3(int i10) {
            return (i10 == 13 || i10 == 4 || i10 == 5 || i10 == 0) ? false : true;
        }

        private void t4(int i10, int i11, int i12) {
            x2.b bVar = new x2.b(this);
            bVar.n(getString(R.string.login_cloud_password_input_attempts_remaining_tip, new Object[]{Integer.valueOf(i10)}) + "\n" + getString(R.string.login_cloud_password_input_attempts_tip, new Object[]{Integer.valueOf(i11 + i10), Integer.valueOf(i12)})).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
        }

        private boolean u3() {
            Integer f10 = this.Y.l().f();
            return f10 != null && f10.intValue() == 4;
        }

        private void u4() {
            String str;
            int lockedMinute = this.Y.k().getLockedMinute();
            if (lockedMinute == 1) {
                str = String.format(Locale.getDefault(), "%d %s", new Object[]{1, getString(R.string.common_minute)});
            } else {
                str = String.format(Locale.getDefault(), "%d %s", new Object[]{Integer.valueOf(lockedMinute), getString(R.string.common_minutes)});
            }
            new x2.b(this).d(false).f(getLayoutInflater().inflate(R.layout.layout_account_lock_dlg_custom_title, (ViewGroup) null)).n(getString(R.string.security_optimization_limit_message_2, new Object[]{str})).B(R.string.trouble_shooting_contact_us_title, new e3(this)).r(R.string.common_ok, new f3()).O();
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void v3(String str, String str2) {
            this.Y.w(new TCAccountBean(str, str2));
        }

        private void v4() {
            RegionCodeConfirmFragment regionCodeConfirmFragment = new RegionCodeConfirmFragment();
            regionCodeConfirmFragment.show(B0(), RegionCodeConfirmFragment.class.getName());
            regionCodeConfirmFragment.C3(new m2(this));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void w3() {
            this.V1.f86820c.setInProgress(false);
            g4(false);
        }

        private void w4() {
            new x2.b(this).d(false).f(getLayoutInflater().inflate(R.layout.layout_account_lock_dlg_custom_title, (ViewGroup) null)).m(R.string.security_optimization_limit_message_3).B(R.string.trouble_shooting_contact_us_title, new k2(this)).r(R.string.common_ok, new l2()).O();
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ d1 x3(TPSnackBar.a aVar) {
            aVar.Q(-2);
            aVar.U(true);
            aVar.D(Integer.valueOf(R.drawable.mp_svg_nav_cross_secondary));
            return d1.f92397a;
        }

        private void x4() {
            this.Y.j().j(this, new s2(this));
            this.Y.l().j(this, new t2(this));
            this.Y.h().j(this, new u2(this));
            i iVar = this.Z;
            if (iVar != null) {
                iVar.B().j(this, new v2(this));
                this.Z.i().j(this, new w2(this));
                this.Z.j().j(this, new x2(this));
            }
            this.Y.m().j(this, new y2(this));
            this.f58566b1.n().j(this, new a3(this));
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ d1 y3(TPSnackBar.a aVar) {
            aVar.Q(-2);
            aVar.U(true);
            aVar.D(Integer.valueOf(R.drawable.mp_svg_nav_cross_secondary));
            return d1.f92397a;
        }

        private void y4() {
            com.tplink.tpm5.component.analysis.p.t().o(AppLaunchTrace.EVENT_LOGIN);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void z3(ActivityResult activityResult) {
            if (activityResult.c() == -1 && activityResult.b() != null) {
                String stringExtra = activityResult.b().getStringExtra(m3.f58656a);
                if (!TextUtils.isEmpty(stringExtra)) {
                    this.V1.f86821d.setText(stringExtra);
                    this.V1.f86828k.setText("");
                    EditText editText = this.V1.f86821d.getEditText();
                    Objects.requireNonNull(editText);
                    editText.setSelection(stringExtra.length());
                }
            }
        }

        private void z4(@NonNull Intent intent) {
            intent.addFlags(32768);
            Bundle extras = (getIntent() == null || getIntent().getExtras() == null) ? null : getIntent().getExtras();
            if (this.Z.y() != null) {
                if (extras == null) {
                    extras = new Bundle();
                }
                extras.putBoolean(this.Z.y(), true);
            }
            if (this.f58566b1.r() != null) {
                if (extras == null) {
                    extras = new Bundle();
                }
                extras.putBoolean(this.f58566b1.r(), true);
            }
            if (u3()) {
                if (extras == null) {
                    extras = new Bundle();
                }
                extras.putBoolean("is_go_to_network_list", true);
            }
            if (extras != null) {
                intent.putExtras(extras);
            }
            if (getIntent() != null && getIntent().getData() != null) {
                intent.setData(getIntent().getData());
            }
        }

        /* access modifiers changed from: protected */
        public String B1() {
            return a.d.f59504d;
        }

        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            if (this.X) {
                return super.dispatchTouchEvent(motionEvent);
            }
            return true;
        }

        /* access modifiers changed from: protected */
        public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
            this.Y = (o) new w0(this).a(o.class);
            i iVar = (i) new w0(this).a(i.class);
            this.Z = iVar;
            iVar.o(this);
            this.f58566b1 = (p) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((FragmentActivity) this)).a(p.class);
            x4();
        }

        public void onBackPressed() {
            if (this.X) {
                Intent intent = new Intent(this, WelcomeActivity.class);
                intent.putExtra("auto_goto_login", false);
                intent.setFlags(268468224);
                startActivity(intent);
            }
        }

        /* access modifiers changed from: protected */
        public void onDestroy() {
            this.M.removeCallbacksAndMessages((Object) null);
            super.onDestroy();
        }

        /* access modifiers changed from: protected */
        public void onNewIntent(Intent intent) {
            super.onNewIntent(intent);
            String stringExtra = intent.getStringExtra(m3.f58657b);
            if (!TextUtils.isEmpty(stringExtra)) {
                this.S = stringExtra;
                this.V1.f86821d.setText(stringExtra);
                EditText editText = this.V1.f86821d.getEditText();
                Objects.requireNonNull(editText);
                editText.setSelection(this.S.length());
            }
            this.V1.f86828k.setText("");
            this.V1.f86822e.setVisibility(8);
        }

        public boolean onOptionsItemSelected(MenuItem menuItem) {
            if (menuItem.getItemId() != 16908332) {
                return super.onOptionsItemSelected(menuItem);
            }
            com.tplink.libtputility.platform.a.m(this);
            onBackPressed();
            return true;
        }

        /* access modifiers changed from: protected */
        public void onRestoreInstanceState(Bundle bundle) {
            super.onRestoreInstanceState(bundle);
            String string = bundle.getString("email");
            if (this.V1 != null && string != null && !string.isEmpty()) {
                this.V1.f86821d.setText(string);
                EditText editText = this.V1.f86821d.getEditText();
                Objects.requireNonNull(editText);
                editText.setSelection(string.length());
            }
        }

        /* access modifiers changed from: protected */
        public void onResume() {
            com.tplink.tpm5.component.account.login.adapter.a aVar;
            AutoCompleteTextView autoCompleteTextView;
            this.V1.f86828k.setText("");
            i iVar = this.Z;
            if (iVar != null) {
                iVar.A(this.V1.f86821d.getText());
            }
            if (com.tplink.tpm5.util.talkback.b.a(this)) {
                EditText editText = this.V1.f86821d.getEditText();
                Objects.requireNonNull(editText);
                autoCompleteTextView = (AutoCompleteTextView) editText;
                aVar = null;
            } else {
                EditText editText2 = this.V1.f86821d.getEditText();
                Objects.requireNonNull(editText2);
                autoCompleteTextView = (AutoCompleteTextView) editText2;
                aVar = new com.tplink.tpm5.component.account.login.adapter.a(this);
            }
            autoCompleteTextView.setAdapter(aVar);
            this.V1.f86822e.setVisibility(8);
            super.onResume();
        }

        /* access modifiers changed from: protected */
        public void onSaveInstanceState(@NonNull Bundle bundle) {
            super.onSaveInstanceState(bundle);
            if (!this.V1.f86821d.getText().isEmpty()) {
                bundle.putString("email", this.V1.f86821d.getText());
            }
        }

        /* access modifiers changed from: protected */
        public void onStop() {
            super.onStop();
            Snackbar snackbar = this.f58568i1;
            if (snackbar != null) {
                snackbar.A();
            }
        }

        /* access modifiers changed from: protected */
        public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
            getWindow().addFlags(8192);
            z3 c10 = z3.c(getLayoutInflater());
            this.V1 = c10;
            setContentView((View) c10.getRoot());
            i3();
            s3();
        }
    }
