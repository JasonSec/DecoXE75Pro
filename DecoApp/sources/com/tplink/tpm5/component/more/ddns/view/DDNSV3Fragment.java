package com.tplink.tpm5.component.more.ddns.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.account.feedback.view.CommonWebActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSInfoBean;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean;
import com.tplink.tpm5.component.more.ddns.viewmodel.v;
import com.tplink.tpm5.component.network.device.view.DeviceDetailActivity;
import gk.e9;
import gk.ej;
import gk.fj;
import gk.gj;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class DDNSV3Fragment extends BaseFragment<e9> {

    /* renamed from: v  reason: collision with root package name */
    public static final String f62422v = "SELECT_MODE";

    /* renamed from: w  reason: collision with root package name */
    public static final String f62423w = "SELECT_INTERVAL_POSITION";

    /* renamed from: x  reason: collision with root package name */
    public static final String f62424x = "SELECT_TYPE";

    /* renamed from: y  reason: collision with root package name */
    public static final String f62425y = "SERVICE_PROVIDER";

    /* renamed from: z  reason: collision with root package name */
    public static final String f62426z = "UPDATE_INTERVAL";

    /* renamed from: l  reason: collision with root package name */
    private MenuItem f62427l = null;

    /* renamed from: m  reason: collision with root package name */
    private boolean f62428m = false;

    /* renamed from: n  reason: collision with root package name */
    private boolean f62429n = false;

    /* renamed from: o  reason: collision with root package name */
    private boolean f62430o = false;

    /* renamed from: p  reason: collision with root package name */
    private Integer f62431p = -1;

    /* renamed from: q  reason: collision with root package name */
    private v f62432q = null;

    /* renamed from: r  reason: collision with root package name */
    private ej f62433r;

    /* renamed from: s  reason: collision with root package name */
    private gj f62434s;

    /* renamed from: t  reason: collision with root package name */
    private fj f62435t;

    /* renamed from: u  reason: collision with root package name */
    private sb.c f62436u;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 0 && !editable.toString().matches("^[0-9a-zA-Z][0-9a-zA-Z-]*$")) {
                tPTextField = ((e9) DDNSV3Fragment.this.f21616j).f81598v;
                str = DDNSV3Fragment.this.getString(R.string.ddns_domain_name_invalid_error);
            } else if (editable.length() > ((e9) DDNSV3Fragment.this.f21616j).f81598v.getCounterMaxLength()) {
                tPTextField = ((e9) DDNSV3Fragment.this.f21616j).f81598v;
                str = DDNSV3Fragment.this.getString(R.string.common_input_length_limit, 1, Integer.valueOf(((e9) DDNSV3Fragment.this.f21616j).f81598v.getCounterMaxLength()));
            } else {
                tPTextField = ((e9) DDNSV3Fragment.this.f21616j).f81598v;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            DDNSV3Fragment.this.a2();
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
            if (editable.length() <= ((e9) DDNSV3Fragment.this.f21616j).f81596t.getCounterMaxLength()) {
                tPTextField = ((e9) DDNSV3Fragment.this.f21616j).f81596t;
                str = null;
            } else {
                tPTextField = ((e9) DDNSV3Fragment.this.f21616j).f81596t;
                str = DDNSV3Fragment.this.getString(R.string.m6_add_iot_space_name_exceed_max_length);
            }
            tPTextField.setError((CharSequence) str);
            DDNSV3Fragment.this.a2();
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
            TPTextField tPTextField;
            String str;
            if (editable.length() <= ((e9) DDNSV3Fragment.this.f21616j).f81591o.getCounterMaxLength()) {
                tPTextField = ((e9) DDNSV3Fragment.this.f21616j).f81591o;
                str = null;
            } else {
                tPTextField = ((e9) DDNSV3Fragment.this.f21616j).f81591o;
                str = DDNSV3Fragment.this.getString(R.string.m6_add_iot_space_name_exceed_max_length);
            }
            tPTextField.setError((CharSequence) str);
            DDNSV3Fragment.this.a2();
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
            TPTextField tPTextField;
            String str;
            if (editable.length() > ((e9) DDNSV3Fragment.this.f21616j).f81580d.getCounterMaxLength()) {
                tPTextField = ((e9) DDNSV3Fragment.this.f21616j).f81580d;
                str = DDNSV3Fragment.this.getString(R.string.m6_add_iot_space_name_exceed_max_length);
            } else {
                tPTextField = ((e9) DDNSV3Fragment.this.f21616j).f81580d;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            DDNSV3Fragment.this.a2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11 || !this.f62432q.z()) {
            J2(z10);
            a2();
            return;
        }
        e1(((e9) this.f21616j).getRoot());
        ((e9) this.f21616j).f81585i.setActionChecked(!z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11 || !this.f62432q.z()) {
            a2();
            return;
        }
        e1(((e9) this.f21616j).getRoot());
        ((e9) this.f21616j).f81600x.setActionChecked(!z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2() {
        ((e9) this.f21616j).f81585i.getContent().setVisibility(8);
        requireActivity().finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(DDNSSettingBean dDNSSettingBean, boolean z10, View view) {
        if (this.f62436u == null) {
            this.f62436u = new sb.c();
        }
        if (!this.f62436u.b(sb.d.b("com/tplink/tpm5/component/more/ddns/view/DDNSV3Fragment", "lambda$showDDNSChangedPage$15", new Object[]{view}))) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.f59214t0, a.c.M2);
            this.f62429n = false;
            O2(dDNSSettingBean, z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(DDNSSettingBean dDNSSettingBean, boolean z10, ViewStub viewStub, View view) {
        ej a10 = ej.a(view);
        this.f62433r = a10;
        a10.f81669b.setBlankActionClickListener(new m0(this, dDNSSettingBean, z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String F2() {
        return ((e9) this.f21616j).f81594r.getText().toString();
    }

    private void G2(boolean z10) {
        ((e9) this.f21616j).f81585i.setEnabled(z10);
        ((e9) this.f21616j).f81592p.setEnabled(z10);
        EditText editText = ((e9) this.f21616j).f81598v.getEditText();
        Objects.requireNonNull(editText);
        editText.setFocusable(z10);
        EditText editText2 = ((e9) this.f21616j).f81598v.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setFocusableInTouchMode(z10);
        EditText editText3 = ((e9) this.f21616j).f81596t.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setFocusable(z10);
        EditText editText4 = ((e9) this.f21616j).f81596t.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setFocusableInTouchMode(z10);
        EditText editText5 = ((e9) this.f21616j).f81591o.getEditText();
        Objects.requireNonNull(editText5);
        editText5.setFocusable(z10);
        EditText editText6 = ((e9) this.f21616j).f81591o.getEditText();
        Objects.requireNonNull(editText6);
        editText6.setFocusableInTouchMode(z10);
        EditText editText7 = ((e9) this.f21616j).f81580d.getEditText();
        Objects.requireNonNull(editText7);
        editText7.setFocusable(z10);
        EditText editText8 = ((e9) this.f21616j).f81580d.getEditText();
        Objects.requireNonNull(editText8);
        editText8.setFocusableInTouchMode(z10);
        ((e9) this.f21616j).f81599w.setEnabled(z10);
        ((e9) this.f21616j).f81600x.setEnabled(z10);
    }

    private void H2(String str) {
        TPTwoLineItemView tPTwoLineItemView;
        int i10;
        if ("connecting".equals(str)) {
            ((e9) this.f21616j).f81585i.getContent().setVisibility(0);
            if (this.f62432q.v().f() == null) {
                tPTwoLineItemView = ((e9) this.f21616j).f81585i;
                i10 = R.string.ddns_checking;
            } else {
                tPTwoLineItemView = ((e9) this.f21616j).f81585i;
                i10 = R.string.dashboard_network_reacquiring_network;
            }
        } else if ("fail".equals(str)) {
            nk.b.D(getString(R.string.ddns_connect_service_failed), getView());
            ((e9) this.f21616j).f81585i.getContent().setVisibility(0);
            tPTwoLineItemView = ((e9) this.f21616j).f81585i;
            i10 = R.string.common_connection_failed;
        } else if (((e9) this.f21616j).f81585i.getContent().getVisibility() == 0) {
            ((e9) this.f21616j).f81585i.setContentText((int) R.string.m6_automation_add_new_task_trigger_complete_connected);
            if (this.f62432q.v().f() != null) {
                nk.b.D(getString(R.string.m6_automation_add_new_task_trigger_complete_connected), getView());
                this.f21617k.postDelayed(new l0(this), 1000);
                return;
            }
            ((e9) this.f21616j).f81585i.getContent().setVisibility(8);
            return;
        } else {
            return;
        }
        tPTwoLineItemView.setContentText(i10);
    }

    private void I2(int i10) {
        ((e9) this.f21616j).f81586j.setVisibility(i10);
        ((e9) this.f21616j).f81594r.setVisibility(i10);
        ((e9) this.f21616j).f81594r.setText(d2());
        ((e9) this.f21616j).f81594r.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        ((e9) this.f21616j).f81592p.setVisibility(i10);
        boolean z10 = false;
        if (i10 == 0) {
            fj fjVar = this.f62435t;
            if (fjVar != null) {
                fjVar.getRoot().setVisibility(8);
            }
            ej ejVar = this.f62433r;
            if (ejVar != null) {
                ejVar.getRoot().setVisibility(8);
            }
            gj gjVar = this.f62434s;
            if (gjVar != null) {
                gjVar.getRoot().setVisibility(8);
            }
            if (((e9) this.f21616j).f81585i.I()) {
                Z1(((e9) this.f21616j).f81592p.getContent().getText().toString());
            }
            if (this.f62432q.z()) {
                ((e9) this.f21616j).f81597u.getRoot().setVisibility(0);
                ((e9) this.f21616j).f81598v.setEnabled(false);
                ((e9) this.f21616j).f81580d.setEnabled(false);
                ((e9) this.f21616j).f81596t.setEnabled(false);
                ((e9) this.f21616j).f81591o.setEnabled(false);
            }
        } else {
            ((e9) this.f21616j).f81597u.getRoot().setVisibility(8);
            ((e9) this.f21616j).f81588l.setVisibility(8);
            ((e9) this.f21616j).f81599w.setVisibility(8);
            ((e9) this.f21616j).f81600x.setVisibility(8);
            ((e9) this.f21616j).f81599w.K(false);
            ((e9) this.f21616j).f81598v.setVisibility(8);
            ((e9) this.f21616j).f81595s.setVisibility(8);
        }
        if (i10 == 0) {
            z10 = true;
        }
        this.f62428m = z10;
        MenuItem menuItem = this.f62427l;
        if (menuItem != null) {
            menuItem.setVisible(z10);
        }
    }

    private void J2(boolean z10) {
        if (z10) {
            ((e9) this.f21616j).f81593q.setVisibility(0);
            Z1(((e9) this.f21616j).f81592p.getContent().getText().toString());
            return;
        }
        ((e9) this.f21616j).f81593q.setVisibility(8);
        ((e9) this.f21616j).f81588l.setVisibility(8);
        ((e9) this.f21616j).f81599w.setVisibility(8);
        ((e9) this.f21616j).f81599w.K(false);
        ((e9) this.f21616j).f81600x.setVisibility(8);
        ((e9) this.f21616j).f81598v.setVisibility(8);
        ((e9) this.f21616j).f81595s.setVisibility(8);
    }

    private void K2(boolean z10) {
        MenuItem menuItem = this.f62427l;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    private void L2(DDNSSettingBean dDNSSettingBean, boolean z10) {
        ((e9) this.f21616j).f81579c.setOnInflateListener(new e0(this, dDNSSettingBean, z10));
        fj fjVar = this.f62435t;
        if (fjVar != null) {
            fjVar.getRoot().setVisibility(8);
        }
        gj gjVar = this.f62434s;
        if (gjVar != null) {
            gjVar.getRoot().setVisibility(8);
        }
        if (this.f62433r == null) {
            ((ViewStub) ((e9) this.f21616j).getRoot().findViewById(R.id.ddns_ap_changed)).inflate();
        }
        this.f62433r.getRoot().setVisibility(0);
        I2(8);
        ((e9) this.f21616j).f81585i.getContent().setVisibility(8);
    }

    /* access modifiers changed from: private */
    public void M2(Boolean bool) {
        if (bool == null) {
            S2();
            return;
        }
        com.tplink.design.dialog.b.d();
        if (!bool.booleanValue()) {
            N2();
        }
    }

    private void N2() {
        gj gjVar = this.f62434s;
        if (gjVar != null) {
            gjVar.getRoot().setVisibility(8);
        }
        ej ejVar = this.f62433r;
        if (ejVar != null) {
            ejVar.getRoot().setVisibility(8);
        }
        if (this.f62435t == null) {
            ((ViewStub) ((e9) this.f21616j).getRoot().findViewById(R.id.ddns_list_offline)).inflate();
        }
        this.f62435t.getRoot().setVisibility(0);
        I2(8);
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00fc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void O2(com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean r5, boolean r6) {
        /*
            r4 = this;
            r0 = 0
            r4.I2(r0)
            if (r5 == 0) goto L_0x0139
            if (r6 != 0) goto L_0x000a
            goto L_0x0139
        L_0x000a:
            com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSInfoBean r5 = r5.getDDNSInfo()
            if (r5 != 0) goto L_0x0011
            return
        L_0x0011:
            java.lang.String r6 = r5.getConnectionStatus()
            if (r6 == 0) goto L_0x003b
            boolean r6 = r5.isDdnsStatus()
            if (r6 == 0) goto L_0x003b
            java.lang.String r6 = r5.getConnectionStatus()
            r4.H2(r6)
            T r6 = r4.f21616j
            gk.e9 r6 = (gk.e9) r6
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f81585i
            boolean r6 = r6.I()
            boolean r1 = r5.isDdnsStatus()
            if (r6 != r1) goto L_0x003f
            boolean r6 = r4.l2()
            if (r6 == 0) goto L_0x003f
            return
        L_0x003b:
            r6 = 0
            r4.H2(r6)
        L_0x003f:
            java.lang.String r6 = r5.getMode()
            T r1 = r4.f21616j
            gk.e9 r1 = (gk.e9) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f81592p
            int r2 = r4.c2(r6)
            r1.setContentText((int) r2)
            T r1 = r4.f21616j
            gk.e9 r1 = (gk.e9) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f81585i
            boolean r2 = r5.isDdnsStatus()
            r1.setActionChecked(r2)
            boolean r1 = r5.isDdnsStatus()
            r4.J2(r1)
            java.lang.String r1 = r5.getDomainName()
            java.lang.String r2 = ""
            if (r1 != 0) goto L_0x006e
            r1 = r2
            goto L_0x0072
        L_0x006e:
            java.lang.String r1 = r5.getDomainName()
        L_0x0072:
            java.lang.String r3 = "tp_link"
            boolean r6 = r3.equals(r6)
            if (r6 == 0) goto L_0x00a8
            java.lang.String r6 = ".tplinkdns.com"
            int r6 = r1.lastIndexOf(r6)     // Catch:{ IndexOutOfBoundsException -> 0x0084 }
            java.lang.String r2 = r1.substring(r0, r6)     // Catch:{ IndexOutOfBoundsException -> 0x0084 }
        L_0x0084:
            T r6 = r4.f21616j
            gk.e9 r6 = (gk.e9) r6
            com.tplink.design.text.TPTextField r6 = r6.f81598v
            r6.setText(r2)
            T r6 = r4.f21616j
            gk.e9 r6 = (gk.e9) r6
            com.tplink.design.text.TPTextField r6 = r6.f81598v
            android.widget.EditText r6 = r6.getEditText()
            if (r6 == 0) goto L_0x00ce
            T r6 = r4.f21616j
            gk.e9 r6 = (gk.e9) r6
            com.tplink.design.text.TPTextField r6 = r6.f81598v
            android.widget.EditText r6 = r6.getEditText()
            int r1 = r2.length()
            goto L_0x00cb
        L_0x00a8:
            T r6 = r4.f21616j
            gk.e9 r6 = (gk.e9) r6
            com.tplink.design.text.TPTextField r6 = r6.f81580d
            r6.setText(r1)
            T r6 = r4.f21616j
            gk.e9 r6 = (gk.e9) r6
            com.tplink.design.text.TPTextField r6 = r6.f81580d
            android.widget.EditText r6 = r6.getEditText()
            if (r6 == 0) goto L_0x00ce
            T r6 = r4.f21616j
            gk.e9 r6 = (gk.e9) r6
            com.tplink.design.text.TPTextField r6 = r6.f81580d
            android.widget.EditText r6 = r6.getEditText()
            int r1 = r1.length()
        L_0x00cb:
            r6.setSelection(r1)
        L_0x00ce:
            java.lang.String r6 = r5.getUsername()
            if (r6 == 0) goto L_0x00e1
            T r6 = r4.f21616j
            gk.e9 r6 = (gk.e9) r6
            com.tplink.design.text.TPTextField r6 = r6.f81596t
            java.lang.String r1 = r5.getUsername()
            r6.setText(r1)
        L_0x00e1:
            java.lang.String r6 = r5.getPassword()
            if (r6 == 0) goto L_0x00f4
            T r6 = r4.f21616j
            gk.e9 r6 = (gk.e9) r6
            com.tplink.design.text.TPTextField r6 = r6.f81591o
            java.lang.String r1 = r5.getPassword()
            r6.setText(r1)
        L_0x00f4:
            java.lang.Integer r6 = r5.getUpdateInterval()
            if (r6 != 0) goto L_0x00fc
            r6 = -1
            goto L_0x0104
        L_0x00fc:
            java.lang.Integer r6 = r5.getUpdateInterval()
            int r6 = r6.intValue()
        L_0x0104:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r4.f62431p = r6
            T r6 = r4.f21616j
            gk.e9 r6 = (gk.e9) r6
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f81599w
            java.lang.Integer r1 = r5.getUpdateInterval()
            java.lang.String r1 = r4.h2(r1)
            r6.setContentText((java.lang.String) r1)
            T r6 = r4.f21616j
            gk.e9 r6 = (gk.e9) r6
            com.tplink.design.list.TPSingleLineItemView r6 = r6.f81600x
            com.tplink.design.switchmaterial.TPSwitch r6 = r6.getActionSwitch()
            java.lang.Boolean r1 = r5.getWanBinding()
            if (r1 == 0) goto L_0x0136
            java.lang.Boolean r5 = r5.getWanBinding()
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x0136
            r0 = 1
        L_0x0136:
            r6.setChecked(r0)
        L_0x0139:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ddns.view.DDNSV3Fragment.O2(com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean, boolean):void");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003c, code lost:
        if (r3.f62427l.isEnabled() != false) goto L_0x0070;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void P2(com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean> r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L_0x000d
            java.lang.Object r0 = r4.c()
            com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean r0 = (com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean) r0
            boolean r4 = r4.j()
            goto L_0x000f
        L_0x000d:
            r0 = 0
            r4 = 0
        L_0x000f:
            com.tplink.design.dialog.b.d()
            com.tplink.tpm5.component.more.ddns.viewmodel.v r1 = r3.f62432q
            boolean r1 = r1.y()
            if (r1 != 0) goto L_0x001e
            r3.N2()
            goto L_0x0077
        L_0x001e:
            if (r0 == 0) goto L_0x0074
            boolean r1 = r0.isApChanged()
            r3.f62429n = r1
            boolean r1 = r0.isDdnsEnable()
            if (r1 != 0) goto L_0x003f
            android.view.MenuItem r1 = r3.f62427l
            if (r1 == 0) goto L_0x0074
            boolean r1 = r1.isVisible()
            if (r1 == 0) goto L_0x0074
            android.view.MenuItem r1 = r3.f62427l
            boolean r1 = r1.isEnabled()
            if (r1 == 0) goto L_0x0074
            goto L_0x0070
        L_0x003f:
            boolean r1 = r0.isApChanged()
            if (r1 == 0) goto L_0x0070
            com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSInfoBean r1 = r0.getDDNSInfo()
            if (r1 == 0) goto L_0x006c
            com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSInfoBean r1 = r0.getDDNSInfo()
            java.lang.String r1 = r1.getConnectionStatus()
            java.lang.String r2 = "connecting"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L_0x0070
            com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSInfoBean r1 = r0.getDDNSInfo()
            java.lang.String r1 = r1.getConnectionStatus()
            java.lang.String r2 = "fail"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x006c
            goto L_0x0070
        L_0x006c:
            r3.L2(r0, r4)
            goto L_0x0077
        L_0x0070:
            r3.O2(r0, r4)
            goto L_0x0077
        L_0x0074:
            r3.Q2()
        L_0x0077:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ddns.view.DDNSV3Fragment.P2(com.tplink.apps.extensions.resource.k):void");
    }

    private void Q2() {
        if (!this.f62430o) {
            fj fjVar = this.f62435t;
            if (fjVar != null) {
                fjVar.getRoot().setVisibility(8);
            }
            ej ejVar = this.f62433r;
            if (ejVar != null) {
                ejVar.getRoot().setVisibility(8);
            }
            if (this.f62434s == null) {
                ((ViewStub) ((e9) this.f21616j).getRoot().findViewById(R.id.ddns_list_empty)).inflate();
            }
            this.f62434s.getRoot().setVisibility(0);
            I2(8);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x009f, code lost:
        r4.setEnabled(false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void R2(java.lang.Integer r4) {
        /*
            r3 = this;
            r0 = 1
            r1 = 0
            if (r4 != 0) goto L_0x0033
            r3.G2(r1)
            android.view.MenuItem r4 = r3.f62427l
            com.tplink.tpm5.util.extensions.ExtensionsKt.a0(r4, r0)
            T r4 = r3.f21616j
            gk.e9 r4 = (gk.e9) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81585i
            boolean r4 = r4.I()
            if (r4 == 0) goto L_0x00d2
            T r4 = r3.f21616j
            gk.e9 r4 = (gk.e9) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81585i
            android.widget.TextView r4 = r4.getContent()
            r4.setVisibility(r1)
            T r4 = r3.f21616j
            gk.e9 r4 = (gk.e9) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81585i
            r0 = 2131953503(0x7f13075f, float:1.9543479E38)
            r4.setContentText((int) r0)
            goto L_0x00d2
        L_0x0033:
            r3.G2(r0)
            android.view.MenuItem r2 = r3.f62427l
            com.tplink.tpm5.util.extensions.ExtensionsKt.a0(r2, r1)
            r3.a2()
            int r4 = r4.intValue()
            if (r4 == 0) goto L_0x00bf
            r2 = 8
            if (r4 == r0) goto L_0x00a3
            switch(r4) {
                case -2211: goto L_0x00a3;
                case -2210: goto L_0x00a3;
                case -2209: goto L_0x00a3;
                case -2208: goto L_0x00a3;
                case -2207: goto L_0x007e;
                case -2206: goto L_0x00a3;
                case -2205: goto L_0x00a3;
                case -2204: goto L_0x00a3;
                case -2203: goto L_0x00a3;
                case -2202: goto L_0x005c;
                case -2201: goto L_0x00a3;
                default: goto L_0x004b;
            }
        L_0x004b:
            T r4 = r3.f21616j
            gk.e9 r4 = (gk.e9) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81585i
            android.widget.TextView r4 = r4.getContent()
            r4.setVisibility(r2)
            r4 = 2131952125(0x7f1301fd, float:1.9540684E38)
            goto L_0x00b3
        L_0x005c:
            T r4 = r3.f21616j
            gk.e9 r4 = (gk.e9) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81585i
            android.widget.TextView r4 = r4.getContent()
            r4.setVisibility(r2)
            T r4 = r3.f21616j
            gk.e9 r4 = (gk.e9) r4
            com.tplink.design.text.TPTextField r4 = r4.f81598v
            r0 = 2131953554(0x7f130792, float:1.9543582E38)
            java.lang.String r0 = r3.getString(r0)
            r4.setError((java.lang.CharSequence) r0)
            android.view.MenuItem r4 = r3.f62427l
            if (r4 == 0) goto L_0x00d2
            goto L_0x009f
        L_0x007e:
            T r4 = r3.f21616j
            gk.e9 r4 = (gk.e9) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81585i
            android.widget.TextView r4 = r4.getContent()
            r4.setVisibility(r2)
            T r4 = r3.f21616j
            gk.e9 r4 = (gk.e9) r4
            com.tplink.design.text.TPTextField r4 = r4.f81598v
            r0 = 2131953551(0x7f13078f, float:1.9543576E38)
            java.lang.String r0 = r3.getString(r0)
            r4.setError((java.lang.CharSequence) r0)
            android.view.MenuItem r4 = r3.f62427l
            if (r4 == 0) goto L_0x00d2
        L_0x009f:
            r4.setEnabled(r1)
            goto L_0x00d2
        L_0x00a3:
            T r4 = r3.f21616j
            gk.e9 r4 = (gk.e9) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81585i
            android.widget.TextView r4 = r4.getContent()
            r4.setVisibility(r2)
            r4 = 2131953555(0x7f130793, float:1.9543584E38)
        L_0x00b3:
            java.lang.String r4 = r3.getString(r4)
            android.view.View r0 = r3.getView()
            nk.b.D(r4, r0)
            goto L_0x00d2
        L_0x00bf:
            T r4 = r3.f21616j
            gk.e9 r4 = (gk.e9) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81585i
            boolean r4 = r4.I()
            if (r4 != 0) goto L_0x00d2
            androidx.fragment.app.FragmentActivity r4 = r3.requireActivity()
            r4.finish()
        L_0x00d2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ddns.view.DDNSV3Fragment.R2(java.lang.Integer):void");
    }

    private void S2() {
        fj fjVar = this.f62435t;
        if (fjVar != null) {
            fjVar.getRoot().setVisibility(8);
        }
        gj gjVar = this.f62434s;
        if (gjVar != null) {
            gjVar.getRoot().setVisibility(8);
        }
        ej ejVar = this.f62433r;
        if (ejVar != null) {
            ejVar.getRoot().setVisibility(8);
        }
        com.tplink.design.dialog.b.o(requireContext(), (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
    }

    private void T2() {
        this.f62432q.u().j(getViewLifecycleOwner(), new i0(this));
        this.f62432q.q().j(getViewLifecycleOwner(), new j0(this));
        this.f62432q.r().j(getViewLifecycleOwner(), new k0(this));
    }

    private void Z1(String str) {
        if (getString(R.string.common_no_ip).equals(str)) {
            ((e9) this.f21616j).f81588l.setVisibility(0);
            ((e9) this.f21616j).f81578b.setVisibility(0);
            ((e9) this.f21616j).f81599w.setVisibility(0);
            ((e9) this.f21616j).f81599w.K(true);
            ((e9) this.f21616j).f81600x.setVisibility(0);
        } else if (getString(R.string.common_dyn_dns).equals(str)) {
            ((e9) this.f21616j).f81588l.setVisibility(0);
            ((e9) this.f21616j).f81578b.setVisibility(0);
            ((e9) this.f21616j).f81599w.setVisibility(0);
            ((e9) this.f21616j).f81600x.setVisibility(8);
            ((e9) this.f21616j).f81599w.K(false);
        } else {
            ((e9) this.f21616j).f81588l.setVisibility(8);
            ((e9) this.f21616j).f81578b.setVisibility(8);
            ((e9) this.f21616j).f81598v.setVisibility(0);
            ((e9) this.f21616j).f81595s.setVisibility(0);
            return;
        }
        ((e9) this.f21616j).f81598v.setVisibility(8);
        ((e9) this.f21616j).f81595s.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public void a2() {
        if (!((e9) this.f21616j).f81585i.I()) {
            K2(Q0());
            return;
        }
        boolean z10 = true;
        if (((e9) this.f21616j).f81598v.getVisibility() != 0 ? !l2() || !TextUtils.isEmpty(((e9) this.f21616j).f81596t.getError()) || !TextUtils.isEmpty(((e9) this.f21616j).f81580d.getError()) || !TextUtils.isEmpty(((e9) this.f21616j).f81591o.getError()) : !l2() || !TextUtils.isEmpty(((e9) this.f21616j).f81598v.getError())) {
            z10 = false;
        }
        K2(z10);
    }

    private boolean b2() {
        String text = ((e9) this.f21616j).f81598v.getText();
        if (text.length() <= ((e9) this.f21616j).f81598v.getCounterMaxLength()) {
            if (vd.b.g(text + com.tplink.tpm5.b.f21610u)) {
                ((e9) this.f21616j).f81598v.setError((CharSequence) null);
                return true;
            }
            ((e9) this.f21616j).f81598v.setError((CharSequence) getString(R.string.common_invalid_format));
            return false;
        }
        ((e9) this.f21616j).f81598v.setError((CharSequence) null);
        return false;
    }

    private int c2(String str) {
        return DDNSInfoBean.DDNSMode.NO_IP.equals(str) ? R.string.common_no_ip : "dynamic".equals(str) ? R.string.common_dyn_dns : R.string.iot_tpra_device_brand_vendor;
    }

    private SpannableString d2() {
        return com.tplink.tpm5.util.spannable.d.H().p(requireActivity(), R.string.ddns_enable_tips_v2, getString(R.string.ddns_enable_learn_more), true, nk.b.r(requireActivity()), nk.b.u(requireActivity()), new f0(this));
    }

    private String e2(String str) {
        return !TextUtils.isEmpty(str) ? str.toLowerCase() : "";
    }

    private List<Integer> f2() {
        return Arrays.asList(new Integer[]{-1, 72, 48, 24, 12, 6, 1});
    }

    private String g2(String str) {
        return getString(R.string.common_no_ip).equals(str) ? DDNSInfoBean.DDNSMode.NO_IP : getString(R.string.common_dyn_dns).equals(str) ? "dynamic" : DDNSInfoBean.DDNSMode.TP_LINK;
    }

    private String h2(Integer num) {
        if (num == null) {
            num = -1;
        }
        int intValue = num.intValue();
        if (intValue == 1) {
            return getString(R.string.common_hour);
        }
        if (intValue == 6) {
            return getString(R.string.thermostat_fan_time_hours, 6);
        } else if (intValue == 12) {
            return getString(R.string.thermostat_fan_time_hours, 12);
        } else if (intValue == 24) {
            return getString(R.string.home_care_day_unit, String.valueOf(1));
        } else if (intValue == 48) {
            return getString(R.string.home_care_days_unit, String.valueOf(2));
        } else if (intValue != 72) {
            return getString(R.string.common_never);
        } else {
            return getString(R.string.home_care_days_unit, String.valueOf(3));
        }
    }

    private void i2(g<Intent> gVar, String str) {
        Intent intent = new Intent(getContext(), DDNSV3SelectActivity.class);
        if (f62425y.equals(str)) {
            intent.putExtra(f62422v, ((e9) this.f21616j).f81592p.getContent().getText().toString());
        } else {
            intent.putExtra(f62423w, Math.max(f2().indexOf(this.f62431p), 0));
        }
        intent.putExtra(f62424x, str);
        gVar.b(intent);
    }

    private void j2() {
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59214t0, a.c.P2);
        Intent intent = new Intent(requireContext(), DeviceDetailActivity.class);
        intent.putExtra("device_id", this.f62432q.x());
        startActivity(intent);
    }

    private void k2() {
        ((e9) this.f21616j).f81589m.setOnInflateListener(new n0(this));
        ((e9) this.f21616j).f81590n.setOnInflateListener(new v(this));
        g registerForActivityResult = registerForActivityResult(new b.n(), new w(this));
        ((e9) this.f21616j).f81592p.setOnClickListener(new x(this, registerForActivityResult));
        ((e9) this.f21616j).f81599w.setOnClickListener(new y(this, registerForActivityResult));
        ((e9) this.f21616j).f81598v.setSuffixText(String.format("%s%s", new Object[]{"‎", com.tplink.tpm5.b.f21610u}));
        ((e9) this.f21616j).f81585i.setActionCheckedChangeListener(new z(this));
        ((e9) this.f21616j).f81600x.setActionCheckedChangeListener(new a0(this));
        ((e9) this.f21616j).f81598v.addTextChangedListener(new a());
        ((e9) this.f21616j).f81596t.addTextChangedListener(new b());
        EditText editText = ((e9) this.f21616j).f81596t.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new b0(this));
        ((e9) this.f21616j).f81591o.addTextChangedListener(new c());
        EditText editText2 = ((e9) this.f21616j).f81591o.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setOnFocusChangeListener(new c0(this));
        ((e9) this.f21616j).f81580d.addTextChangedListener(new d());
        EditText editText3 = ((e9) this.f21616j).f81580d.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setImeOptions(6);
        EditText editText4 = ((e9) this.f21616j).f81580d.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText5 = ((e9) this.f21616j).f81580d.getEditText();
        Objects.requireNonNull(editText5);
        editText5.setOnFocusChangeListener(new d0(this));
        EditText editText6 = ((e9) this.f21616j).f81580d.getEditText();
        Objects.requireNonNull(editText6);
        editText6.setOnEditorActionListener(new u(this));
    }

    private boolean l2() {
        if (!n2()) {
            v vVar = this.f62432q;
            boolean z10 = this.f62429n;
            boolean I = ((e9) this.f21616j).f81585i.I();
            String g22 = g2(((e9) this.f21616j).f81592p.getContent().getText().toString());
            String text = ((e9) this.f21616j).f81580d.getText();
            if (vVar.B(z10, I, g22, text, ((e9) this.f21616j).f81598v.getText() + com.tplink.tpm5.b.f21610u, ((e9) this.f21616j).f81596t.getText(), ((e9) this.f21616j).f81591o.getText(), this.f62431p, ((e9) this.f21616j).f81600x.I())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0162 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean m2() {
        /*
            r9 = this;
            T r0 = r9.f21616j
            gk.e9 r0 = (gk.e9) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f81585i
            boolean r0 = r0.I()
            r1 = 1
            if (r0 == 0) goto L_0x0163
            T r0 = r9.f21616j
            gk.e9 r0 = (gk.e9) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f81592p
            android.widget.TextView r0 = r0.getContent()
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r9.g2(r0)
            java.lang.String r2 = "tp_link"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x003f
            boolean r0 = r9.b2()
            if (r0 != 0) goto L_0x003a
            T r0 = r9.f21616j
            gk.e9 r0 = (gk.e9) r0
            com.tplink.design.text.TPTextField r0 = r0.f81598v
            r0.requestAccessibilityFocus()
        L_0x003a:
            boolean r0 = r9.b2()
            return r0
        L_0x003f:
            T r0 = r9.f21616j
            gk.e9 r0 = (gk.e9) r0
            com.tplink.design.text.TPTextField r0 = r0.f81580d
            java.lang.String r0 = r0.getText()
            boolean r2 = vd.b.g(r0)
            r3 = 2131953136(0x7f1305f0, float:1.9542734E38)
            r4 = 0
            if (r2 != 0) goto L_0x006a
            T r2 = r9.f21616j
            gk.e9 r2 = (gk.e9) r2
            com.tplink.design.text.TPTextField r2 = r2.f81580d
            java.lang.String r5 = r9.getString(r3)
            r2.setError((java.lang.CharSequence) r5)
            T r2 = r9.f21616j
            gk.e9 r2 = (gk.e9) r2
            com.tplink.design.text.TPTextField r2 = r2.f81580d
            r2.requestAccessibilityFocus()
            goto L_0x0073
        L_0x006a:
            T r2 = r9.f21616j
            gk.e9 r2 = (gk.e9) r2
            com.tplink.design.text.TPTextField r2 = r2.f81580d
            r2.setError((java.lang.CharSequence) r4)
        L_0x0073:
            T r2 = r9.f21616j
            gk.e9 r2 = (gk.e9) r2
            com.tplink.design.text.TPTextField r2 = r2.f81596t
            java.lang.String r2 = r2.getText()
            T r5 = r9.f21616j
            gk.e9 r5 = (gk.e9) r5
            com.tplink.design.text.TPTextField r5 = r5.f81591o
            java.lang.String r5 = r5.getText()
            int r6 = r2.length()
            r7 = 2131954787(0x7f130c63, float:1.9546083E38)
            if (r6 != 0) goto L_0x00a7
            T r6 = r9.f21616j
            gk.e9 r6 = (gk.e9) r6
            com.tplink.design.text.TPTextField r6 = r6.f81596t
            java.lang.String r8 = r9.getString(r3)
        L_0x009a:
            r6.setError((java.lang.CharSequence) r8)
            T r6 = r9.f21616j
            gk.e9 r6 = (gk.e9) r6
            com.tplink.design.text.TPTextField r6 = r6.f81596t
            r6.requestAccessibilityFocus()
            goto L_0x00cb
        L_0x00a7:
            int r6 = r2.length()
            T r8 = r9.f21616j
            gk.e9 r8 = (gk.e9) r8
            com.tplink.design.text.TPTextField r8 = r8.f81596t
            int r8 = r8.getCounterMaxLength()
            if (r6 <= r8) goto L_0x00c2
            T r6 = r9.f21616j
            gk.e9 r6 = (gk.e9) r6
            com.tplink.design.text.TPTextField r6 = r6.f81596t
            java.lang.String r8 = r9.getString(r7)
            goto L_0x009a
        L_0x00c2:
            T r6 = r9.f21616j
            gk.e9 r6 = (gk.e9) r6
            com.tplink.design.text.TPTextField r6 = r6.f81596t
            r6.setError((java.lang.CharSequence) r4)
        L_0x00cb:
            int r6 = r5.length()
            if (r6 != 0) goto L_0x00e8
            T r4 = r9.f21616j
            gk.e9 r4 = (gk.e9) r4
            com.tplink.design.text.TPTextField r4 = r4.f81591o
            java.lang.String r3 = r9.getString(r3)
            r4.setError((java.lang.CharSequence) r3)
        L_0x00de:
            T r3 = r9.f21616j
            gk.e9 r3 = (gk.e9) r3
            com.tplink.design.text.TPTextField r3 = r3.f81591o
            r3.requestAccessibilityFocus()
            goto L_0x010f
        L_0x00e8:
            int r3 = r5.length()
            T r6 = r9.f21616j
            gk.e9 r6 = (gk.e9) r6
            com.tplink.design.text.TPTextField r6 = r6.f81591o
            int r6 = r6.getCounterMaxLength()
            if (r3 <= r6) goto L_0x0106
            T r3 = r9.f21616j
            gk.e9 r3 = (gk.e9) r3
            com.tplink.design.text.TPTextField r3 = r3.f81591o
            java.lang.String r4 = r9.getString(r7)
            r3.setError((java.lang.CharSequence) r4)
            goto L_0x00de
        L_0x0106:
            T r3 = r9.f21616j
            gk.e9 r3 = (gk.e9) r3
            com.tplink.design.text.TPTextField r3 = r3.f81591o
            r3.setError((java.lang.CharSequence) r4)
        L_0x010f:
            int r3 = r2.length()
            T r4 = r9.f21616j
            gk.e9 r4 = (gk.e9) r4
            com.tplink.design.text.TPTextField r4 = r4.f81596t
            int r4 = r4.getCounterMaxLength()
            if (r3 > r4) goto L_0x0162
            int r2 = r2.length()
            if (r2 <= 0) goto L_0x0162
            int r2 = r5.length()
            T r3 = r9.f21616j
            gk.e9 r3 = (gk.e9) r3
            com.tplink.design.text.TPTextField r3 = r3.f81591o
            int r3 = r3.getCounterMaxLength()
            if (r2 > r3) goto L_0x0162
            int r2 = r5.length()
            if (r2 <= 0) goto L_0x0162
            int r2 = r0.length()
            T r3 = r9.f21616j
            gk.e9 r3 = (gk.e9) r3
            com.tplink.design.text.TPTextField r3 = r3.f81580d
            int r3 = r3.getCounterMaxLength()
            if (r2 > r3) goto L_0x0162
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0162
            T r0 = r9.f21616j
            gk.e9 r0 = (gk.e9) r0
            com.tplink.design.text.TPTextField r0 = r0.f81580d
            java.lang.String r0 = r0.getText()
            boolean r0 = vd.b.g(r0)
            if (r0 == 0) goto L_0x0162
            goto L_0x0163
        L_0x0162:
            r1 = 0
        L_0x0163:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ddns.view.DDNSV3Fragment.m2():boolean");
    }

    private boolean n2() {
        String g22 = g2(((e9) this.f21616j).f81592p.getContent().getText().toString());
        if (!((e9) this.f28066b).f81585i.I()) {
            return false;
        }
        return (DDNSInfoBean.DDNSMode.NO_IP.equals(g22) || "dynamic".equals(g22)) ? TextUtils.isEmpty(((e9) this.f21616j).f81596t.getText()) || TextUtils.isEmpty(((e9) this.f21616j).f81591o.getText()) || TextUtils.isEmpty(((e9) this.f21616j).f81580d.getText()) : TextUtils.isEmpty(((e9) this.f21616j).f81598v.getText());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(View view) {
        Intent intent = new Intent(requireActivity(), CommonWebActivity.class);
        intent.putExtra("url", "https://www.tp-link.com/support/faq/3481/?app=deco");
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(View view) {
        if (this.f62436u == null) {
            this.f62436u = new sb.c();
        }
        if (!this.f62436u.b(sb.d.b("com/tplink/tpm5/component/more/ddns/view/DDNSV3Fragment", "lambda$initView$1", new Object[]{view}))) {
            if (this.f62432q.z()) {
                e1(this.f62434s.getRoot());
                return;
            }
            this.f62430o = true;
            sk.c.k().v("CategoryButtonClicks", a.C0470a.f59214t0, a.c.L2);
            I2(0);
            ((e9) this.f21616j).f81585i.setActionChecked(true);
            ((e9) this.f21616j).f81592p.setContentText(c2(DDNSInfoBean.DDNSMode.TP_LINK));
            a2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(View view, boolean z10) {
        TPTextField tPTextField;
        String str;
        int i10;
        if (!z10) {
            String text = ((e9) this.f21616j).f81596t.getText();
            if (text.length() == 0) {
                tPTextField = ((e9) this.f21616j).f81596t;
                i10 = R.string.common_invalid_format;
            } else if (text.length() > ((e9) this.f21616j).f81596t.getCounterMaxLength()) {
                tPTextField = ((e9) this.f21616j).f81596t;
                i10 = R.string.m6_add_iot_space_name_exceed_max_length;
            } else {
                tPTextField = ((e9) this.f21616j).f81596t;
                str = null;
                tPTextField.setError((CharSequence) str);
                a2();
            }
            str = getString(i10);
            tPTextField.setError((CharSequence) str);
            a2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(View view, boolean z10) {
        TPTextField tPTextField;
        String str;
        int i10;
        if (!z10) {
            String text = ((e9) this.f21616j).f81591o.getText();
            if (text.length() == 0) {
                tPTextField = ((e9) this.f21616j).f81591o;
                i10 = R.string.common_invalid_format;
            } else if (text.length() > ((e9) this.f21616j).f81591o.getCounterMaxLength()) {
                tPTextField = ((e9) this.f21616j).f81591o;
                i10 = R.string.m6_add_iot_space_name_exceed_max_length;
            } else {
                tPTextField = ((e9) this.f21616j).f81591o;
                str = null;
                tPTextField.setError((CharSequence) str);
                a2();
            }
            str = getString(i10);
            tPTextField.setError((CharSequence) str);
            a2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(View view, boolean z10) {
        TPTextField tPTextField;
        String str;
        int i10;
        if (!z10) {
            String text = ((e9) this.f21616j).f81580d.getText();
            if (!vd.b.g(text)) {
                tPTextField = ((e9) this.f21616j).f81580d;
                i10 = R.string.common_invalid_format;
            } else if (text.length() > ((e9) this.f21616j).f81580d.getCounterMaxLength()) {
                tPTextField = ((e9) this.f21616j).f81580d;
                i10 = R.string.m6_add_iot_space_name_exceed_max_length;
            } else {
                tPTextField = ((e9) this.f21616j).f81580d;
                str = null;
                tPTextField.setError((CharSequence) str);
                a2();
            }
            str = getString(i10);
            tPTextField.setError((CharSequence) str);
            a2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean t2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        ((e9) this.f21616j).f81580d.clearFocus();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(ViewStub viewStub, View view) {
        gj a10 = gj.a(view);
        this.f62434s = a10;
        a10.f82183b.setBlankLabel((CharSequence) d2());
        ((TextView) this.f62434s.f82183b.findViewById(R.id.tv_label)).setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        this.f62434s.f82183b.setBlankActionClickListener(new g0(this));
        if (this.f62432q.z()) {
            this.f62434s.f82184c.f81672b.setGravity(17);
            this.f62434s.f82184c.getRoot().setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(View view) {
        if (this.f62436u == null) {
            this.f62436u = new sb.c();
        }
        if (!this.f62436u.b(sb.d.b("com/tplink/tpm5/component/more/ddns/view/DDNSV3Fragment", "lambda$initView$3", new Object[]{view}))) {
            if (this.f62432q.z()) {
                e1(this.f62435t.getRoot());
            } else {
                j2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(ViewStub viewStub, View view) {
        fj a10 = fj.a(view);
        this.f62435t = a10;
        a10.f81900b.setBlankActionClickListener(new t(this));
        if (this.f62432q.z()) {
            this.f62435t.f81901c.f81672b.setGravity(17);
            this.f62435t.f81901c.getRoot().setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(ActivityResult activityResult) {
        if (activityResult.c() == -1 && activityResult.b() != null) {
            boolean equals = f62425y.equals(activityResult.b().getStringExtra(f62424x));
            Intent b10 = activityResult.b();
            if (equals) {
                String stringExtra = b10.getStringExtra(f62422v);
                ((e9) this.f21616j).f81592p.setContentText(stringExtra);
                Z1(stringExtra);
            } else {
                Integer num = f2().get(b10.getIntExtra(f62423w, 0));
                this.f62431p = num;
                ((e9) this.f21616j).f81599w.setContentText(h2(num));
            }
            a2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(g gVar, View view) {
        if (this.f62436u == null) {
            this.f62436u = new sb.c();
        }
        if (!this.f62436u.b(sb.d.b("com/tplink/tpm5/component/more/ddns/view/DDNSV3Fragment", "lambda$initView$6", new Object[]{view}))) {
            if (this.f62432q.z()) {
                e1(((e9) this.f21616j).getRoot());
            } else {
                i2(gVar, f62425y);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(g gVar, View view) {
        if (this.f62436u == null) {
            this.f62436u = new sb.c();
        }
        if (!this.f62436u.b(sb.d.b("com/tplink/tpm5/component/more/ddns/view/DDNSV3Fragment", "lambda$initView$7", new Object[]{view}))) {
            if (this.f62432q.z()) {
                e1(((e9) this.f21616j).getRoot());
            } else {
                i2(gVar, f62426z);
            }
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000d, code lost:
        r0 = r1.f62427l;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Q0() {
        /*
            r1 = this;
            androidx.fragment.app.FragmentActivity r0 = r1.requireActivity()
            com.tplink.libtputility.platform.a.m(r0)
            boolean r0 = r1.l2()
            if (r0 == 0) goto L_0x0025
            android.view.MenuItem r0 = r1.f62427l
            if (r0 == 0) goto L_0x0025
            boolean r0 = r0.isVisible()
            if (r0 == 0) goto L_0x0025
            T r0 = r1.f21616j
            gk.e9 r0 = (gk.e9) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f81585i
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0025
            r0 = 1
            goto L_0x0026
        L_0x0025:
            r0 = 0
        L_0x0026:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ddns.view.DDNSV3Fragment.Q0():boolean");
    }

    /* access modifiers changed from: protected */
    /* renamed from: Y1 */
    public e9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        requireActivity().getWindow().addFlags(8192);
        return e9.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void l1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.f62432q = (v) new w0((a1) this, (w0.b) new i((Fragment) this)).a(v.class);
        k2();
        this.f62432q.w();
        T2();
        com.tplink.design.util.accessibility.g.g(((e9) this.f21616j).f81594r).r(new h0(this));
        ((e9) this.f21616j).f81598v.setPlaceholderTextForAccessibilityLabel(false);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.f62427l = findItem;
        findItem.setVisible(this.f62428m);
        a2();
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        com.tplink.libtputility.platform.a.m(getActivity());
        if (this.f62432q.z()) {
            e1(((e9) this.f21616j).getRoot());
            return false;
        } else if (m2() || !((e9) this.f21616j).f81585i.I()) {
            DDNSInfoBean dDNSInfoBean = new DDNSInfoBean();
            dDNSInfoBean.setDdnsStatus(((e9) this.f21616j).f81585i.I());
            if (((e9) this.f21616j).f81585i.I()) {
                dDNSInfoBean.setMode(g2(((e9) this.f21616j).f81592p.getContent().getText().toString()));
                dDNSInfoBean.setConnectionStatus("connecting");
                if (DDNSInfoBean.DDNSMode.TP_LINK.equals(dDNSInfoBean.getMode())) {
                    dDNSInfoBean.setDomainName(e2(((e9) this.f21616j).f81598v.getText()) + com.tplink.tpm5.b.f21610u);
                } else {
                    dDNSInfoBean.setDomainName(e2(((e9) this.f21616j).f81580d.getText().trim()));
                    dDNSInfoBean.setUsername(((e9) this.f21616j).f81596t.getText());
                    dDNSInfoBean.setPassword(((e9) this.f21616j).f81591o.getText());
                    Integer num = this.f62431p;
                    dDNSInfoBean.setUpdateInterval(Integer.valueOf(num == null ? -1 : num.intValue()));
                    if (DDNSInfoBean.DDNSMode.NO_IP.equals(dDNSInfoBean.getMode())) {
                        dDNSInfoBean.setWanBinding(Boolean.valueOf(((e9) this.f21616j).f81600x.I()));
                    }
                }
            }
            this.f62432q.Q(dDNSInfoBean);
            return false;
        } else {
            K2(false);
            return false;
        }
    }
}
