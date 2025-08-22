package com.tplink.tpm5.component.account.login.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.RegisterResultType;
import com.tplink.tpm5.component.analysis.bean.functionusage.RegisterUsageLabel;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.op;
import gk.w1;
import java.util.Objects;
import kotlin.d1;
import of.h0;
import sb.c;
import sb.d;
import xd.b;

public class CreateIdActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public w1 Q;
    private h0 S;
    private RegionCode W;
    private boolean X = true;
    private c Y;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            String obj = editable.toString();
            if (TextUtils.isEmpty(obj)) {
                CreateIdActivity.this.Q.f86082d.setError((CharSequence) null);
            } else if (obj.length() <= 64) {
                CreateIdActivity.this.Q.f86082d.setError((CharSequence) null);
                CreateIdActivity.this.Q.f86081c.setEnabled(true);
                return;
            } else {
                CreateIdActivity.this.Q.f86082d.setError((CharSequence) CreateIdActivity.this.getString(R.string.account_signup_email_invalid));
            }
            CreateIdActivity.this.Q.f86081c.setEnabled(false);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void E2(String str) {
        if (TextUtils.isEmpty(str)) {
            this.Q.f86081c.setEnabled(false);
        } else if (!b.h(str)) {
            this.Q.f86082d.setError((CharSequence) getString(R.string.account_signup_email_invalid));
            this.Q.f86081c.setEnabled(false);
            Z2();
        } else {
            this.Q.f86082d.setError((CharSequence) null);
            this.Q.f86081c.setEnabled(true);
        }
    }

    private void F2() {
        if (getIntent() == null || getIntent().getStringExtra(m3.f58657b) == null) {
            this.Q.f86081c.setEnabled(false);
            return;
        }
        this.Q.f86082d.setText(getIntent().getStringExtra(m3.f58657b));
        if (this.Q.f86082d.getEditText() != null) {
            this.Q.f86082d.getEditText().setSelection(getIntent().getStringExtra(m3.f58657b).length());
        }
        E2(this.Q.f86082d.getText());
    }

    private String G2() {
        String trim = this.Q.f86082d.getText().trim();
        return !trim.isEmpty() ? xd.a.r(trim.toLowerCase()) : "";
    }

    private void H2() {
        E2(this.Q.f86082d.getText());
        if (!this.Q.f86081c.isEnabled()) {
            this.Q.f86081c.setInProgress(false);
        } else if (this.W != null) {
            this.S.l(this.Q.f86082d.getText().trim(), this.W.getRegionCode());
            this.S.E(this.W.getRegionCode());
        } else {
            x2.b bVar = new x2.b(this);
            bVar.K(getString(R.string.create_id_select_region) + com.alibaba.android.arouter.utils.b.f17338h).B(R.string.common_ok, new r1(this)).x(new d1(this)).O();
            sk.c.k().u(a.b.f59262a, a.C0470a.Q4);
        }
    }

    private void I2() {
        g.g(this.Q.f86082d).h(new l1(this));
        g.g(this.Q.f86085g).r(new m1(this)).h(new n1(this));
        g.g(this.Q.f86081c).h(new o1(this));
    }

    private void J2() {
        com.tplink.tpm5.component.account.login.adapter.a aVar;
        AutoCompleteTextView autoCompleteTextView;
        l2(R.string.sign_up_create_an_account);
        i2(R.drawable.mp_svg_nav_cross);
        k2(R.string.talkback_close);
        this.Q.f86085g.setOnClickListener(new e1(this));
        this.Q.f86081c.setOnClickListener(new f1(this));
        this.Q.f86080b.setOnClickListener(new g1(this));
        this.Q.f86082d.addTextChangedListener(new a());
        if (this.W == null) {
            this.W = ExtensionsKt.l(this);
        }
        RegionCode regionCode = this.W;
        if (regionCode != null) {
            this.Q.f86085g.setText(regionCode.getResId());
        } else {
            this.Q.f86085g.setText(R.string.create_id_select_region);
        }
        if (this.Q.f86082d.getEditText() != null) {
            if (com.tplink.tpm5.util.talkback.b.a(this)) {
                EditText editText = this.Q.f86082d.getEditText();
                Objects.requireNonNull(editText);
                autoCompleteTextView = (AutoCompleteTextView) editText;
                aVar = null;
            } else {
                autoCompleteTextView = (AutoCompleteTextView) this.Q.f86082d.getEditText();
                aVar = new com.tplink.tpm5.component.account.login.adapter.a(this);
            }
            autoCompleteTextView.setAdapter(aVar);
            this.Q.f86082d.getEditText().setOnFocusChangeListener(new h1(this));
            this.Q.f86082d.getEditText().setSingleLine();
            this.Q.f86082d.getEditText().setImeOptions(6);
            this.Q.f86082d.getEditText().setOnEditorActionListener(new i1(this));
            this.Q.f86082d.getEditText().requestFocus();
            this.Q.f86082d.getEditText().setSelection(this.Q.f86082d.getText().length());
            com.tplink.libtputility.platform.a.v(this);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(DialogInterface dialogInterface) {
        this.Q.f86081c.O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(DialogInterface dialogInterface, int i10) {
        c3();
        this.Q.f86081c.O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String M2() {
        return getString(R.string.account_login_enter_email);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String N2() {
        if (this.W == null) {
            return this.Q.f86085g.getText().toString();
        }
        return g.s(getString(R.string.common_region), this.Q.f86085g.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String O2() {
        return getString(R.string.account_login_activate_to_change_region);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String P2() {
        if (!this.Q.f86081c.isEnabled()) {
            return getString(R.string.account_login_enter_email_before_continuing);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/account/login/view/CreateIdActivity", "lambda$initView$0", new Object[]{view}))) {
            c3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/account/login/view/CreateIdActivity", "lambda$initView$1", new Object[]{view}))) {
            com.tplink.libtputility.platform.a.m(this);
            H2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/account/login/view/CreateIdActivity", "lambda$initView$2", new Object[]{view}))) {
            com.tplink.libtputility.platform.a.m(this);
            K1(LoginActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view, boolean z10) {
        if (!z10) {
            E2(this.Q.f86082d.getText());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean U2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        H2();
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 V2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(boolean z10, String str, View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/account/login/view/CreateIdActivity", "lambda$showLoginAlertFrag$12", new Object[]{view}))) {
            if (z10) {
                Intent intent = new Intent(this, LoginActivity.class);
                intent.putExtra(m3.f58657b, str);
                startActivity(intent);
                p.t().o0(a.d.f59552l);
            } else {
                this.S.D(str);
                Intent intent2 = new Intent(this, CheckMailboxActivity.class);
                intent2.putExtra(m3.f58657b, str);
                startActivity(intent2);
            }
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(boolean z10, String str, TPModalBottomSheet tPModalBottomSheet, View view) {
        op a10 = op.a(view);
        a10.f84258d.setText(z10 ? R.string.account_existed_title : R.string.account_no_activated_title);
        a10.f84256b.setText(z10 ? String.format(getString(R.string.account_existed_tip), new Object[]{str}) : String.format(getString(R.string.account_no_activated_tip), new Object[]{str}));
        a10.f84257c.setText(z10 ? R.string.common_login : R.string.account_resend_email);
        a10.f84257c.setOnClickListener(new q1(this, z10, str));
        g.g(a10.f84258d).t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(RegionCode regionCode) {
        RegionCode regionCode2 = this.W;
        String str = "";
        String regionCode3 = regionCode2 == null ? str : regionCode2.getRegionCode();
        if (regionCode != null) {
            str = regionCode.getRegionCode();
        }
        f3(regionCode3, str);
        this.W = regionCode;
        if (regionCode != null) {
            this.Q.f86085g.setText(regionCode.getResId());
            this.S.E(regionCode.getRegionCode());
        }
    }

    private void Z2() {
        if (this.Q.f86082d.getEditText() != null) {
            this.Q.f86082d.getEditText().requestFocus();
            this.Q.f86082d.getEditText().sendAccessibilityEvent(8);
        }
    }

    /* access modifiers changed from: private */
    public void a3(Integer num) {
        if (num == null) {
            this.Q.f86081c.setInProgress(true);
            this.X = false;
            return;
        }
        this.Q.f86081c.setInProgress(false);
        this.X = true;
        int intValue = num.intValue();
        if (intValue == -20623) {
            e3(RegisterResultType.USER_ACTIVATED);
            b3(true);
        } else if (intValue == -20602) {
            e3(RegisterResultType.ACCOUNT_INACTIVATE);
            b3(false);
        } else if (intValue != -20600) {
            TPSnackBar.p(this.Q.getRoot(), getString(R.string.account_sign_up_fail_internet), new j1()).m0();
        } else {
            Intent intent = new Intent(this, AccountPasswordSetActivity.class);
            intent.putExtra(AccountPasswordSetActivity.f58539y1, this.Q.f86082d.getText().trim());
            startActivity(intent);
        }
    }

    private void b3(boolean z10) {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.svg_admin_head).K(true).z(false).m(R.drawable.mp_svg_cross_circle).j(R.string.talkback_close).f(R.layout.sheet_login_account_existed).g(new p1(this, z10, this.Q.f86082d.getText().trim())).L(B0(), "account_existed_fragment");
    }

    private void c3() {
        AccountRegionChooseFragment accountRegionChooseFragment = new AccountRegionChooseFragment(this.W);
        accountRegionChooseFragment.show(B0(), AccountRegionChooseFragment.class.getSimpleName());
        accountRegionChooseFragment.H3(new c1(this));
    }

    private void d3() {
        this.S.m().j(this, new k1(this));
    }

    private void e3(String str) {
        sk.c.k().v(a.b.f59262a, a.C0470a.f59150k, rd.b.a().z(new RegisterUsageLabel(G2(), str)));
    }

    private void f3(String str, String str2) {
        sk.c.k().v(a.b.f59262a, a.C0470a.f59157l, rd.b.a().z(new RegisterUsageLabel(G2(), str, str2)));
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.X) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (h0) new w0(this).a(h0.class);
        F2();
        J2();
        I2();
        d3();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            com.tplink.libtputility.platform.a.m(this);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        getWindow().addFlags(8192);
        w1 c10 = w1.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
