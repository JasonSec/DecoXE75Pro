package com.tplink.tpm5.component.more.lan.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.l6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import lh.a;
import sb.c;
import sb.d;
import vd.b;

public class SubnetMaskSelectActivity extends BaseActivity<l6> implements TextWatcher {
    private static final String V1 = "255.0.0.0";

    /* renamed from: b2  reason: collision with root package name */
    private static final String f63623b2 = "subnetMask";

    /* renamed from: v1  reason: collision with root package name */
    private static final String f63624v1 = "255.255.255.0";

    /* renamed from: x1  reason: collision with root package name */
    private static final String f63625x1 = "255.255.252.0";

    /* renamed from: y1  reason: collision with root package name */
    private static final String f63626y1 = "255.255.0.0";
    private final List<CharSequence> Q = new ArrayList();
    private MenuItem S;
    private CharSequence W = "";
    private CharSequence X = "";
    private CharSequence Y = "";
    private l6 Z;

    /* renamed from: b1  reason: collision with root package name */
    private a f63627b1;

    /* renamed from: i1  reason: collision with root package name */
    private c f63628i1;

    private boolean A2() {
        if (this.W == null) {
            return z2(this.X) || !TextUtils.isEmpty(this.Z.f83417b.getText());
        }
        String charSequence = (this.Z.f83418c.getActionRadio().isChecked() ? this.Y : this.X).toString();
        if (TextUtils.isEmpty(charSequence)) {
            return true;
        }
        return !this.W.equals(charSequence);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view, boolean z10) {
        if (!z10) {
            u2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.f63628i1 == null) {
            this.f63628i1 = new c();
        }
        if (!this.f63628i1.b(d.b("com/tplink/tpm5/component/more/lan/view/SubnetMaskSelectActivity", "lambda$initView$1", new Object[]{view}))) {
            int intValue = ((Integer) view.getTag()).intValue();
            this.f63627b1.g(intValue);
            this.X = this.Q.get(intValue);
            F2();
            t2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.f63628i1 == null) {
            this.f63628i1 = new c();
        }
        if (!this.f63628i1.b(d.b("com/tplink/tpm5/component/more/lan/view/SubnetMaskSelectActivity", "lambda$initView$2", new Object[]{view})) && !this.Z.f83418c.I()) {
            this.Y = this.X.toString();
            this.X = this.Z.f83418c.getTitle().getText();
            F2();
            this.f63627b1.g(-1);
            t2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean E2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        this.Z.f83417b.getEditText().clearFocus();
        return false;
    }

    private void F2() {
        if (z2(this.X)) {
            this.Z.f83418c.setActionChecked(false);
            this.Z.f83418c.getDivider().setVisibility(4);
            this.Z.f83417b.setVisibility(8);
            this.Z.f83417b.clearFocus();
            EditText editText = this.Z.f83417b.getEditText();
            Objects.requireNonNull(editText);
            ExtensionsKt.y(this, editText);
            return;
        }
        this.Z.f83418c.setActionChecked(true);
        this.Z.f83417b.setText(this.Y.toString());
        this.Z.f83418c.getDivider().setVisibility(0);
        this.Z.f83417b.setVisibility(0);
        if (this.Z.f83417b.getEditText() != null) {
            this.Z.f83417b.getEditText().setSelection(this.Z.f83417b.getEditText().length());
            this.Z.f83417b.getEditText().setImeOptions(6);
            this.Z.f83417b.getEditText().setImeActionLabel(getString(R.string.common_done), 6);
            this.Z.f83417b.getEditText().setOnEditorActionListener(new y(this));
        }
    }

    private void r2() {
        m2(getString(R.string.advanced_subnet_mask));
        EditText editText = this.Z.f83417b.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new z(this));
        this.Z.f83417b.addTextChangedListener(this);
    }

    private void t2() {
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setEnabled(w2());
        }
    }

    private boolean u2() {
        TPTextField tPTextField;
        int i10;
        if (TextUtils.isEmpty(this.Z.f83417b.getText())) {
            tPTextField = this.Z.f83417b;
            i10 = R.string.advanced_lan_ip_subnet_mask_empty;
        } else if (!b.j(this.Z.f83417b.getText()) || !b.r(this.Z.f83417b.getText()) || !b.s(this.Z.f83417b.getText())) {
            tPTextField = this.Z.f83417b;
            i10 = R.string.advanced_lan_ip_subnet_mask_error;
        } else if ((~b.a(this.Z.f83417b.getText())) >= 20) {
            return true;
        } else {
            tPTextField = this.Z.f83417b;
            i10 = R.string.advanced_lan_ip_mask_assign_to_small;
        }
        tPTextField.setError((CharSequence) getString(i10));
        this.Z.f83417b.requestAccessibilityFocus();
        return false;
    }

    private void v2() {
        Intent intent = new Intent();
        intent.putExtra(f63623b2, this.W);
        setResult(-1, intent);
        finish();
    }

    private boolean w2() {
        if (z2(this.X) || !TextUtils.isEmpty(this.Y)) {
            return A2();
        }
        return false;
    }

    private void x2() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            String string = extras.getString(f63623b2);
            this.W = string;
            this.X = string;
            if (string == null) {
                this.X = "255.255.255.0";
            }
            this.Y = this.X;
            y2();
            t2();
        }
    }

    private void y2() {
        if (this.X == null) {
            this.X = "255.255.255.0";
        }
        this.Y = this.X;
        F2();
        if (this.Q.isEmpty()) {
            this.Q.addAll(Arrays.asList(new String[]{"255.255.255.0", "255.255.252.0", "255.255.0.0", "255.0.0.0"}));
        }
        this.f63627b1 = new a(this.Q);
        if (z2(this.X)) {
            this.f63627b1.g(Math.max(this.Q.indexOf(this.X), 0));
        }
        this.f63627b1.h(new a0(this));
        this.f63627b1.setHasStableIds(true);
        this.Z.f83420e.setAdapter(this.f63627b1);
        this.Z.f83420e.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.Z.f83418c.getActionRadio().setClickable(false);
        this.Z.f83418c.setOnClickListener(new b0(this));
    }

    private boolean z2(CharSequence charSequence) {
        String[] strArr = {"255.255.255.0", "255.255.252.0", "255.255.0.0", "255.0.0.0"};
        for (int i10 = 0; i10 < 4; i10++) {
            if (strArr[i10].contentEquals(charSequence)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        if (A2()) {
            return true;
        }
        return super.O1();
    }

    public void afterTextChanged(Editable editable) {
        this.Y = this.Z.f83417b.getText();
        if (this.Z.f83417b.getError() != null) {
            this.Z.f83417b.setError((CharSequence) null);
        }
        t2();
    }

    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        x2();
        r2();
    }

    public void onBackPressed() {
        if (O1()) {
            Z1();
        } else {
            v2();
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_done, menu);
        this.S = menu.findItem(R.id.common_done);
        t2();
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        CharSequence charSequence;
        if (menuItem.getItemId() == R.id.common_done) {
            com.tplink.libtputility.platform.a.m(this);
            if (!this.Z.f83418c.getActionRadio().isChecked()) {
                charSequence = this.X;
            } else if (!u2()) {
                return false;
            } else {
                charSequence = this.Y;
            }
            this.W = charSequence.toString();
            v2();
            return false;
        }
        if (menuItem.getItemId() == 16908332) {
            if (O1()) {
                Z1();
            } else {
                v2();
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: s2 */
    public l6 t1(@Nullable Bundle bundle) {
        l6 c10 = l6.c(getLayoutInflater());
        this.Z = c10;
        return c10;
    }
}
