package com.tplink.tpm5.component.more.firewall_ipv6.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.FirewallBean;
import com.tplink.tpm5.component.more.portforwarding.bean.PortService;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.EnumTMPPortForwardingProtocol;
import fh.m;
import gk.jj;
import gk.xo;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class FirewallRuleAddFragment extends BaseMvvmModalSheet<xo> {

    /* renamed from: w2  reason: collision with root package name */
    public static final int f62827w2 = 1;

    /* renamed from: x2  reason: collision with root package name */
    public static final int f62828x2 = 65535;

    /* renamed from: y2  reason: collision with root package name */
    public static final int f62829y2 = 32;
    /* access modifiers changed from: private */
    public m V1;
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public jj f62830b2;
    /* access modifiers changed from: private */

    /* renamed from: i2  reason: collision with root package name */
    public final FirewallBean f62831i2 = new FirewallBean();

    /* renamed from: v2  reason: collision with root package name */
    private c f62832v2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.length() > 32) {
                tPTextField = FirewallRuleAddFragment.this.f62830b2.f82978g;
                str = FirewallRuleAddFragment.this.getString(R.string.port_forwarding_valid_service_name);
            } else {
                tPTextField = FirewallRuleAddFragment.this.f62830b2.f82978g;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            FirewallRuleAddFragment firewallRuleAddFragment = FirewallRuleAddFragment.this;
            firewallRuleAddFragment.h2(Boolean.valueOf(firewallRuleAddFragment.c4()));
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
                int E3 = FirewallRuleAddFragment.this.L3(editable.toString());
                if (E3 < 1 || E3 > 65535) {
                    tPTextField = FirewallRuleAddFragment.this.f62830b2.f82974c;
                    str = FirewallRuleAddFragment.this.getString(R.string.common_invalid_format);
                } else {
                    tPTextField = FirewallRuleAddFragment.this.f62830b2.f82974c;
                }
                tPTextField.setError((CharSequence) str);
                FirewallRuleAddFragment.this.f62830b2.f82980i.setContentText(FirewallRuleAddFragment.this.V1.v(Integer.valueOf(E3)).intValue());
                Integer J = FirewallRuleAddFragment.this.V1.J(FirewallRuleAddFragment.this.V1.t(Integer.valueOf(E3)));
                if (J != null) {
                    FirewallRuleAddFragment.this.f62830b2.f82975d.setContentText(J.intValue());
                    FirewallRuleAddFragment.this.f62831i2.setProtocol(FirewallRuleAddFragment.this.V1.q(J));
                }
            } else {
                FirewallRuleAddFragment.this.f62830b2.f82974c.setError((CharSequence) null);
            }
            FirewallRuleAddFragment firewallRuleAddFragment = FirewallRuleAddFragment.this;
            firewallRuleAddFragment.h2(Boolean.valueOf(firewallRuleAddFragment.c4()));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public void I3() {
        K3();
        this.V1.l(this.f62831i2);
    }

    private void K3() {
        this.f62831i2.setName(this.f62830b2.f82978g.getText());
        this.f62831i2.setPort(Integer.valueOf(L3(this.f62830b2.f82974c.getText())));
    }

    /* access modifiers changed from: private */
    public int L3(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            td.a.A("stringToInt NumberFormatException");
            return 0;
        }
    }

    private void M3() {
        FirewallInternalIPFragment E3 = FirewallInternalIPFragment.E3(this.f62831i2.getIp());
        E3.G3(new t(this));
        E3.show(getChildFragmentManager(), FirewallInternalIPFragment.class.getName());
    }

    private void N3() {
        FirewallProtocolFragment x32 = FirewallProtocolFragment.x3(this.f62831i2.getProtocol() == null ? EnumTMPPortForwardingProtocol.ALL : this.f62831i2.getProtocol());
        x32.y3(new r(this));
        x32.show(getChildFragmentManager(), FirewallInternalIPFragment.class.getName());
    }

    private void O3() {
        FirewallServiceTypeFragment x32 = FirewallServiceTypeFragment.x3(this.V1.t(Integer.valueOf(L3(this.f62830b2.f82974c.getText()))));
        x32.y3(new q(this));
        x32.show(getChildFragmentManager(), FirewallServiceTypeFragment.class.getName());
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003d, code lost:
        r4.setError((java.lang.CharSequence) getString(r0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0054, code lost:
        if (W0() != null) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0056, code lost:
        r0 = W0().getMeasuredHeight();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x005e, code lost:
        nk.b.B(r4, r1, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002b, code lost:
        if (W0() != null) goto L_0x0056;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void P3(java.lang.Integer r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L_0x000b
            android.content.Context r4 = r3.requireContext()
            r0 = 0
            com.tplink.design.dialog.b.n(r4, r0, r0)
            goto L_0x0069
        L_0x000b:
            com.tplink.design.dialog.b.d()
            int r4 = r4.intValue()
            r0 = -4001(0xfffffffffffff05f, float:NaN)
            if (r4 == r0) goto L_0x0066
            if (r4 == 0) goto L_0x0062
            r0 = 0
            switch(r4) {
                case -1003: goto L_0x0045;
                case -1002: goto L_0x0036;
                case -1001: goto L_0x002e;
                default: goto L_0x001c;
            }
        L_0x001c:
            android.app.Dialog r4 = r3.getDialog()
            r1 = 2131953096(0x7f1305c8, float:1.9542653E38)
            java.lang.String r1 = r3.getString(r1)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x005e
            goto L_0x0056
        L_0x002e:
            gk.jj r4 = r3.f62830b2
            com.tplink.design.text.TPTextField r4 = r4.f82978g
            r0 = 2131958773(0x7f131bf5, float:1.9554168E38)
            goto L_0x003d
        L_0x0036:
            gk.jj r4 = r3.f62830b2
            com.tplink.design.text.TPTextField r4 = r4.f82974c
            r0 = 2131953136(0x7f1305f0, float:1.9542734E38)
        L_0x003d:
            java.lang.String r0 = r3.getString(r0)
            r4.setError((java.lang.CharSequence) r0)
            goto L_0x0069
        L_0x0045:
            android.app.Dialog r4 = r3.getDialog()
            r1 = 2131952039(0x7f1301a7, float:1.954051E38)
            java.lang.String r1 = r3.getString(r1)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x005e
        L_0x0056:
            com.tplink.design.topbar.TPTopBar r0 = r3.W0()
            int r0 = r0.getMeasuredHeight()
        L_0x005e:
            nk.b.B(r4, r1, r0)
            goto L_0x0069
        L_0x0062:
            r3.dismiss()
            goto L_0x0069
        L_0x0066:
            r3.a4()
        L_0x0069:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.firewall_ipv6.view.FirewallRuleAddFragment.P3(java.lang.Integer):void");
    }

    private void Q3() {
        Y3(this.f62830b2.f82974c, getString(R.string.advanced_vlan_error_range_hint_format, 1, 65535));
        this.f62830b2.f82980i.setOnClickListener(new u(this));
        this.f62830b2.f82973b.setOnClickListener(new v(this));
        this.f62830b2.f82975d.setOnClickListener(new w(this));
        this.f62830b2.f82980i.setContentText(this.V1.v(this.f62831i2.getPort()).intValue());
        this.f62830b2.f82973b.setContentText((int) R.string.advanced_mac_clone_client_please_select);
        this.f62831i2.setProtocol(EnumTMPPortForwardingProtocol.ALL);
        this.f62830b2.f82975d.setContentText(this.V1.r(this.f62831i2.getProtocol()).intValue());
        this.f62830b2.f82978g.addTextChangedListener(new a());
        this.f62830b2.f82974c.addTextChangedListener(new b());
        EditText editText = this.f62830b2.f82974c.getEditText();
        Objects.requireNonNull(editText);
        editText.setImeOptions(6);
        EditText editText2 = this.f62830b2.f82974c.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText3 = this.f62830b2.f82974c.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnEditorActionListener(new x(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(String str) {
        if (str != null) {
            this.f62831i2.setIp(str);
            this.f62830b2.f82973b.setContentText(str);
        }
        h2(Boolean.valueOf(c4()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol) {
        if (enumTMPPortForwardingProtocol != null) {
            this.f62830b2.f82975d.setContentText(this.V1.r(enumTMPPortForwardingProtocol).intValue());
            this.f62830b2.f82980i.setContentText((int) R.string.location_custom);
            this.f62831i2.setProtocol(enumTMPPortForwardingProtocol);
            h2(Boolean.valueOf(c4()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(PortService portService) {
        if (portService != null) {
            Integer u10 = this.V1.u(portService.b());
            this.f62830b2.f82980i.setContentText(u10.intValue());
            this.f62830b2.f82978g.setText(getString(u10.intValue()));
            Z3(this.f62830b2.f82978g);
            Integer s10 = this.V1.s(portService.b());
            this.f62831i2.setPort(s10);
            if (s10 != null && s10.intValue() > 0) {
                this.f62830b2.f82974c.setText(String.valueOf(s10));
                Z3(this.f62830b2.f82974c);
            }
            Integer J = this.V1.J(portService.b());
            if (J == null) {
                J = Integer.valueOf(R.string.port_protocol_all);
            }
            this.f62830b2.f82975d.setContentText(J.intValue());
            this.f62831i2.setProtocol(this.V1.q(J));
        }
        h2(Boolean.valueOf(c4()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U3(View view) {
        if (this.f62832v2 == null) {
            this.f62832v2 = new c();
        }
        if (!this.f62832v2.b(d.b("com/tplink/tpm5/component/more/firewall_ipv6/view/FirewallRuleAddFragment", "lambda$initView$0", new Object[]{view}))) {
            O3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(View view) {
        if (this.f62832v2 == null) {
            this.f62832v2 = new c();
        }
        if (!this.f62832v2.b(d.b("com/tplink/tpm5/component/more/firewall_ipv6/view/FirewallRuleAddFragment", "lambda$initView$1", new Object[]{view}))) {
            M3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(View view) {
        if (this.f62832v2 == null) {
            this.f62832v2 = new c();
        }
        if (!this.f62832v2.b(d.b("com/tplink/tpm5/component/more/firewall_ipv6/view/FirewallRuleAddFragment", "lambda$initView$2", new Object[]{view}))) {
            N3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean X3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        this.f62830b2.f82974c.clearFocus();
        return false;
    }

    private void Y3(TPTextField tPTextField, String str) {
        if (tPTextField.getEditText() != null) {
            tPTextField.getEditText().setHint(str);
        }
    }

    private void Z3(TPTextField tPTextField) {
        if (tPTextField.getEditText() != null) {
            tPTextField.getEditText().setSelection(tPTextField.getText().length());
        }
    }

    private void a4() {
        new x2.b(requireContext()).m(R.string.firewall_rule_item_exists_tip).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void b4() {
        this.V1.n().j(getViewLifecycleOwner(), new s(this));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0046, code lost:
        r0 = L3(r4.f62830b2.f82974c.getText());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean c4() {
        /*
            r4 = this;
            gk.jj r0 = r4.f62830b2
            com.tplink.design.text.TPTextField r0 = r0.f82978g
            java.lang.String r0 = r0.getText()
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 != 0) goto L_0x0020
            gk.jj r0 = r4.f62830b2
            com.tplink.design.text.TPTextField r0 = r0.f82978g
            java.lang.String r0 = r0.getText()
            int r0 = r0.length()
            r2 = 32
            if (r0 <= r2) goto L_0x0020
            return r1
        L_0x0020:
            gk.jj r0 = r4.f62830b2
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82973b
            android.widget.TextView r0 = r0.getContent()
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            boolean r0 = vd.b.l(r0)
            if (r0 != 0) goto L_0x0037
            return r1
        L_0x0037:
            gk.jj r0 = r4.f62830b2
            com.tplink.design.text.TPTextField r0 = r0.f82974c
            java.lang.String r0 = r0.getText()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0046
            return r1
        L_0x0046:
            gk.jj r0 = r4.f62830b2
            com.tplink.design.text.TPTextField r0 = r0.f82974c
            java.lang.String r0 = r0.getText()
            int r0 = r4.L3(r0)
            r2 = 1
            if (r0 < r2) goto L_0x005b
            r3 = 65535(0xffff, float:9.1834E-41)
            if (r0 > r3) goto L_0x005b
            r1 = r2
        L_0x005b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.firewall_ipv6.view.FirewallRuleAddFragment.c4():boolean");
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: J3 */
    public xo G2(@NonNull View view, @Nullable Bundle bundle) {
        return xo.a(view);
    }

    public void L1(@NotNull View view, @org.jetbrains.annotations.Nullable Bundle bundle) {
        super.L1(view, bundle);
        m mVar = (m) new w0((a1) requireActivity(), (w0.b) new i(getActivity())).a(m.class);
        this.V1 = mVar;
        mVar.w();
        Q3();
        b4();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(R.string.advanced_ipv6_add_firewall_rules));
        h2(bool);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_save));
        S1(Integer.valueOf(R.layout.sheet_firewall_rule_add));
        m2(new p(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f62830b2 = ((xo) this.Y).f86482b;
        m mVar = (m) new w0((a1) requireActivity(), (w0.b) new i(getActivity())).a(m.class);
        this.V1 = mVar;
        mVar.w();
        Q3();
        b4();
    }
}
