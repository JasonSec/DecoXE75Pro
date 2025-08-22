package com.tplink.tpm5.component.more.ipreservation.view;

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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.nat.addressreservation.view.AddressReservationFragment;
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.ipreservation.bean.IpReservationItem;
import gk.i;
import java.util.Objects;
import jh.l;
import sb.c;
import sb.d;

public class AddressCustomDetailActivity extends BaseActivity<i> {
    /* access modifiers changed from: private */
    public i Q;
    private l S;
    private MenuItem W;
    private IpReservationItem X;
    private c Y;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            if (!TextUtils.isEmpty(AddressCustomDetailActivity.this.Q.f82538d.getError())) {
                AddressCustomDetailActivity.this.Q.f82538d.setError((CharSequence) null);
            }
            AddressCustomDetailActivity addressCustomDetailActivity = AddressCustomDetailActivity.this;
            addressCustomDetailActivity.B2(addressCustomDetailActivity.F2());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private class b extends mk.b {
        b(EditText editText) {
            super(editText);
        }

        public void afterTextChanged(Editable editable) {
            super.afterTextChanged(editable);
            if (!TextUtils.isEmpty(AddressCustomDetailActivity.this.Q.f82539e.getError())) {
                AddressCustomDetailActivity.this.Q.f82539e.setError((CharSequence) null);
            }
            AddressCustomDetailActivity addressCustomDetailActivity = AddressCustomDetailActivity.this;
            addressCustomDetailActivity.B2(addressCustomDetailActivity.F2());
        }
    }

    /* access modifiers changed from: private */
    public void B2(boolean z10) {
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    private boolean C2() {
        TPTextField tPTextField;
        String str;
        String text = this.Q.f82538d.getText();
        if (!vd.b.j(text)) {
            tPTextField = this.Q.f82538d;
            str = getString(R.string.advanced_ip_invalid) + ". " + getString(R.string.address_detail_ip_address_range, new Object[]{this.S.o(), this.S.n()});
        } else if (!this.S.s(text)) {
            tPTextField = this.Q.f82538d;
            str = getString(R.string.address_detail_ip_address_range, new Object[]{this.S.o(), this.S.n()});
        } else if (this.S.v(text, this.X.t())) {
            tPTextField = this.Q.f82538d;
            str = getString(R.string.address_detail_ip_address_occupied_tip);
        } else {
            this.Q.f82538d.setError((CharSequence) null);
            return true;
        }
        tPTextField.setError((CharSequence) str);
        B2(false);
        return false;
    }

    private boolean D2() {
        TPTextField tPTextField;
        int i10;
        String text = this.Q.f82539e.getText();
        if (this.S.x(text, this.X.u())) {
            tPTextField = this.Q.f82539e;
            i10 = R.string.address_reservation_mac_address_already_exists;
        } else if (vd.b.n(text)) {
            this.Q.f82539e.setError((CharSequence) null);
            return true;
        } else {
            tPTextField = this.Q.f82539e;
            i10 = R.string.quicksetup_ip_setting_mac_invalid;
        }
        tPTextField.setError((CharSequence) getString(i10));
        B2(false);
        return false;
    }

    private boolean E2() {
        TPTextField tPTextField;
        boolean D2 = D2();
        boolean C2 = C2();
        if (!D2) {
            tPTextField = ((i) this.J).f82539e;
        } else {
            if (!C2) {
                tPTextField = ((i) this.J).f82538d;
            }
            return !D2 && C2;
        }
        tPTextField.requestAccessibilityFocus();
        if (!D2) {
        }
    }

    /* access modifiers changed from: private */
    public boolean F2() {
        return TextUtils.isEmpty(this.Q.f82539e.getError()) && TextUtils.isEmpty(this.Q.f82538d.getError()) && (!TextUtils.equals(this.X.t(), this.Q.f82538d.getText()) || !TextUtils.equals(this.X.u(), this.Q.f82539e.getText()));
    }

    private void G2(boolean z10) {
        String str;
        EditText editText;
        this.Q.f82539e.setText(this.X.s());
        if (z10) {
            this.Q.f82538d.setPrefixText((CharSequence) null);
            this.Q.f82538d.setText(this.X.t());
            str = getString(R.string.address_detail_ip_address_range, new Object[]{this.S.o(), this.S.n()});
        } else {
            String substring = this.X.t().substring(0, this.X.t().lastIndexOf(com.alibaba.android.arouter.utils.b.f17338h) + 1);
            String substring2 = this.X.t().substring(this.X.t().lastIndexOf(com.alibaba.android.arouter.utils.b.f17338h) + 1);
            this.Q.f82538d.setPrefixText(substring);
            this.Q.f82538d.setText(substring2);
            str = getString(R.string.common_invalid_params_with_range, new Object[]{Integer.valueOf(this.S.o().substring(this.X.t().lastIndexOf(com.alibaba.android.arouter.utils.b.f17338h) + 1)), Integer.valueOf(this.S.n().substring(this.X.t().lastIndexOf(com.alibaba.android.arouter.utils.b.f17338h) + 1))});
        }
        this.Q.f82538d.setHelperText(str);
        if (this.Q.f82539e.getEditText() != null) {
            this.Q.f82539e.getEditText().setSelection(this.Q.f82539e.getEditText().length());
        }
        if (this.Q.f82538d.getEditText() != null) {
            this.Q.f82538d.getEditText().setSelection(this.Q.f82538d.getEditText().length());
        }
        if (!g.q(this) && (editText = ((i) this.J).f82539e.getEditText()) != null) {
            editText.clearFocus();
            editText.requestFocus();
            editText.setSelection(editText.getText().length());
        }
    }

    private void H2() {
        l2(R.string.advanced_mac_clone_client_custom_mac_address);
        EditText editText = this.Q.f82539e.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new m(this));
        TPTextField tPTextField = this.Q.f82539e;
        tPTextField.addTextChangedListener(new b(tPTextField.getEditText()));
        EditText editText2 = this.Q.f82538d.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setOnFocusChangeListener(new n(this));
        this.Q.f82538d.addTextChangedListener(new a());
        this.Q.f82538d.getEditText().setImeOptions(6);
        this.Q.f82538d.getEditText().setImeActionLabel(getString(R.string.common_save), 6);
        this.Q.f82538d.getEditText().setOnEditorActionListener(new o(this));
        this.Q.f82537c.setOnClickListener(new p(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(View view, boolean z10) {
        if (!z10) {
            D2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(View view, boolean z10) {
        if (!z10) {
            C2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean K2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        this.Q.f82538d.clearFocus();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(View view) {
        IpReservationItem ipReservationItem;
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/ipreservation/view/AddressCustomDetailActivity", "lambda$initView$3", new Object[]{view})) && (ipReservationItem = this.X) != null) {
            R2(ipReservationItem);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(IpReservationItem ipReservationItem, DialogInterface dialogInterface, int i10) {
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59242x0, a.c.U2);
        this.S.N(ipReservationItem);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(DialogInterface dialogInterface, int i10) {
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(Boolean bool) {
        G2(bool != null && bool.booleanValue());
    }

    private void Q2() {
        if (!E2()) {
            B2(false);
            return;
        }
        String text = this.Q.f82538d.getText();
        String text2 = this.Q.f82539e.getText();
        CharSequence prefixText = this.Q.f82538d.getPrefixText();
        if (!xd.b.i(prefixText)) {
            text = prefixText.toString().concat(text);
        }
        this.S.L(this.X.t(), this.X.u(), text, text2);
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59249y0, a.c.V2);
    }

    private void R2(IpReservationItem ipReservationItem) {
        new x2.b(this).m(R.string.address_reservation_delete_item).B(R.string.common_delete, new g(this, ipReservationItem)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void S2() {
        new x2.b(this).m(R.string.dashboard_leave_message).r(R.string.common_stay, new h()).B(R.string.common_leave, new i(this)).O();
    }

    /* access modifiers changed from: private */
    public void T2(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            return;
        }
        boolean booleanValue = bool.booleanValue();
        com.tplink.design.dialog.b.d();
        if (booleanValue) {
            finish();
        } else {
            nk.b.D(getString(R.string.common_failed), this.Q.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public void U2(Integer num) {
        TPTextField tPTextField;
        int i10;
        String str;
        if (num == null) {
            com.tplink.design.dialog.b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            return;
        }
        com.tplink.design.dialog.b.d();
        int intValue = num.intValue();
        if (intValue == -2401) {
            tPTextField = this.Q.f82538d;
            i10 = R.string.address_detail_ip_address_occupied_tip;
        } else if (intValue != 0) {
            switch (intValue) {
                case s.a.f56560m0:
                    tPTextField = this.Q.f82538d;
                    i10 = R.string.address_reservation_conflict_with_lan_ip_tip;
                    break;
                case s.a.f56556l0:
                    tPTextField = this.Q.f82538d;
                    i10 = R.string.port_forwarding_auto_create_address_reservation_conflict_tip;
                    break;
                case s.a.f56552k0:
                    return;
                case s.a.f56548j0:
                    tPTextField = this.Q.f82538d;
                    str = getString(R.string.advanced_ip_invalid) + ". " + getString(R.string.address_detail_ip_address_range, new Object[]{this.S.o(), this.S.n()});
                    break;
                default:
                    nk.b.D(getString(R.string.common_failed), this.Q.getRoot());
                    return;
            }
        } else {
            finish();
            return;
        }
        str = getString(i10);
        tPTextField.setError((CharSequence) str);
        B2(false);
    }

    private void V2() {
        this.S.p().j(this, new j(this));
        this.S.r().j(this, new k(this));
        this.S.q().j(this, new l(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: A2 */
    public i t1(@Nullable Bundle bundle) {
        i c10 = i.c(getLayoutInflater());
        this.Q = c10;
        return c10;
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.N;
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return !TextUtils.equals(this.X.t(), this.Q.f82538d.getText()) || !TextUtils.equals(this.X.u(), this.Q.f82539e.getText());
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        S2();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (l) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((FragmentActivity) this)).a(l.class);
        this.X = (IpReservationItem) getIntent().getParcelableExtra(AddressReservationFragment.f32367t);
        H2();
        V2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.W = findItem;
        findItem.setEnabled(false);
        return true;
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        com.tplink.libtputility.platform.a.m(this);
        Q2();
        return true;
    }
}
