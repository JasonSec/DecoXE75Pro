package com.tplink.tpm5.component.more.lan.view;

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
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.lan.repository.bo.DHCPServerBean;
import com.tplink.tpm5.component.more.lan.repository.bo.LanIPBean;
import com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult;
import gk.m2;
import java.util.Objects;

public class DHCPServerSettingActivity extends BaseActivity<m2> {
    private static final int Z = 20;
    private DHCPServerBean Q;
    private LanIPBean S;
    private MenuItem W;
    private mh.e X;
    /* access modifiers changed from: private */
    public m2 Y;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            if (!TextUtils.isEmpty(DHCPServerSettingActivity.this.Y.f83639i.getError())) {
                DHCPServerSettingActivity.this.Y.f83639i.setError((CharSequence) null);
            }
            DHCPServerSettingActivity.this.G2();
            DHCPServerSettingActivity.this.B2();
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
            if (!TextUtils.isEmpty(DHCPServerSettingActivity.this.Y.f83634d.getError())) {
                DHCPServerSettingActivity.this.Y.f83634d.setError((CharSequence) null);
            }
            DHCPServerSettingActivity.this.G2();
            DHCPServerSettingActivity.this.B2();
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
            if (!TextUtils.isEmpty(DHCPServerSettingActivity.this.Y.f83632b.getError())) {
                DHCPServerSettingActivity.this.Y.f83632b.setError((CharSequence) null);
            }
            DHCPServerSettingActivity.this.B2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class d implements TextWatcher {
        d() {
        }

        public void afterTextChanged(Editable editable) {
            if (!TextUtils.isEmpty(DHCPServerSettingActivity.this.Y.f83636f.getError())) {
                DHCPServerSettingActivity.this.Y.f83636f.setError((CharSequence) null);
            }
            DHCPServerSettingActivity.this.B2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class e implements TextWatcher {
        e() {
        }

        public void afterTextChanged(Editable editable) {
            if (!TextUtils.isEmpty(DHCPServerSettingActivity.this.Y.f83637g.getError())) {
                DHCPServerSettingActivity.this.Y.f83637g.setError((CharSequence) null);
            }
            DHCPServerSettingActivity.this.B2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public void B2() {
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            menuItem.setEnabled(H2());
        }
    }

    private void C2() {
        TPTextField tPTextField;
        int i10;
        String trim = this.Y.f83634d.getText().trim();
        String I2 = I2();
        String J2 = J2();
        if (TextUtils.isEmpty(trim)) {
            tPTextField = this.Y.f83634d;
            i10 = R.string.advanced_dhcp_server_invalid_end_ip_empty;
        } else if (!vd.b.j(trim) || !vd.b.i(trim) || !vd.b.d(trim, J2) || this.X.k(trim, I2)) {
            tPTextField = this.Y.f83634d;
            i10 = R.string.advanced_dhcp_server_invalid_end_ip;
        } else if (!TextUtils.isEmpty(I2) && !TextUtils.isEmpty(J2) && !vd.b.c(I2, trim, J2)) {
            int a10 = vd.b.a(I2);
            int a11 = vd.b.a(J2);
            int i11 = a10 & a11;
            this.Y.f83634d.setError((CharSequence) com.tplink.tpm5.util.spannable.d.H().r(this, getString(R.string.address_detail_ip_address_range_and_modify_lan_ip), getString(R.string.address_detail_ip_address_range, new Object[]{vd.b.b(i11 + 1), vd.b.b(((~a11) | i11) - 1)}), getString(R.string.advanced_lan_ip_title), true, nk.b.r(this), nk.b.u(this), new e(this)));
            TextView textView = (TextView) this.Y.f83634d.findViewById(R.id.textinput_error);
            if (textView != null) {
                textView.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
                return;
            }
            return;
        } else {
            return;
        }
        tPTextField.setError((CharSequence) getString(i10));
    }

    private void D2() {
        String trim = this.Y.f83636f.getText().trim();
        if (TextUtils.isEmpty(trim)) {
            return;
        }
        if (!vd.b.j(trim) || !vd.b.i(trim)) {
            this.Y.f83636f.setError((CharSequence) getString(R.string.advanced_dhcp_server_invalid_pri_dns));
        }
    }

    private void E2() {
        String trim = this.Y.f83637g.getText().trim();
        if (TextUtils.isEmpty(trim)) {
            return;
        }
        if (!vd.b.j(trim) || !vd.b.i(trim)) {
            this.Y.f83637g.setError((CharSequence) getString(R.string.advanced_dhcp_server_invalid_sec_dns));
        }
    }

    private void F2() {
        TPTextField tPTextField;
        int i10;
        String trim = this.Y.f83639i.getText().trim();
        String I2 = I2();
        String J2 = J2();
        if (TextUtils.isEmpty(trim)) {
            tPTextField = this.Y.f83639i;
            i10 = R.string.advanced_dhcp_server_invalid_start_ip_empty;
        } else if (!vd.b.j(trim) || !vd.b.i(trim) || !vd.b.d(trim, J2) || this.X.k(trim, I2)) {
            tPTextField = this.Y.f83639i;
            i10 = R.string.advanced_dhcp_server_invalid_start_ip;
        } else if (!TextUtils.isEmpty(I2) && !TextUtils.isEmpty(J2) && !vd.b.c(I2, trim, J2)) {
            int a10 = vd.b.a(I2);
            int a11 = vd.b.a(J2);
            int i11 = a10 & a11;
            this.Y.f83639i.setError((CharSequence) com.tplink.tpm5.util.spannable.d.H().r(this, getString(R.string.address_detail_ip_address_range_and_modify_lan_ip), getString(R.string.address_detail_ip_address_range, new Object[]{vd.b.b(i11 + 1), vd.b.b(((~a11) | i11) - 1)}), getString(R.string.advanced_lan_ip_title), true, nk.b.r(this), nk.b.u(this), new c(this)));
            TextView textView = (TextView) this.Y.f83639i.findViewById(R.id.textinput_error);
            if (textView != null) {
                textView.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
                return;
            }
            return;
        } else {
            return;
        }
        tPTextField.setError((CharSequence) getString(i10));
    }

    /* access modifiers changed from: private */
    public void G2() {
        if (!TextUtils.isEmpty(this.Y.f83639i.getError()) && this.Y.f83639i.getError().toString().equals(getString(R.string.advanced_dhcp_server_start_large_than_end))) {
            this.Y.f83639i.setError((CharSequence) null);
        }
        if (!TextUtils.isEmpty(this.Y.f83639i.getError())) {
            if (this.Y.f83639i.getError().toString().equals(getString(R.string.advanced_dhcp_server_diff_between_start_and_end, new Object[]{String.valueOf(20)}))) {
                this.Y.f83639i.setError((CharSequence) null);
            }
        }
        if (!TextUtils.isEmpty(this.Y.f83634d.getError())) {
            if (this.Y.f83634d.getError().toString().equals(getString(R.string.advanced_dhcp_server_diff_between_start_and_end, new Object[]{String.valueOf(20)}))) {
                this.Y.f83634d.setError((CharSequence) null);
            }
        }
    }

    private boolean H2() {
        if (TextUtils.isEmpty(this.Y.f83639i.getText()) || TextUtils.isEmpty(this.Y.f83634d.getText()) || !TextUtils.isEmpty(this.Y.f83639i.getError()) || !TextUtils.isEmpty(this.Y.f83634d.getError()) || !TextUtils.isEmpty(this.Y.f83636f.getError()) || !TextUtils.isEmpty(this.Y.f83637g.getError()) || !TextUtils.isEmpty(this.Y.f83632b.getError())) {
            return false;
        }
        return N2();
    }

    private String I2() {
        LanIPBean lanIPBean = this.S;
        return lanIPBean != null ? lanIPBean.getIp() : "";
    }

    private String J2() {
        LanIPBean lanIPBean = this.S;
        return lanIPBean != null ? lanIPBean.getMask() : "";
    }

    private void K2() {
        String str;
        TextView textView;
        DHCPServerBean dHCPServerBean = this.Q;
        if (dHCPServerBean == null || dHCPServerBean.getIpAmountInUsed() <= 0) {
            this.Y.f83635e.setVisibility(8);
            return;
        }
        this.Y.f83635e.setVisibility(0);
        if (this.Q.getIpAmountInUsed() > 1) {
            textView = this.Y.f83635e;
            str = getString(R.string.advanced_dhcp_server_ips_assigned, new Object[]{String.valueOf(this.Q.getIpAmountInUsed())});
        } else {
            textView = this.Y.f83635e;
            str = getString(R.string.advanced_dhcp_server_ip_assigned, new Object[]{String.valueOf(this.Q.getIpAmountInUsed())});
        }
        textView.setText(str);
    }

    private void L2() {
        DHCPServerBean dHCPServerBean = this.Q;
        if (dHCPServerBean != null) {
            if (!TextUtils.isEmpty(dHCPServerBean.getStartIP())) {
                this.Y.f83639i.setText(this.Q.getStartIP());
                EditText editText = this.Y.f83639i.getEditText();
                Objects.requireNonNull(editText);
                editText.setSelection(this.Q.getStartIP().length());
            }
            if (!TextUtils.isEmpty(this.Q.getEndIP())) {
                this.Y.f83634d.setText(this.Q.getEndIP());
                EditText editText2 = this.Y.f83634d.getEditText();
                Objects.requireNonNull(editText2);
                editText2.setSelection(this.Q.getEndIP().length());
            }
            if (!TextUtils.isEmpty(this.Q.getGateway())) {
                this.Y.f83632b.setText(this.Q.getGateway());
            }
            if (!TextUtils.isEmpty(this.Q.getPrimaryDNS())) {
                this.Y.f83636f.setText(this.Q.getPrimaryDNS());
                EditText editText3 = this.Y.f83636f.getEditText();
                Objects.requireNonNull(editText3);
                editText3.setSelection(this.Q.getPrimaryDNS().length());
            }
            if (!TextUtils.isEmpty(this.Q.getSecondaryDNS())) {
                this.Y.f83637g.setText(this.Q.getSecondaryDNS());
                EditText editText4 = this.Y.f83637g.getEditText();
                Objects.requireNonNull(editText4);
                editText4.setSelection(this.Q.getSecondaryDNS().length());
            }
            EditText editText5 = this.Y.f83637g.getEditText();
            Objects.requireNonNull(editText5);
            editText5.setImeOptions(6);
            EditText editText6 = this.Y.f83637g.getEditText();
            Objects.requireNonNull(editText6);
            editText6.setImeActionLabel(getString(R.string.common_save), 6);
            EditText editText7 = this.Y.f83637g.getEditText();
            Objects.requireNonNull(editText7);
            editText7.setOnEditorActionListener(new d(this));
        }
        K2();
        this.Y.f83632b.setFocusable(false);
        this.Y.f83632b.setFocusableInTouchMode(false);
        this.Y.f83632b.setEnabled(false);
        this.Y.f83638h.setVisibility(8);
    }

    private void M2() {
        TPTextField tPTextField;
        TPTextField tPTextField2;
        String str;
        TPTextField tPTextField3;
        this.Y.f83639i.setEnabled(false);
        this.Y.f83634d.setEnabled(false);
        this.Y.f83632b.setEnabled(false);
        this.Y.f83636f.setEnabled(false);
        this.Y.f83637g.setEnabled(false);
        this.Y.f83638h.setVisibility(0);
        DHCPServerBean dHCPServerBean = this.Q;
        String str2 = "";
        if (dHCPServerBean != null) {
            if (TextUtils.isEmpty(dHCPServerBean.getStartIP())) {
                this.Y.f83639i.setText(str2);
            } else {
                this.Y.f83639i.setText(this.Q.getStartIP());
            }
            if (TextUtils.isEmpty(this.Q.getEndIP())) {
                this.Y.f83634d.setText(str2);
            } else {
                this.Y.f83634d.setText(this.Q.getEndIP());
            }
            if (TextUtils.isEmpty(this.Q.getGateway())) {
                tPTextField2 = this.Y.f83632b;
            } else {
                tPTextField2 = this.Y.f83632b;
                str2 = this.Q.getGateway();
            }
            tPTextField2.setText(str2);
            if (TextUtils.isEmpty(this.Q.getPrimaryDNS())) {
                tPTextField3 = this.Y.f83636f;
                str = getString(R.string.m6_iot_space_detail_display_none);
            } else {
                tPTextField3 = this.Y.f83636f;
                str = this.Q.getPrimaryDNS();
            }
            tPTextField3.setText(str);
            if (TextUtils.isEmpty(this.Q.getSecondaryDNS())) {
                tPTextField = this.Y.f83637g;
                str2 = getString(R.string.m6_iot_space_detail_display_none);
            } else {
                tPTextField = this.Y.f83637g;
                str2 = this.Q.getSecondaryDNS();
            }
        } else {
            this.Y.f83639i.setText(str2);
            this.Y.f83634d.setText(str2);
            this.Y.f83632b.setText(str2);
            this.Y.f83636f.setText(str2);
            tPTextField = this.Y.f83637g;
        }
        tPTextField.setText(str2);
        K2();
    }

    private boolean N2() {
        DHCPServerBean dHCPServerBean = this.Q;
        if (dHCPServerBean == null) {
            return false;
        }
        String startIP = dHCPServerBean.getStartIP();
        String endIP = this.Q.getEndIP();
        String primaryDNS = this.Q.getPrimaryDNS();
        String secondaryDNS = this.Q.getSecondaryDNS();
        if (!TextUtils.isEmpty(startIP) && !startIP.equals(this.Y.f83639i.getText())) {
            return true;
        }
        if ((TextUtils.isEmpty(endIP) || endIP.equals(this.Y.f83634d.getText())) && TextUtils.equals(primaryDNS, this.Y.f83636f.getText())) {
            return !TextUtils.equals(secondaryDNS, this.Y.f83637g.getText());
        }
        return true;
    }

    private boolean O2() {
        TPTextField tPTextField;
        int i10;
        String str;
        String trim = this.Y.f83639i.getText().trim();
        String trim2 = this.Y.f83634d.getText().trim();
        String trim3 = this.Y.f83636f.getText().trim();
        String trim4 = this.Y.f83637g.getText().trim();
        if (!vd.b.j(trim) || !vd.b.i(trim) || !vd.b.d(trim, J2()) || this.X.k(trim, I2())) {
            tPTextField = this.Y.f83639i;
            i10 = R.string.advanced_dhcp_server_invalid_start_ip;
        } else if (!vd.b.j(trim2) || !vd.b.i(trim2) || !vd.b.d(trim2, J2()) || this.X.k(trim2, I2())) {
            tPTextField = this.Y.f83634d;
            i10 = R.string.advanced_dhcp_server_invalid_end_ip;
        } else if (!TextUtils.isEmpty(trim3) && (!vd.b.j(trim3) || !vd.b.i(trim3))) {
            tPTextField = this.Y.f83636f;
            i10 = R.string.advanced_dhcp_server_invalid_pri_dns;
        } else if (TextUtils.isEmpty(trim4) || (vd.b.j(trim4) && vd.b.i(trim4))) {
            int a10 = vd.b.a(trim);
            int a11 = vd.b.a(trim2);
            if (a10 > a11) {
                tPTextField = this.Y.f83639i;
                i10 = R.string.advanced_dhcp_server_start_large_than_end;
            } else if (a11 - a10 < 20) {
                d3();
                return false;
            } else {
                LanIPBean lanIPBean = this.S;
                if (lanIPBean != null) {
                    String ip2 = lanIPBean.getIp();
                    String mask = this.S.getMask();
                    if (!TextUtils.isEmpty(ip2) && !TextUtils.isEmpty(mask)) {
                        int a12 = vd.b.a(ip2);
                        int a13 = vd.b.a(mask);
                        int i11 = a12 & a13;
                        int i12 = (~a13) | i11;
                        if (!vd.b.c(ip2, this.Y.f83639i.getText(), mask)) {
                            tPTextField = this.Y.f83639i;
                            str = getString(R.string.address_detail_ip_address_range, new Object[]{vd.b.b(i11 + 1), vd.b.b(i12 - 1)});
                        } else if (!vd.b.c(ip2, this.Y.f83634d.getText(), mask)) {
                            tPTextField = this.Y.f83634d;
                            str = getString(R.string.address_detail_ip_address_range, new Object[]{vd.b.b(i11 + 1), vd.b.b(i12 - 1)});
                        }
                        tPTextField.setError((CharSequence) str);
                        return false;
                    }
                }
                return true;
            }
        } else {
            tPTextField = this.Y.f83637g;
            i10 = R.string.advanced_dhcp_server_invalid_sec_dns;
        }
        str = getString(i10);
        tPTextField.setError((CharSequence) str);
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(View view) {
        K1(LanIPSettingActivity.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(View view) {
        K1(LanIPSettingActivity.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean R2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10 || this.X.l() || !H2()) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(this);
        a3();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(View view, boolean z10) {
        if (!z10) {
            F2();
            B2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view, boolean z10) {
        if (!z10) {
            C2();
            B2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view, boolean z10) {
        if (!z10) {
            D2();
            B2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view, boolean z10) {
        if (!z10) {
            E2();
            B2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(DialogInterface dialogInterface, int i10) {
        Z2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(DHCPServerBean dHCPServerBean) {
        this.Q = dHCPServerBean;
        if (this.X.l()) {
            M2();
        } else {
            L2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(LanIPResult lanIPResult) {
        if (lanIPResult != null) {
            this.S = lanIPResult.getLanIPBean();
        }
    }

    private void Z2() {
        this.Q.setStartIP(this.Y.f83639i.getText());
        this.Q.setEndIP(this.Y.f83634d.getText());
        this.Q.setPrimaryDNS(this.Y.f83636f.getText());
        this.Q.setSecondaryDNS(this.Y.f83637g.getText());
        this.X.q(this.Q);
        finish();
    }

    private void a3() {
        if (O2()) {
            if (this.Q == null) {
                this.Q = new DHCPServerBean();
            }
            String text = this.Y.f83639i.getText();
            String text2 = this.Y.f83634d.getText();
            if (vd.b.a(text2) - vd.b.a(text) < this.Q.getIpAmountInUsed()) {
                c3();
            } else {
                Z2();
            }
        } else {
            B2();
        }
    }

    private void b3() {
        this.Y.f83639i.addTextChangedListener(new a());
        this.Y.f83634d.addTextChangedListener(new b());
        this.Y.f83632b.addTextChangedListener(new c());
        this.Y.f83636f.addTextChangedListener(new d());
        this.Y.f83637g.addTextChangedListener(new e());
        EditText editText = this.Y.f83639i.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new g(this));
        EditText editText2 = this.Y.f83634d.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setOnFocusChangeListener(new h(this));
        EditText editText3 = this.Y.f83636f.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnFocusChangeListener(new i(this));
        EditText editText4 = this.Y.f83637g.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setOnFocusChangeListener(new j(this));
    }

    private void c3() {
        new x2.b(this).m(R.string.advanced_dhcp_server_address_pool_small).d(false).B(R.string.iot_lights_device_not_compatible_continue_text, new f(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void d3() {
        String str;
        TPTextField tPTextField;
        if (this.Y.f83639i.hasFocus()) {
            tPTextField = this.Y.f83639i;
            str = getString(R.string.advanced_dhcp_server_diff_between_start_and_end, new Object[]{String.valueOf(20)});
        } else {
            tPTextField = this.Y.f83634d;
            str = getString(R.string.advanced_dhcp_server_diff_between_start_and_end, new Object[]{String.valueOf(20)});
        }
        tPTextField.setError((CharSequence) str);
    }

    private void e3() {
        this.X.g().j(this, new a(this));
        this.X.j().j(this, new b(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: A2 */
    public m2 t1(@Nullable Bundle bundle) {
        m2 c10 = m2.c(getLayoutInflater());
        this.Y = c10;
        return c10;
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        if (!this.X.l()) {
            return N2();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void e2(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.X = (mh.e) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(mh.e.class);
        m2(getString(R.string.advanced_dhcp_server_title));
        b3();
        e3();
        this.X.h();
        this.X.i();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        if (!this.X.l()) {
            getMenuInflater().inflate(R.menu.mp_menu_save, menu);
            this.W = menu.findItem(R.id.common_save);
            B2();
        }
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (this.X.l() || menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        com.tplink.libtputility.platform.a.m(this);
        a3();
        return false;
    }
}
