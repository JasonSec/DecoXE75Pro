package com.tplink.tpm5.component.more.portforwarding.view;

import android.content.DialogInterface;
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
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.ipreservation.view.AddressReservationActivity;
import com.tplink.tpm5.component.more.portforwarding.bean.PortDevice;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.EnumTMPPortForwardingProtocol;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.EnumTMPPortForwardingServiceType;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.PortForwardingBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.f5;
import gk.lr;
import gk.mr;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import vh.g;
import wh.q;

public class PortForwardingEditActivity extends BaseActivity<f5> {
    private static final int E3 = 32;
    private static sb.c E4 = null;
    private static final String M3 = "%d-%d";
    private static final String O2 = "FragmentPortForwardingExternalIp";
    private static final String V2 = "FragmentPortForwardingProtocol";

    /* renamed from: w3  reason: collision with root package name */
    private static final String f64262w3 = "FragmentPortForwardingService";

    /* renamed from: y2  reason: collision with root package name */
    private static final String f64263y2 = "FragmentPortForwardingMultiplePortHelp";
    private final Map<String, EnumTMPPortForwardingProtocol> Q = new LinkedHashMap();
    private final Map<EnumTMPPortForwardingServiceType, String> S = new LinkedHashMap();
    private boolean V1 = false;
    private final Map<EnumTMPPortForwardingServiceType, String> W = new LinkedHashMap();
    private final Map<EnumTMPPortForwardingServiceType, Integer> X = new EnumMap(EnumTMPPortForwardingServiceType.class);
    private MenuItem Y = null;
    /* access modifiers changed from: private */
    public f5 Z;

    /* renamed from: b1  reason: collision with root package name */
    private q f64264b1 = null;

    /* renamed from: b2  reason: collision with root package name */
    private String f64265b2 = null;

    /* renamed from: i1  reason: collision with root package name */
    private wh.a f64266i1;
    /* access modifiers changed from: private */

    /* renamed from: i2  reason: collision with root package name */
    public TPTextField f64267i2;

    /* renamed from: v1  reason: collision with root package name */
    private EnumTMPPortForwardingServiceType f64268v1 = EnumTMPPortForwardingServiceType.CUSTOM;

    /* renamed from: v2  reason: collision with root package name */
    private String f64269v2;

    /* renamed from: w2  reason: collision with root package name */
    private String f64270w2;

    /* renamed from: x1  reason: collision with root package name */
    private PortForwardingBean f64271x1 = null;

    /* renamed from: x2  reason: collision with root package name */
    private sb.c f64272x2;

    /* renamed from: y1  reason: collision with root package name */
    private boolean f64273y1 = true;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.length() > 32) {
                tPTextField = PortForwardingEditActivity.this.Z.f81803k;
                str = PortForwardingEditActivity.this.getString(R.string.port_forwarding_valid_service_name);
            } else {
                tPTextField = PortForwardingEditActivity.this.Z.f81803k;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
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
            String str;
            String text = PortForwardingEditActivity.this.Z.f81807o.getText();
            if (TextUtils.isEmpty(text) || !PortForwardingEditActivity.this.Y2(text)) {
                tPTextField = PortForwardingEditActivity.this.Z.f81807o;
                str = null;
            } else {
                tPTextField = PortForwardingEditActivity.this.Z.f81807o;
                str = String.format(Locale.getDefault(), PortForwardingEditActivity.M3, new Object[]{1, 65535});
            }
            tPTextField.setError((CharSequence) str);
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
            String text = PortForwardingEditActivity.this.f64267i2.getText();
            if (TextUtils.isEmpty(text) || !PortForwardingEditActivity.this.Y2(text)) {
                PortForwardingEditActivity.this.f64267i2.setError((CharSequence) null);
            } else {
                PortForwardingEditActivity.this.f64267i2.setError((CharSequence) String.format(Locale.getDefault(), PortForwardingEditActivity.M3, new Object[]{1, 65535}));
            }
            PortForwardingEditActivity.this.Z.f81807o.setError((CharSequence) null);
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
            PortForwardingEditActivity portForwardingEditActivity = PortForwardingEditActivity.this;
            portForwardingEditActivity.M2(portForwardingEditActivity.U2());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void A3() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_ad_svg_help_highlight_clickable).K(true).z(false).m(R.drawable.mp_svg_cross_circle).j(R.string.talkback_close).f(R.layout.sheet_port_forwarding_multiple_ports_help).g(new i0()).L(B0(), f64263y2);
    }

    /* access modifiers changed from: private */
    public void B3(Integer num) {
        int i10;
        if (num == null) {
            ExtensionsKt.a0(this.Y, true);
            return;
        }
        ExtensionsKt.a0(this.Y, false);
        int intValue = num.intValue();
        if (intValue != -2310) {
            if (intValue != -2309) {
                if (intValue == -2302) {
                    i10 = R.string.parent_control_add_client_range_out;
                } else if (intValue != -2301) {
                    if (intValue != 0) {
                        switch (intValue) {
                            case s.a.f56560m0:
                            case s.a.f56552k0:
                            case s.a.f56548j0:
                            case -2402:
                                v3();
                                return;
                            case s.a.f56556l0:
                                u3();
                                return;
                            case -2401:
                                i10 = R.string.address_detail_ip_address_occupied_tip;
                                break;
                        }
                    } else {
                        s3();
                        Intent intent = new Intent();
                        intent.putExtra("port_item", this.f64271x1);
                        setResult(-2, intent);
                        finish();
                        return;
                    }
                }
            }
            this.f64267i2.setError((CharSequence) getString(R.string.port_external_port_occupied_tip));
            z3(R.string.common_save_failed);
            return;
        }
        i10 = R.string.port_conflict_with_vpn_tip;
        z3(i10);
    }

    private void C3() {
        new TPModalBottomSheet.Builder().A(R.drawable.mp_svg_nav_arrow_start).x(R.string.talkback_back).G(R.string.port_protocol).f(R.layout.sheet_port_forwarding_protocol).g(new g0(this)).L(B0(), "FragmentPortForwardingProtocol");
    }

    private void D3() {
        PortForwardingServiceFragment x32 = PortForwardingServiceFragment.x3(this.f64268v1);
        x32.y3(new j0(this));
        x32.show(B0(), f64262w3);
    }

    private void E3() {
        this.f64264b1.u().j(this, new n0(this));
        this.f64266i1.c().j(this, new o0(this));
    }

    /* access modifiers changed from: private */
    public void F3(List<PortDevice> list) {
        this.f64273y1 = false;
        if (list != null && this.f64271x1 != null) {
            for (PortDevice next : list) {
                if (TextUtils.equals(next.getIp(), this.f64271x1.getInternalIp())) {
                    this.f64273y1 = true;
                    this.f64265b2 = next.getMac();
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void M2(boolean z10) {
        MenuItem menuItem = this.Y;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    @NonNull
    private PortForwardingBean N2() {
        String str;
        PortForwardingBean portForwardingBean = new PortForwardingBean();
        portForwardingBean.setServiceType(this.f64268v1);
        portForwardingBean.setServiceName(this.Z.f81803k.getText());
        portForwardingBean.setExternalPort(this.f64267i2.getText());
        portForwardingBean.setInternalIp(this.Z.f81796d.getContent().getText().toString());
        portForwardingBean.setInternalPort(this.Z.f81807o.getText());
        portForwardingBean.setProtocol(this.Q.get(this.Z.f81799g.getContent().getText().toString()));
        portForwardingBean.setPortForwardingId(this.f64271x1.getPortForwardingId());
        if (this.f64264b1.v() && (str = this.f64269v2) != null) {
            portForwardingBean.setExternalIp(str);
        }
        if (this.f64264b1.w() && this.f64269v2 != null) {
            portForwardingBean.setExternalSubnet(this.f64270w2);
        }
        return portForwardingBean;
    }

    private String O2(EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol) {
        for (Map.Entry next : this.Q.entrySet()) {
            if (enumTMPPortForwardingProtocol == next.getValue()) {
                return (String) next.getKey();
            }
        }
        return enumTMPPortForwardingProtocol.toString().toUpperCase();
    }

    @NonNull
    private TextWatcher P2() {
        return new d();
    }

    private void Q2() {
        this.f64268v1 = this.f64271x1.getServiceType();
        this.Z.f81801i.setContentText(this.S.get(this.f64271x1.getServiceType()));
        this.Z.f81803k.setText(this.f64271x1.getServiceName());
        EditText editText = this.Z.f81803k.getEditText();
        Objects.requireNonNull(editText);
        editText.setSelection(this.Z.f81803k.getText().length());
        this.f64267i2.setText(this.f64271x1.getExternalPort());
        this.Z.f81796d.setContentText(this.f64271x1.getInternalIp());
        this.Z.f81807o.setText(this.f64271x1.getInternalPort());
        this.Z.f81799g.setContentText(O2(this.f64271x1.getProtocol()));
        if (this.f64264b1.v() && this.f64271x1.getExternalIp() != null) {
            this.f64269v2 = this.f64271x1.getExternalIp();
            if (!this.f64264b1.w() || this.f64271x1.getExternalSubnet() == null || this.f64271x1.getExternalSubnet().isEmpty()) {
                this.Z.f81804l.setContentText(this.f64269v2);
                return;
            }
            this.f64270w2 = this.f64271x1.getExternalSubnet();
            TPTwoLineItemView tPTwoLineItemView = this.Z.f81804l;
            tPTwoLineItemView.setContentText(this.f64269v2 + com.tplink.tpm5.component.more.wan.b.K + this.f64270w2);
        }
    }

    private void R2() {
        this.X.put(EnumTMPPortForwardingServiceType.DNS, 53);
        this.X.put(EnumTMPPortForwardingServiceType.FTP, 21);
        this.X.put(EnumTMPPortForwardingServiceType.GOPHER, 70);
        this.X.put(EnumTMPPortForwardingServiceType.HTTP, 80);
        this.X.put(EnumTMPPortForwardingServiceType.NNTP, 119);
        this.X.put(EnumTMPPortForwardingServiceType.POP3, 110);
        this.X.put(EnumTMPPortForwardingServiceType.PPTP, 1723);
        this.X.put(EnumTMPPortForwardingServiceType.SMTP, 25);
        this.X.put(EnumTMPPortForwardingServiceType.SOCK, 1080);
        this.X.put(EnumTMPPortForwardingServiceType.TELNET, 23);
    }

    private void S2() {
        Map<EnumTMPPortForwardingServiceType, String> map = this.S;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType = EnumTMPPortForwardingServiceType.DNS;
        map.put(enumTMPPortForwardingServiceType, getString(R.string.port_service_type_dns));
        Map<EnumTMPPortForwardingServiceType, String> map2 = this.S;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType2 = EnumTMPPortForwardingServiceType.FTP;
        map2.put(enumTMPPortForwardingServiceType2, getString(R.string.port_service_type_ftp));
        Map<EnumTMPPortForwardingServiceType, String> map3 = this.S;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType3 = EnumTMPPortForwardingServiceType.GOPHER;
        map3.put(enumTMPPortForwardingServiceType3, getString(R.string.port_service_type_gopher));
        Map<EnumTMPPortForwardingServiceType, String> map4 = this.S;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType4 = EnumTMPPortForwardingServiceType.HTTP;
        map4.put(enumTMPPortForwardingServiceType4, getString(R.string.port_service_type_http));
        Map<EnumTMPPortForwardingServiceType, String> map5 = this.S;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType5 = EnumTMPPortForwardingServiceType.NNTP;
        map5.put(enumTMPPortForwardingServiceType5, getString(R.string.port_service_type_nntp));
        Map<EnumTMPPortForwardingServiceType, String> map6 = this.S;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType6 = EnumTMPPortForwardingServiceType.POP3;
        map6.put(enumTMPPortForwardingServiceType6, getString(R.string.port_service_type_pop));
        Map<EnumTMPPortForwardingServiceType, String> map7 = this.S;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType7 = EnumTMPPortForwardingServiceType.PPTP;
        map7.put(enumTMPPortForwardingServiceType7, getString(R.string.port_service_type_pptp));
        Map<EnumTMPPortForwardingServiceType, String> map8 = this.S;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType8 = EnumTMPPortForwardingServiceType.SMTP;
        map8.put(enumTMPPortForwardingServiceType8, getString(R.string.port_service_type_smtp));
        Map<EnumTMPPortForwardingServiceType, String> map9 = this.S;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType9 = EnumTMPPortForwardingServiceType.SOCK;
        map9.put(enumTMPPortForwardingServiceType9, getString(R.string.port_service_type_sock));
        Map<EnumTMPPortForwardingServiceType, String> map10 = this.S;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType10 = EnumTMPPortForwardingServiceType.TELNET;
        map10.put(enumTMPPortForwardingServiceType10, getString(R.string.port_service_type_telnet));
        this.S.put(EnumTMPPortForwardingServiceType.CUSTOM, getString(R.string.location_custom).toUpperCase());
        this.W.put(enumTMPPortForwardingServiceType, getString(R.string.port_protocol_tcp_and_udp));
        this.W.put(enumTMPPortForwardingServiceType2, getString(R.string.port_protocol_tcp));
        this.W.put(enumTMPPortForwardingServiceType3, getString(R.string.port_protocol_tcp));
        this.W.put(enumTMPPortForwardingServiceType4, getString(R.string.port_protocol_tcp));
        this.W.put(enumTMPPortForwardingServiceType5, getString(R.string.port_protocol_tcp));
        this.W.put(enumTMPPortForwardingServiceType6, getString(R.string.port_protocol_tcp));
        this.W.put(enumTMPPortForwardingServiceType7, getString(R.string.port_protocol_tcp_and_udp));
        this.W.put(enumTMPPortForwardingServiceType8, getString(R.string.port_protocol_tcp));
        this.W.put(enumTMPPortForwardingServiceType9, getString(R.string.port_protocol_tcp_and_udp));
        this.W.put(enumTMPPortForwardingServiceType10, getString(R.string.port_protocol_tcp));
        this.Q.put(getString(R.string.port_protocol_tcp_and_udp), EnumTMPPortForwardingProtocol.ALL);
        this.Q.put(getString(R.string.port_protocol_tcp), EnumTMPPortForwardingProtocol.TCP);
        this.Q.put(getString(R.string.port_protocol_udp), EnumTMPPortForwardingProtocol.UDP);
    }

    private void T2() {
        TPTextField tPTextField;
        l2(R.string.port_forwarding_edit_rule);
        if (this.f64264b1.v()) {
            this.Z.f81805m.setVisibility(8);
            this.Z.f81794b.setVisibility(0);
            tPTextField = this.Z.f81806n;
        } else {
            this.Z.f81805m.setVisibility(0);
            this.Z.f81794b.setVisibility(8);
            tPTextField = this.Z.f81805m;
        }
        this.f64267i2 = tPTextField;
        this.Z.f81795c.setOnClickListener(new p0(this));
        this.Z.f81801i.setOnClickListener(new q0(this));
        this.Z.f81796d.setOnClickListener(new r0(this));
        this.Z.f81804l.setOnClickListener(new s0(this));
        this.Z.f81798f.setOnClickListener(new t0(this));
        this.Z.f81799g.setOnClickListener(new c0(this));
        if (this.f64267i2.getEditText() != null) {
            this.f64267i2.getEditText().setImeOptions(6);
            this.f64267i2.getEditText().setImeActionLabel(getString(R.string.common_done), 6);
            this.f64267i2.getEditText().setOnEditorActionListener(new d0(this));
        }
    }

    /* access modifiers changed from: private */
    public boolean U2() {
        String text = this.Z.f81803k.getText();
        String text2 = this.f64267i2.getText();
        String charSequence = this.Z.f81796d.getContent().getText().toString();
        String text3 = this.Z.f81807o.getText();
        EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol = this.Q.get(this.Z.f81799g.getContent().getText().toString());
        if (((text.isEmpty() || text.length() > 32 || text2.isEmpty() || !vd.b.j(charSequence) || text.equals(this.f64271x1.getServiceName())) && text2.equals(String.valueOf(this.f64271x1.getExternalPort())) && charSequence.equals(this.f64271x1.getInternalIp()) && text3.equals(String.valueOf(this.f64271x1.getInternalPort())) && enumTMPPortForwardingProtocol == this.f64271x1.getProtocol() && this.f64268v1 == this.f64271x1.getServiceType() && V2() && X2()) || TextUtils.isEmpty(text) || TextUtils.isEmpty(charSequence) || TextUtils.isEmpty(text3) || TextUtils.isEmpty(text2)) {
            return false;
        }
        if (text2.isEmpty() || !Y2(text2)) {
            return text3.isEmpty() || !Y2(text3);
        }
        return false;
    }

    private boolean V2() {
        return this.f64269v2 == null || !this.f64264b1.v() || this.f64269v2.equals(this.f64271x1.getExternalIp());
    }

    private boolean W2(@NonNull String str) {
        return !str.matches("^[1-9]+[0-9]*");
    }

    private boolean X2() {
        return this.f64270w2 == null || !this.f64264b1.w() || this.f64270w2.equals(this.f64271x1.getExternalSubnet());
    }

    /* access modifiers changed from: private */
    public boolean Y2(@NonNull String str) {
        try {
            if (str.contains("-")) {
                String[] split = str.split("-", 2);
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                if (W2(split[0]) || W2(split[1]) || parseInt >= parseInt2 || parseInt < 1 || parseInt > 65535 || parseInt2 > 65535) {
                    return true;
                }
            } else {
                int parseInt3 = Integer.parseInt(str);
                if (W2(str) || parseInt3 < 1 || parseInt3 > 65535) {
                    return true;
                }
            }
            return false;
        } catch (NumberFormatException unused) {
        }
    }

    private boolean Z2() {
        String trim = this.f64267i2.getText().trim();
        String trim2 = this.Z.f81807o.getText().trim();
        if (Y2(trim2) || Y2(trim)) {
            return true;
        }
        if (trim2.contains("-") && !trim.contains("-")) {
            return true;
        }
        if (!trim2.contains("-") || !trim.contains("-")) {
            return false;
        }
        String[] split = trim.split("-", 2);
        String[] split2 = trim2.split("-", 2);
        return Integer.parseInt(split2[1]) - Integer.parseInt(split2[0]) != Integer.parseInt(split[1]) - Integer.parseInt(split[0]);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(View view) {
        if (this.f64272x2 == null) {
            this.f64272x2 = new sb.c();
        }
        if (!this.f64272x2.b(sb.d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingEditActivity", "lambda$initView$0", new Object[]{view}))) {
            x3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(View view) {
        if (this.f64272x2 == null) {
            this.f64272x2 = new sb.c();
        }
        if (!this.f64272x2.b(sb.d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingEditActivity", "lambda$initView$1", new Object[]{view}))) {
            D3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(View view) {
        if (this.f64272x2 == null) {
            this.f64272x2 = new sb.c();
        }
        if (!this.f64272x2.b(sb.d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingEditActivity", "lambda$initView$2", new Object[]{view}))) {
            w3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(View view) {
        if (this.f64272x2 == null) {
            this.f64272x2 = new sb.c();
        }
        if (!this.f64272x2.b(sb.d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingEditActivity", "lambda$initView$3", new Object[]{view}))) {
            y3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(View view) {
        if (this.f64272x2 == null) {
            this.f64272x2 = new sb.c();
        }
        if (!this.f64272x2.b(sb.d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingEditActivity", "lambda$initView$4", new Object[]{view}))) {
            A3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(View view) {
        if (this.f64272x2 == null) {
            this.f64272x2 = new sb.c();
        }
        if (!this.f64272x2.b(sb.d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingEditActivity", "lambda$initView$5", new Object[]{view}))) {
            C3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean g3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(this);
        this.f64267i2.getEditText().clearFocus();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(DialogInterface dialogInterface, int i10) {
        this.f64264b1.O(this.f64265b2, N2());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(DialogInterface dialogInterface, int i10) {
        K1(AddressReservationActivity.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(boolean z10, boolean z11, String str, String str2) {
        this.V1 = z11;
        if (z11) {
            this.f64273y1 = z10;
            this.Z.f81796d.setContentText(str);
            this.f64265b2 = str2;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k3(DialogInterface dialogInterface, int i10) {
        Intent intent = new Intent();
        intent.putExtra("delete_item", this.f64271x1);
        setResult(-3, intent);
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(String str, String str2) {
        String str3;
        TPTwoLineItemView tPTwoLineItemView;
        this.f64269v2 = str;
        this.f64270w2 = str2;
        if (this.f64264b1.w() && !this.f64270w2.isEmpty()) {
            tPTwoLineItemView = this.Z.f81804l;
            str3 = this.f64269v2 + com.tplink.tpm5.component.more.wan.b.K + this.f64270w2;
        } else if (!this.f64269v2.isEmpty() || !this.f64270w2.isEmpty()) {
            tPTwoLineItemView = this.Z.f81804l;
            str3 = this.f64269v2;
        } else {
            this.Z.f81804l.setContentText((int) R.string.common_optional);
            return;
        }
        tPTwoLineItemView.setContentText(str3);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void m3(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (E4 == null) {
            E4 = new sb.c();
        }
        if (!E4.b(sb.d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingEditActivity", "lambda$showMultiplePortsFragment$11", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void n3(TPModalBottomSheet tPModalBottomSheet, View view) {
        lr a10 = lr.a(view);
        a10.f83587c.setOnClickListener(new l0(tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f83591g);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o3(String str) {
        this.Z.f81799g.setContentText(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(TPModalBottomSheet tPModalBottomSheet, View view) {
        mr a10 = mr.a(view);
        g gVar = new g(this, this.Q.get(this.Z.f81799g.getContent().getText().toString()));
        gVar.i(new h0(this));
        gVar.setHasStableIds(true);
        a10.f83799b.setAdapter(gVar);
        a10.f83799b.setItemAnimator((RecyclerView.ItemAnimator) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType) {
        this.f64268v1 = enumTMPPortForwardingServiceType;
        if (enumTMPPortForwardingServiceType != EnumTMPPortForwardingServiceType.CUSTOM) {
            TPTextField tPTextField = this.Z.f81803k;
            String str = this.S.get(enumTMPPortForwardingServiceType);
            Objects.requireNonNull(str);
            tPTextField.setText(str);
            EditText editText = this.Z.f81803k.getEditText();
            Objects.requireNonNull(editText);
            editText.setSelection(this.Z.f81803k.getText().length());
            this.f64267i2.setText(String.valueOf(this.X.get(this.f64268v1)));
            EditText editText2 = this.f64267i2.getEditText();
            Objects.requireNonNull(editText2);
            editText2.setSelection(this.f64267i2.getText().length());
            this.Z.f81807o.setText(String.valueOf(this.X.get(this.f64268v1)));
            EditText editText3 = this.Z.f81807o.getEditText();
            Objects.requireNonNull(editText3);
            editText3.setSelection(this.Z.f81807o.getText().length());
            this.Z.f81799g.getContent().setText(this.W.get(this.f64268v1));
        }
        this.Z.f81801i.getContent().setText(this.S.get(this.f64268v1));
    }

    private void r3() {
        if (Z2()) {
            this.Z.f81807o.setError((CharSequence) getString(R.string.port_forwarding_invalid));
            M2(false);
            return;
        }
        this.f64264b1.N(this.f64265b2, N2());
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59228v0, a.c.S2);
    }

    private void s3() {
        this.f64271x1.setServiceType(this.f64268v1);
        this.f64271x1.setServiceName(this.Z.f81803k.getText());
        this.f64271x1.setExternalPort(this.f64267i2.getText());
        this.f64271x1.setInternalIp(this.Z.f81796d.getContent().getText().toString());
        this.f64271x1.setInternalPort(this.Z.f81807o.getText());
        this.f64271x1.setProtocol(this.Q.get(this.Z.f81799g.getContent().getText().toString()));
    }

    private void t3() {
        TextWatcher P2 = P2();
        this.Z.f81803k.addTextChangedListener(P2);
        this.Z.f81796d.getContent().addTextChangedListener(P2);
        this.Z.f81807o.addTextChangedListener(P2);
        this.Z.f81804l.getContent().addTextChangedListener(P2);
        this.f64267i2.addTextChangedListener(P2);
        this.Z.f81799g.getContent().addTextChangedListener(P2);
        this.Z.f81803k.addTextChangedListener(new a());
        this.Z.f81807o.addTextChangedListener(new b());
        this.f64267i2.addTextChangedListener(new c());
    }

    private void u3() {
        new x2.b(this).m(R.string.port_forwarding_auto_create_address_reservation_conflict_tip).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_add, new f0(this)).O();
    }

    private void v3() {
        new x2.b(this).m(R.string.port_forwarding_auto_create_address_reservation_fail_tip).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_reserve, new k0(this)).O();
    }

    private void w3() {
        PortForwardingSelectInternalIpFragment K3 = PortForwardingSelectInternalIpFragment.K3(this.f64273y1, this.V1, this.Z.f81796d.getContent().getText().toString(), this.f64265b2);
        K3.L3(new e0(this));
        K3.show(B0(), PortForwardingSelectInternalIpFragment.class.getName());
    }

    private void x3() {
        new x2.b(this).m(R.string.port_forwarding_port_rule_delete).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_delete, new b0(this)).O();
    }

    private void y3() {
        PortForwardingExternalIpFragment P3 = PortForwardingExternalIpFragment.P3(this.f64269v2, this.f64270w2);
        P3.S3(new m0(this));
        P3.show(B0(), O2);
    }

    private void z3(int i10) {
        nk.b.D(getString(i10), this.Z.getRoot());
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.K;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: L2 */
    public f5 t1(@Nullable Bundle bundle) {
        f5 c10 = f5.c(getLayoutInflater());
        this.Z = c10;
        return c10;
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        MenuItem menuItem = this.Y;
        return menuItem != null && menuItem.isEnabled();
    }

    /* access modifiers changed from: protected */
    public void e2(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.f64264b1 = (q) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(q.class);
        this.f64266i1 = (wh.a) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(wh.a.class);
        E3();
        PortForwardingBean portForwardingBean = (PortForwardingBean) getIntent().getSerializableExtra("port_item");
        this.f64271x1 = portForwardingBean;
        if (portForwardingBean != null) {
            this.f64269v2 = portForwardingBean.getExternalIp();
            this.f64270w2 = this.f64271x1.getExternalSubnet();
        }
        S2();
        R2();
        T2();
        Q2();
        t3();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_done, menu);
        this.Y = menu.findItem(R.id.common_done);
        M2(U2());
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_done) {
            return super.onOptionsItemSelected(menuItem);
        }
        com.tplink.libtputility.platform.a.m(this);
        r3();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        f5 c10 = f5.c(getLayoutInflater());
        this.Z = c10;
        setContentView((View) c10.getRoot());
        S2();
        R2();
    }
}
