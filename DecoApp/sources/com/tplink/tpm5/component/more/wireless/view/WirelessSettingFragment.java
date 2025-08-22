package com.tplink.tpm5.component.more.wireless.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.design.text.TPIndicatorInnerErrorTextField;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean;
import com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.a3;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import gk.ie;
import java.util.HashSet;
import java.util.Set;
import sb.c;
import sb.d;

public class WirelessSettingFragment extends BaseFragment<ie> {
    private static final String C = WirelessSyncAfcCardFragment.class.getName();
    private static final String D = "DIALOG_AFC_LOCATION_ERROR";
    private static final String E = "DIALOG_AFC_STATUS_ERROR";
    private boolean A = false;
    private c B;

    /* renamed from: l  reason: collision with root package name */
    private final Set<String> f71206l = new HashSet();

    /* renamed from: m  reason: collision with root package name */
    private g<Intent> f71207m;

    /* renamed from: n  reason: collision with root package name */
    private androidx.appcompat.app.c f71208n = null;

    /* renamed from: o  reason: collision with root package name */
    private boolean f71209o = false;

    /* renamed from: p  reason: collision with root package name */
    protected MenuItem f71210p = null;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public a3 f71211q = null;

    /* renamed from: r  reason: collision with root package name */
    private boolean f71212r = false;

    /* renamed from: s  reason: collision with root package name */
    private boolean f71213s = false;

    /* renamed from: t  reason: collision with root package name */
    private boolean f71214t = false;

    /* renamed from: u  reason: collision with root package name */
    private boolean f71215u = false;

    /* renamed from: v  reason: collision with root package name */
    private boolean f71216v = false;

    /* renamed from: w  reason: collision with root package name */
    private String f71217w;

    /* renamed from: x  reason: collision with root package name */
    protected int f71218x = 1;

    /* renamed from: y  reason: collision with root package name */
    protected WirelessSettingAdvancedBean f71219y = new WirelessSettingAdvancedBean();

    /* renamed from: z  reason: collision with root package name */
    private boolean f71220z = false;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            WirelessSettingFragment.this.e2(true, false);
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
            int i10;
            TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField;
            String obj = editable.toString();
            if (WirelessSettingFragment.this.f71211q.c0() || ((!obj.isEmpty() && !xd.b.j(obj)) || WirelessSettingFragment.this.f71211q.s0(WirelessSettingFragment.this.f71219y.getEncryptionMode()))) {
                tPIndicatorInnerErrorTextField = ((ie) WirelessSettingFragment.this.f21616j).f82678m;
                i10 = 63;
            } else {
                tPIndicatorInnerErrorTextField = ((ie) WirelessSettingFragment.this.f21616j).f82678m;
                i10 = 64;
            }
            tPIndicatorInnerErrorTextField.setCounterMaxLength(i10);
            WirelessSettingFragment.this.e2(false, false);
            if (obj.length() < 8) {
                WirelessSettingFragment.this.i3(false);
                return;
            }
            PwdLUDSScoreUtil.Level r10 = PwdLUDSScoreUtil.r(obj);
            ((ie) WirelessSettingFragment.this.f21616j).f82678m.setPasswordIndicator(WirelessSettingFragment.this.getString(PwdLUDSScoreUtil.s(r10)), r10.getMinValue());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            boolean booleanExtra = b10.getBooleanExtra(WirelessDetailSettingActivity.O2, false);
            this.f71215u = booleanExtra;
            if (booleanExtra) {
                this.f71219y.setEncryptionMode("wpa3");
                k3(true, true);
                m3(true, this.f71219y.getEncryptionMode());
            } else {
                k3(true, false);
                m3(false, this.f71219y.getEncryptionMode());
            }
            X2(true);
            y3();
        }
    }

    private void A3(AfcSettingBean afcSettingBean, boolean z10, boolean z11) {
        z3(z11);
        boolean z12 = true;
        if (z10 && (afcSettingBean == null || !afcSettingBean.isAfcAllEffect())) {
            z12 = false;
        }
        ((ie) this.f21616j).f82682q.setEnabled(z12);
        ((ie) this.f21616j).f82678m.setEnabled(z12);
        ((ie) this.f21616j).f82672g.setEnabled(z12);
        ((ie) this.f21616j).f82672g.getTitle().setEnabled(z12);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(g gVar, View view) {
        if (this.B == null) {
            this.B = new c();
        }
        if (!this.B.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingFragment", "lambda$setViewListener$0", new Object[]{view}))) {
            k2(gVar);
        }
    }

    private void B3() {
        k3(true, false);
        m3(false, this.f71217w);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(g gVar, View view) {
        if (this.B == null) {
            this.B = new c();
        }
        if (!this.B.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingFragment", "lambda$setViewListener$1", new Object[]{view}))) {
            i2(gVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(ActivityResult activityResult) {
        AfcSettingBean f10;
        if (this.f71211q.p1() && (f10 = this.f71211q.P0().f()) != null && !f10.isEnable()) {
            B3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11 || !this.f71211q.U()) {
            this.f71215u = z10;
            Boolean bool = null;
            int i10 = 0;
            if (z10) {
                if (this.f71211q.n1()) {
                    this.f71219y.setEnable6G1(this.f71211q.R0());
                    this.f71219y.setEnable6G2(this.f71211q.S0());
                } else {
                    WirelessSettingAdvancedBean wirelessSettingAdvancedBean = this.f71219y;
                    Boolean bool2 = Boolean.TRUE;
                    wirelessSettingAdvancedBean.setEnable6G1(bool2);
                    WirelessSettingAdvancedBean wirelessSettingAdvancedBean2 = this.f71219y;
                    if (this.f71211q.S0() != null) {
                        bool = bool2;
                    }
                    wirelessSettingAdvancedBean2.setEnable6G2(bool);
                }
                k3(true, true);
                ((ie) this.f21616j).f82683r.setVisibility(0);
                ((ie) this.f21616j).f82672g.setVisibility(0);
                boolean z12 = ((ie) this.f21616j).f82677l.getVisibility() == 0;
                ((ie) this.f21616j).f82671f.setVisibility(z12 ? 8 : 0);
                TextView textView = ((ie) this.f21616j).f82674i;
                if (!z12) {
                    i10 = 8;
                }
                textView.setVisibility(i10);
                if (!z12) {
                    m3(true, this.f71219y.getEncryptionMode());
                }
            } else {
                WirelessSettingAdvancedBean wirelessSettingAdvancedBean3 = this.f71219y;
                Boolean bool3 = Boolean.FALSE;
                wirelessSettingAdvancedBean3.setEnable6G1(bool3);
                WirelessSettingAdvancedBean wirelessSettingAdvancedBean4 = this.f71219y;
                if (this.f71211q.S0() != null) {
                    bool = bool3;
                }
                wirelessSettingAdvancedBean4.setEnable6G2(bool);
                k3(true, false);
                m3(false, this.f71219y.getEncryptionMode());
            }
            X2(true);
            if (this.f71215u) {
                y3();
            } else {
                h2(Boolean.valueOf(f2()));
            }
            l2(z11);
            return;
        }
        e1(((ie) this.f21616j).getRoot());
        ((ie) this.f21616j).f82670e.getActionSwitch().toggle();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(DialogInterface dialogInterface, int i10) {
        V2();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(DialogInterface dialogInterface, int i10) {
        ((ie) this.f21616j).f82670e.setActionChecked(false);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(DialogInterface dialogInterface, int i10) {
        ((ie) this.f21616j).f82670e.setActionChecked(false);
        V2();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(DialogInterface dialogInterface, int i10) {
        w3(true);
        X2(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        w3(true);
        X2(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(DialogInterface dialogInterface, int i10) {
        w3(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(DialogInterface dialogInterface, int i10) {
        if (getActivity() != null) {
            getActivity().finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        w3(true);
        X2(false);
    }

    private g<Intent> S2() {
        return registerForActivityResult(new b.n(), new zb(this));
    }

    private g<Intent> T2() {
        return registerForActivityResult(new b.n(), new xc(this));
    }

    private void U2() {
        TPInnerErrorTextField tPInnerErrorTextField;
        if (!this.f71220z && ((ie) this.f21616j).f82682q.getEditText() != null) {
            ((ie) this.f21616j).f82682q.getEditText().requestFocus();
            tPInnerErrorTextField = ((ie) this.f21616j).f82682q;
        } else if (!this.A && ((ie) this.f21616j).f82678m.getEditText() != null) {
            ((ie) this.f21616j).f82678m.getEditText().requestFocus();
            tPInnerErrorTextField = ((ie) this.f21616j).f82678m;
        } else {
            return;
        }
        tPInnerErrorTextField.getEditText().sendAccessibilityEvent(8);
    }

    private boolean V2() {
        if ((this.f71218x == 1 || this.f71215u) && !g2()) {
            h2(Boolean.FALSE);
            U2();
            return true;
        }
        x3();
        return true;
    }

    private void W2() {
        boolean Z = this.f71211q.Z();
        int i10 = R.string.wireless_psw_length_too_short;
        if (Z) {
            String string = getString(R.string.wireless_psw_length_isp_too_short_tip_strong, Integer.valueOf(this.f71211q.w()));
            TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = ((ie) this.f21616j).f82678m;
            if (!this.f71211q.c0()) {
                string = getString(R.string.wireless_psw_length_too_short);
            }
            tPIndicatorInnerErrorTextField.setError((CharSequence) string);
            return;
        }
        TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField2 = ((ie) this.f21616j).f82678m;
        if (this.f71211q.c0()) {
            i10 = R.string.wireless_psw_length_isp_too_short_tip;
        }
        tPIndicatorInnerErrorTextField2.setError((CharSequence) getString(i10));
    }

    private void X2(boolean z10) {
        this.f71212r = z10;
        this.f71213s = !z10;
    }

    private void Y2() {
        m2();
        ((ie) this.f21616j).f82681p.setOnClickListener(new nc(this, T2()));
        ((ie) this.f21616j).f82672g.setOnClickListener(new oc(this, S2()));
        this.f71207m = registerForActivityResult(new b.n(), new pc(this));
        ((ie) this.f21616j).f82670e.setActionCheckedChangeListener(new qc(this));
        b2();
        a2();
    }

    private void Z2() {
        if (getContext() != null) {
            View inflate = getLayoutInflater().inflate(R.layout.dialog_alert_custom_title, (ViewGroup) null);
            ((TextView) inflate.findViewById(R.id.title)).setText(R.string.wireless_afc_retry_confirm_title);
            new x2.b(getContext()).d(false).f(inflate).m(R.string.wireless_afc_retry_confirm_message).B(R.string.wireless_6g_network_enable_title, new fc(this)).r(R.string.common_cancel, new gc(this)).O();
        }
    }

    private void a2() {
        ((ie) this.f21616j).f82678m.V(new b());
        ((ie) this.f21616j).f82678m.T(new yc(this));
        if (((ie) this.f21616j).f82678m.getEditText() != null) {
            ((ie) this.f21616j).f82678m.getEditText().setImeOptions(6);
            ((ie) this.f21616j).f82678m.getEditText().setOnEditorActionListener(new zc(this));
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003c, code lost:
        if (r7.isAfcFailure() != false) goto L_0x0070;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x006c, code lost:
        if (r6.f71211q.b1(r7.getFailureAfcDeviceIdList()) == false) goto L_0x006f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a3(com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean r7) {
        /*
            r6 = this;
            boolean r0 = r6.q2()
            if (r0 == 0) goto L_0x0077
            if (r7 != 0) goto L_0x000a
            goto L_0x0077
        L_0x000a:
            boolean r0 = r6.f71215u
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0016
            boolean r0 = r6.f71209o
            if (r0 == 0) goto L_0x0016
            r0 = r1
            goto L_0x0017
        L_0x0016:
            r0 = r2
        L_0x0017:
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r3 = r6.f71211q
            boolean r3 = r3.n1()
            java.lang.String r4 = "gw"
            boolean r5 = r7.isWireless6gSyncAfc(r4)
            if (r5 == 0) goto L_0x003f
            if (r0 != 0) goto L_0x0029
            if (r3 == 0) goto L_0x003f
        L_0x0029:
            r6.b3(r7)
            boolean r0 = r7.isEnable()
            if (r0 == 0) goto L_0x006f
            boolean r0 = r7.isAfcLoading()
            if (r0 != 0) goto L_0x0070
            boolean r0 = r7.isAfcFailure()
            if (r0 == 0) goto L_0x006f
            goto L_0x0070
        L_0x003f:
            java.lang.String r0 = "re"
            boolean r0 = r7.isWireless6gSyncAfc(r0)
            if (r0 == 0) goto L_0x006f
            if (r3 == 0) goto L_0x006f
            boolean r0 = r7.isEnable()
            if (r0 == 0) goto L_0x0070
            boolean r0 = r7.isAfcLoading()
            if (r0 == 0) goto L_0x005f
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r0 = r6.f71211q
            boolean r0 = r0.o1()
            if (r0 == 0) goto L_0x005f
            r0 = r1
            goto L_0x0060
        L_0x005f:
            r0 = r2
        L_0x0060:
            if (r0 != 0) goto L_0x0070
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r0 = r6.f71211q
            java.util.List r3 = r7.getFailureAfcDeviceIdList()
            boolean r0 = r0.b1(r3)
            if (r0 == 0) goto L_0x006f
            goto L_0x0070
        L_0x006f:
            r1 = r2
        L_0x0070:
            boolean r0 = r7.isWireless6gSyncAfc(r4)
            r6.A3(r7, r0, r1)
        L_0x0077:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessSettingFragment.a3(com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean):void");
    }

    private void b2() {
        ((ie) this.f21616j).f82682q.V(new a());
        ((ie) this.f21616j).f82682q.T(new yb(this));
        if (((ie) this.f21616j).f82682q.getEditText() != null) {
            ((ie) this.f21616j).f82682q.getEditText().setFilters(new InputFilter[]{new jc()});
            ((ie) this.f21616j).f82682q.getEditText().setOnEditorActionListener(new uc(this));
        }
    }

    private void b3(AfcSettingBean afcSettingBean) {
        x2.b w02;
        androidx.appcompat.app.c cVar = this.f71208n;
        if ((cVar == null || !cVar.isShowing()) && getContext() != null && afcSettingBean.isEnable()) {
            View inflate = getLayoutInflater().inflate(R.layout.dialog_alert_custom_title, (ViewGroup) null);
            TextView textView = (TextView) inflate.findViewById(R.id.title);
            if (afcSettingBean.isCurrentLocationError()) {
                if (this.f71206l.add(D)) {
                    textView.setText(getString(R.string.wireless_afc_location_support_toast, ""));
                    w02 = new x2.b(getContext()).B(R.string.wireless_afc_turn_off_6g_network, new ac(this)).r(R.string.common_cancel, new bc());
                } else {
                    return;
                }
            } else if (afcSettingBean.isAfcAllFailure() && this.f71206l.add(E)) {
                textView.setText(getString(R.string.wireless_afc_obtain_status_failed, ""));
                w02 = new x2.b(getContext()).B(R.string.common_ok, new cc());
            } else {
                return;
            }
            this.f71208n = w02.f(inflate).O();
        }
    }

    private void d2() {
        String str;
        WirelessSettingAdvancedBean wirelessSettingAdvancedBean;
        if (!("none".equals(this.f71217w) || "owe".equals(this.f71217w))) {
            wirelessSettingAdvancedBean = this.f71219y;
            str = this.f71217w;
        } else if (this.f71218x == 1) {
            wirelessSettingAdvancedBean = this.f71219y;
            str = this.f71211q.q();
        } else {
            wirelessSettingAdvancedBean = this.f71219y;
            str = "wpa3";
        }
        wirelessSettingAdvancedBean.setEncryptionMode(str);
        X2(true);
        r3(this.f71219y.getEncryptionMode());
        if (((ie) this.f21616j).f82678m.getEditText() != null) {
            ((ie) this.f21616j).f82678m.getEditText().requestFocus();
            com.tplink.libtputility.platform.a.v(requireActivity());
        }
        p3();
    }

    private void d3() {
        new x2.b(requireContext()).m(R.string.wireless_disable_guest_network).B(R.string.common_continue_anyway, new dc(this)).r(R.string.common_cancel, new ec()).O();
    }

    /* access modifiers changed from: private */
    public void e2(boolean z10, boolean z11) {
        String text = ((ie) this.f21616j).f82682q.getText();
        String text2 = ("none".equals(this.f71219y.getEncryptionMode()) || "owe".equals(this.f71219y.getEncryptionMode())) ? "" : ((ie) this.f21616j).f82678m.getText();
        boolean l10 = z10 ? this.f71211q.l(text, z11, this.f71218x) : this.f71211q.i(text2, z11, this.f71219y.getEncryptionMode(), this.f71218x);
        boolean z12 = false;
        ie ieVar = (ie) this.f21616j;
        boolean z13 = !z10 ? !ieVar.f82682q.j0() || ((ie) this.f21616j).f82682q.k0() : !ieVar.f82678m.j0() || ((ie) this.f21616j).f82678m.k0();
        if (!z10) {
            i3(!TextUtils.isEmpty(text2) && text2.length() >= 8 && !this.f71211q.Z());
        }
        if (l10 && z13 && f2()) {
            z12 = true;
        }
        h2(Boolean.valueOf(z12));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00cd, code lost:
        r6.setErrorEnabled(false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00db, code lost:
        r6.setHelperText(getString(r0));
     */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0165  */
    /* JADX WARNING: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e3(java.lang.Integer r6) {
        /*
            r5 = this;
            r0 = 1
            r1 = 0
            if (r6 != 0) goto L_0x001c
            boolean r6 = r5.q2()
            if (r6 == 0) goto L_0x0011
            boolean r6 = r5.p2()
            if (r6 == 0) goto L_0x0011
            goto L_0x0012
        L_0x0011:
            r0 = r1
        L_0x0012:
            r5.f71209o = r0
            android.content.Context r6 = r5.requireContext()
            com.tplink.design.dialog.b.l(r6)
            return
        L_0x001c:
            int r6 = r6.intValue()
            r2 = -3504(0xfffffffffffff250, float:NaN)
            if (r6 == r2) goto L_0x0146
            r2 = -3503(0xfffffffffffff251, float:NaN)
            if (r6 == r2) goto L_0x0127
            r2 = -5
            if (r6 == r2) goto L_0x011a
            r2 = -4
            if (r6 == r2) goto L_0x0113
            r2 = -3
            if (r6 == r2) goto L_0x0106
            r2 = -2
            if (r6 == r2) goto L_0x00f9
            if (r6 == 0) goto L_0x00e4
            switch(r6) {
                case -16: goto L_0x00d2;
                case -15: goto L_0x00c7;
                case -14: goto L_0x00c0;
                case -13: goto L_0x00b6;
                default: goto L_0x0039;
            }
        L_0x0039:
            com.tplink.design.dialog.b.d()
            switch(r6) {
                case -11: goto L_0x00ab;
                case -10: goto L_0x00a6;
                case -9: goto L_0x009b;
                case -8: goto L_0x004f;
                default: goto L_0x003f;
            }
        L_0x003f:
            r6 = 2131961184(0x7f132560, float:1.9559058E38)
            java.lang.String r6 = r5.getString(r6)
            android.view.View r0 = r5.getView()
            nk.b.D(r6, r0)
            goto L_0x0159
        L_0x004f:
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r6 = r5.f71211q
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r2 = r5.f71219y
            java.lang.String r2 = r2.getEncryptionMode()
            boolean r2 = r6.s0(r2)
            T r3 = r5.f21616j
            gk.ie r3 = (gk.ie) r3
            com.tplink.design.text.TPIndicatorInnerErrorTextField r3 = r3.f82678m
            java.lang.String r3 = r3.getText()
            int r6 = r6.B(r2, r3)
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r2 = r5.f71211q
            boolean r2 = r2.Z()
            if (r2 == 0) goto L_0x0078
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r2 = r5.f71211q
            int r2 = r2.w()
            goto L_0x007a
        L_0x0078:
            r2 = 8
        L_0x007a:
            T r3 = r5.f21616j
            gk.ie r3 = (gk.ie) r3
            com.tplink.design.text.TPIndicatorInnerErrorTextField r3 = r3.f82678m
            r4 = 2
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4[r1] = r2
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r4[r0] = r6
            r6 = 2131958716(0x7f131bbc, float:1.9554052E38)
            java.lang.String r6 = r5.getString(r6, r4)
            r3.setError((java.lang.CharSequence) r6)
            goto L_0x0159
        L_0x009b:
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPInnerErrorTextField r6 = r6.f82682q
            r0 = 2131961222(0x7f132586, float:1.9559135E38)
            goto L_0x0152
        L_0x00a6:
            r5.g3()
            goto L_0x0159
        L_0x00ab:
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82678m
            r0 = 2131960565(0x7f1322f5, float:1.9557802E38)
            goto L_0x0152
        L_0x00b6:
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPInnerErrorTextField r6 = r6.f82682q
            r0 = 2131961271(0x7f1325b7, float:1.9559234E38)
            goto L_0x00db
        L_0x00c0:
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPInnerErrorTextField r6 = r6.f82682q
            goto L_0x00cd
        L_0x00c7:
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82678m
        L_0x00cd:
            r6.setErrorEnabled(r1)
            goto L_0x0159
        L_0x00d2:
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82678m
            r0 = 2131961242(0x7f13259a, float:1.9559175E38)
        L_0x00db:
            java.lang.String r0 = r5.getString(r0)
            r6.setHelperText(r0)
            goto L_0x0159
        L_0x00e4:
            com.tplink.design.dialog.b.d()
            boolean r6 = r5.f71209o
            if (r6 == 0) goto L_0x00f1
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r6 = r5.f71211q
            r6.K1(r1)
            goto L_0x0159
        L_0x00f1:
            androidx.fragment.app.FragmentActivity r6 = r5.requireActivity()
            r6.finish()
            goto L_0x0159
        L_0x00f9:
            com.tplink.design.dialog.b.d()
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPInnerErrorTextField r6 = r6.f82682q
            r0 = 2131961270(0x7f1325b6, float:1.9559232E38)
            goto L_0x0152
        L_0x0106:
            com.tplink.design.dialog.b.d()
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPInnerErrorTextField r6 = r6.f82682q
            r0 = 2131961272(0x7f1325b8, float:1.9559236E38)
            goto L_0x0152
        L_0x0113:
            com.tplink.design.dialog.b.d()
            r5.W2()
            goto L_0x0159
        L_0x011a:
            com.tplink.design.dialog.b.d()
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82678m
            r0 = 2131961243(0x7f13259b, float:1.9559177E38)
            goto L_0x0152
        L_0x0127:
            com.tplink.design.dialog.b.d()
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r6 = r5.f71211q
            boolean r6 = r6.H()
            if (r6 == 0) goto L_0x013c
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82678m
            r0 = 2131961236(0x7f132594, float:1.9559163E38)
            goto L_0x0152
        L_0x013c:
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82678m
            r0 = 2131961237(0x7f132595, float:1.9559165E38)
            goto L_0x0152
        L_0x0146:
            com.tplink.design.dialog.b.d()
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPInnerErrorTextField r6 = r6.f82682q
            r0 = 2131961221(0x7f132585, float:1.9559133E38)
        L_0x0152:
            java.lang.String r0 = r5.getString(r0)
            r6.setError((java.lang.CharSequence) r0)
        L_0x0159:
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82678m
            int r6 = r6.getVisibility()
            if (r6 == 0) goto L_0x016e
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82678m
            r6.setErrorEnabled(r1)
        L_0x016e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessSettingFragment.e3(java.lang.Integer):void");
    }

    private void f3() {
        new x2.b(requireContext()).m(R.string.wireless_encryption_none_onz_confirm_tips).B(R.string.iot_lights_device_not_compatible_continue_text, new sc(this)).r(R.string.common_cancel, new tc()).O();
    }

    private boolean g2() {
        String text = ((ie) this.f21616j).f82682q.getText();
        String text2 = ("none".equals(this.f71219y.getEncryptionMode()) || "owe".equals(this.f71219y.getEncryptionMode())) ? "" : ((ie) this.f21616j).f82678m.getText();
        this.f71220z = this.f71211q.l(text, false, this.f71218x) && this.f71211q.l(text, true, this.f71218x);
        boolean z10 = this.f71211q.i(text2, false, this.f71219y.getEncryptionMode(), this.f71218x) && this.f71211q.i(text2, true, this.f71219y.getEncryptionMode(), this.f71218x);
        this.A = z10;
        return this.f71220z && z10;
    }

    private void g3() {
        new x2.b(requireContext()).m(R.string.wireless_wpa3_owe_message).B(R.string.common_got_it_normal, new rc(this)).O();
    }

    private void h2(Boolean bool) {
        MenuItem menuItem = this.f71210p;
        if (menuItem != null) {
            menuItem.setEnabled(bool == null ? false : bool.booleanValue());
        }
    }

    private void h3() {
        new x2.b(requireContext(), 2132017852).m(R.string.parent_control_discard_change_message).B(R.string.parent_control_keep_editing, (DialogInterface.OnClickListener) null).r(R.string.parent_control_discard, new ad(this)).O();
    }

    /* access modifiers changed from: private */
    public void i3(boolean z10) {
        if (!this.f71211q.H()) {
            ((ie) this.f21616j).f82678m.y0(z10);
        }
    }

    /* access modifiers changed from: private */
    public void j2(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            this.f71207m.b(r0("tplink://modular.platform/feature/more/afc", (Bundle) null, (Integer) null));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x0147  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0150  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void j3(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            T r0 = r5.f21616j
            gk.ie r0 = (gk.ie) r0
            com.tplink.design.text.TPInnerErrorTextField r0 = r0.f82682q
            java.lang.String r0 = r0.getText()
            boolean r0 = java.util.Objects.equals(r0, r6)
            if (r0 == 0) goto L_0x0021
            T r0 = r5.f21616j
            gk.ie r0 = (gk.ie) r0
            com.tplink.design.text.TPIndicatorInnerErrorTextField r0 = r0.f82678m
            java.lang.String r0 = r0.getText()
            boolean r0 = java.util.Objects.equals(r0, r7)
            if (r0 == 0) goto L_0x0021
            return
        L_0x0021:
            T r0 = r5.f21616j
            gk.ie r0 = (gk.ie) r0
            com.tplink.design.text.TPInnerErrorTextField r0 = r0.f82682q
            r0.setText(r6)
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPInnerErrorTextField r6 = r6.f82682q
            r6.setSelectionEnd()
            boolean r6 = android.text.TextUtils.isEmpty(r7)
            r0 = 8
            r1 = 1
            r2 = 0
            if (r6 == 0) goto L_0x004c
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82678m
            java.lang.String r7 = ""
            r6.setText(r7)
            r5.i3(r2)
            goto L_0x0069
        L_0x004c:
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82678m
            r6.setText(r7)
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r6 = r5.f71211q
            boolean r6 = r6.Z()
            if (r6 != 0) goto L_0x0065
            int r6 = r7.length()
            if (r6 < r0) goto L_0x0065
            r6 = r1
            goto L_0x0066
        L_0x0065:
            r6 = r2
        L_0x0066:
            r5.i3(r6)
        L_0x0069:
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82678m
            r6.setSelectionEnd()
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r6 = r5.f71211q
            boolean r6 = r6.c0()
            r7 = 2131953206(0x7f130636, float:1.9542876E38)
            r3 = 2131958685(0x7f131b9d, float:1.955399E38)
            if (r6 == 0) goto L_0x00e8
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r6 = r5.f71211q
            boolean r6 = r6.Z()
            if (r6 == 0) goto L_0x00db
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r6 = r5.f71211q
            boolean r6 = r6.Z()
            if (r6 == 0) goto L_0x0096
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r6 = r5.f71211q
            int r0 = r6.w()
        L_0x0096:
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82678m
            android.widget.EditText r6 = r6.getEditText()
            java.lang.Object[] r4 = new java.lang.Object[r1]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4[r2] = r0
            java.lang.String r0 = r5.getString(r3, r4)
            r6.setHint(r0)
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82678m
            java.lang.String r7 = r5.getString(r7)
            r6.setPlaceholderTextLabel(r7)
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            android.widget.TextView r6 = r6.f82671f
            java.lang.Object[] r7 = new java.lang.Object[r1]
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r0 = r5.f71211q
            int r0 = r0.w()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7[r2] = r0
            r0 = 2131961244(0x7f13259c, float:1.955918E38)
            java.lang.String r7 = r5.getString(r0, r7)
            r6.setText(r7)
            goto L_0x0130
        L_0x00db:
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            android.widget.TextView r6 = r6.f82671f
            r7 = 2131961238(0x7f132596, float:1.9559167E38)
        L_0x00e4:
            r6.setText(r7)
            goto L_0x0130
        L_0x00e8:
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82678m
            android.widget.EditText r6 = r6.getEditText()
            if (r6 == 0) goto L_0x011a
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82678m
            android.widget.EditText r6 = r6.getEditText()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r2] = r0
            java.lang.String r0 = r5.getString(r3, r1)
            r6.setHint(r0)
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82678m
            java.lang.String r7 = r5.getString(r7)
            r6.setPlaceholderTextLabel(r7)
        L_0x011a:
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            android.widget.TextView r6 = r6.f82671f
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r7 = r5.f71211q
            boolean r7 = r7.H()
            if (r7 == 0) goto L_0x012c
            r7 = 2131961235(0x7f132593, float:1.9559161E38)
            goto L_0x00e4
        L_0x012c:
            r7 = 2131961240(0x7f132598, float:1.9559171E38)
            goto L_0x00e4
        L_0x0130:
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r6 = r5.f71211q
            boolean r6 = r6.c0()
            if (r6 != 0) goto L_0x0150
            com.tplink.tpm5.component.more.wireless.viewmodel.a3 r6 = r5.f71211q
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r7 = r5.f71219y
            java.lang.String r7 = r7.getEncryptionMode()
            boolean r6 = r6.s0(r7)
            if (r6 == 0) goto L_0x0147
            goto L_0x0150
        L_0x0147:
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82678m
            r7 = 64
            goto L_0x0158
        L_0x0150:
            T r6 = r5.f21616j
            gk.ie r6 = (gk.ie) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82678m
            r7 = 63
        L_0x0158:
            r6.setCounterMaxLength(r7)
            r5.g2()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessSettingFragment.j3(java.lang.String, java.lang.String):void");
    }

    private void k2(g<Intent> gVar) {
        Intent intent = new Intent(requireContext(), WirelessDetailSettingActivity.class);
        intent.putExtra("mode", 3);
        intent.putExtra(WirelessDetailSettingActivity.O2, this.f71215u);
        gVar.b(intent);
    }

    private void k3(boolean z10, boolean z11) {
        int i10 = 8;
        if (z10) {
            boolean X = this.f71211q.X();
            ie ieVar = (ie) this.f21616j;
            if (X) {
                ieVar.f82669d.setVisibility(0);
                ((ie) this.f21616j).f82681p.setVisibility(8);
                ((ie) this.f21616j).f82670e.setActionChecked(z11);
            } else {
                ieVar.f82681p.setVisibility(0);
                ((ie) this.f21616j).f82669d.setVisibility(8);
            }
            this.f71215u = z11;
            if (z11) {
                ((ie) this.f21616j).f82680o.setContentText((int) R.string.wireless_wifi_network_dedicated_backhaul);
            } else {
                ((ie) this.f21616j).f82680o.setContentText((int) R.string.advanced_dedicated_backhaul_title);
                TextView textView = ((ie) this.f21616j).f82676k;
                if (!X) {
                    i10 = 0;
                }
                textView.setVisibility(i10);
                return;
            }
        } else {
            ((ie) this.f21616j).f82669d.setVisibility(8);
            ((ie) this.f21616j).f82681p.setVisibility(8);
        }
        ((ie) this.f21616j).f82676k.setVisibility(8);
    }

    private void l2(boolean z10) {
        if (z10 && n2() && this.f71211q.e1()) {
            if (p2()) {
                if (this.f71211q.p1()) {
                    Z2();
                    return;
                }
            } else if (!o2()) {
                return;
            }
            V2();
        }
    }

    private void l3(String str) {
        if (this.f71211q.e0()) {
            if (!n2() && this.f71211q.b0()) {
                str = this.f71216v ? "owe" : "wpa2+wpa";
            }
            r3(str);
        }
    }

    private void m2() {
        if (this.f71211q.U()) {
            ((ie) this.f21616j).f82682q.setOnClickListener(new bd(this));
            ((ie) this.f21616j).f82678m.setOnClickListener(new cd(this));
        }
        ((ie) this.f21616j).f82668c.getRoot().setVisibility(this.f71211q.U() ? 0 : 8);
        ((ie) this.f21616j).f82677l.setOnClickListener(new dd(this));
    }

    private void m3(boolean z10, String str) {
        if (z10) {
            ((ie) this.f21616j).f82683r.setVisibility(0);
            ((ie) this.f21616j).f82678m.setVisibility(0);
            ((ie) this.f21616j).f82677l.setVisibility(8);
            ((ie) this.f21616j).f82671f.setVisibility(0);
            l3(str);
            ((ie) this.f21616j).f82672g.setVisibility(0);
            return;
        }
        ((ie) this.f21616j).f82683r.setVisibility(8);
        ((ie) this.f21616j).f82671f.setVisibility(8);
        ((ie) this.f21616j).f82674i.setVisibility(8);
        ((ie) this.f21616j).f82672g.setVisibility(8);
    }

    private boolean n2() {
        return this.f71218x == 3;
    }

    private void n3() {
        new x2.b(requireContext()).m(R.string.wireless_encryption_wpa3_wpa_confirm_tips).B(R.string.iot_lights_device_not_compatible_continue_text, new vc(this)).r(R.string.common_cancel, new wc()).O();
    }

    private boolean o2() {
        return !this.f71215u && this.f71211q.n1();
    }

    private boolean p2() {
        return this.f71215u && !this.f71211q.n1();
    }

    private void p3() {
        String text = "none".equals(this.f71219y.getEncryptionMode()) ? "" : ((ie) this.f21616j).f82678m.getText();
        boolean z10 = false;
        boolean i10 = this.f71211q.i(text, false, this.f71219y.getEncryptionMode(), this.f71218x);
        boolean z11 = !((ie) this.f21616j).f82682q.j0() || ((ie) this.f21616j).f82682q.k0();
        i3(!TextUtils.isEmpty(text) && text.length() >= 8 && !this.f71211q.Z());
        if (i10 && z11 && f2()) {
            z10 = true;
        }
        h2(Boolean.valueOf(z10));
    }

    private boolean q2() {
        if (this.f71211q.q1()) {
            return n2();
        }
        return false;
    }

    private void q3(boolean z10) {
        if (((ie) this.f21616j).f82682q.getEditText() != null) {
            ((ie) this.f21616j).f82682q.getEditText().setFocusableInTouchMode(z10);
        }
        if (((ie) this.f21616j).f82678m.getEditText() != null) {
            ((ie) this.f21616j).f82678m.getEditText().setFocusableInTouchMode(z10);
        }
        ((ie) this.f21616j).f82678m.setEndIconActivated(true);
        ((ie) this.f21616j).f82678m.setEndIconCheckable(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(View view, boolean z10) {
        if (!z10) {
            e2(false, true);
        }
        if (this.f71211q.H() && ((ie) this.f21616j).f82678m.getVisibility() == 0) {
            ((ie) this.f21616j).f82678m.z0(z10);
        }
    }

    private void r3(String str) {
        TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField;
        int i10;
        if (str == null) {
            str = "wpa2";
        }
        this.f71217w = str;
        this.f71219y.setEncryptionMode(str);
        if ("none".equals(str) || "owe".equals(str)) {
            ((ie) this.f21616j).f82677l.setVisibility(0);
            ((ie) this.f21616j).f82678m.setVisibility(4);
            ((ie) this.f21616j).f82678m.setErrorEnabled(false);
            if (this.f71211q.H()) {
                ((ie) this.f21616j).f82678m.z0(false);
            } else {
                ((ie) this.f21616j).f82678m.y0(false);
            }
            ((ie) this.f21616j).f82671f.setVisibility(8);
            s3();
            ((ie) this.f21616j).f82674i.setVisibility(0);
        } else {
            ((ie) this.f21616j).f82677l.setVisibility(8);
            ((ie) this.f21616j).f82678m.setVisibility(0);
            ((ie) this.f21616j).f82671f.setVisibility(0);
            ((ie) this.f21616j).f82674i.setVisibility(8);
        }
        if (this.f71211q.c0() || this.f71211q.s0(this.f71219y.getEncryptionMode())) {
            tPIndicatorInnerErrorTextField = ((ie) this.f21616j).f82678m;
            i10 = 63;
        } else {
            tPIndicatorInnerErrorTextField = ((ie) this.f21616j).f82678m;
            i10 = 64;
        }
        tPIndicatorInnerErrorTextField.setCounterMaxLength(i10);
        if (((ie) this.f21616j).f82678m.getEditText() != null) {
            ((ie) this.f21616j).f82678m.getEditText().setHint(getString(R.string.password_least_placeholder_text, 8));
            ((ie) this.f21616j).f82678m.setPlaceholderTextLabel(getString(R.string.common_password));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean s2(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(requireActivity());
        ((ie) this.f21616j).f82678m.getEditText().clearFocus();
        return true;
    }

    private void s3() {
        int i10;
        TextView textView;
        if (this.f71211q.H()) {
            ((ie) this.f21616j).f82678m.setPasswordTextIndicator(getString(R.string.common_password_tip, 8), getString(R.string.common_password_uppercase_letter), getString(R.string.common_password_lowercase_letter), getString(R.string.common_password_number), (String) null);
            ((ie) this.f21616j).f82674i.setText(R.string.wireless_password_biazil_tip);
            ((ie) this.f21616j).f82678m.z0(false);
            return;
        }
        if (this.f71211q.i0()) {
            textView = ((ie) this.f21616j).f82674i;
            i10 = R.string.wireless_none_password_onz_warning_tip_new;
        } else {
            textView = ((ie) this.f21616j).f82674i;
            i10 = R.string.wireless_none_password_warning_tip;
        }
        textView.setText(i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CharSequence t2(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        SpannableString spannableString = new SpannableString(charSequence.toString().replace("\n", ""));
        if (charSequence instanceof Spanned) {
            TextUtils.copySpansFrom((Spanned) charSequence, i10, Math.min(i11, spannableString.length()), (Class) null, spannableString, 0);
        }
        return spannableString;
    }

    /* access modifiers changed from: private */
    public void t3(WirelessInfoBean wirelessInfoBean) {
        if (!this.f71214t || !this.f71212r || this.f71213s) {
            boolean z10 = false;
            if (this.f71211q.j0()) {
                u3(false);
            } else {
                q3(!this.f71211q.U());
            }
            ((ie) this.f21616j).f82679n.setVisibility(this.f71211q.j0() ? 0 : 8);
            if (wirelessInfoBean != null) {
                WirelessHostBean wirelessHostBean = null;
                if (this.f71218x == 1) {
                    Boolean valueOf = wirelessInfoBean.getWirelessHost2G4() == null ? null : Boolean.valueOf(wirelessInfoBean.getWirelessHost2G4().isEnable());
                    Boolean valueOf2 = wirelessInfoBean.getWirelessHost5G1() == null ? null : Boolean.valueOf(wirelessInfoBean.getWirelessHost5G1().isEnable());
                    Boolean valueOf3 = wirelessInfoBean.getWirelessHost5G2() == null ? null : Boolean.valueOf(wirelessInfoBean.getWirelessHost5G2().isEnable());
                    this.f71219y.setEnable2G4(valueOf);
                    this.f71219y.setEnable5G1(valueOf2);
                    this.f71219y.setEnable5G2(valueOf3);
                    Boolean bool = Boolean.TRUE;
                    if (bool.equals(valueOf)) {
                        wirelessHostBean = wirelessInfoBean.getWirelessHost2G4();
                    } else if (bool.equals(valueOf2)) {
                        wirelessHostBean = wirelessInfoBean.getWirelessHost5G1();
                    } else if (bool.equals(valueOf3)) {
                        wirelessHostBean = wirelessInfoBean.getWirelessHost5G2();
                    }
                    if (wirelessHostBean == null) {
                        wirelessHostBean = wirelessInfoBean.getAnyWirelessHost();
                    }
                } else {
                    Boolean valueOf4 = wirelessInfoBean.getWirelessHost6G1() == null ? null : Boolean.valueOf(wirelessInfoBean.getWirelessHost6G1().isEnable());
                    Boolean valueOf5 = wirelessInfoBean.getWirelessHost6G2() == null ? null : Boolean.valueOf(wirelessInfoBean.getWirelessHost6G2().isEnable());
                    this.f71219y.setEnable6G1(valueOf4);
                    this.f71219y.setEnable6G2(valueOf5);
                    Boolean bool2 = Boolean.TRUE;
                    if (bool2.equals(valueOf4)) {
                        wirelessHostBean = wirelessInfoBean.getWirelessHost6G1();
                    } else if (bool2.equals(valueOf5)) {
                        wirelessHostBean = wirelessInfoBean.getWirelessHost6G2();
                    }
                    if (wirelessHostBean == null) {
                        wirelessHostBean = wirelessInfoBean.getWirelessHost6G();
                    }
                }
                WirelessSettingAdvancedBean wirelessSettingAdvancedBean = this.f71219y;
                if (wirelessHostBean != null && wirelessHostBean.isEnableHideSSID()) {
                    z10 = true;
                }
                wirelessSettingAdvancedBean.setHideSSID(z10);
                c3(wirelessHostBean);
                this.f71214t = true;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean u2(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(requireActivity());
        ((ie) this.f21616j).f82682q.getEditText().clearFocus();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(View view, boolean z10) {
        if (!z10) {
            e2(true, true);
        } else {
            ((ie) this.f21616j).f82682q.setSelectionEnd();
        }
    }

    /* access modifiers changed from: private */
    public void v3(Boolean bool) {
        if (this.f71215u && q2() && this.f71211q.p1()) {
            ExtensionsKt.a0(this.f71210p, Boolean.TRUE.equals(bool));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(View view) {
        if (this.B == null) {
            this.B = new c();
        }
        if (!this.B.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingFragment", "lambda$initManagerFeature$4", new Object[]{view}))) {
            e1(((ie) this.f21616j).getRoot());
        }
    }

    private void w3(boolean z10) {
        String text = ((ie) this.f21616j).f82682q.getText();
        String encryptionMode = (this.f71211q.q0() || this.f71211q.t0()) ? this.f71219y.getEncryptionMode() : null;
        String text2 = "none".equals(encryptionMode) || "owe".equals(encryptionMode) ? "" : ((ie) this.f21616j).f82678m.getText();
        if (this.f71218x == 1) {
            this.f71211q.H1(z10, text, text2, this.f71219y, encryptionMode);
        } else {
            this.f71211q.F1(z10, this.f71215u, text, text2, this.f71219y, encryptionMode);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(View view) {
        if (this.B == null) {
            this.B = new c();
        }
        if (!this.B.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingFragment", "lambda$initManagerFeature$5", new Object[]{view}))) {
            e1(((ie) this.f21616j).getRoot());
        }
    }

    private void x3() {
        if (!n2() || !o2()) {
            if ("wpa2+wpa".equals(this.f71219y.getEncryptionMode()) && this.f71211q.I()) {
                n3();
                return;
            } else if ("none".equals(this.f71219y.getEncryptionMode()) && this.f71211q.i0()) {
                f3();
                return;
            }
        } else if (!this.f71211q.X()) {
            d3();
            return;
        }
        w3(true);
        X2(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        if (this.B == null) {
            this.B = new c();
        }
        if (!this.B.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSettingFragment", "lambda$initManagerFeature$6", new Object[]{view}))) {
            if (this.f71211q.U()) {
                e1(((ie) this.f21616j).getRoot());
            } else {
                d2();
            }
        }
    }

    private void y3() {
        h2(Boolean.valueOf(g2() && f2()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        int c10 = activityResult.c();
        if (c10 == -1 && b10 != null) {
            X2(true);
            WirelessSettingAdvancedBean wirelessSettingAdvancedBean = (WirelessSettingAdvancedBean) b10.getSerializableExtra(WirelessAdvancedSettingActivity.f71132y1);
            this.f71219y = wirelessSettingAdvancedBean;
            if (!(wirelessSettingAdvancedBean == null || wirelessSettingAdvancedBean.getEncryptionMode() == null || this.f71219y.getEncryptionMode().equals(this.f71217w))) {
                String str = this.f71217w;
                r3(this.f71219y.getEncryptionMode());
                if (!"none".equals(this.f71219y.getEncryptionMode()) && !"owe".equals(this.f71219y.getEncryptionMode()) && ("none".equals(str) || "owe".equals(str))) {
                    ((ie) this.f21616j).f82678m.requestFocus();
                }
            }
            h2(Boolean.valueOf(f2()));
        } else if (c10 == 1004) {
            B3();
        }
    }

    private void z3(boolean z10) {
        FragmentContainerView fragmentContainerView;
        int i10;
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0 u10 = childFragmentManager.u();
        String str = C;
        Fragment s02 = childFragmentManager.s0(str);
        if (z10) {
            if (s02 == null || !s02.isAdded()) {
                u10.g(R.id.afc_status_fcv, childFragmentManager.G0().a(requireContext().getClassLoader(), str), str);
            } else {
                u10.T(s02);
            }
            fragmentContainerView = ((ie) this.f21616j).f82667b;
            i10 = 0;
        } else {
            if (s02 != null) {
                u10.B(s02);
            }
            fragmentContainerView = ((ie) this.f21616j).f82667b;
            i10 = 8;
        }
        fragmentContainerView.setVisibility(i10);
        u10.r();
    }

    /* access modifiers changed from: protected */
    /* renamed from: c2 */
    public ie q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ie.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void c3(WirelessHostBean wirelessHostBean) {
        String str;
        String str2;
        boolean z10;
        if (wirelessHostBean != null) {
            z10 = wirelessHostBean.isEnable();
            str2 = wirelessHostBean.getSsid();
            str = wirelessHostBean.getPassword();
            this.f71217w = wirelessHostBean.getEncryptionMode();
            this.f71219y.setEncryptionMode(wirelessHostBean.getEncryptionMode());
            this.f71216v = wirelessHostBean.isEnableWPA3();
        } else {
            str2 = "";
            z10 = false;
            str = str2;
        }
        if (this.f71218x == 1) {
            k3(false, false);
        } else if (z10) {
            k3(true, true);
        } else {
            k3(true, false);
            m3(false, this.f71217w);
            j3(str2, str);
            h2(Boolean.valueOf(f2()));
        }
        m3(true, this.f71217w);
        j3(str2, str);
        h2(Boolean.valueOf(f2()));
    }

    /* access modifiers changed from: protected */
    public void f1() {
        super.f1();
        this.f71211q.J1();
    }

    /* access modifiers changed from: protected */
    public boolean f2() {
        String text = ((ie) this.f21616j).f82682q.getText();
        String text2 = ("none".equals(this.f71219y.getEncryptionMode()) || "owe".equals(this.f71219y.getEncryptionMode())) ? "" : ((ie) this.f21616j).f82678m.getText();
        if (!n2()) {
            return this.f71211q.c1(text, text2, this.f71219y.getEncryptionMode(), this.f71219y);
        }
        a3 a3Var = this.f71211q;
        WirelessSettingAdvancedBean wirelessSettingAdvancedBean = this.f71219y;
        return a3Var.d1(text, text2, wirelessSettingAdvancedBean, wirelessSettingAdvancedBean.getEncryptionMode(), this.f71215u);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        this.f71211q.I1();
    }

    /* access modifiers changed from: protected */
    public void i2(g<Intent> gVar) {
        String str;
        sk.c cVar;
        if (this.f71218x == 1) {
            cVar = sk.c.k();
            str = a.C0470a.X1;
        } else {
            cVar = sk.c.k();
            str = a.C0470a.Y1;
        }
        cVar.u(a.b.K, str);
        this.f71219y.setHostNetwork(Boolean.TRUE);
        Intent intent = new Intent(requireContext(), WirelessAdvancedSettingActivity.class);
        intent.putExtra(WirelessAdvancedSettingActivity.f71132y1, this.f71219y);
        gVar.b(intent);
    }

    /* access modifiers changed from: protected */
    public void l1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.f71211q = (a3) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(a3.class);
        Y2();
        o3();
        com.tplink.design.util.accessibility.g.g(((ie) this.f28066b).f82677l).g();
    }

    public boolean m() {
        com.tplink.libtputility.platform.a.m(getActivity());
        if (getActivity() != null && Boolean.TRUE.equals(this.f71219y.getEnable2G4())) {
            getActivity().setResult(-1);
        }
        if (!(getActivity() == null || this.f71219y.getEncryptionMode() == null || (!this.f71219y.getEncryptionMode().contains("wpa2+wpa") && !this.f71219y.getEncryptionMode().contains("wpa2")))) {
            getActivity().setResult(-1);
        }
        if (this.f71210p == null || !f2()) {
            return super.m();
        }
        h3();
        return true;
    }

    /* access modifiers changed from: protected */
    public void o3() {
        this.f71211q.D().j(getViewLifecycleOwner(), new hc(this));
        this.f71211q.P0().j(getViewLifecycleOwner(), new ic(this));
        this.f71211q.U0().j(getViewLifecycleOwner(), new kc(this));
        this.f71211q.V0().j(getViewLifecycleOwner(), new lc(this));
        this.f71211q.z().j(getViewLifecycleOwner(), new mc(this));
        s3();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        if (getArguments() != null) {
            this.f71218x = getArguments().getInt("mode", 1);
        }
        this.f71219y.setCurrentNetworkMode(this.f71218x);
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.f71210p = findItem;
        findItem.setEnabled(f2());
        this.f71210p.setVisible(this.f71211q.r1());
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        com.tplink.libtputility.platform.a.m(requireActivity());
        return menuItem.getItemId() == R.id.common_save ? V2() : super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u3(boolean z10) {
        ((ie) this.f21616j).f82682q.setEnabled(z10);
        ((ie) this.f21616j).f82678m.setEnabled(z10);
        ((ie) this.f21616j).f82678m.setEndIconActivated(true);
        ((ie) this.f21616j).f82678m.setEndIconCheckable(true);
        ((ie) this.f21616j).f82677l.setEnabled(z10);
        ((ie) this.f21616j).f82672g.setEnabled(z10);
        ((ie) this.f21616j).f82672g.getTitle().setEnabled(z10);
        ((ie) this.f21616j).f82669d.setClickable(z10);
        ((ie) this.f21616j).f82681p.setClickable(z10);
        ((ie) this.f21616j).f82680o.setEnabled(z10);
        ((ie) this.f21616j).f82680o.getTitle().setEnabled(z10);
    }
}
