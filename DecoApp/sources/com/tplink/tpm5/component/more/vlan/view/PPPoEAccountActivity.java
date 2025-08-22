package com.tplink.tpm5.component.more.vlan.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.bean.CaptivePortalAnalysisBean;
import gk.g5;

public class PPPoEAccountActivity extends BaseActivity {
    private g5 Q;
    private MenuItem S;
    private String W;
    private String X;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            PPPoEAccountActivity.this.r2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            PPPoEAccountActivity.this.r2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void p2(boolean z10) {
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    private boolean q2(String str, String str2) {
        TPTextField tPTextField;
        int i10;
        if (str == null || str.length() <= 255) {
            this.Q.f82022d.setError((CharSequence) null);
            if (str2 == null || str2.length() <= 255) {
                this.Q.f82021c.setError((CharSequence) null);
                return true;
            }
            tPTextField = this.Q.f82021c;
            i10 = R.string.wireless_psw_invalid;
        } else {
            tPTextField = this.Q.f82022d;
            i10 = R.string.quicksetup_ip_setting_username_invalid;
        }
        tPTextField.setError((CharSequence) getString(i10));
        return false;
    }

    /* access modifiers changed from: private */
    public void r2() {
        p2(q2(this.Q.f82022d.getText(), this.Q.f82021c.getText()) && O1());
    }

    private void s2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.W = extras.getString("username");
            this.X = extras.getString(CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
        }
    }

    private void t2() {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager != null && getCurrentFocus() != null) {
            inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
        }
    }

    private void u2() {
        l2(R.string.common_account);
        String str = this.W;
        if (!(str == null || this.X == null)) {
            this.Q.f82022d.setText(str);
            this.Q.f82021c.setText(this.X);
        }
        this.Q.f82022d.addTextChangedListener(new a());
        this.Q.f82021c.addTextChangedListener(new b());
        if (this.Q.f82021c.getEditText() != null) {
            this.Q.f82021c.getEditText().setImeOptions(6);
            this.Q.f82021c.getEditText().setImeActionLabel(getString(R.string.common_save), 6);
            this.Q.f82021c.getEditText().setOnEditorActionListener(new f(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean v2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        this.Q.f82021c.clearFocus();
        return false;
    }

    private void w2() {
        Intent intent = getIntent();
        String trim = this.Q.f82022d.getText().trim();
        String trim2 = this.Q.f82021c.getText().trim();
        intent.putExtra("username", trim);
        intent.putExtra(CaptivePortalAnalysisBean.AuthenticationType.PASSWORD, trim2);
        setResult(-1, intent);
        finish();
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return (this.W == null || this.X == null) ? !this.Q.f82022d.getText().isEmpty() || !this.Q.f82021c.getText().isEmpty() : !this.Q.f82022d.getText().equals(this.W) || !this.Q.f82021c.getText().equals(this.X);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.S = findItem;
        findItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            t2();
            w2();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        g5 c10 = g5.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        s2();
        u2();
    }
}
