package com.tplink.tpm5.component.more.pin.view;

import android.content.DialogInterface;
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
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.pin.viewmodel.u;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.w0;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;

public class ChangePinActivity extends BaseActivity {
    private MenuItem Q;
    private u S;
    /* access modifiers changed from: private */
    public w0 W;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            ChangePinActivity changePinActivity = ChangePinActivity.this;
            changePinActivity.Q2(changePinActivity.W.f86076e);
            ChangePinActivity.this.X2(false);
            ChangePinActivity.this.P2();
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
            ChangePinActivity changePinActivity = ChangePinActivity.this;
            changePinActivity.Q2(changePinActivity.W.f86077f);
            ChangePinActivity.this.Y2(false);
            ChangePinActivity.this.W2(false);
            ChangePinActivity.this.P2();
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
            ChangePinActivity changePinActivity = ChangePinActivity.this;
            changePinActivity.Q2(changePinActivity.W.f86075d);
            ChangePinActivity.this.W2(false);
            ChangePinActivity.this.Y2(false);
            ChangePinActivity.this.P2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public void D2(ld.c<Integer> cVar) {
        int a10;
        if (cVar == null) {
            ExtensionsKt.a0(this.Q, true);
        } else if (cVar.b() == 0) {
            MenuItem menuItem = this.Q;
            if (menuItem != null) {
                ExtensionsKt.a0(menuItem, false);
                this.Q.setEnabled(false);
            }
            com.tplink.design.dialog.b.t(this, Integer.valueOf(R.string.common_succeeded));
        } else {
            this.W.f86076e.setText("");
            ExtensionsKt.a0(this.Q, false);
            if (cVar.b() == -4501) {
                S2(cVar.a());
            } else if (cVar.b() == -4502) {
                T2();
            } else {
                nk.b.D(getString(R.string.common_failed), this.W.getRoot());
                a10 = cVar.a();
                V2(a10);
            }
            a10 = 0;
            V2(a10);
        }
    }

    private void E2() {
        Q2(this.W.f86076e);
        Q2(this.W.f86077f);
        Q2(this.W.f86075d);
        ExtensionsKt.g(this.W.f86076e);
        ExtensionsKt.g(this.W.f86077f);
        ExtensionsKt.g(this.W.f86075d);
        nk.b.C(this);
        this.W.f86076e.addTextChangedListener(new a());
        this.W.f86077f.addTextChangedListener(new b());
        this.W.f86075d.addTextChangedListener(new c());
        EditText editText = this.W.f86076e.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new a(this));
        EditText editText2 = this.W.f86077f.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setOnFocusChangeListener(new b(this));
        EditText editText3 = this.W.f86075d.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnFocusChangeListener(new c(this));
        EditText editText4 = this.W.f86075d.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setImeOptions(6);
        EditText editText5 = this.W.f86075d.getEditText();
        Objects.requireNonNull(editText5);
        editText5.setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText6 = this.W.f86075d.getEditText();
        Objects.requireNonNull(editText6);
        editText6.setOnEditorActionListener(new d(this));
    }

    private boolean F2(String str) {
        if (str.matches("[0-9]{0,8}")) {
            return true;
        }
        return str.isEmpty();
    }

    private boolean G2(String str) {
        if (str.matches("[0-9]{4,8}")) {
            return true;
        }
        return str.isEmpty();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(View view, boolean z10) {
        if (!z10) {
            X2(true);
            P2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(View view, boolean z10) {
        if (!z10) {
            Y2(true);
            P2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(View view, boolean z10) {
        if (!z10) {
            W2(true);
            P2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean K2(TextView textView, int i10, KeyEvent keyEvent) {
        MenuItem menuItem;
        if (6 != i10 || (menuItem = this.Q) == null || !menuItem.isEnabled()) {
            return false;
        }
        P2();
        if (this.W.f86076e.getError() != null || this.W.f86077f.getError() != null || this.W.f86075d.getError() != null) {
            return false;
        }
        this.S.p(this.W.f86076e.getText(), this.W.f86077f.getText());
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(boolean z10) {
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(Integer num, DialogInterface dialogInterface, int i10) {
        R2(num);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(DialogInterface dialogInterface, int i10) {
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(DialogInterface dialogInterface, int i10) {
        finish();
    }

    /* access modifiers changed from: private */
    public void P2() {
        MenuItem menuItem = this.Q;
        if (menuItem != null) {
            menuItem.setEnabled(!this.W.f86076e.getText().isEmpty() && !this.W.f86077f.getText().isEmpty() && !this.W.f86075d.getText().isEmpty() && TextUtils.isEmpty(this.W.f86076e.getError()) && TextUtils.isEmpty(this.W.f86077f.getError()) && TextUtils.isEmpty(this.W.f86075d.getError()));
        }
    }

    /* access modifiers changed from: private */
    public void Q2(TPTextField tPTextField) {
        tPTextField.setEndIconVisible(!tPTextField.getText().isEmpty());
    }

    private void S2(Integer num) {
        new x2.b(this).J(R.string.quicksetup_sim_pin_locked_title).m(R.string.quicksetup_sim_pin_locked_message).B(R.string.common_unlock, new h(this, num)).r(R.string.common_cancel, new i(this)).d(false).O();
    }

    private void T2() {
        new x2.b(this).J(R.string.quicksetup_sim_puk_locked_title).m(R.string.quicksetup_sim_puk_locked_message).B(R.string.common_ok, new f(this)).d(false).O();
    }

    private void U2() {
        this.S.t().j(this, new e(this));
    }

    private void V2(Integer num) {
        int i10;
        TextView textView;
        if (num == null || num.intValue() == -1) {
            this.W.f86078g.setVisibility(8);
            return;
        }
        this.W.f86078g.setVisibility(0);
        this.W.f86078g.setText(getString(R.string.quicksetup_sim_unlock_remaining_attempts_note, new Object[]{num}));
        if (num.intValue() <= 1) {
            textView = this.W.f86078g;
            i10 = R.color.tpds_color_error;
        } else {
            textView = this.W.f86078g;
            i10 = R.color.tpds_gray_dark_alpha_40;
        }
        textView.setTextColor(ContextCompat.getColor(this, i10));
        this.W.f86076e.setError((CharSequence) getString(R.string.quicksetup_sim_pin_verify_failed_note, new Object[]{num}));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0043, code lost:
        if (F2(r2.W.f86075d.getText()) != false) goto L_0x0045;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void W2(boolean r3) {
        /*
            r2 = this;
            r0 = 0
            r1 = 2131959166(0x7f131d7e, float:1.9554965E38)
            if (r3 == 0) goto L_0x0037
            gk.w0 r3 = r2.W
            com.tplink.design.text.TPTextField r3 = r3.f86075d
            java.lang.String r3 = r3.getText()
            boolean r3 = r2.G2(r3)
            if (r3 == 0) goto L_0x004a
            gk.w0 r3 = r2.W
            com.tplink.design.text.TPTextField r3 = r3.f86077f
            java.lang.String r3 = r3.getText()
            gk.w0 r1 = r2.W
            com.tplink.design.text.TPTextField r1 = r1.f86075d
            java.lang.String r1 = r1.getText()
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x002b
            goto L_0x0045
        L_0x002b:
            gk.w0 r3 = r2.W
            com.tplink.design.text.TPTextField r3 = r3.f86075d
            r0 = 2131958693(0x7f131ba5, float:1.9554005E38)
            java.lang.String r0 = r2.getString(r0)
            goto L_0x0052
        L_0x0037:
            gk.w0 r3 = r2.W
            com.tplink.design.text.TPTextField r3 = r3.f86075d
            java.lang.String r3 = r3.getText()
            boolean r3 = r2.F2(r3)
            if (r3 == 0) goto L_0x004a
        L_0x0045:
            gk.w0 r3 = r2.W
            com.tplink.design.text.TPTextField r3 = r3.f86075d
            goto L_0x0052
        L_0x004a:
            gk.w0 r3 = r2.W
            com.tplink.design.text.TPTextField r3 = r3.f86075d
            java.lang.String r0 = r2.getString(r1)
        L_0x0052:
            r3.setError((java.lang.CharSequence) r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.pin.view.ChangePinActivity.W2(boolean):void");
    }

    /* access modifiers changed from: private */
    public void X2(boolean z10) {
        TPTextField tPTextField;
        String string;
        if (!z10 ? !F2(this.W.f86076e.getText()) : !G2(this.W.f86076e.getText())) {
            tPTextField = this.W.f86076e;
            string = getString(R.string.quicksetup_sim_pin_code_invalid_note);
        } else {
            tPTextField = this.W.f86076e;
            string = null;
        }
        tPTextField.setError((CharSequence) string);
    }

    /* access modifiers changed from: private */
    public void Y2(boolean z10) {
        TPTextField tPTextField;
        String string;
        if (!z10 ? !F2(this.W.f86077f.getText()) : !G2(this.W.f86077f.getText())) {
            tPTextField = this.W.f86077f;
            string = getString(R.string.quicksetup_sim_pin_code_invalid_note);
        } else {
            tPTextField = this.W.f86077f;
            string = null;
        }
        tPTextField.setError((CharSequence) string);
    }

    /* access modifiers changed from: protected */
    public Class<? extends u> C2() {
        return u.class;
    }

    /* access modifiers changed from: protected */
    public void R2(Integer num) {
        PinVerifyFragment Y3 = PinVerifyFragment.Y3(3, num);
        Y3.b4(new g(this));
        Y3.show(B0(), PinVerifyFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.S = (u) new androidx.lifecycle.w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(C2());
        l2(R.string.pin_management_change_pin);
        U2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        this.Q = menu.findItem(R.id.common_save);
        P2();
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        com.tplink.libtputility.platform.a.m(this);
        X2(true);
        Y2(true);
        W2(true);
        P2();
        if (this.W.f86076e.getError() == null && this.W.f86077f.getError() == null && this.W.f86075d.getError() == null) {
            this.S.p(this.W.f86076e.getText(), this.W.f86077f.getText());
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        gk.w0 c10 = gk.w0.c(getLayoutInflater());
        this.W = c10;
        setContentView((View) c10.getRoot());
        E2();
    }
}
