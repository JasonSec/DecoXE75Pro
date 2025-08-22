package com.tplink.tpm5.component.more.portforwarding.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.ipreservation.view.AddressReservationActivity;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.EnumTMPPortForwardingProtocol;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.EnumTMPPortForwardingServiceType;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.PortForwardingBean;
import gk.hr;
import gk.lr;
import gk.mr;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import wh.q;

public class PortForwardingAddFragment extends BaseMvvmModalSheet<hr> {
    private static final String G5 = "FragmentPortForwardingExternalIp";
    private static final int G6 = 32;
    public static final String M5 = "FragmentPortForwardingProtocol";
    private static final String P7 = "%d-%d";
    private static final String S4 = "FragmentPortForwardingMultiplePortHelp";
    private static sb.c S7;
    private TPTopBar E3;
    private String E4;
    private String M3;
    private sb.c M4;
    private boolean O2 = true;
    private final Map<String, EnumTMPPortForwardingProtocol> V1 = new LinkedHashMap();
    private String V2 = null;

    /* renamed from: b2  reason: collision with root package name */
    private final Map<EnumTMPPortForwardingServiceType, String> f64246b2 = new LinkedHashMap();

    /* renamed from: i2  reason: collision with root package name */
    private final Map<EnumTMPPortForwardingServiceType, String> f64247i2 = new LinkedHashMap();

    /* renamed from: v2  reason: collision with root package name */
    private final Map<EnumTMPPortForwardingServiceType, Integer> f64248v2 = new EnumMap(EnumTMPPortForwardingServiceType.class);
    /* access modifiers changed from: private */

    /* renamed from: w2  reason: collision with root package name */
    public hr f64249w2;
    /* access modifiers changed from: private */

    /* renamed from: w3  reason: collision with root package name */
    public TPTextField f64250w3;
    /* access modifiers changed from: private */

    /* renamed from: x2  reason: collision with root package name */
    public q f64251x2 = null;

    /* renamed from: y2  reason: collision with root package name */
    private EnumTMPPortForwardingServiceType f64252y2 = EnumTMPPortForwardingServiceType.CUSTOM;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.length() > 32) {
                tPTextField = PortForwardingAddFragment.this.f64249w2.f82517i;
                str = PortForwardingAddFragment.this.getString(R.string.port_forwarding_valid_service_name);
            } else {
                tPTextField = PortForwardingAddFragment.this.f64249w2.f82517i;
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
            String text = PortForwardingAddFragment.this.f64249w2.f82521m.getText();
            if (TextUtils.isEmpty(text) || !PortForwardingAddFragment.this.Y3(text)) {
                tPTextField = PortForwardingAddFragment.this.f64249w2.f82521m;
                str = null;
            } else {
                tPTextField = PortForwardingAddFragment.this.f64249w2.f82521m;
                str = String.format(Locale.getDefault(), PortForwardingAddFragment.P7, new Object[]{1, 65535});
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
            String text = PortForwardingAddFragment.this.f64250w3.getText();
            if (TextUtils.isEmpty(text) || !PortForwardingAddFragment.this.Y3(text)) {
                PortForwardingAddFragment.this.f64250w3.setError((CharSequence) null);
            } else {
                PortForwardingAddFragment.this.f64250w3.setError((CharSequence) String.format(Locale.getDefault(), PortForwardingAddFragment.P7, new Object[]{1, 65535}));
            }
            PortForwardingAddFragment.this.f64249w2.f82521m.setError((CharSequence) null);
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
            String text = PortForwardingAddFragment.this.f64249w2.f82517i.getText();
            String text2 = PortForwardingAddFragment.this.f64250w3.getText();
            String charSequence = PortForwardingAddFragment.this.f64249w2.f82511c.getContent().getText().toString();
            if (PortForwardingAddFragment.this.f64251x2.w()) {
                if (text.isEmpty() || text.length() > 32 || text2.isEmpty() || !vd.b.j(charSequence)) {
                    PortForwardingAddFragment.this.h2(Boolean.FALSE);
                    return;
                }
            } else if ((text.isEmpty() || text.length() > 32 || text2.isEmpty() || !vd.b.j(charSequence)) && !PortForwardingAddFragment.this.f64251x2.v()) {
                PortForwardingAddFragment.this.h2(Boolean.FALSE);
                return;
            }
            PortForwardingAddFragment.this.S3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void A4() {
        PortForwardingServiceFragment x32 = PortForwardingServiceFragment.x3(this.f64252y2);
        x32.y3(new i(this));
        x32.show(getChildFragmentManager(), PortForwardingServiceFragment.class.getName());
    }

    private void B4() {
        this.f64251x2.u().j(getViewLifecycleOwner(), new u(this));
    }

    private void Q3() {
        if (Z3()) {
            this.f64249w2.f82521m.setError((CharSequence) getString(R.string.port_forwarding_invalid));
            h2(Boolean.FALSE);
            return;
        }
        this.f64251x2.r(this.V2, q4());
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59228v0, a.c.S2);
    }

    /* access modifiers changed from: private */
    public void S3() {
        h2((TextUtils.isEmpty(this.f64249w2.f82517i.getText()) || TextUtils.isEmpty(this.f64249w2.f82511c.getContent().getText()) || TextUtils.isEmpty(this.f64250w3.getText()) || (!this.f64250w3.getText().isEmpty() && Y3(this.f64250w3.getText())) || ((!this.f64249w2.f82521m.getText().isEmpty() && Y3(this.f64249w2.f82521m.getText())) || !vd.b.j(this.f64249w2.f82511c.getContent().getText().toString()))) ? Boolean.FALSE : Boolean.TRUE);
    }

    @NonNull
    private TextWatcher T3() {
        return new d();
    }

    private void U3() {
        this.f64248v2.put(EnumTMPPortForwardingServiceType.DNS, 53);
        this.f64248v2.put(EnumTMPPortForwardingServiceType.FTP, 21);
        this.f64248v2.put(EnumTMPPortForwardingServiceType.GOPHER, 70);
        this.f64248v2.put(EnumTMPPortForwardingServiceType.HTTP, 80);
        this.f64248v2.put(EnumTMPPortForwardingServiceType.NNTP, 119);
        this.f64248v2.put(EnumTMPPortForwardingServiceType.POP3, 110);
        this.f64248v2.put(EnumTMPPortForwardingServiceType.PPTP, 1723);
        this.f64248v2.put(EnumTMPPortForwardingServiceType.SMTP, 25);
        this.f64248v2.put(EnumTMPPortForwardingServiceType.SOCK, 1080);
        this.f64248v2.put(EnumTMPPortForwardingServiceType.TELNET, 23);
    }

    private void V3() {
        Map<EnumTMPPortForwardingServiceType, String> map = this.f64246b2;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType = EnumTMPPortForwardingServiceType.DNS;
        map.put(enumTMPPortForwardingServiceType, getString(R.string.port_service_type_dns));
        Map<EnumTMPPortForwardingServiceType, String> map2 = this.f64246b2;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType2 = EnumTMPPortForwardingServiceType.FTP;
        map2.put(enumTMPPortForwardingServiceType2, getString(R.string.port_service_type_ftp));
        Map<EnumTMPPortForwardingServiceType, String> map3 = this.f64246b2;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType3 = EnumTMPPortForwardingServiceType.GOPHER;
        map3.put(enumTMPPortForwardingServiceType3, getString(R.string.port_service_type_gopher));
        Map<EnumTMPPortForwardingServiceType, String> map4 = this.f64246b2;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType4 = EnumTMPPortForwardingServiceType.HTTP;
        map4.put(enumTMPPortForwardingServiceType4, getString(R.string.port_service_type_http));
        Map<EnumTMPPortForwardingServiceType, String> map5 = this.f64246b2;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType5 = EnumTMPPortForwardingServiceType.NNTP;
        map5.put(enumTMPPortForwardingServiceType5, getString(R.string.port_service_type_nntp));
        Map<EnumTMPPortForwardingServiceType, String> map6 = this.f64246b2;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType6 = EnumTMPPortForwardingServiceType.POP3;
        map6.put(enumTMPPortForwardingServiceType6, getString(R.string.port_service_type_pop));
        Map<EnumTMPPortForwardingServiceType, String> map7 = this.f64246b2;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType7 = EnumTMPPortForwardingServiceType.PPTP;
        map7.put(enumTMPPortForwardingServiceType7, getString(R.string.port_service_type_pptp));
        Map<EnumTMPPortForwardingServiceType, String> map8 = this.f64246b2;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType8 = EnumTMPPortForwardingServiceType.SMTP;
        map8.put(enumTMPPortForwardingServiceType8, getString(R.string.port_service_type_smtp));
        Map<EnumTMPPortForwardingServiceType, String> map9 = this.f64246b2;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType9 = EnumTMPPortForwardingServiceType.SOCK;
        map9.put(enumTMPPortForwardingServiceType9, getString(R.string.port_service_type_sock));
        Map<EnumTMPPortForwardingServiceType, String> map10 = this.f64246b2;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType10 = EnumTMPPortForwardingServiceType.TELNET;
        map10.put(enumTMPPortForwardingServiceType10, getString(R.string.port_service_type_telnet));
        this.f64246b2.put(EnumTMPPortForwardingServiceType.CUSTOM, getString(R.string.location_custom).toUpperCase());
        this.f64247i2.put(enumTMPPortForwardingServiceType, getString(R.string.port_protocol_tcp_and_udp));
        this.f64247i2.put(enumTMPPortForwardingServiceType2, getString(R.string.port_protocol_tcp));
        this.f64247i2.put(enumTMPPortForwardingServiceType3, getString(R.string.port_protocol_tcp));
        this.f64247i2.put(enumTMPPortForwardingServiceType4, getString(R.string.port_protocol_tcp));
        this.f64247i2.put(enumTMPPortForwardingServiceType5, getString(R.string.port_protocol_tcp));
        this.f64247i2.put(enumTMPPortForwardingServiceType6, getString(R.string.port_protocol_tcp));
        this.f64247i2.put(enumTMPPortForwardingServiceType7, getString(R.string.port_protocol_tcp_and_udp));
        this.f64247i2.put(enumTMPPortForwardingServiceType8, getString(R.string.port_protocol_tcp));
        this.f64247i2.put(enumTMPPortForwardingServiceType9, getString(R.string.port_protocol_tcp_and_udp));
        this.f64247i2.put(enumTMPPortForwardingServiceType10, getString(R.string.port_protocol_tcp));
        this.V1.put(getString(R.string.port_protocol_tcp_and_udp), EnumTMPPortForwardingProtocol.ALL);
        this.V1.put(getString(R.string.port_protocol_tcp), EnumTMPPortForwardingProtocol.TCP);
        this.V1.put(getString(R.string.port_protocol_udp), EnumTMPPortForwardingProtocol.UDP);
    }

    private void W3() {
        TPTextField tPTextField;
        if (this.f64251x2.v()) {
            this.f64249w2.f82519k.setVisibility(8);
            this.f64249w2.f82510b.setVisibility(0);
            tPTextField = this.f64249w2.f82520l;
        } else {
            this.f64249w2.f82519k.setVisibility(0);
            this.f64249w2.f82510b.setVisibility(8);
            tPTextField = this.f64249w2.f82519k;
        }
        this.f64250w3 = tPTextField;
        this.f64249w2.f82515g.setOnClickListener(new k(this));
        this.f64249w2.f82511c.setOnClickListener(new l(this));
        this.f64249w2.f82518j.setOnClickListener(new m(this));
        this.f64249w2.f82513e.setOnClickListener(new n(this));
        this.f64249w2.f82514f.setOnClickListener(new o(this));
        if (this.f64250w3.getEditText() != null) {
            this.f64250w3.getEditText().setImeOptions(6);
            this.f64250w3.getEditText().setImeActionLabel(getString(R.string.common_save), 6);
            this.f64250w3.getEditText().setOnEditorActionListener(new p(this));
        }
        g.g(this.f64249w2.f82513e).g();
    }

    private boolean X3(@NonNull String str) {
        return !str.matches("^[1-9]+[0-9]*");
    }

    /* access modifiers changed from: private */
    public boolean Y3(@NonNull String str) {
        try {
            if (str.contains("-")) {
                String[] split = str.split("-", 2);
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                if (X3(split[0]) || X3(split[1]) || parseInt >= parseInt2 || parseInt < 1 || parseInt > 65535 || parseInt2 > 65535) {
                    return true;
                }
            } else {
                int parseInt3 = Integer.parseInt(str);
                if (X3(str) || parseInt3 < 1 || parseInt3 > 65535) {
                    return true;
                }
            }
            return false;
        } catch (NumberFormatException unused) {
        }
    }

    private boolean Z3() {
        String trim = this.f64250w3.getText().trim();
        String trim2 = this.f64249w2.f82521m.getText().trim();
        if (Y3(trim2) || Y3(trim)) {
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
    public /* synthetic */ void a4(TPModalBottomSheet tPModalBottomSheet) {
        com.tplink.libtputility.platform.a.m(requireActivity());
        Q3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(View view) {
        if (this.M4 == null) {
            this.M4 = new sb.c();
        }
        if (!this.M4.b(sb.d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingAddFragment", "lambda$initView$1", new Object[]{view}))) {
            A4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(View view) {
        if (this.M4 == null) {
            this.M4 = new sb.c();
        }
        if (!this.M4.b(sb.d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingAddFragment", "lambda$initView$2", new Object[]{view}))) {
            u4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(View view) {
        if (this.M4 == null) {
            this.M4 = new sb.c();
        }
        if (!this.M4.b(sb.d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingAddFragment", "lambda$initView$3", new Object[]{view}))) {
            v4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4(View view) {
        if (this.M4 == null) {
            this.M4 = new sb.c();
        }
        if (!this.M4.b(sb.d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingAddFragment", "lambda$initView$4", new Object[]{view}))) {
            x4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(View view) {
        if (this.M4 == null) {
            this.M4 = new sb.c();
        }
        if (!this.M4.b(sb.d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingAddFragment", "lambda$initView$5", new Object[]{view}))) {
            z4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean g4(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(requireActivity());
        this.f64250w3.getEditText().clearFocus();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4(DialogInterface dialogInterface, int i10) {
        this.f64251x2.s(this.V2, q4());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4(DialogInterface dialogInterface, int i10) {
        startActivity(new Intent(getActivity(), AddressReservationActivity.class));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(boolean z10, boolean z11, String str, String str2) {
        if (z11) {
            this.O2 = z10;
            this.f64249w2.f82511c.setContentText(str);
            this.V2 = str2;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4(String str, String str2) {
        String str3;
        TPTwoLineItemView tPTwoLineItemView;
        this.M3 = str;
        this.E4 = str2;
        if (this.f64251x2.w() && !TextUtils.isEmpty(this.E4)) {
            tPTwoLineItemView = this.f64249w2.f82518j;
            str3 = this.M3 + com.tplink.tpm5.component.more.wan.b.K + this.E4;
        } else if (!TextUtils.isEmpty(this.M3) || !TextUtils.isEmpty(this.E4)) {
            tPTwoLineItemView = this.f64249w2.f82518j;
            str3 = this.M3;
        } else {
            this.f64249w2.f82518j.setContentText((int) R.string.common_optional);
            return;
        }
        tPTwoLineItemView.setContentText(str3);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void l4(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (S7 == null) {
            S7 = new sb.c();
        }
        if (!S7.b(sb.d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingAddFragment", "lambda$showMultiplePortsFragment$13", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void m4(TPModalBottomSheet tPModalBottomSheet, View view) {
        lr a10 = lr.a(view);
        a10.f83587c.setOnClickListener(new w(tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f83591g);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n4(TPModalBottomSheet tPModalBottomSheet, View view) {
        mr a10 = mr.a(view);
        vh.g gVar = new vh.g(requireContext(), this.V1.get(this.f64249w2.f82514f.getContent().getText().toString()));
        gVar.i(new v(this));
        gVar.setHasStableIds(true);
        a10.f83799b.setAdapter(gVar);
        a10.f83799b.setItemAnimator((RecyclerView.ItemAnimator) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o4(String str) {
        this.f64249w2.f82514f.setContentText(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p4(EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType) {
        this.f64252y2 = enumTMPPortForwardingServiceType;
        if (enumTMPPortForwardingServiceType != EnumTMPPortForwardingServiceType.CUSTOM) {
            TPTextField tPTextField = this.f64249w2.f82517i;
            String str = this.f64246b2.get(enumTMPPortForwardingServiceType);
            Objects.requireNonNull(str);
            tPTextField.setText(str);
            EditText editText = this.f64249w2.f82517i.getEditText();
            Objects.requireNonNull(editText);
            editText.setSelection(this.f64249w2.f82517i.getText().length());
            this.f64250w3.setText(String.valueOf(this.f64248v2.get(this.f64252y2)));
            EditText editText2 = this.f64250w3.getEditText();
            Objects.requireNonNull(editText2);
            editText2.setSelection(this.f64250w3.getText().length());
            this.f64249w2.f82521m.setText(String.valueOf(this.f64248v2.get(this.f64252y2)));
            EditText editText3 = this.f64249w2.f82521m.getEditText();
            Objects.requireNonNull(editText3);
            editText3.setSelection(this.f64249w2.f82521m.getText().length());
            this.f64249w2.f82514f.setContentText(this.f64247i2.get(this.f64252y2));
        }
        this.f64249w2.f82515g.setContentText(this.f64246b2.get(this.f64252y2));
    }

    @NonNull
    private PortForwardingBean q4() {
        String str;
        PortForwardingBean portForwardingBean = new PortForwardingBean();
        portForwardingBean.setServiceType(this.f64252y2);
        portForwardingBean.setServiceName(this.f64249w2.f82517i.getText());
        portForwardingBean.setExternalPort(this.f64250w3.getText());
        portForwardingBean.setInternalIp(this.f64249w2.f82511c.getContent().getText().toString());
        portForwardingBean.setInternalPort(this.f64249w2.f82521m.getText());
        portForwardingBean.setProtocol(this.V1.get(this.f64249w2.f82514f.getContent().getText().toString()));
        if (this.f64251x2.v() && (str = this.M3) != null) {
            portForwardingBean.setExternalIp(str);
        }
        if (this.f64251x2.w() && this.M3 != null) {
            portForwardingBean.setExternalSubnet(this.E4);
        }
        return portForwardingBean;
    }

    private void r4() {
        TextWatcher T3 = T3();
        this.f64249w2.f82517i.addTextChangedListener(T3);
        this.f64249w2.f82511c.getContent().addTextChangedListener(T3);
        this.f64249w2.f82521m.addTextChangedListener(T3);
        this.f64249w2.f82518j.getContent().addTextChangedListener(T3);
        this.f64250w3.addTextChangedListener(T3);
        this.f64249w2.f82517i.addTextChangedListener(new a());
        this.f64249w2.f82521m.addTextChangedListener(new b());
        this.f64250w3.addTextChangedListener(new c());
    }

    private void s4() {
        new x2.b(requireContext()).m(R.string.port_forwarding_auto_create_address_reservation_conflict_tip).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_add, new r(this)).O();
    }

    private void t4() {
        new x2.b(requireContext()).m(R.string.port_forwarding_auto_create_address_reservation_fail_tip).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_reserve, new t(this)).O();
    }

    private void u4() {
        PortForwardingSelectInternalIpFragment K3 = PortForwardingSelectInternalIpFragment.K3(this.O2, true, this.f64249w2.f82511c.getContent().getText().toString(), this.V2);
        K3.L3(new q(this));
        K3.show(getChildFragmentManager(), PortForwardingSelectInternalIpFragment.class.getName());
    }

    private void v4() {
        PortForwardingExternalIpFragment P3 = PortForwardingExternalIpFragment.P3(this.M3, this.E4);
        P3.S3(new y(this));
        P3.show(getChildFragmentManager(), G5);
    }

    private void w4(int i10) {
        nk.b.B(getDialog(), getString(i10), W0() != null ? W0().getMeasuredHeight() : 0);
    }

    private void x4() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_ad_svg_help_highlight_clickable).K(true).z(false).m(R.drawable.mp_svg_cross_circle).j(R.string.talkback_close).f(R.layout.sheet_port_forwarding_multiple_ports_help).g(new j()).L(getChildFragmentManager(), S4);
    }

    /* access modifiers changed from: private */
    public void y4(Integer num) {
        int i10;
        if (num == null) {
            this.E3.setEndOptionLoadingIndicatorVisible(true);
            return;
        }
        this.E3.setEndOptionLoadingIndicatorVisible(false);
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
                                t4();
                                return;
                            case s.a.f56556l0:
                                s4();
                                return;
                            case -2401:
                                i10 = R.string.address_detail_ip_address_occupied_tip;
                                break;
                        }
                    } else {
                        dismiss();
                        return;
                    }
                }
            }
            this.f64250w3.setError((CharSequence) getString(R.string.port_external_port_occupied_tip));
            w4(R.string.common_save_failed);
            return;
        }
        i10 = R.string.port_conflict_with_vpn_tip;
        w4(i10);
    }

    private void z4() {
        new TPModalBottomSheet.Builder().A(R.drawable.mp_svg_nav_arrow_start).x(R.string.talkback_back).G(R.string.port_protocol).f(R.layout.sheet_port_forwarding_protocol).g(new x(this)).L(getChildFragmentManager(), M5);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        C2(Integer.valueOf(R.string.port_forwarding_add_rule_title));
        o2(Integer.valueOf(R.string.common_save));
        h2(Boolean.FALSE);
        S1(Integer.valueOf(R.layout.sheet_port_forwarding_add));
        V1(new s(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: R3 */
    public hr G2(@NonNull View view, @Nullable Bundle bundle) {
        this.f64249w2 = hr.a(view);
        this.E3 = (TPTopBar) view.getRootView().findViewById(R.id.bottom_sheet_topbar);
        return this.f64249w2;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f64251x2 = (q) new w0((a1) this, (w0.b) new i((Fragment) this)).a(q.class);
        B4();
        V3();
        U3();
        W3();
        r4();
    }
}
