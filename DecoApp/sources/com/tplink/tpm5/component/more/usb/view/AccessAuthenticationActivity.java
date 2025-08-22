package com.tplink.tpm5.component.more.usb.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.text.TPIndicatorTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.usb.repository.bo.AuthenticationBean;
import com.tplink.tpm5.component.more.usb.viewmodel.l;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import gk.c;
import java.util.Objects;
import java.util.regex.Pattern;

public class AccessAuthenticationActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public c Q;
    private l S;
    /* access modifiers changed from: private */
    public MenuItem W;
    private boolean X = false;
    private String Y = "";
    private String Z = "";

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            if (AccessAuthenticationActivity.this.W != null) {
                AccessAuthenticationActivity.this.W.setEnabled(AccessAuthenticationActivity.this.y2());
            }
            AccessAuthenticationActivity.this.Q.f80860c.setError((CharSequence) null);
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
            boolean z10 = true;
            if (editable.toString().length() > 32) {
                AccessAuthenticationActivity.this.Q.f80866i.setError(AccessAuthenticationActivity.this.getString(R.string.usb_storage_password_error, new Object[]{10, 32}));
                if (AccessAuthenticationActivity.this.W == null) {
                    return;
                }
            } else if (editable.toString().contains(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
                AccessAuthenticationActivity.this.Q.f80866i.setError(AccessAuthenticationActivity.this.getString(R.string.usb_access_account_error_with_blank));
                if (AccessAuthenticationActivity.this.W == null) {
                    return;
                }
            } else {
                if (AccessAuthenticationActivity.this.W != null) {
                    AccessAuthenticationActivity.this.W.setEnabled(AccessAuthenticationActivity.this.y2());
                }
                AccessAuthenticationActivity.this.Q.f80866i.setError((CharSequence) null);
                TPIndicatorTextField tPIndicatorTextField = AccessAuthenticationActivity.this.Q.f80866i;
                if (editable.toString().length() < 10) {
                    z10 = false;
                }
                tPIndicatorTextField.g(z10);
                PwdLUDSScoreUtil.Level r10 = PwdLUDSScoreUtil.r(editable.toString());
                AccessAuthenticationActivity.this.Q.f80866i.setIndicator(AccessAuthenticationActivity.this.getString(PwdLUDSScoreUtil.s(r10)), r10.getMinValue());
                AccessAuthenticationActivity.this.Q.getRoot().announceForAccessibility(AccessAuthenticationActivity.this.getString(PwdLUDSScoreUtil.s(r10)));
                return;
            }
            AccessAuthenticationActivity.this.W.setEnabled(false);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view, boolean z10) {
        if (!z10 && !I2()) {
            this.Q.f80860c.setError((CharSequence) getString(R.string.usb_account_check, new Object[]{1, 15, "\\/:*?\"<>|@+=;,.[]()$"}));
            MenuItem menuItem = this.W;
            if (menuItem != null) {
                menuItem.setEnabled(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view, boolean z10) {
        if (!z10 && !x2()) {
            this.Q.f80866i.setError(getString(R.string.usb_storage_password_error, new Object[]{10, 32}));
            MenuItem menuItem = this.W;
            if (menuItem != null) {
                menuItem.setEnabled(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean C2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        this.Q.f80866i.clearFocus();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(k kVar) {
        if (kVar.c() != null) {
            H2((AuthenticationBean) kVar.c());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(Integer num) {
        ExtensionsKt.a0(this.W, false);
        if (num.intValue() == 0) {
            finish();
        } else {
            nk.b.D(getString(R.string.common_failed), this.Q.getRoot());
        }
    }

    private void F2() {
        if (!this.Q.f80867j.getActionSwitch().isChecked()) {
            ExtensionsKt.a0(this.W, true);
            this.S.E(false, this.Y, this.Z);
        } else if (!I2() || !J2()) {
            if (!I2()) {
                this.Q.f80860c.setError((CharSequence) getString(R.string.usb_account_check, new Object[]{1, 15, "\\/:*?\"<>|@+=;,.[]()$"}));
            }
            if (!x2()) {
                this.Q.f80866i.setError(getString(R.string.usb_storage_password_error, new Object[]{10, 32}));
            }
            MenuItem menuItem = this.W;
            if (menuItem != null) {
                menuItem.setEnabled(false);
            }
        } else {
            this.S.F(this.Q.f80867j.getActionSwitch().isChecked(), this.Q.f80860c.getText(), this.Q.f80866i.getText(), this.Z);
            ExtensionsKt.a0(this.W, true);
        }
    }

    private void G2() {
        this.S.k().j(this, new e(this));
        this.S.s().j(this, new f(this));
    }

    private void H2(AuthenticationBean authenticationBean) {
        if (authenticationBean != null) {
            this.X = authenticationBean.isEnable();
            this.Q.f80867j.getActionSwitch().setChecked(this.X);
            int i10 = 8;
            boolean z10 = false;
            this.Q.f80863f.setVisibility(this.X ? 0 : 8);
            TextView textView = this.Q.f80859b;
            if (this.S.w() && authenticationBean.isEnable()) {
                i10 = 0;
            }
            textView.setVisibility(i10);
            String str = "";
            this.Y = authenticationBean.getUsername() == null ? str : authenticationBean.getUsername();
            if (authenticationBean.getPassword() != null) {
                str = authenticationBean.getPassword();
            }
            this.Z = str;
            this.Q.f80860c.setText(this.Y);
            this.Q.f80860c.getEditText().setSelection(this.Y.length());
            this.Q.f80866i.setText(this.Z);
            TPIndicatorTextField tPIndicatorTextField = this.Q.f80866i;
            if (this.Z.length() >= 10) {
                z10 = true;
            }
            tPIndicatorTextField.g(z10);
            this.Q.f80866i.getEditText().setSelection(this.Z.length());
        }
    }

    private boolean I2() {
        String text = this.Q.f80860c.getText();
        return text.matches("[^\\\\:*?\"<>|@+=;,.\\[\\]()$/]{1,15}") && text.matches("^((?!\\s).)*$");
    }

    private boolean J2() {
        return !this.Q.f80866i.getText().contains(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR) && x2();
    }

    private void w2() {
        l2(R.string.usb_authentication);
        this.Z = this.Q.f80866i.getText();
        this.Q.f80867j.getActionSwitch().setOnUserCheckedChangeListener(new a(this));
        this.Q.f80860c.addTextChangedListener(new a());
        EditText editText = this.Q.f80860c.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new b(this));
        this.Q.f80866i.addTextChangedListener(new b());
        EditText editText2 = this.Q.f80866i.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setImeOptions(6);
        EditText editText3 = this.Q.f80866i.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText4 = this.Q.f80866i.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setOnFocusChangeListener(new c(this));
        EditText editText5 = this.Q.f80866i.getEditText();
        Objects.requireNonNull(editText5);
        editText5.setOnEditorActionListener(new d(this));
    }

    /* access modifiers changed from: private */
    public boolean y2() {
        return (this.X ^ this.Q.f80867j.getActionSwitch().isChecked()) || !this.Y.equals(this.Q.f80860c.getText()) || !this.Z.equals(this.Q.f80866i.getText());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            int i10 = 0;
            this.Q.f80863f.setVisibility(z10 ? 0 : 8);
            TextView textView = this.Q.f80859b;
            if (!this.S.w() || !z10) {
                i10 = 8;
            }
            textView.setVisibility(i10);
            MenuItem menuItem = this.W;
            if (menuItem != null) {
                menuItem.setEnabled(y2());
            }
        }
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            return menuItem.isEnabled();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (l) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(l.class);
        w2();
        G2();
        g.g(this.Q.f80864g).t();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.W = findItem;
        findItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        F2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        getWindow().addFlags(8192);
        c c10 = c.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }

    public boolean x2() {
        String text = this.Q.f80866i.getText();
        if (!xd.b.i(text) && Pattern.compile("^[\\x21-\\x7e]{10,32}$").matcher(text).matches()) {
            return Pattern.compile("(?!^[0-9]+$)(?!^[A-Za-z]+$)(?!^[^A-Za-z0-9]+$)^.{10,32}$").matcher(text).matches();
        }
        return false;
    }
}
