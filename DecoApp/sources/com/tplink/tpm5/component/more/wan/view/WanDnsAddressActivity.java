package com.tplink.tpm5.component.more.wan.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.w0;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wan.viewmodel.a1;
import com.tplink.tpm5.component.more.wan.viewmodel.v0;
import com.tplink.tpm5.util.spannable.d;
import gk.k7;
import sb.c;

public class WanDnsAddressActivity extends BaseActivity {
    public static final String V1 = "dns_address_primaty";

    /* renamed from: b2  reason: collision with root package name */
    public static final String f70621b2 = "dns_address_second";

    /* renamed from: x1  reason: collision with root package name */
    public static final String f70622x1 = "is_ipv4_dns_address";

    /* renamed from: y1  reason: collision with root package name */
    public static final String f70623y1 = "dns_address_auto_obtain";
    /* access modifiers changed from: private */
    public k7 Q;
    private v0 S;
    private a1 W;
    private MenuItem X;
    private boolean Y = true;
    private boolean Z = true;

    /* renamed from: b1  reason: collision with root package name */
    private String f70624b1 = "";

    /* renamed from: i1  reason: collision with root package name */
    private String f70625i1 = "";

    /* renamed from: v1  reason: collision with root package name */
    private c f70626v1;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            WanDnsAddressActivity.this.Q.f83144f.setError((CharSequence) null);
            if (WanDnsAddressActivity.this.Q.f83145g.getError() == WanDnsAddressActivity.this.getString(R.string.advanced_ipv4_pri_dns_conflict_with_sec_dns)) {
                WanDnsAddressActivity.this.Q.f83145g.setError((CharSequence) null);
            }
            WanDnsAddressActivity.this.z2();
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
            WanDnsAddressActivity.this.Q.f83145g.setError((CharSequence) null);
            WanDnsAddressActivity.this.z2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void A2(TPTextField tPTextField, SpannableString spannableString) {
        if (this.S.j0()) {
            P2(tPTextField, spannableString);
        } else {
            tPTextField.setError((CharSequence) getString(R.string.advanced_ip_invalid));
        }
    }

    private void B2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.Y = extras.getBoolean(f70622x1, true);
            this.Z = extras.getBoolean(f70623y1, true);
            this.f70624b1 = extras.getString(V1, "");
            this.f70625i1 = extras.getString(f70621b2, "");
        }
    }

    private SpannableString C2() {
        return d.H().o(this, R.string.advanced_ipv4_wan_dns_conflict_with_lan_dns, getString(R.string.advanced_dhcp_server_title), "sans-serif-medium", true, nk.b.e(this), nk.b.e(this), new e3(this));
    }

    private void D2() {
        l2(R.string.internet_connection_dns_address);
        this.Q.f83140b.setActionCheckedChangeListener(new g3(this));
        this.Q.f83140b.setOnClickListener(new h3(this));
        this.Q.f83142d.setActionCheckedChangeListener(new i3(this));
        this.Q.f83142d.setOnClickListener(new j3(this));
        this.Q.f83144f.addTextChangedListener(new a());
        this.Q.f83145g.addTextChangedListener(new b());
        if (this.Q.f83144f.getEditText() != null) {
            this.Q.f83144f.getEditText().setImeOptions(5);
            this.Q.f83144f.getEditText().setOnFocusChangeListener(new k3(this));
        }
        if (this.Q.f83145g.getEditText() != null) {
            this.Q.f83145g.getEditText().setImeOptions(6);
            this.Q.f83145g.getEditText().setImeActionLabel(getString(R.string.common_save), 6);
            this.Q.f83145g.getEditText().setOnEditorActionListener(new l3(this));
            this.Q.f83145g.getEditText().setOnFocusChangeListener(new m3(this));
        }
        this.Q.f83140b.setActionChecked(this.Z);
        this.Q.f83142d.setActionChecked(!this.Z);
        this.Q.f83141c.setVisibility(!this.Z ? 0 : 8);
        this.Q.f83144f.setText(this.f70624b1);
        this.Q.f83145g.setText(this.f70625i1);
    }

    private boolean E2() {
        return this.Y ? this.S.M(this.Q.f83144f.getText(), this.Q.f83145g.getText()) : this.W.L(this.Q.f83144f.getText(), this.Q.f83145g.getText());
    }

    private boolean F2() {
        if (this.Q.f83140b.I()) {
            return true;
        }
        return TextUtils.isEmpty(this.Q.f83144f.getError()) && TextUtils.isEmpty(this.Q.f83145g.getError()) && !TextUtils.isEmpty(this.Q.f83144f.getText());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        Q1("tplink://modular.platform/feature/lan/ip/dhcp");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(CompoundButton compoundButton, boolean z10, boolean z11) {
        this.Q.f83142d.setActionChecked(!z10);
        z2();
        if (z11 && z10) {
            this.Q.f83140b.requestFocus();
            nk.b.y(this, this.Q.f83140b);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(View view) {
        if (this.f70626v1 == null) {
            this.f70626v1 = new c();
        }
        if (!this.f70626v1.b(sb.d.b("com/tplink/tpm5/component/more/wan/view/WanDnsAddressActivity", "lambda$initView$1", new Object[]{view}))) {
            this.Q.f83140b.setActionChecked(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(CompoundButton compoundButton, boolean z10, boolean z11) {
        this.Q.f83140b.setActionChecked(!z10);
        this.Q.f83141c.setVisibility(z10 ? 0 : 8);
        z2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        if (this.f70626v1 == null) {
            this.f70626v1 = new c();
        }
        if (!this.f70626v1.b(sb.d.b("com/tplink/tpm5/component/more/wan/view/WanDnsAddressActivity", "lambda$initView$3", new Object[]{view}))) {
            this.Q.f83142d.setActionChecked(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(View view, boolean z10) {
        k7 k7Var = this.Q;
        if (z10) {
            k7Var.f83144f.getEditText().setSelection(this.Q.f83144f.getText().length());
        } else if (k7Var.f83142d.I() && !TextUtils.isEmpty(this.Q.f83144f.getText())) {
            y2(O1() && E2());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean M2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10 || !this.X.isEnabled()) {
            return false;
        }
        O2();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(View view, boolean z10) {
        k7 k7Var = this.Q;
        if (z10) {
            k7Var.f83145g.getEditText().setSelection(this.Q.f83145g.getText().length());
        } else if (k7Var.f83142d.I() && !TextUtils.isEmpty(this.Q.f83144f.getText())) {
            y2(O1() && E2());
        }
    }

    private void O2() {
        com.tplink.libtputility.platform.a.m(this);
        if (this.Q.f83140b.I() || E2()) {
            Intent intent = new Intent();
            intent.putExtra(f70623y1, this.Q.f83140b.I());
            intent.putExtra(V1, this.Q.f83144f.getText());
            intent.putExtra(f70621b2, this.Q.f83145g.getText());
            setResult(-1, intent);
            finish();
            return;
        }
        y2(false);
    }

    private void P2(TPTextField tPTextField, SpannableString spannableString) {
        TextView textView = (TextView) tPTextField.findViewById(R.id.textinput_error);
        if (textView != null) {
            tPTextField.setError((CharSequence) spannableString);
            textView.setClickable(true);
            textView.setMovementMethod(d.H().I());
        }
    }

    /* access modifiers changed from: private */
    public void Q2(Integer num) {
        TPTextField tPTextField;
        String str;
        TPTextField tPTextField2;
        y2(false);
        int intValue = num.intValue();
        if (intValue != 1) {
            if (intValue != 2) {
                if (intValue != 10) {
                    if (intValue != 11) {
                        if (intValue == 27) {
                            tPTextField2 = this.Q.f83144f;
                        } else if (intValue == 28) {
                            tPTextField2 = this.Q.f83145g;
                        } else if (intValue == 32) {
                            tPTextField = this.Q.f83145g;
                            str = getString(R.string.advanced_ipv4_pri_dns_conflict_with_sec_dns);
                            tPTextField.setError((CharSequence) str);
                        } else {
                            return;
                        }
                        A2(tPTextField2, C2());
                        return;
                    }
                }
            }
            tPTextField = this.Q.f83145g;
            str = getString(R.string.advanced_ip_invalid);
            tPTextField.setError((CharSequence) str);
        }
        tPTextField = this.Q.f83144f;
        str = getString(R.string.advanced_ip_invalid);
        tPTextField.setError((CharSequence) str);
    }

    private void y2(boolean z10) {
        MenuItem menuItem = this.X;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    /* access modifiers changed from: private */
    public void z2() {
        y2(O1() && F2());
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        boolean I = this.Q.f83140b.I();
        boolean z10 = this.Z;
        if (I != z10) {
            return true;
        }
        return !z10 && (!this.Q.f83144f.getText().equals(this.f70624b1) || !this.Q.f83145g.getText().equals(this.f70625i1));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S.X().j(this, new f3(this));
        this.W.P().j(this, new f3(this));
    }

    public void finish() {
        com.tplink.libtputility.platform.a.m(this);
        super.finish();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.X = findItem;
        findItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            O2();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        k7 c10 = k7.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        this.S = (v0) new w0((androidx.lifecycle.a1) this, (w0.b) new i((FragmentActivity) this)).a(v0.class);
        this.W = (a1) new w0((androidx.lifecycle.a1) this, (w0.b) new i((FragmentActivity) this)).a(a1.class);
        B2();
        D2();
    }
}
