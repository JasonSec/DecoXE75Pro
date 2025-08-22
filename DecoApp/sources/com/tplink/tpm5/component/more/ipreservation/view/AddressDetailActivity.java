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
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.nat.addressreservation.view.AddressReservationFragment;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.ipreservation.bean.IpReservationItem;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import gk.j;
import java.util.Objects;
import jh.l;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import xd.b;

public class AddressDetailActivity extends BaseActivity<j> {
    private l Q = null;
    private String S = null;
    private IpReservationItem W = null;
    private MenuItem X = null;
    /* access modifiers changed from: private */
    public j Y;
    private c Z;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            if (!TextUtils.isEmpty(AddressDetailActivity.this.Y.f82767d.getError())) {
                AddressDetailActivity.this.Y.f82767d.setError((CharSequence) null);
            }
            AddressDetailActivity addressDetailActivity = AddressDetailActivity.this;
            addressDetailActivity.A2(addressDetailActivity.C2());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            AddressDetailActivity.this.Y.f82767d.setError((CharSequence) null);
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public void A2(boolean z10) {
        MenuItem menuItem = this.X;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    private boolean B2() {
        TPTextField tPTextField;
        String str;
        String text = this.Y.f82767d.getText();
        CharSequence prefixText = this.Y.f82767d.getPrefixText();
        if (!b.i(prefixText)) {
            text = prefixText.toString().concat(text);
        }
        if (!vd.b.j(text)) {
            tPTextField = this.Y.f82767d;
            str = getString(R.string.advanced_ip_invalid) + ". " + getString(R.string.address_detail_ip_address_range, new Object[]{this.Q.o(), this.Q.n()});
        } else if (!this.Q.s(text)) {
            tPTextField = this.Y.f82767d;
            str = getString(R.string.address_detail_ip_address_range, new Object[]{this.Q.o(), this.Q.n()});
        } else if (this.Q.u(text)) {
            tPTextField = this.Y.f82767d;
            str = getString(R.string.address_detail_ip_address_occupied_tip);
        } else {
            this.Y.f82767d.setError((CharSequence) null);
            return true;
        }
        tPTextField.setError((CharSequence) str);
        A2(false);
        return false;
    }

    /* access modifiers changed from: private */
    public boolean C2() {
        String text = this.Y.f82767d.getText();
        CharSequence prefixText = this.Y.f82767d.getPrefixText();
        if (!b.i(prefixText)) {
            text = prefixText.toString().concat(text);
        }
        return TextUtils.isEmpty(this.S) || !this.S.equals(text);
    }

    private void D2(boolean z10) {
        this.Y.f82766c.setContentText(com.tplink.tpm5.util.extensions.b.n(new ClientBean(this.W.m(), this.W.p()), this));
        this.Y.f82768e.setContentText(this.W.s());
        if (z10) {
            this.Y.f82767d.setPrefixText((CharSequence) null);
            this.Y.f82767d.setText(this.W.t());
            this.Y.f82767d.setHelperText(getString(R.string.address_detail_ip_address_range, new Object[]{this.Q.o(), this.Q.n()}));
        } else {
            String substring = this.W.t().substring(0, this.W.t().lastIndexOf(com.alibaba.android.arouter.utils.b.f17338h) + 1);
            String substring2 = this.W.t().substring(this.W.t().lastIndexOf(com.alibaba.android.arouter.utils.b.f17338h) + 1);
            this.Y.f82767d.setPrefixText(substring);
            this.Y.f82767d.setText(substring2);
            this.Y.f82767d.setHint((CharSequence) getString(R.string.address_detail_ip_address_tip));
        }
        if (this.Y.f82767d.getEditText() != null) {
            this.Y.f82767d.getEditText().setSelection(this.Y.f82767d.getEditText().length());
        }
    }

    private void E2() {
        l2(R.string.smart_iot_device_info);
        EditText editText = this.Y.f82767d.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new t(this));
        this.Y.f82767d.addTextChangedListener(new a());
        this.Y.f82767d.getEditText().setImeOptions(6);
        this.Y.f82767d.getEditText().setImeActionLabel(getString(R.string.common_save), 6);
        this.Y.f82767d.getEditText().setOnEditorActionListener(new u(this));
        this.Y.f82769f.setOnClickListener(new v(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view, boolean z10) {
        if (!z10) {
            B2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean G2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        this.Y.f82767d.clearFocus();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(View view) {
        IpReservationItem ipReservationItem;
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/ipreservation/view/AddressDetailActivity", "lambda$initView$2", new Object[]{view})) && (ipReservationItem = this.W) != null) {
            N2(ipReservationItem);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(IpReservationItem ipReservationItem, DialogInterface dialogInterface, int i10) {
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59242x0, a.c.U2);
        this.Q.N(ipReservationItem);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(DialogInterface dialogInterface, int i10) {
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(Boolean bool) {
        D2(bool != null && bool.booleanValue());
    }

    private void M2() {
        if (!B2()) {
            A2(false);
            return;
        }
        String text = this.Y.f82767d.getText();
        CharSequence prefixText = this.Y.f82767d.getPrefixText();
        if (!b.i(prefixText)) {
            text = prefixText.toString().concat(text);
        }
        if (this.Q.y()) {
            this.Q.L(this.W.t(), this.W.u(), text, this.W.u());
        } else {
            this.Q.K(text, this.W.u());
        }
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59249y0, a.c.V2);
    }

    private void N2(IpReservationItem ipReservationItem) {
        new x2.b(this).m(R.string.address_reservation_delete_item).B(R.string.common_delete, new s(this, ipReservationItem)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void O2() {
        new x2.b(this).m(R.string.dashboard_leave_message).r(R.string.common_stay, new q()).B(R.string.common_leave, new r(this)).O();
    }

    /* access modifiers changed from: private */
    public void P2(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            return;
        }
        boolean booleanValue = bool.booleanValue();
        com.tplink.design.dialog.b.d();
        if (booleanValue) {
            finish();
        } else {
            nk.b.D(getString(R.string.common_failed), this.Y.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public void Q2(Integer num) {
        TPTextField tPTextField;
        int i10;
        if (num == null) {
            com.tplink.design.dialog.b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            return;
        }
        com.tplink.design.dialog.b.d();
        int intValue = num.intValue();
        if (intValue == -2406) {
            tPTextField = this.Y.f82767d;
            i10 = R.string.address_reservation_conflict_with_lan_ip_tip;
        } else if (intValue == -2403) {
            tPTextField = this.Y.f82767d;
            i10 = R.string.advanced_ip_invalid;
        } else if (intValue == -2401) {
            tPTextField = this.Y.f82767d;
            i10 = R.string.address_detail_ip_address_occupied_tip;
        } else if (intValue != 0) {
            nk.b.D(getString(R.string.common_failed), this.Y.getRoot());
            return;
        } else {
            finish();
            return;
        }
        tPTextField.setError((CharSequence) getString(i10));
        A2(false);
    }

    private void R2() {
        this.Q.p().j(this, new w(this));
        this.Q.r().j(this, new x(this));
        this.Q.q().j(this, new y(this));
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.N;
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        String text = this.Y.f82767d.getText();
        CharSequence prefixText = this.Y.f82767d.getPrefixText();
        if (!b.i(prefixText)) {
            text = prefixText.toString().concat(text);
        }
        if (!b.a(this.S, text)) {
            return true;
        }
        return super.O1();
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        O2();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Q = (l) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(l.class);
        IpReservationItem ipReservationItem = (IpReservationItem) getIntent().getParcelableExtra(AddressReservationFragment.f32367t);
        this.W = ipReservationItem;
        if (ipReservationItem != null) {
            this.S = ipReservationItem.t();
        }
        E2();
        R2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.X = findItem;
        findItem.setEnabled(false);
        return true;
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        com.tplink.libtputility.platform.a.m(this);
        M2();
        return true;
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: z2 */
    public j t1(@androidx.annotation.Nullable Bundle bundle) {
        j c10 = j.c(getLayoutInflater());
        this.Y = c10;
        return c10;
    }
}
