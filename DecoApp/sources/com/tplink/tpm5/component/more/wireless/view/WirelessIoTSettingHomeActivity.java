package com.tplink.tpm5.component.more.wireless.view;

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
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.design.text.TPIndicatorInnerErrorTextField;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.PowerModeAdvancedBean;
import com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessIoTBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.z1;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import gk.o3;
import java.util.ArrayList;
import sb.c;
import sb.d;

public class WirelessIoTSettingHomeActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public o3 Q = null;
    /* access modifiers changed from: private */
    public z1 S = null;
    private boolean V1 = false;
    private MenuItem W = null;
    /* access modifiers changed from: private */
    public String X;
    private String Y;
    private String Z;

    /* renamed from: b1  reason: collision with root package name */
    private final WirelessSettingAdvancedBean f71192b1 = new WirelessSettingAdvancedBean();

    /* renamed from: b2  reason: collision with root package name */
    private c f71193b2;

    /* renamed from: i1  reason: collision with root package name */
    private g<Intent> f71194i1;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f71195v1 = false;

    /* renamed from: x1  reason: collision with root package name */
    private boolean f71196x1 = false;

    /* renamed from: y1  reason: collision with root package name */
    private boolean f71197y1 = false;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            WirelessIoTSettingHomeActivity.this.Q2(true, false);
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
            if (WirelessIoTSettingHomeActivity.this.S.c0() || ((!obj.isEmpty() && !xd.b.j(obj)) || WirelessIoTSettingHomeActivity.this.S.s0(WirelessIoTSettingHomeActivity.this.X))) {
                tPIndicatorInnerErrorTextField = WirelessIoTSettingHomeActivity.this.Q.f84049j;
                i10 = 63;
            } else {
                tPIndicatorInnerErrorTextField = WirelessIoTSettingHomeActivity.this.Q.f84049j;
                i10 = 64;
            }
            tPIndicatorInnerErrorTextField.setCounterMaxLength(i10);
            if (obj.isEmpty()) {
                WirelessIoTSettingHomeActivity.this.A3();
            }
            WirelessIoTSettingHomeActivity.this.Q2(false, false);
            if (obj.length() < 8) {
                WirelessIoTSettingHomeActivity.this.I3(false);
                return;
            }
            PwdLUDSScoreUtil.Level r10 = PwdLUDSScoreUtil.r(obj);
            WirelessIoTSettingHomeActivity.this.Q.f84049j.setPasswordIndicator(WirelessIoTSettingHomeActivity.this.getString(PwdLUDSScoreUtil.s(r10)), r10.getMinValue());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public void A3() {
        if (this.Q.f84049j.getEditText() != null) {
            this.Q.f84049j.getEditText().setHint(getString(R.string.password_least_placeholder_text, new Object[]{Integer.valueOf(this.S.Z() ? this.S.w() : 8)}));
        }
    }

    private void B3() {
        boolean Z2 = this.S.Z();
        int i10 = R.string.wireless_psw_length_too_short;
        if (Z2) {
            String string = getString(R.string.wireless_psw_length_isp_too_short_tip_strong, new Object[]{Integer.valueOf(this.S.w())});
            TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = this.Q.f84049j;
            if (!this.S.c0()) {
                string = getString(R.string.wireless_psw_length_too_short);
            }
            tPIndicatorInnerErrorTextField.setError((CharSequence) string);
            return;
        }
        TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField2 = this.Q.f84049j;
        if (this.S.c0()) {
            i10 = R.string.wireless_psw_length_isp_too_short_tip;
        }
        tPIndicatorInnerErrorTextField2.setError((CharSequence) getString(i10));
    }

    private void C3() {
        Boolean enable5G1 = this.f71192b1.getEnable5G1();
        Boolean enable5G2 = this.f71192b1.getEnable5G2();
        Boolean bool = Boolean.TRUE;
        if (bool.equals(this.f71192b1.getEnable2G4())) {
            this.Z = getString((!bool.equals(enable5G1) || !bool.equals(enable5G2)) ? bool.equals(enable5G1) ? enable5G2 == null ? R.string.wireless_band_2_5_content : R.string.wireless_band_2_51_content : bool.equals(enable5G2) ? R.string.wireless_band_2_52_content : R.string.wireless_select_band_2_4 : R.string.wireless_band_2_51_52_content);
            this.Q.f84055p.setContentText(this.Z);
        }
    }

    private void D3() {
        this.Q.f84057r.setVisibility(0);
        this.Q.f84056q.setOnClickListener(new la(this));
        P3(false);
    }

    private void E3() {
        this.Q.f84057r.setVisibility(8);
        P3(true);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00a9, code lost:
        r5.setErrorEnabled(false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b4, code lost:
        r5.setHelperText(getString(r0));
     */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void F3(java.lang.Integer r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L_0x0006
            com.tplink.design.dialog.b.l(r4)
            return
        L_0x0006:
            int r5 = r5.intValue()
            r0 = -3504(0xfffffffffffff250, float:NaN)
            r1 = 0
            if (r5 == r0) goto L_0x0106
            r0 = -3503(0xfffffffffffff251, float:NaN)
            if (r5 == r0) goto L_0x00eb
            r0 = -5
            if (r5 == r0) goto L_0x00e0
            r0 = -4
            if (r5 == r0) goto L_0x00d9
            r0 = -3
            if (r5 == r0) goto L_0x00ce
            r0 = -2
            if (r5 == r0) goto L_0x00c3
            if (r5 == 0) goto L_0x00bc
            switch(r5) {
                case -16: goto L_0x00ad;
                case -15: goto L_0x00a5;
                case -14: goto L_0x00a0;
                case -13: goto L_0x0098;
                default: goto L_0x0024;
            }
        L_0x0024:
            com.tplink.design.dialog.b.d()
            switch(r5) {
                case -11: goto L_0x008f;
                case -10: goto L_0x008a;
                case -9: goto L_0x0081;
                case -8: goto L_0x003c;
                default: goto L_0x002a;
            }
        L_0x002a:
            r5 = 2131961184(0x7f132560, float:1.9559058E38)
            java.lang.String r5 = r4.getString(r5)
            gk.o3 r0 = r4.Q
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r0.getRoot()
            nk.b.D(r5, r0)
            goto L_0x0117
        L_0x003c:
            com.tplink.tpm5.component.more.wireless.viewmodel.z1 r5 = r4.S
            java.lang.String r0 = r4.X
            boolean r0 = r5.s0(r0)
            gk.o3 r2 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r2 = r2.f84049j
            java.lang.String r2 = r2.getText()
            int r5 = r5.B(r0, r2)
            com.tplink.tpm5.component.more.wireless.viewmodel.z1 r0 = r4.S
            boolean r0 = r0.Z()
            if (r0 == 0) goto L_0x005f
            com.tplink.tpm5.component.more.wireless.viewmodel.z1 r0 = r4.S
            int r0 = r0.w()
            goto L_0x0061
        L_0x005f:
            r0 = 8
        L_0x0061:
            gk.o3 r2 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r2 = r2.f84049j
            r3 = 2
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3[r1] = r0
            r0 = 1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r3[r0] = r5
            r5 = 2131958716(0x7f131bbc, float:1.9554052E38)
            java.lang.String r5 = r4.getString(r5, r3)
            r2.setError((java.lang.CharSequence) r5)
            goto L_0x0117
        L_0x0081:
            gk.o3 r5 = r4.Q
            com.tplink.design.text.TPInnerErrorTextField r5 = r5.f84051l
            r0 = 2131961222(0x7f132586, float:1.9559135E38)
            goto L_0x0110
        L_0x008a:
            r4.H3()
            goto L_0x0117
        L_0x008f:
            gk.o3 r5 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r5 = r5.f84049j
            r0 = 2131960565(0x7f1322f5, float:1.9557802E38)
            goto L_0x0110
        L_0x0098:
            gk.o3 r5 = r4.Q
            com.tplink.design.text.TPInnerErrorTextField r5 = r5.f84051l
            r0 = 2131961271(0x7f1325b7, float:1.9559234E38)
            goto L_0x00b4
        L_0x00a0:
            gk.o3 r5 = r4.Q
            com.tplink.design.text.TPInnerErrorTextField r5 = r5.f84051l
            goto L_0x00a9
        L_0x00a5:
            gk.o3 r5 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r5 = r5.f84049j
        L_0x00a9:
            r5.setErrorEnabled(r1)
            goto L_0x0117
        L_0x00ad:
            gk.o3 r5 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r5 = r5.f84049j
            r0 = 2131961242(0x7f13259a, float:1.9559175E38)
        L_0x00b4:
            java.lang.String r0 = r4.getString(r0)
            r5.setHelperText(r0)
            goto L_0x0117
        L_0x00bc:
            com.tplink.design.dialog.b.d()
            r4.finish()
            goto L_0x0117
        L_0x00c3:
            com.tplink.design.dialog.b.d()
            gk.o3 r5 = r4.Q
            com.tplink.design.text.TPInnerErrorTextField r5 = r5.f84051l
            r0 = 2131961270(0x7f1325b6, float:1.9559232E38)
            goto L_0x0110
        L_0x00ce:
            com.tplink.design.dialog.b.d()
            gk.o3 r5 = r4.Q
            com.tplink.design.text.TPInnerErrorTextField r5 = r5.f84051l
            r0 = 2131961272(0x7f1325b8, float:1.9559236E38)
            goto L_0x0110
        L_0x00d9:
            com.tplink.design.dialog.b.d()
            r4.B3()
            goto L_0x0117
        L_0x00e0:
            com.tplink.design.dialog.b.d()
            gk.o3 r5 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r5 = r5.f84049j
            r0 = 2131961243(0x7f13259b, float:1.9559177E38)
            goto L_0x0110
        L_0x00eb:
            com.tplink.design.dialog.b.d()
            com.tplink.tpm5.component.more.wireless.viewmodel.z1 r5 = r4.S
            boolean r5 = r5.H()
            if (r5 == 0) goto L_0x00fe
            gk.o3 r5 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r5 = r5.f84049j
            r0 = 2131961236(0x7f132594, float:1.9559163E38)
            goto L_0x0110
        L_0x00fe:
            gk.o3 r5 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r5 = r5.f84049j
            r0 = 2131961237(0x7f132595, float:1.9559165E38)
            goto L_0x0110
        L_0x0106:
            com.tplink.design.dialog.b.d()
            gk.o3 r5 = r4.Q
            com.tplink.design.text.TPInnerErrorTextField r5 = r5.f84051l
            r0 = 2131961221(0x7f132585, float:1.9559133E38)
        L_0x0110:
            java.lang.String r0 = r4.getString(r0)
            r5.setError((java.lang.CharSequence) r0)
        L_0x0117:
            gk.o3 r5 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r5 = r5.f84049j
            int r5 = r5.getVisibility()
            if (r5 == 0) goto L_0x0128
            gk.o3 r5 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r5 = r5.f84049j
            r5.setErrorEnabled(r1)
        L_0x0128:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessIoTSettingHomeActivity.F3(java.lang.Integer):void");
    }

    private void G3() {
        new x2.b(this).m(R.string.wireless_encryption_none_onz_confirm_tips).B(R.string.iot_lights_device_not_compatible_continue_text, new ea(this)).r(R.string.common_cancel, new fa()).O();
    }

    private void H3() {
        new x2.b(this).m(R.string.wireless_wpa3_owe_message).B(R.string.common_got_it_normal, new ga(this)).O();
    }

    /* access modifiers changed from: private */
    public void I3(boolean z10) {
        if (!this.S.H()) {
            this.Q.f84049j.y0(z10);
        }
    }

    private void J3() {
        new x2.b(this).m(R.string.wireless_encryption_wpa3_wpa_confirm_tips).B(R.string.iot_lights_device_not_compatible_continue_text, new xa(this)).r(R.string.common_cancel, new da()).O();
    }

    private void K3() {
        String text = "none".equals(this.X) ? "" : this.Q.f84049j.getText();
        boolean z10 = false;
        boolean i10 = this.S.i(text, false, this.X, 5);
        boolean z11 = !this.Q.f84051l.j0() || this.Q.f84051l.k0();
        I3(!TextUtils.isEmpty(text) && text.length() >= 8 && !this.S.Z());
        if (i10 && z11 && R2()) {
            z10 = true;
        }
        T2(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: private */
    public void L3(EcoModeAdvancedBean ecoModeAdvancedBean) {
        if (ecoModeAdvancedBean != null) {
            boolean equals = Boolean.TRUE.equals(ecoModeAdvancedBean.getActive());
            PowerModeAdvancedBean powerModeBean = ecoModeAdvancedBean.getPowerModeBean();
            if (!this.S.R() ? !equals || powerModeBean == null || !"super_low_power".equals(powerModeBean.getType()) : !ecoModeAdvancedBean.isEcoAutoLevel3()) {
                E3();
            } else {
                D3();
            }
        }
    }

    private void M3() {
        TextView textView;
        int i10;
        if (this.S.H()) {
            this.Q.f84049j.setPasswordTextIndicator(getString(R.string.common_password_tip, new Object[]{8}), getString(R.string.common_password_uppercase_letter), getString(R.string.common_password_lowercase_letter), getString(R.string.common_password_number), (String) null);
            this.Q.f84049j.z0(false);
            textView = this.Q.f84054o;
            i10 = R.string.wireless_password_biazil_tip;
        } else if (this.S.i0()) {
            textView = this.Q.f84054o;
            i10 = R.string.wireless_none_password_onz_warning_tip_new;
        } else {
            textView = this.Q.f84054o;
            i10 = R.string.wireless_none_password_warning_tip;
        }
        textView.setText(i10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0044, code lost:
        if (r9 != false) goto L_0x0075;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0073, code lost:
        if (r9 != false) goto L_0x0075;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0077, code lost:
        r9 = 0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ae A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00af  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void N3(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessIoTBean r9) {
        /*
            r8 = this;
            r0 = 1
            r1 = 0
            if (r9 == 0) goto L_0x0115
            java.lang.String r2 = r9.getPassword()
            java.lang.String r3 = r9.getSsid()
            com.tplink.tpm5.component.more.wireless.viewmodel.z1 r4 = r8.S
            boolean r4 = r4.b0()
            r5 = 8
            if (r4 == 0) goto L_0x0047
            boolean r4 = r9.isEnableWPA3()
            java.lang.String r6 = "wpa2+wpa"
            java.lang.String r7 = "owe"
            if (r4 == 0) goto L_0x0022
            r4 = r7
            goto L_0x0023
        L_0x0022:
            r4 = r6
        L_0x0023:
            r8.X = r4
            boolean r9 = r9.isEnableWPA3()
            if (r9 == 0) goto L_0x002c
            r6 = r7
        L_0x002c:
            r8.Y = r6
            java.lang.String r9 = r8.X
            boolean r9 = r7.equals(r9)
            gk.o3 r4 = r8.Q
            android.widget.TextView r4 = r4.f84054o
            if (r9 == 0) goto L_0x003c
            r6 = r1
            goto L_0x003d
        L_0x003c:
            r6 = r5
        L_0x003d:
            r4.setVisibility(r6)
            gk.o3 r4 = r8.Q
            android.widget.TextView r4 = r4.f84048i
            if (r9 == 0) goto L_0x0077
            goto L_0x0075
        L_0x0047:
            com.tplink.tpm5.component.more.wireless.viewmodel.z1 r4 = r8.S
            boolean r4 = r4.q0()
            if (r4 == 0) goto L_0x008b
            java.lang.String r4 = r9.getEncryptionMode()
            r8.X = r4
            java.lang.String r9 = r9.getEncryptionMode()
            r8.Y = r9
            java.lang.String r9 = "none"
            java.lang.String r4 = r8.X
            boolean r9 = r9.equals(r4)
            gk.o3 r4 = r8.Q
            android.widget.TextView r4 = r4.f84054o
            if (r9 == 0) goto L_0x006b
            r6 = r1
            goto L_0x006c
        L_0x006b:
            r6 = r5
        L_0x006c:
            r4.setVisibility(r6)
            gk.o3 r4 = r8.Q
            android.widget.TextView r4 = r4.f84048i
            if (r9 == 0) goto L_0x0077
        L_0x0075:
            r9 = r5
            goto L_0x0078
        L_0x0077:
            r9 = r1
        L_0x0078:
            r4.setVisibility(r9)
            com.tplink.tpm5.component.more.wireless.viewmodel.z1 r9 = r8.S
            java.lang.String r4 = r8.X
            int r9 = r9.t(r4)
            gk.o3 r4 = r8.Q
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f84059t
            r4.setContentText((int) r9)
            goto L_0x0092
        L_0x008b:
            gk.o3 r9 = r8.Q
            com.tplink.design.card.TPConstraintCardView r9 = r9.f84045f
            r9.setVisibility(r5)
        L_0x0092:
            gk.o3 r9 = r8.Q
            com.tplink.design.text.TPInnerErrorTextField r9 = r9.f84051l
            java.lang.String r9 = r9.getText()
            boolean r9 = java.util.Objects.equals(r9, r3)
            if (r9 == 0) goto L_0x00af
            gk.o3 r9 = r8.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r9 = r9.f84049j
            java.lang.String r9 = r9.getText()
            boolean r9 = java.util.Objects.equals(r9, r2)
            if (r9 == 0) goto L_0x00af
            return
        L_0x00af:
            boolean r9 = android.text.TextUtils.isEmpty(r2)
            r4 = 4
            if (r9 == 0) goto L_0x00c8
            gk.o3 r9 = r8.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r9 = r9.f84049j
            r9.setVisibility(r4)
            gk.o3 r9 = r8.Q
            android.widget.TextView r9 = r9.f84046g
            r9.setVisibility(r1)
            r8.Y2()
            goto L_0x00e4
        L_0x00c8:
            gk.o3 r9 = r8.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r9 = r9.f84049j
            r9.setVisibility(r1)
            gk.o3 r9 = r8.Q
            android.widget.TextView r9 = r9.f84046g
            r9.setVisibility(r4)
            gk.o3 r9 = r8.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r9 = r9.f84049j
            r9.setText(r2)
            gk.o3 r9 = r8.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r9 = r9.f84049j
            r9.setSelectionEnd()
        L_0x00e4:
            com.tplink.tpm5.component.more.wireless.viewmodel.z1 r9 = r8.S
            boolean r9 = r9.Z()
            if (r9 != 0) goto L_0x00fa
            boolean r9 = android.text.TextUtils.isEmpty(r2)
            if (r9 != 0) goto L_0x00fa
            int r9 = r2.length()
            if (r9 < r5) goto L_0x00fa
            r9 = r0
            goto L_0x00fb
        L_0x00fa:
            r9 = r1
        L_0x00fb:
            r8.I3(r9)
            boolean r9 = android.text.TextUtils.isEmpty(r3)
            if (r9 != 0) goto L_0x0112
            gk.o3 r9 = r8.Q
            com.tplink.design.text.TPInnerErrorTextField r9 = r9.f84051l
            r9.setText(r3)
            gk.o3 r9 = r8.Q
            com.tplink.design.text.TPInnerErrorTextField r9 = r9.f84051l
            r9.setSelectionEnd()
        L_0x0112:
            r8.S2()
        L_0x0115:
            com.tplink.tpm5.component.more.wireless.viewmodel.z1 r9 = r8.S
            boolean r9 = r9.c0()
            if (r9 == 0) goto L_0x014d
            com.tplink.tpm5.component.more.wireless.viewmodel.z1 r9 = r8.S
            boolean r9 = r9.Z()
            if (r9 == 0) goto L_0x0142
            java.lang.Object[] r9 = new java.lang.Object[r0]
            com.tplink.tpm5.component.more.wireless.viewmodel.z1 r0 = r8.S
            int r0 = r0.w()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r9[r1] = r0
            r0 = 2131961244(0x7f13259c, float:1.955918E38)
            java.lang.String r9 = r8.getString(r0, r9)
            gk.o3 r0 = r8.Q
            android.widget.TextView r0 = r0.f84048i
            r0.setText(r9)
            goto L_0x0161
        L_0x0142:
            gk.o3 r9 = r8.Q
            android.widget.TextView r9 = r9.f84048i
            r0 = 2131961238(0x7f132596, float:1.9559167E38)
        L_0x0149:
            r9.setText(r0)
            goto L_0x0161
        L_0x014d:
            gk.o3 r9 = r8.Q
            android.widget.TextView r9 = r9.f84048i
            com.tplink.tpm5.component.more.wireless.viewmodel.z1 r0 = r8.S
            boolean r0 = r0.H()
            if (r0 == 0) goto L_0x015d
            r0 = 2131961235(0x7f132593, float:1.9559161E38)
            goto L_0x0149
        L_0x015d:
            r0 = 2131961240(0x7f132598, float:1.9559171E38)
            goto L_0x0149
        L_0x0161:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessIoTSettingHomeActivity.N3(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessIoTBean):void");
    }

    /* access modifiers changed from: private */
    public void O3(WirelessInfoBean wirelessInfoBean) {
        if (!this.f71196x1 || !this.f71195v1) {
            if (this.S.Q()) {
                P3(!this.S.j0());
            } else {
                boolean z10 = this.S.M0().size() > 1;
                this.Q.f84059t.setEnabled(z10);
                this.Q.f84059t.getTitle().setEnabled(z10);
            }
            if (wirelessInfoBean == null) {
                this.Q.f84041b.setActionChecked(false);
                N3((WirelessIoTBean) null);
            } else {
                this.Q.f84041b.setActionChecked(wirelessInfoBean.isWirelessIoTBandEnable());
                WirelessIoTBean anyWirelessIoT = wirelessInfoBean.getAnyWirelessIoT();
                if (this.S.p0()) {
                    Boolean wirelessIoTBand2G4Enable = wirelessInfoBean.getWirelessIoTBand2G4Enable();
                    Boolean wirelessIoTBand5G1Enable = wirelessInfoBean.getWirelessIoTBand5G1Enable();
                    Boolean wirelessIoTBand5G2Enable = wirelessInfoBean.getWirelessIoTBand5G2Enable();
                    this.f71192b1.setEnable2G4(wirelessIoTBand2G4Enable);
                    this.f71192b1.setEnable5G1(wirelessIoTBand5G1Enable);
                    this.f71192b1.setEnable5G2(wirelessIoTBand5G2Enable);
                    C3();
                } else {
                    this.Q.f84055p.setVisibility(8);
                }
                N3(anyWirelessIoT);
                this.f71196x1 = true;
            }
            T2(Boolean.valueOf(R2()));
        }
    }

    private void P2() {
        this.Q.f84046g.setVisibility(4);
        this.Q.f84049j.setVisibility(0);
        if ("none".equals(this.X)) {
            this.X = "wpa2+wpa";
            this.Q.f84059t.setContentText(this.S.t("wpa2+wpa"));
            this.Q.f84054o.setVisibility(8);
            this.Q.f84048i.setVisibility(0);
        }
        this.f71195v1 = true;
        A3();
        if (this.Q.f84049j.getEditText() != null) {
            this.Q.f84049j.getEditText().requestFocus();
            com.tplink.libtputility.platform.a.v(this);
        }
        K3();
    }

    private void P3(boolean z10) {
        this.Q.f84041b.setEnabled(z10);
        this.Q.f84041b.setEnabled(z10);
        this.Q.f84051l.setEnabled(z10);
        this.Q.f84049j.setEnabled(z10);
        boolean z11 = true;
        this.Q.f84049j.setEndIconActivated(true);
        this.Q.f84049j.setEndIconCheckable(true);
        this.Q.f84046g.setEnabled(z10);
        boolean z12 = this.S.M0().size() > 1;
        this.Q.f84059t.setEnabled(z10 && z12);
        TextView title = this.Q.f84059t.getTitle();
        if (!z10 || !z12) {
            z11 = false;
        }
        title.setEnabled(z11);
        this.Q.f84055p.setEnabled(z10);
        this.Q.f84055p.getTitle().setEnabled(z10);
    }

    /* access modifiers changed from: private */
    public void Q2(boolean z10, boolean z11) {
        String text = this.Q.f84051l.getText();
        String text2 = "none".equals(this.X) ? "" : this.Q.f84049j.getText();
        boolean l10 = z10 ? this.S.l(text, z11, 5) : this.S.i(text2, z11, this.X, 5);
        boolean z12 = false;
        o3 o3Var = this.Q;
        boolean z13 = !z10 ? !o3Var.f84051l.j0() || this.Q.f84051l.k0() : !o3Var.f84049j.j0() || this.Q.f84049j.k0();
        if (!z10) {
            I3(!TextUtils.isEmpty(text2) && text2.length() >= 8 && !this.S.Z());
        }
        if (l10 && z13 && R2()) {
            z12 = true;
        }
        T2(Boolean.valueOf(z12));
    }

    private void Q3(boolean z10) {
        String text = this.Q.f84051l.getText();
        String str = this.X;
        String str2 = str == null ? "none" : str;
        this.S.Z0(text, "none".equals(str2) ? "" : this.Q.f84049j.getText(), z10, str2, this.f71192b1);
        R3();
    }

    private boolean R2() {
        return this.S.R0(this.Q.f84041b.I(), this.Q.f84051l.getText(), "none".equals(this.X) ? "" : this.Q.f84049j.getText(), this.X, this.f71192b1);
    }

    private void R3() {
        T2(Boolean.valueOf(S2() && R2()));
    }

    private boolean S2() {
        String text = this.Q.f84051l.getText();
        String text2 = "none".equals(this.X) ? "" : this.Q.f84049j.getText();
        this.f71197y1 = this.S.l(text, false, 5) && this.S.l(text, true, 5);
        boolean z10 = this.S.i(text2, false, this.X, 5) && this.S.i(text2, true, this.X, 5);
        this.V1 = z10;
        return this.f71197y1 && z10;
    }

    private void S3(String str) {
        if (EnumConnectionType.BAND2_4.getConnectionType().equals(str)) {
            this.f71192b1.setEnable2G4(Boolean.TRUE);
        } else if (EnumConnectionType.BAND5_1.getConnectionType().equals(str)) {
            this.f71192b1.setEnable5G1(Boolean.TRUE);
        } else if (EnumConnectionType.BAND5_2.getConnectionType().equals(str)) {
            this.f71192b1.setEnable5G2(Boolean.TRUE);
        }
    }

    private void T2(Boolean bool) {
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            menuItem.setEnabled(bool == null ? false : bool.booleanValue());
        }
    }

    private void U2() {
        Bundle bundle = new Bundle();
        bundle.putString("entry", a.c.f59419o4);
        this.f71194i1.b(v1("tplink://modular.platform/feature/more/ecomode", bundle, (Integer) null));
    }

    private void V2(g<Intent> gVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Boolean enable2G4 = this.f71192b1.getEnable2G4();
        Boolean enable5G1 = this.f71192b1.getEnable5G1();
        Boolean enable5G2 = this.f71192b1.getEnable5G2();
        if (enable2G4 != null) {
            EnumConnectionType enumConnectionType = EnumConnectionType.BAND2_4;
            arrayList.add(enumConnectionType.getConnectionType());
            if (enable2G4.booleanValue()) {
                arrayList2.add(enumConnectionType.getConnectionType());
            }
        }
        if (enable5G1 != null) {
            EnumConnectionType enumConnectionType2 = EnumConnectionType.BAND5_1;
            arrayList.add(enumConnectionType2.getConnectionType());
            if (enable5G1.booleanValue()) {
                arrayList2.add(enumConnectionType2.getConnectionType());
            }
        }
        if (enable5G2 != null) {
            EnumConnectionType enumConnectionType3 = EnumConnectionType.BAND5_2;
            arrayList.add(enumConnectionType3.getConnectionType());
            if (enable5G2.booleanValue()) {
                arrayList2.add(enumConnectionType3.getConnectionType());
            }
        }
        Intent intent = new Intent(this, WirelessBandsActivity.class);
        intent.putStringArrayListExtra(WirelessBandsActivity.Y, new ArrayList(arrayList));
        intent.putExtra(WirelessBandsActivity.X, WirelessBandsActivity.P);
        intent.putStringArrayListExtra(WirelessBandsActivity.Z, new ArrayList(arrayList2));
        gVar.b(intent);
    }

    private void W2(g<Intent> gVar) {
        Intent intent = new Intent(this, WirelessIoTAdvanceSettingActivity.class);
        intent.putExtra(z1.f71924x1, z1.f71925y1);
        intent.putExtra(z1.f71922i1, this.X);
        gVar.b(intent);
    }

    private void X2(@NonNull Intent intent) {
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra(WirelessBandsActivity.Z);
        if (stringArrayListExtra != null && !stringArrayListExtra.isEmpty()) {
            if (this.f71192b1.getEnable2G4() != null) {
                this.f71192b1.setEnable2G4(Boolean.FALSE);
            }
            if (this.f71192b1.getEnable5G1() != null) {
                this.f71192b1.setEnable5G1(Boolean.FALSE);
            }
            if (this.f71192b1.getEnable5G2() != null) {
                this.f71192b1.setEnable5G2(Boolean.FALSE);
            }
            for (String S3 : stringArrayListExtra) {
                S3(S3);
            }
            this.f71195v1 = true;
            C3();
            R3();
        }
    }

    private void Y2() {
        if (this.S.H()) {
            this.Q.f84049j.z0(false);
        } else {
            this.Q.f84049j.y0(false);
        }
    }

    private void Z2() {
        this.Q.f84051l.V(new a());
        this.Q.f84051l.T(new ha(this));
        if (this.Q.f84051l.getEditText() != null) {
            this.Q.f84051l.getEditText().setOnEditorActionListener(new ia(this));
        }
        this.Q.f84049j.V(new b());
        this.Q.f84049j.T(new ja(this));
        if (this.Q.f84049j.getEditText() != null) {
            this.Q.f84049j.getEditText().setImeOptions(6);
            this.Q.f84049j.getEditText().setOnEditorActionListener(new ka(this));
        }
    }

    private void a3() {
        this.Q.f84053n.getRoot().setVisibility(this.S.Y() ? 0 : 8);
        if (this.Q.f84051l.getEditText() != null) {
            this.Q.f84051l.getEditText().setFocusableInTouchMode(!this.S.Y());
        }
        if (this.Q.f84049j.getEditText() != null) {
            this.Q.f84049j.getEditText().setFocusableInTouchMode(!this.S.Y());
        }
        if (this.S.Y()) {
            this.Q.f84051l.setOnClickListener(new va(this));
            this.Q.f84049j.setOnClickListener(new wa(this));
        }
    }

    private void b3() {
        l2(R.string.wireless_iot_network);
        g<Intent> x32 = x3();
        g<Intent> w32 = w3();
        this.Q.f84041b.setActionCheckedChangeListener(new ra(this));
        this.Q.f84059t.setOnClickListener(new sa(this, x32));
        this.Q.f84055p.setOnClickListener(new ta(this, w32));
        this.Q.f84046g.setOnClickListener(new ua(this));
        Z2();
        M3();
        a3();
        com.tplink.design.util.accessibility.g.g(this.Q.f84046g).g();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(View view, boolean z10) {
        if (!z10) {
            Q2(true, true);
        } else {
            this.Q.f84051l.setSelectionEnd();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean d3(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(this);
        this.Q.f84051l.getEditText().clearFocus();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(View view, boolean z10) {
        if (!z10) {
            Q2(false, true);
        }
        if (this.S.H() && this.Q.f84049j.getVisibility() == 0) {
            this.Q.f84049j.z0(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean f3(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(this);
        this.Q.f84049j.getEditText().clearFocus();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(View view) {
        if (this.f71193b2 == null) {
            this.f71193b2 = new c();
        }
        if (!this.f71193b2.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessIoTSettingHomeActivity", "lambda$initManagerFeature$4", new Object[]{view}))) {
            onPageReadOnly(this.Q.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(View view) {
        if (this.f71193b2 == null) {
            this.f71193b2 = new c();
        }
        if (!this.f71193b2.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessIoTSettingHomeActivity", "lambda$initManagerFeature$5", new Object[]{view}))) {
            onPageReadOnly(this.Q.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (this.S.Y()) {
                this.Q.f84041b.getActionSwitch().toggle();
                onPageReadOnly(this.Q.getRoot());
                return;
            }
            this.f71195v1 = true;
            Boolean bool = null;
            if (z10) {
                if (this.S.r0()) {
                    this.f71192b1.setEnable2G4(this.S.J0());
                    this.f71192b1.setEnable5G1(this.S.K0());
                    this.f71192b1.setEnable5G2(this.S.L0());
                } else {
                    this.f71192b1.setEnable2G4(Boolean.TRUE);
                    this.f71192b1.setEnable5G1(this.S.K0() == null ? null : Boolean.FALSE);
                    WirelessSettingAdvancedBean wirelessSettingAdvancedBean = this.f71192b1;
                    if (this.S.L0() != null) {
                        bool = Boolean.FALSE;
                    }
                    wirelessSettingAdvancedBean.setEnable5G2(bool);
                }
                C3();
                R3();
            } else {
                WirelessSettingAdvancedBean wirelessSettingAdvancedBean2 = this.f71192b1;
                Boolean bool2 = Boolean.FALSE;
                wirelessSettingAdvancedBean2.setEnable2G4(bool2);
                this.f71192b1.setEnable5G1(this.S.K0() == null ? null : bool2);
                WirelessSettingAdvancedBean wirelessSettingAdvancedBean3 = this.f71192b1;
                if (this.S.L0() != null) {
                    bool = bool2;
                }
                wirelessSettingAdvancedBean3.setEnable5G2(bool);
                T2(Boolean.valueOf(R2()));
            }
        }
        this.Q.f84044e.setVisibility(z10 ? 0 : 8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(g gVar, View view) {
        if (this.f71193b2 == null) {
            this.f71193b2 = new c();
        }
        if (!this.f71193b2.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessIoTSettingHomeActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.S.Y()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                W2(gVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k3(g gVar, View view) {
        if (this.f71193b2 == null) {
            this.f71193b2 = new c();
        }
        if (!this.f71193b2.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessIoTSettingHomeActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.S.Y()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                V2(gVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(View view) {
        if (this.f71193b2 == null) {
            this.f71193b2 = new c();
        }
        if (!this.f71193b2.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessIoTSettingHomeActivity", "lambda$initView$3", new Object[]{view}))) {
            if (this.S.Y()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                P2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            this.S.E();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            X2(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o3(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            String stringExtra = b10.getStringExtra(z1.f71922i1);
            if (stringExtra != null && !stringExtra.equals(this.X)) {
                String str = this.X;
                this.X = stringExtra;
                this.Q.f84059t.setContentText(this.S.t(stringExtra));
                boolean equals = "none".equals(this.X);
                int i10 = 4;
                this.Q.f84046g.setVisibility(equals ? 0 : 4);
                TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = this.Q.f84049j;
                if (!equals) {
                    i10 = 0;
                }
                tPIndicatorInnerErrorTextField.setVisibility(i10);
                int i11 = 8;
                this.Q.f84054o.setVisibility(equals ? 0 : 8);
                TextView textView = this.Q.f84048i;
                if (!equals) {
                    i11 = 0;
                }
                textView.setVisibility(i11);
                if (equals) {
                    this.Q.f84049j.setErrorEnabled(false);
                    Y2();
                } else if ("none".equals(str)) {
                    this.Q.f84049j.requestFocus();
                }
                M3();
                this.f71195v1 = true;
            }
            A3();
            T2(Boolean.valueOf(R2()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(View view) {
        if (this.f71193b2 == null) {
            this.f71193b2 = new c();
        }
        if (!this.f71193b2.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessIoTSettingHomeActivity", "lambda$showEcoLv3Mode$10", new Object[]{view}))) {
            U2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        Q3(true);
        this.f71195v1 = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s3(DialogInterface dialogInterface, int i10) {
        Q3(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t3(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        Q3(false);
        this.f71195v1 = false;
    }

    private g<Intent> v3() {
        return registerForActivityResult(new b.n(), new qa(this));
    }

    private g<Intent> w3() {
        return registerForActivityResult(new b.n(), new ca(this));
    }

    private g<Intent> x3() {
        return registerForActivityResult(new b.n(), new na(this));
    }

    private void y3() {
        TPInnerErrorTextField tPInnerErrorTextField;
        if (!this.f71197y1 && this.Q.f84051l.getEditText() != null) {
            this.Q.f84051l.getEditText().requestFocus();
            tPInnerErrorTextField = this.Q.f84051l;
        } else if (!this.V1 && this.Q.f84049j.getEditText() != null) {
            this.Q.f84049j.getEditText().requestFocus();
            tPInnerErrorTextField = this.Q.f84049j;
        } else {
            return;
        }
        tPInnerErrorTextField.getEditText().sendAccessibilityEvent(8);
    }

    private boolean z3() {
        if (!this.Q.f84041b.I()) {
            this.S.I0(false);
        } else if (!S2()) {
            T2(Boolean.FALSE);
            y3();
            return true;
        } else if ("wpa2+wpa".equals(this.X) && this.S.I()) {
            J3();
        } else if (!"none".equals(this.X) || !this.S.i0()) {
            Q3(this.S.b0() && "owe".equals(this.X));
            this.f71195v1 = false;
        } else {
            G3();
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (z1) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(z1.class);
        this.f71194i1 = v3();
        b3();
        this.S.E();
        this.S.D().j(this, new ma(this));
        if (this.S.Q()) {
            this.S.r().j(this, new oa(this));
        }
        this.S.z().j(this, new pa(this));
    }

    public void onBackPressed() {
        com.tplink.libtputility.platform.a.m(this);
        if (this.W == null || !R2()) {
            super.onBackPressed();
        } else {
            Z1();
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem item = menu.getItem(0);
        this.W = item;
        item.setEnabled(false);
        this.W.setVisible(this.S.S0());
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        com.tplink.libtputility.platform.a.m(this);
        if (menuItem.getItemId() != 16908332) {
            return menuItem.getItemId() == R.id.common_save ? z3() : super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        getWindow().addFlags(8192);
        o3 c10 = o3.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
