package com.tplink.tpm5.component.more.firewall_ipv6.view;

import android.content.DialogInterface;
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
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.FirewallBean;
import com.tplink.tpm5.component.more.portforwarding.bean.PortService;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.EnumTMPPortForwardingProtocol;
import fh.m;
import gk.jj;
import gk.x2;
import java.util.Objects;
import sb.c;
import sb.d;

public class FirewallDetailActivity extends BaseActivity {

    /* renamed from: i1  reason: collision with root package name */
    public static final int f62810i1 = 1;

    /* renamed from: v1  reason: collision with root package name */
    public static final int f62811v1 = 65535;

    /* renamed from: x1  reason: collision with root package name */
    public static final int f62812x1 = 32;
    /* access modifiers changed from: private */
    public m Q;
    private x2 S;
    /* access modifiers changed from: private */
    public jj W;
    private MenuItem X;
    /* access modifiers changed from: private */
    public FirewallBean Y;
    private final FirewallBean Z = new FirewallBean();

    /* renamed from: b1  reason: collision with root package name */
    private c f62813b1;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.length() > 32) {
                tPTextField = FirewallDetailActivity.this.W.f82978g;
                str = FirewallDetailActivity.this.getString(R.string.port_forwarding_valid_service_name);
            } else {
                tPTextField = FirewallDetailActivity.this.W.f82978g;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            FirewallDetailActivity.this.D2();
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
            TPTextField tPTextField;
            String str = null;
            if (!editable.toString().isEmpty()) {
                int z22 = FirewallDetailActivity.this.E2(editable.toString());
                if (z22 < 1 || z22 > 65535) {
                    tPTextField = FirewallDetailActivity.this.W.f82974c;
                    str = FirewallDetailActivity.this.getString(R.string.common_invalid_format);
                } else {
                    tPTextField = FirewallDetailActivity.this.W.f82974c;
                }
                tPTextField.setError((CharSequence) str);
                FirewallDetailActivity.this.W.f82980i.setContentText(FirewallDetailActivity.this.Q.v(Integer.valueOf(z22)).intValue());
                Integer J = FirewallDetailActivity.this.Q.J(FirewallDetailActivity.this.Q.t(Integer.valueOf(z22)));
                if (!(J == null || FirewallDetailActivity.this.Y == null)) {
                    FirewallDetailActivity.this.W.f82975d.setContentText(J.intValue());
                    FirewallDetailActivity.this.Y.setProtocol(FirewallDetailActivity.this.Q.q(J));
                }
            } else {
                FirewallDetailActivity.this.W.f82974c.setError((CharSequence) null);
            }
            FirewallDetailActivity.this.D2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void C2() {
        FirewallBean firewallBean = this.Y;
        if (firewallBean != null) {
            firewallBean.setName(this.W.f82978g.getText());
            this.Y.setPort(Integer.valueOf(E2(this.W.f82974c.getText())));
        }
    }

    /* access modifiers changed from: private */
    public void D2() {
        MenuItem menuItem = this.X;
        if (menuItem != null) {
            menuItem.setEnabled(Z2() && O1());
        }
    }

    /* access modifiers changed from: private */
    public int E2(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            td.a.A("stringToInt NumberFormatException");
            return 0;
        }
    }

    private void F2() {
        Bundle extras;
        if (!(getIntent() == null || (extras = getIntent().getExtras()) == null)) {
            this.Y = (FirewallBean) extras.getSerializable(FirewallRulesActivity.Z);
        }
        FirewallBean firewallBean = this.Y;
        if (firewallBean != null) {
            this.Z.setId(firewallBean.getId());
            this.Z.setIp(this.Y.getIp());
            this.Z.setName(this.Y.getName());
            this.Z.setPort(this.Y.getPort());
            this.Z.setProtocol(this.Y.getProtocol());
        }
    }

    private void G2() {
        FirewallInternalIPFragment E3 = FirewallInternalIPFragment.E3(this.Y.getIp());
        E3.G3(new j(this));
        E3.show(B0(), FirewallInternalIPFragment.class.getName());
    }

    private void H2() {
        FirewallProtocolFragment x32 = FirewallProtocolFragment.x3(this.Y.getProtocol() == null ? EnumTMPPortForwardingProtocol.ALL : this.Y.getProtocol());
        x32.y3(new b(this));
        x32.show(B0(), FirewallInternalIPFragment.class.getName());
    }

    private void I2() {
        FirewallServiceTypeFragment x32 = FirewallServiceTypeFragment.x3(this.Q.t(Integer.valueOf(E2(this.W.f82974c.getText()))));
        x32.y3(new i(this));
        x32.show(B0(), FirewallServiceTypeFragment.class.getName());
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0035, code lost:
        nk.b.D(getString(r2), r1.S.b());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002a, code lost:
        r2.setError((java.lang.CharSequence) getString(r0));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void J2(java.lang.Integer r2) {
        /*
            r1 = this;
            if (r2 != 0) goto L_0x0007
            r2 = 0
            com.tplink.design.dialog.b.n(r1, r2, r2)
            goto L_0x004a
        L_0x0007:
            com.tplink.design.dialog.b.d()
            int r2 = r2.intValue()
            r0 = -4001(0xfffffffffffff05f, float:NaN)
            if (r2 == r0) goto L_0x0047
            if (r2 == 0) goto L_0x0043
            switch(r2) {
                case -1003: goto L_0x0032;
                case -1002: goto L_0x0023;
                case -1001: goto L_0x001b;
                default: goto L_0x0017;
            }
        L_0x0017:
            r2 = 2131953096(0x7f1305c8, float:1.9542653E38)
            goto L_0x0035
        L_0x001b:
            gk.jj r2 = r1.W
            com.tplink.design.text.TPTextField r2 = r2.f82978g
            r0 = 2131958773(0x7f131bf5, float:1.9554168E38)
            goto L_0x002a
        L_0x0023:
            gk.jj r2 = r1.W
            com.tplink.design.text.TPTextField r2 = r2.f82974c
            r0 = 2131953136(0x7f1305f0, float:1.9542734E38)
        L_0x002a:
            java.lang.String r0 = r1.getString(r0)
            r2.setError((java.lang.CharSequence) r0)
            goto L_0x004a
        L_0x0032:
            r2 = 2131952039(0x7f1301a7, float:1.954051E38)
        L_0x0035:
            java.lang.String r2 = r1.getString(r2)
            gk.x2 r0 = r1.S
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            nk.b.D(r2, r0)
            goto L_0x004a
        L_0x0043:
            r1.finish()
            goto L_0x004a
        L_0x0047:
            r1.Y2()
        L_0x004a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.firewall_ipv6.view.FirewallDetailActivity.J2(java.lang.Integer):void");
    }

    private void K2() {
        l2(R.string.advanced_ipv6_edit_firewall_rules);
        if (this.Y != null) {
            U2(this.W.f82974c, getString(R.string.advanced_vlan_error_range_hint_format, new Object[]{1, 65535}));
            this.W.f82980i.setOnClickListener(new c(this));
            this.W.f82973b.setOnClickListener(new d(this));
            String ip2 = this.Y.getIp();
            TPTwoLineItemView tPTwoLineItemView = this.W.f82973b;
            if (ip2 == null) {
                ip2 = getString(R.string.advanced_mac_clone_client_please_select);
            }
            tPTwoLineItemView.setContentText(ip2);
            this.W.f82975d.setOnClickListener(new e(this));
            this.W.f82980i.setContentText(this.Q.v(this.Y.getPort()).intValue());
            this.W.f82975d.setContentText(this.Q.r(this.Y.getProtocol()).intValue());
            String str = "";
            this.W.f82978g.setText(this.Y.getName() == null ? str : this.Y.getName());
            V2(this.W.f82978g);
            this.W.f82978g.addTextChangedListener(new a());
            Integer port = this.Y.getPort();
            TPTextField tPTextField = this.W.f82974c;
            if (port != null) {
                str = String.valueOf(port);
            }
            tPTextField.setText(str);
            V2(this.W.f82974c);
            this.W.f82974c.addTextChangedListener(new b());
            EditText editText = this.W.f82974c.getEditText();
            Objects.requireNonNull(editText);
            editText.setImeOptions(6);
            EditText editText2 = this.W.f82974c.getEditText();
            Objects.requireNonNull(editText2);
            editText2.setImeActionLabel(getString(R.string.common_save), 6);
            EditText editText3 = this.W.f82974c.getEditText();
            Objects.requireNonNull(editText3);
            editText3.setOnEditorActionListener(new f(this));
            this.S.f86330b.setOnClickListener(new g(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(String str) {
        if (str != null) {
            FirewallBean firewallBean = this.Y;
            if (firewallBean != null) {
                firewallBean.setIp(str);
            }
            this.W.f82973b.setContentText(str);
        }
        D2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol) {
        if (enumTMPPortForwardingProtocol != null) {
            this.W.f82975d.setContentText(this.Q.r(enumTMPPortForwardingProtocol).intValue());
            this.W.f82980i.setContentText((int) R.string.location_custom);
            FirewallBean firewallBean = this.Y;
            if (firewallBean != null) {
                firewallBean.setProtocol(enumTMPPortForwardingProtocol);
            }
        }
        D2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(PortService portService) {
        if (portService != null) {
            Integer u10 = this.Q.u(portService.b());
            this.W.f82980i.setContentText(u10.intValue());
            this.W.f82978g.setText(getString(u10.intValue()));
            V2(this.W.f82978g);
            Integer s10 = this.Q.s(portService.b());
            FirewallBean firewallBean = this.Y;
            if (firewallBean != null) {
                firewallBean.setPort(s10);
            }
            if (s10 != null && s10.intValue() > 0) {
                this.W.f82974c.setText(String.valueOf(s10));
                V2(this.W.f82974c);
            }
            Integer J = this.Q.J(portService.b());
            if (J == null) {
                J = Integer.valueOf(R.string.port_protocol_all);
            }
            this.W.f82975d.setContentText(J.intValue());
            FirewallBean firewallBean2 = this.Y;
            if (firewallBean2 != null) {
                firewallBean2.setProtocol(this.Q.q(J));
            }
        }
        D2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(View view) {
        if (this.f62813b1 == null) {
            this.f62813b1 = new c();
        }
        if (!this.f62813b1.b(d.b("com/tplink/tpm5/component/more/firewall_ipv6/view/FirewallDetailActivity", "lambda$initView$0", new Object[]{view}))) {
            I2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(View view) {
        if (this.f62813b1 == null) {
            this.f62813b1 = new c();
        }
        if (!this.f62813b1.b(d.b("com/tplink/tpm5/component/more/firewall_ipv6/view/FirewallDetailActivity", "lambda$initView$1", new Object[]{view}))) {
            G2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(View view) {
        if (this.f62813b1 == null) {
            this.f62813b1 = new c();
        }
        if (!this.f62813b1.b(d.b("com/tplink/tpm5/component/more/firewall_ipv6/view/FirewallDetailActivity", "lambda$initView$2", new Object[]{view}))) {
            H2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean R2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        this.W.f82974c.clearFocus();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(View view) {
        if (this.f62813b1 == null) {
            this.f62813b1 = new c();
        }
        if (!this.f62813b1.b(d.b("com/tplink/tpm5/component/more/firewall_ipv6/view/FirewallDetailActivity", "lambda$initView$4", new Object[]{view}))) {
            X2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(DialogInterface dialogInterface, int i10) {
        this.Q.m(this.Y);
    }

    private void U2(TPTextField tPTextField, String str) {
        if (tPTextField.getEditText() != null) {
            tPTextField.getEditText().setHint(str);
        }
    }

    private void V2(TPTextField tPTextField) {
        if (tPTextField.getEditText() != null) {
            tPTextField.getEditText().setSelection(tPTextField.getText().length());
        }
    }

    private void W2() {
        C2();
        FirewallBean firewallBean = this.Y;
        if (firewallBean != null) {
            this.Q.I(firewallBean);
        }
    }

    private void X2() {
        if (this.Y != null) {
            new x2.b(this).K(getString(R.string.family_care_delete_title, new Object[]{this.Y.getName()})).m(R.string.ipv6_firewall_rule_delete).B(R.string.common_delete, new a(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
        }
    }

    private void Y2() {
        new x2.b(this).m(R.string.firewall_rule_item_exists_tip).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0046, code lost:
        r0 = E2(r4.W.f82974c.getText());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean Z2() {
        /*
            r4 = this;
            gk.jj r0 = r4.W
            com.tplink.design.text.TPTextField r0 = r0.f82978g
            java.lang.String r0 = r0.getText()
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 != 0) goto L_0x0020
            gk.jj r0 = r4.W
            com.tplink.design.text.TPTextField r0 = r0.f82978g
            java.lang.String r0 = r0.getText()
            int r0 = r0.length()
            r2 = 32
            if (r0 <= r2) goto L_0x0020
            return r1
        L_0x0020:
            gk.jj r0 = r4.W
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82973b
            android.widget.TextView r0 = r0.getContent()
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            boolean r0 = vd.b.l(r0)
            if (r0 != 0) goto L_0x0037
            return r1
        L_0x0037:
            gk.jj r0 = r4.W
            com.tplink.design.text.TPTextField r0 = r0.f82974c
            java.lang.String r0 = r0.getText()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0046
            return r1
        L_0x0046:
            gk.jj r0 = r4.W
            com.tplink.design.text.TPTextField r0 = r0.f82974c
            java.lang.String r0 = r0.getText()
            int r0 = r4.E2(r0)
            r2 = 1
            if (r0 < r2) goto L_0x005b
            r3 = 65535(0xffff, float:9.1834E-41)
            if (r0 > r3) goto L_0x005b
            r1 = r2
        L_0x005b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.firewall_ipv6.view.FirewallDetailActivity.Z2():boolean");
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        if (this.Y == null) {
            return false;
        }
        if (Objects.equals(this.Z.getId(), this.Y.getId()) && Objects.equals(this.Z.getIp(), this.Y.getIp()) && Objects.equals(this.Z.getName(), this.W.f82978g.getText()) && Objects.equals(this.Z.getPort(), Integer.valueOf(E2(this.W.f82974c.getText())))) {
            return this.Z.getProtocol() != this.Y.getProtocol();
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.Q.n().j(this, new h(this));
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        this.X = menu.findItem(R.id.common_save);
        D2();
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        W2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        x2 c10 = x2.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
        this.W = this.S.f86331c;
        m mVar = (m) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(m.class);
        this.Q = mVar;
        mVar.w();
        F2();
        K2();
        this.Q.o();
    }
}
