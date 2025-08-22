package com.tplink.tpm5.component.account.detail.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.apps.network.manager.exception.LoginErrResult;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.login.view.AccountPasswordResetActivity;
import com.tplink.tpm5.component.account.login.view.LoginActivity;
import com.tplink.tpm5.component.account.login.view.m3;
import com.tplink.tpm5.component.account.login.view.z;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.SignUpAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import gk.f;
import java.util.Objects;
import kotlin.d1;
import mf.h;
import org.jetbrains.annotations.Nullable;
import sk.c;

public class AccountChangePasswordActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public MenuItem Q = null;
    /* access modifiers changed from: private */
    public boolean S;
    private boolean W;
    private h X = null;
    private f Y;

    class a implements z.c {
        a() {
        }

        public void a(boolean z10, boolean z11) {
            boolean unused = AccountChangePasswordActivity.this.S = z10 && z11;
            if (AccountChangePasswordActivity.this.Q != null) {
                AccountChangePasswordActivity.this.Q.setEnabled(AccountChangePasswordActivity.this.X2());
            }
        }

        public void b() {
            AccountChangePasswordActivity.this.E2();
        }

        public void c(boolean z10) {
            if (AccountChangePasswordActivity.this.Q != null) {
                AccountChangePasswordActivity.this.Q.setEnabled(z10);
            }
        }
    }

    class b extends Snackbar.a {
        b() {
        }

        /* renamed from: c */
        public void a(Snackbar snackbar, int i10) {
            super.a(snackbar, i10);
            AccountChangePasswordActivity.this.T2();
        }
    }

    private void C2() {
        this.Y.f81755f.clearFocus();
        this.Y.f81751b.clearFocus();
        if (!Y2() || !this.S) {
            this.Q.setEnabled(false);
        } else {
            this.X.x(this.Y.f81753d.getText(), this.Y.f81755f.getText());
        }
    }

    private void D2() {
        startActivity(new Intent(this, AccountPasswordResetActivity.class));
        finish();
    }

    /* access modifiers changed from: private */
    public void E2() {
        com.tplink.libtputility.platform.a.m(this);
        if (this.X.p()) {
            S2(new b0(this));
        } else {
            F2();
        }
    }

    private void F2() {
        c.k().v("CategoryButtonClicks", a.C0470a.f59116f0, a.c.f59447t2);
        com.tplink.libtputility.platform.a.m(this);
        C2();
    }

    private void G2() {
        l2(R.string.title_change_password);
        ExtensionsKt.g(this.Y.f81753d);
        ExtensionsKt.g(this.Y.f81755f);
        ExtensionsKt.g(this.Y.f81751b);
        new z().o(this.Y.f81755f).C(this.Y.f81751b).F(this.X.m(), this.X.i(), false).G(new a()).m();
        EditText editText = this.Y.f81751b.getEditText();
        Objects.requireNonNull(editText);
        editText.setImeActionLabel(getString(R.string.common_save), 6);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        F2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        F2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(DialogInterface dialogInterface, int i10) {
        D2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(DialogInterface dialogInterface, int i10) {
        onBackPressed();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(DialogInterface dialogInterface, int i10) {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(32768);
        intent.putExtra(m3.f58657b, this.X.i());
        startActivity(intent);
        p.t().o0(a.d.f59534i);
        finish();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 M2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        aVar.Q(-1);
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 N2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        this.Y.f81753d.requestFocus();
        com.tplink.libtputility.platform.a.v(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(Boolean bool) {
        if (bool.booleanValue()) {
            S2(new y(this));
            return;
        }
        this.Y.f81753d.requestFocus();
        com.tplink.libtputility.platform.a.v(this);
    }

    private void Q2(int i10) {
        new x2.b(this).n(getString(R.string.login_cloud_v2_account_lock_tip, new Object[]{Integer.valueOf(i10)})).d(false).B(R.string.login_forget_psw_notice, new d0(this)).r(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void R2(LoginErrResult loginErrResult) {
        if (loginErrResult != null) {
            if (loginErrResult.getRemainAttempts() == 0) {
                Q2(loginErrResult.getLockedMinute());
            } else if (loginErrResult.getFailedAttempts() > 3) {
                V2(loginErrResult);
            } else {
                this.Y.f81753d.setError((CharSequence) getString(R.string.incorrect_password_tip));
            }
        }
    }

    private void S2(DialogInterface.OnClickListener onClickListener) {
        new x2.b(this, 2132017852).m(R.string.bridge_mode_change_password_tip).d(false).r(R.string.common_continue_anyway, onClickListener).B(R.string.common_cancel, new h0(this)).O();
    }

    /* access modifiers changed from: private */
    public void T2() {
        if (!isFinishing() && !isDestroyed()) {
            new x2.b(this).m(R.string.login_cloud_v2_expired).B(R.string.common_ok, new e0(this)).d(false).O();
        }
    }

    /* access modifiers changed from: private */
    public void U2(Integer num) {
        if (num == null) {
            ExtensionsKt.a0(this.Q, true);
            this.W = true;
            return;
        }
        ExtensionsKt.a0(this.Q, false);
        this.W = false;
        int intValue = num.intValue();
        if (intValue == -20661) {
            Q2(this.X.j().getLockedMinute());
        } else if (intValue == -20615) {
            this.Y.f81753d.setError((CharSequence) getString(R.string.wireless_psw_invalid));
        } else if (intValue == -20601) {
            R2(this.X.j());
        } else if (intValue != 0) {
            TPSnackBar.p(this.Y.getRoot(), getString(R.string.account_change_pwd_failed), new g0());
        } else {
            this.W = true;
            TPSnackBar.p(this.Y.getRoot(), getString(R.string.account_change_pwd_successful), new f0()).u(new b());
            c.k().v(a.b.I0, a.C0470a.f59127g4, new SignUpAnalysisBean(PwdLUDSScoreUtil.r(this.Y.f81755f.getText()).name().toLowerCase()).toString());
        }
    }

    private void V2(@NonNull LoginErrResult loginErrResult) {
        x2.b bVar = new x2.b(this);
        bVar.n(getString(R.string.login_cloud_password_input_attempts_remaining_tip, new Object[]{Integer.valueOf(loginErrResult.getRemainAttempts())}) + "\n" + getString(R.string.login_cloud_password_input_attempts_tip, new Object[]{Integer.valueOf(loginErrResult.getFailedAttempts() + loginErrResult.getRemainAttempts()), Integer.valueOf(loginErrResult.getLockedMinute())})).d(false).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void W2() {
        this.X.l().j(this, new z(this));
        this.X.k().j(this, new a0(this));
    }

    /* access modifiers changed from: private */
    public boolean X2() {
        return !TextUtils.isEmpty(this.Y.f81753d.getText()) && !TextUtils.isEmpty(this.Y.f81755f.getText()) && !TextUtils.isEmpty(this.Y.f81751b.getText()) && Y2() && this.S;
    }

    private boolean Y2() {
        return this.Y.f81755f.getText().equals(this.Y.f81751b.getText());
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.f59534i;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.W) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.X = (h) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((FragmentActivity) this)).a(h.class);
        G2();
        W2();
    }

    public void onBackPressed() {
        c.k().v("CategoryButtonClicks", a.C0470a.f59116f0, a.c.f59453u2);
        com.tplink.libtputility.platform.a.m(this);
        finish();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.Q = findItem;
        findItem.setEnabled(false);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            if (this.X.p()) {
                S2(new c0(this));
            } else {
                F2();
            }
        } else if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        getWindow().addFlags(8192);
        f c10 = f.c(getLayoutInflater());
        this.Y = c10;
        setContentView((View) c10.getRoot());
    }
}
