package com.tplink.tpm5.component.more.wan.view;

import android.content.Intent;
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
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import gk.m7;
import java.util.Objects;

public class WanPPPoEAdvancedActivity extends BaseActivity {
    public static final String Z = "pppoe_advanced_enable";

    /* renamed from: b1  reason: collision with root package name */
    public static final String f70639b1 = "pppoe_service_name";

    /* renamed from: i1  reason: collision with root package name */
    public static final String f70640i1 = "pppoe_server_name";
    private m7 Q;
    private MenuItem S;
    private boolean W;
    private String X = "";
    private String Y = "";

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            WanPPPoEAdvancedActivity.this.q2();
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
            WanPPPoEAdvancedActivity.this.q2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public void q2() {
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setEnabled(w2() && O1());
        }
    }

    private void r2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.W = extras.getBoolean(Z, false);
            this.X = extras.getString(f70639b1, "");
            this.Y = extras.getString(f70640i1, "");
        }
    }

    private void s2() {
        l2(R.string.advanced_title);
        this.Q.f83661c.setActionCheckedChangeListener(new y3(this));
        this.Q.f83661c.setActionChecked(this.W);
        this.Q.f83664f.setVisibility(this.W ? 0 : 8);
        this.Q.f83665g.setText(this.X);
        this.Q.f83665g.addTextChangedListener(new a());
        this.Q.f83663e.setText(this.Y);
        this.Q.f83663e.addTextChangedListener(new b());
        EditText editText = this.Q.f83663e.getEditText();
        Objects.requireNonNull(editText);
        editText.setImeOptions(6);
        EditText editText2 = this.Q.f83663e.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText3 = this.Q.f83663e.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnEditorActionListener(new z3(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(CompoundButton compoundButton, boolean z10, boolean z11) {
        q2();
        this.Q.f83664f.setVisibility(z10 ? 0 : 8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean u2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        this.Q.f83663e.clearFocus();
        return false;
    }

    private void v2() {
        com.tplink.libtputility.platform.a.m(this);
        Intent intent = new Intent();
        intent.putExtra(Z, this.Q.f83661c.I());
        intent.putExtra(f70639b1, this.Q.f83665g.getText());
        intent.putExtra(f70640i1, this.Q.f83663e.getText());
        setResult(-1, intent);
        finish();
    }

    private boolean w2() {
        return !this.Q.f83661c.I() || !this.Q.f83665g.getText().isEmpty() || !this.Q.f83663e.getText().isEmpty();
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        boolean I = this.Q.f83661c.I();
        boolean z10 = this.W;
        if (I != z10) {
            return true;
        }
        return z10 && (!this.Q.f83665g.getText().equals(this.X) || !this.Q.f83663e.getText().equals(this.Y));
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
            v2();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        m7 c10 = m7.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        r2();
        s2();
    }
}
