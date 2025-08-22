package com.tplink.tpm5.component.account.login.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.analysis.a;
import gk.g;
import of.d;
import org.jetbrains.annotations.Nullable;
import sb.c;
import xd.b;

public class AccountPasswordResetActivity extends BaseActivity {
    public static final String Y = "CloudUsername";
    private d Q;
    /* access modifiers changed from: private */
    public g S;
    private boolean W = true;
    private c X;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            AccountPasswordResetActivity.this.S.f81982b.setEnabled(b.h(editable.toString().trim()));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(DialogInterface dialogInterface, int i10) {
        Intent intent = new Intent(this, CreateIdActivity.class);
        intent.putExtra(m3.f58657b, this.S.f81984d.getText().trim());
        startActivity(intent);
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        FeedBackWebActivity.g4(this);
        finish();
    }

    private void C2() {
        new x2.b(this).m(R.string.cloud_account_not_exist_message).B(R.string.common_sign_up, new f(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void D2() {
        androidx.appcompat.app.c a10 = new x2.b(this).n(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.login_cloud_v2_email_resend_reach_limit, getString(R.string.common_technical_support), true, nk.b.r(this), nk.b.u(this), new e(this))).B(R.string.common_ok, (DialogInterface.OnClickListener) null).a();
        a10.show();
        TextView textView = (TextView) a10.findViewById(16908299);
        if (textView != null) {
            textView.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        }
    }

    /* access modifiers changed from: private */
    public void E2(Integer num) {
        if (num == null) {
            this.S.f81982b.setInProgress(true);
            this.W = false;
            return;
        }
        this.S.f81982b.setInProgress(false);
        this.W = true;
        int intValue = num.intValue();
        if (intValue == -21002) {
            D2();
        } else if (intValue == -20600) {
            C2();
        } else if (intValue != 0) {
            nk.b.D(getString(R.string.signup_check_mailbox_activate_send_fail), this.S.getRoot());
        } else {
            Intent intent = new Intent(this, CheckMailboxActivity.class);
            intent.putExtra(m3.f58657b, this.S.f81984d.getText().trim());
            intent.putExtra(m3.f58658c, 2);
            intent.addFlags(jcifs.ntlmssp.a.f91728w);
            startActivity(intent);
            sk.c.k().u(a.b.f59265b, a.C0470a.f59220u);
            finish();
        }
    }

    private void F2() {
        this.Q.f().j(this, new d(this));
    }

    private void u2() {
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59078a0, a.c.f59369g2);
        sk.c.k().u(a.b.f59265b, a.C0470a.f59206s);
        this.Q.j(this.S.f81984d.getText().trim());
    }

    private void v2() {
        com.tplink.design.util.accessibility.g.g(this.S.f81984d).h(new c(this));
    }

    private void w2() {
        com.tplink.tpm5.component.account.login.adapter.a aVar;
        AutoCompleteTextView autoCompleteTextView;
        l2(R.string.login_reset_password);
        i2(R.drawable.mp_svg_nav_cross);
        k2(R.string.common_close);
        if (getIntent() == null || !getIntent().hasExtra(Y)) {
            this.S.f81982b.setEnabled(false);
        } else {
            String stringExtra = getIntent().getStringExtra(Y);
            this.S.f81984d.setText(stringExtra);
            this.S.f81982b.setEnabled(b.h(stringExtra.trim()));
        }
        this.S.f81982b.setOnClickListener(new a(this));
        this.S.f81984d.addTextChangedListener(new a());
        if (this.S.f81984d.getEditText() != null) {
            if (com.tplink.design.util.accessibility.g.q(this)) {
                autoCompleteTextView = (AutoCompleteTextView) this.S.f81984d.getEditText();
                aVar = null;
            } else {
                autoCompleteTextView = (AutoCompleteTextView) this.S.f81984d.getEditText();
                aVar = new com.tplink.tpm5.component.account.login.adapter.a(this);
            }
            autoCompleteTextView.setAdapter(aVar);
            this.S.f81984d.getEditText().setSingleLine();
            this.S.f81984d.getEditText().setImeOptions(6);
            this.S.f81984d.getEditText().setImeActionLabel(getString(R.string.login_reset_password), 6);
            this.S.f81984d.getEditText().setOnEditorActionListener(new b(this));
            this.S.f81984d.getEditText().requestFocus();
            this.S.f81984d.getEditText().setSelection(this.S.f81984d.getText().length());
            com.tplink.libtputility.platform.a.v(this);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String x2() {
        return getString(R.string.account_login_enter_email);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(sb.d.b("com/tplink/tpm5/component/account/login/view/AccountPasswordResetActivity", "lambda$initView$0", new Object[]{view}))) {
            com.tplink.libtputility.platform.a.m(this);
            u2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean z2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10 || !this.S.f81982b.isEnabled()) {
            return false;
        }
        u2();
        return false;
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.f59510e;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.W) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Q = (d) new w0(this).a(d.class);
        F2();
    }

    public void onBackPressed() {
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59078a0, a.c.f59375h2);
        com.tplink.libtputility.platform.a.m(this);
        finish();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        g c10 = g.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
        w2();
        v2();
    }
}
