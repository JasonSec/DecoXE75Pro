package com.tplink.tpm5.component.more.usb.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.widget.TextViewCompat;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import gk.t6;
import java.util.Objects;

public class UsbSettingDetailMoreActivity extends BaseActivity {
    public static final String X = "port_internet";
    /* access modifiers changed from: private */
    public String Q = "";
    private t6 S;
    /* access modifiers changed from: private */
    public MenuItem W;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            if (editable.toString().isEmpty() || Integer.parseInt(editable.toString()) <= 65535) {
                UsbSettingDetailMoreActivity.this.x2(false);
                if (UsbSettingDetailMoreActivity.this.W != null) {
                    UsbSettingDetailMoreActivity.this.W.setEnabled(!UsbSettingDetailMoreActivity.this.Q.equals(editable.toString().trim()));
                    return;
                }
                return;
            }
            UsbSettingDetailMoreActivity.this.x2(true);
            if (UsbSettingDetailMoreActivity.this.W != null) {
                UsbSettingDetailMoreActivity.this.W.setEnabled(false);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private boolean s2() {
        String trim = this.S.f85440d.getText().trim();
        if (trim.equals("21")) {
            return true;
        }
        return trim.matches("[\\d]{4,5}") && Integer.parseInt(trim.trim()) >= 1024 && Integer.parseInt(trim.trim()) <= 65535;
    }

    private void t2() {
        if (!s2()) {
            x2(true);
            MenuItem menuItem = this.W;
            if (menuItem != null) {
                menuItem.setEnabled(false);
                return;
            }
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(X, this.S.f85440d.getText().trim() != null ? this.S.f85440d.getText().trim() : this.Q);
        setResult(-1, intent);
        finish();
    }

    private void u2() {
        l2(R.string.advanced_ipv6_firewall_port);
        if (getIntent().getExtras().getString(X) != null) {
            this.Q = getIntent().getExtras().getString(X);
        }
        this.S.f85440d.setText(this.Q);
        this.S.f85440d.getEditText().setSelection(this.Q.length());
        this.S.f85440d.requestFocus();
        this.S.f85440d.addTextChangedListener(new a());
        EditText editText = this.S.f85440d.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new r0(this));
        EditText editText2 = this.S.f85440d.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setImeOptions(6);
        EditText editText3 = this.S.f85440d.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setImeActionLabel(getString(R.string.common_done), 6);
        EditText editText4 = this.S.f85440d.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setOnEditorActionListener(new s0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(View view, boolean z10) {
        if (z10 || s2()) {
            x2(false);
            if (this.W != null && !this.Q.equals(this.S.f85440d.getText().trim())) {
                this.W.setEnabled(true);
                return;
            }
            return;
        }
        x2(true);
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            menuItem.setEnabled(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean w2(TextView textView, int i10, KeyEvent keyEvent) {
        MenuItem menuItem;
        if (6 != i10 || (menuItem = this.W) == null || !menuItem.isEnabled()) {
            return false;
        }
        t2();
        return false;
    }

    /* access modifiers changed from: private */
    public void x2(boolean z10) {
        TextViewCompat.E(this.S.f85439c, z10 ? 2132018632 : 2132018654);
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return !this.Q.equals(this.S.f85440d.getText().trim());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_done, menu);
        MenuItem findItem = menu.findItem(R.id.common_done);
        this.W = findItem;
        findItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_done) {
            return super.onOptionsItemSelected(menuItem);
        }
        t2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        t6 c10 = t6.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
        u2();
    }
}
