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
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPIndicatorInnerErrorTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.k2;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import gk.i4;
import gk.tq;
import java.util.List;
import java.util.Objects;
import sb.c;
import sb.d;

public class WirelessMloSettingHomeActivity extends BaseActivity {

    /* renamed from: v1  reason: collision with root package name */
    private static final String f71200v1 = "sheetNetworkMloGuide";

    /* renamed from: x1  reason: collision with root package name */
    private static c f71201x1;
    /* access modifiers changed from: private */
    public i4 Q = null;
    /* access modifiers changed from: private */
    public k2 S = null;
    private MenuItem W = null;
    private List<String> X;
    private boolean Y;
    private String Z;
    /* access modifiers changed from: private */

    /* renamed from: b1  reason: collision with root package name */
    public WirelessSettingAdvancedBean f71202b1 = new WirelessSettingAdvancedBean();

    /* renamed from: i1  reason: collision with root package name */
    private c f71203i1;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            WirelessMloSettingHomeActivity.this.S2(true, false);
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
            if (WirelessMloSettingHomeActivity.this.S.c0() || ((!obj.isEmpty() && !xd.b.j(obj)) || WirelessMloSettingHomeActivity.this.S.s0(WirelessMloSettingHomeActivity.this.f71202b1.getEncryptionMode()))) {
                tPIndicatorInnerErrorTextField = WirelessMloSettingHomeActivity.this.Q.f82576r;
                i10 = 63;
            } else {
                tPIndicatorInnerErrorTextField = WirelessMloSettingHomeActivity.this.Q.f82576r;
                i10 = 64;
            }
            tPIndicatorInnerErrorTextField.setCounterMaxLength(i10);
            int w10 = WirelessMloSettingHomeActivity.this.S.Z() ? WirelessMloSettingHomeActivity.this.S.w() : 8;
            if (obj.isEmpty() && WirelessMloSettingHomeActivity.this.Q.f82576r.getEditText() != null) {
                WirelessMloSettingHomeActivity.this.Q.f82576r.getEditText().setHint(WirelessMloSettingHomeActivity.this.getString(R.string.password_least_placeholder_text, new Object[]{Integer.valueOf(w10)}));
            }
            WirelessMloSettingHomeActivity.this.S2(false, false);
            if (obj.length() < w10) {
                WirelessMloSettingHomeActivity.this.E3(false);
                return;
            }
            PwdLUDSScoreUtil.Level r10 = PwdLUDSScoreUtil.r(obj);
            WirelessMloSettingHomeActivity.this.Q.f82576r.setPasswordIndicator(WirelessMloSettingHomeActivity.this.getString(PwdLUDSScoreUtil.s(r10)), r10.getMinValue());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void A3() {
        boolean Z2 = this.S.Z();
        int i10 = R.string.wireless_psw_length_too_short;
        if (Z2) {
            String string = getString(R.string.wireless_psw_length_isp_too_short_tip_strong, new Object[]{Integer.valueOf(this.S.w())});
            TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = this.Q.f82576r;
            if (!this.S.c0()) {
                string = getString(R.string.wireless_psw_length_too_short);
            }
            tPIndicatorInnerErrorTextField.setError((CharSequence) string);
            return;
        }
        TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField2 = this.Q.f82576r;
        if (this.S.c0()) {
            i10 = R.string.wireless_psw_length_isp_too_short_tip;
        }
        tPIndicatorInnerErrorTextField2.setError((CharSequence) getString(i10));
    }

    private void B3() {
        new TPModalBottomSheet.Builder().F(2132017971).u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_nav_help).z(false).h(false).m(R.drawable.mp_svg_nav_cross).j(R.string.talkback_close).s(new nb(this)).f(R.layout.sheet_network_mlo_guide).g(new ob(this)).L(B0(), f71200v1);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00ad, code lost:
        r5.setErrorEnabled(false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b8, code lost:
        r5.setHelperText(getString(r0));
     */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void C3(java.lang.Integer r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L_0x0006
            com.tplink.design.dialog.b.l(r4)
            return
        L_0x0006:
            int r5 = r5.intValue()
            r0 = -3504(0xfffffffffffff250, float:NaN)
            r1 = 0
            if (r5 == r0) goto L_0x010a
            r0 = -3503(0xfffffffffffff251, float:NaN)
            if (r5 == r0) goto L_0x00ef
            r0 = -5
            if (r5 == r0) goto L_0x00e4
            r0 = -4
            if (r5 == r0) goto L_0x00dd
            r0 = -3
            if (r5 == r0) goto L_0x00d2
            r0 = -2
            if (r5 == r0) goto L_0x00c7
            if (r5 == 0) goto L_0x00c0
            switch(r5) {
                case -16: goto L_0x00b1;
                case -15: goto L_0x00a9;
                case -14: goto L_0x00a4;
                case -13: goto L_0x009c;
                default: goto L_0x0024;
            }
        L_0x0024:
            com.tplink.design.dialog.b.d()
            switch(r5) {
                case -11: goto L_0x0093;
                case -10: goto L_0x008e;
                case -9: goto L_0x0085;
                case -8: goto L_0x003c;
                default: goto L_0x002a;
            }
        L_0x002a:
            r5 = 2131961184(0x7f132560, float:1.9559058E38)
            java.lang.String r5 = r4.getString(r5)
            gk.i4 r0 = r4.Q
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            nk.b.D(r5, r0)
            goto L_0x011b
        L_0x003c:
            com.tplink.tpm5.component.more.wireless.viewmodel.k2 r5 = r4.S
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r4.f71202b1
            java.lang.String r0 = r0.getEncryptionMode()
            boolean r0 = r5.s0(r0)
            gk.i4 r2 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r2 = r2.f82576r
            java.lang.String r2 = r2.getText()
            int r5 = r5.B(r0, r2)
            com.tplink.tpm5.component.more.wireless.viewmodel.k2 r0 = r4.S
            boolean r0 = r0.Z()
            if (r0 == 0) goto L_0x0063
            com.tplink.tpm5.component.more.wireless.viewmodel.k2 r0 = r4.S
            int r0 = r0.w()
            goto L_0x0065
        L_0x0063:
            r0 = 8
        L_0x0065:
            gk.i4 r2 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r2 = r2.f82576r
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
            goto L_0x011b
        L_0x0085:
            gk.i4 r5 = r4.Q
            com.tplink.design.text.TPInnerErrorTextField r5 = r5.f82577s
            r0 = 2131961222(0x7f132586, float:1.9559135E38)
            goto L_0x0114
        L_0x008e:
            r4.D3()
            goto L_0x011b
        L_0x0093:
            gk.i4 r5 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r5 = r5.f82576r
            r0 = 2131960565(0x7f1322f5, float:1.9557802E38)
            goto L_0x0114
        L_0x009c:
            gk.i4 r5 = r4.Q
            com.tplink.design.text.TPInnerErrorTextField r5 = r5.f82577s
            r0 = 2131961271(0x7f1325b7, float:1.9559234E38)
            goto L_0x00b8
        L_0x00a4:
            gk.i4 r5 = r4.Q
            com.tplink.design.text.TPInnerErrorTextField r5 = r5.f82577s
            goto L_0x00ad
        L_0x00a9:
            gk.i4 r5 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r5 = r5.f82576r
        L_0x00ad:
            r5.setErrorEnabled(r1)
            goto L_0x011b
        L_0x00b1:
            gk.i4 r5 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r5 = r5.f82576r
            r0 = 2131961242(0x7f13259a, float:1.9559175E38)
        L_0x00b8:
            java.lang.String r0 = r4.getString(r0)
            r5.setHelperText(r0)
            goto L_0x011b
        L_0x00c0:
            com.tplink.design.dialog.b.d()
            r4.finish()
            goto L_0x011b
        L_0x00c7:
            com.tplink.design.dialog.b.d()
            gk.i4 r5 = r4.Q
            com.tplink.design.text.TPInnerErrorTextField r5 = r5.f82577s
            r0 = 2131961270(0x7f1325b6, float:1.9559232E38)
            goto L_0x0114
        L_0x00d2:
            com.tplink.design.dialog.b.d()
            gk.i4 r5 = r4.Q
            com.tplink.design.text.TPInnerErrorTextField r5 = r5.f82577s
            r0 = 2131961272(0x7f1325b8, float:1.9559236E38)
            goto L_0x0114
        L_0x00dd:
            com.tplink.design.dialog.b.d()
            r4.A3()
            goto L_0x011b
        L_0x00e4:
            com.tplink.design.dialog.b.d()
            gk.i4 r5 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r5 = r5.f82576r
            r0 = 2131961243(0x7f13259b, float:1.9559177E38)
            goto L_0x0114
        L_0x00ef:
            com.tplink.design.dialog.b.d()
            com.tplink.tpm5.component.more.wireless.viewmodel.k2 r5 = r4.S
            boolean r5 = r5.H()
            if (r5 == 0) goto L_0x0102
            gk.i4 r5 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r5 = r5.f82576r
            r0 = 2131961236(0x7f132594, float:1.9559163E38)
            goto L_0x0114
        L_0x0102:
            gk.i4 r5 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r5 = r5.f82576r
            r0 = 2131961237(0x7f132595, float:1.9559165E38)
            goto L_0x0114
        L_0x010a:
            com.tplink.design.dialog.b.d()
            gk.i4 r5 = r4.Q
            com.tplink.design.text.TPInnerErrorTextField r5 = r5.f82577s
            r0 = 2131961221(0x7f132585, float:1.9559133E38)
        L_0x0114:
            java.lang.String r0 = r4.getString(r0)
            r5.setError((java.lang.CharSequence) r0)
        L_0x011b:
            gk.i4 r5 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r5 = r5.f82576r
            int r5 = r5.getVisibility()
            if (r5 == 0) goto L_0x012c
            gk.i4 r5 = r4.Q
            com.tplink.design.text.TPIndicatorInnerErrorTextField r5 = r5.f82576r
            r5.setErrorEnabled(r1)
        L_0x012c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessMloSettingHomeActivity.C3(java.lang.Integer):void");
    }

    private void D3() {
        new x2.b(this).m(R.string.wireless_wpa3_owe_message).d(false).B(R.string.common_got_it_normal, new mb(this)).O();
    }

    /* access modifiers changed from: private */
    public void E3(boolean z10) {
        if (!this.S.H()) {
            this.Q.f82576r.y0(z10);
        }
    }

    private void F3() {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_alert_custom_title, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.title)).setText(R.string.wireless_afc_mlo_turn_on_title);
        new x2.b(this).B(R.string.common_turn_on, new ya(this)).r(R.string.common_cancel, new jb()).f(inflate).O();
    }

    private void G3() {
        String text = "owe".equals(this.f71202b1.getEncryptionMode()) ? "" : this.Q.f82576r.getText();
        boolean z10 = false;
        boolean i10 = this.S.i(text, false, this.f71202b1.getEncryptionMode(), 6);
        boolean z11 = !this.Q.f82577s.j0() || this.Q.f82577s.k0();
        E3(!TextUtils.isEmpty(text) && text.length() >= 8 && !this.S.Z());
        if (i10 && z11 && T2()) {
            z10 = true;
        }
        V2(Boolean.valueOf(z10));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000e, code lost:
        r1 = r5.X;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void H3() {
        /*
            r5 = this;
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r5.f71202b1
            gk.i4 r1 = r5.Q
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f82560b
            boolean r1 = r1.I()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x001c
            java.util.List<java.lang.String> r1 = r5.X
            if (r1 == 0) goto L_0x001c
            java.lang.String r4 = "band5"
            boolean r1 = r1.contains(r4)
            if (r1 == 0) goto L_0x001c
            r1 = r2
            goto L_0x001d
        L_0x001c:
            r1 = r3
        L_0x001d:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setEnable5G1(r1)
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r5.f71202b1
            gk.i4 r1 = r5.Q
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f82560b
            boolean r1 = r1.I()
            if (r1 == 0) goto L_0x003d
            java.util.List<java.lang.String> r1 = r5.X
            if (r1 == 0) goto L_0x003d
            java.lang.String r4 = "band6"
            boolean r1 = r1.contains(r4)
            if (r1 == 0) goto L_0x003d
            goto L_0x003e
        L_0x003d:
            r2 = r3
        L_0x003e:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            r0.setEnable6G1(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessMloSettingHomeActivity.H3():void");
    }

    private void I3() {
        String str = this.Z;
        String encryptionMode = this.f71202b1.getEncryptionMode();
        this.Z = encryptionMode;
        boolean equals = "owe".equals(encryptionMode);
        int i10 = 4;
        this.Q.f82575q.setVisibility(equals ? 0 : 4);
        TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = this.Q.f82576r;
        if (!equals) {
            i10 = 0;
        }
        tPIndicatorInnerErrorTextField.setVisibility(i10);
        int i11 = 8;
        this.Q.f82572n.setVisibility(equals ? 8 : 0);
        TextView textView = this.Q.f82574p;
        if (equals) {
            i11 = 0;
        }
        textView.setVisibility(i11);
        if (equals) {
            this.Q.f82576r.setErrorEnabled(false);
            if (this.S.H()) {
                this.Q.f82576r.z0(false);
            } else {
                this.Q.f82576r.y0(false);
            }
        } else if ("owe".equals(str)) {
            this.Q.f82576r.requestFocus();
        }
    }

    private void J3(boolean z10) {
        boolean I = this.Q.f82560b.I();
        String text = this.Q.f82577s.getText();
        String encryptionMode = this.f71202b1.getEncryptionMode() == null ? "owe" : this.f71202b1.getEncryptionMode();
        this.S.d1(z10, I, text, "owe".equals(encryptionMode) ? "" : this.Q.f82576r.getText(), encryptionMode, this.Y, this.X);
    }

    private void K3() {
        V2(Boolean.valueOf(U2() && T2()));
    }

    private void R2() {
        this.Q.f82575q.setVisibility(4);
        this.Q.f82576r.setVisibility(0);
        if ("owe".equals(this.f71202b1.getEncryptionMode())) {
            this.f71202b1.setEncryptionMode("wpa3");
        }
        this.Z = this.f71202b1.getEncryptionMode();
        boolean equals = "owe".equals(this.f71202b1.getEncryptionMode());
        int i10 = 8;
        this.Q.f82572n.setVisibility(equals ? 8 : 0);
        this.Q.f82574p.setVisibility(equals ? 0 : 8);
        if (this.Q.f82576r.getEditText() != null) {
            if (this.S.Z()) {
                i10 = this.S.w();
            }
            this.Q.f82576r.getEditText().setHint(getString(R.string.password_least_placeholder_text, new Object[]{Integer.valueOf(i10)}));
        }
        if (this.Q.f82576r.getEditText() != null) {
            this.Q.f82576r.getEditText().requestFocus();
            com.tplink.libtputility.platform.a.v(this);
        }
        G3();
    }

    /* access modifiers changed from: private */
    public void S2(boolean z10, boolean z11) {
        String text = this.Q.f82577s.getText();
        String text2 = ("none".equals(this.f71202b1.getEncryptionMode()) || "owe".equals(this.f71202b1.getEncryptionMode())) ? "" : this.Q.f82576r.getText();
        boolean l10 = z10 ? this.S.l(text, z11, 6) : this.S.i(text2, z11, this.f71202b1.getEncryptionMode(), 6);
        boolean z12 = false;
        i4 i4Var = this.Q;
        boolean z13 = !z10 ? !i4Var.f82577s.j0() || this.Q.f82577s.k0() : !i4Var.f82576r.j0() || this.Q.f82576r.k0();
        if (!z10) {
            E3(!TextUtils.isEmpty(text2) && text2.length() >= 8 && !this.S.Z());
        }
        if (l10 && z13 && T2()) {
            z12 = true;
        }
        V2(Boolean.valueOf(z12));
    }

    private boolean T2() {
        return this.S.Q0(this.Q.f82560b.I(), this.Q.f82577s.getText(), "owe".equals(this.f71202b1.getEncryptionMode()) ? "" : this.Q.f82576r.getText(), this.f71202b1.getEncryptionMode(), this.X, this.Y);
    }

    private boolean U2() {
        String text = this.Q.f82577s.getText();
        String text2 = "owe".equals(this.f71202b1.getEncryptionMode()) ? "" : this.Q.f82576r.getText();
        return this.S.l(text, false, 6) && this.S.l(text, true, 6) && this.S.i(text2, false, this.f71202b1.getEncryptionMode(), 6) && this.S.i(text2, true, this.f71202b1.getEncryptionMode(), 6);
    }

    private void V2(Boolean bool) {
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            menuItem.setEnabled(bool == null ? false : bool.booleanValue());
        }
    }

    private void W2(g<Intent> gVar) {
        sk.c.k().u(a.b.K, a.C0470a.f59080a2);
        this.f71202b1.setCurrentNetworkMode(6);
        Intent intent = new Intent(this, WirelessAdvancedSettingActivity.class);
        intent.putExtra(WirelessAdvancedSettingActivity.f71132y1, this.f71202b1);
        gVar.b(intent);
    }

    /* access modifiers changed from: private */
    public void X2(Boolean bool) {
        View view;
        int i10 = 8;
        if (Boolean.TRUE.equals(bool)) {
            this.Q.f82567i.setVisibility(0);
            TextView b10 = this.Q.f82561c.getRoot();
            if (this.S.U()) {
                i10 = 0;
            }
            b10.setVisibility(i10);
            i10 = 4;
            this.Q.f82566h.setVisibility(4);
            view = this.Q.f82571m;
        } else {
            this.Q.f82567i.setVisibility(8);
            this.Q.f82566h.setVisibility(0);
            view = this.Q.f82562d.getRoot();
            if (this.S.U()) {
                i10 = 0;
            }
        }
        view.setVisibility(i10);
    }

    private void Y2() {
        this.Q.f82577s.V(new a());
        this.Q.f82577s.T(new eb(this));
        if (this.Q.f82577s.getEditText() != null) {
            this.Q.f82577s.getEditText().setFilters(new InputFilter[]{new fb()});
            this.Q.f82577s.getEditText().setOnEditorActionListener(new gb(this));
        }
        this.Q.f82576r.V(new b());
        this.Q.f82576r.T(new hb(this));
        if (this.Q.f82576r.getEditText() != null) {
            this.Q.f82576r.getEditText().setImeOptions(6);
            this.Q.f82576r.getEditText().setOnEditorActionListener(new ib(this));
        }
    }

    private void Z2() {
        this.Q.f82561c.f81672b.setText(R.string.manager_permission_note_tip);
        if (this.Q.f82577s.getEditText() != null) {
            this.Q.f82577s.getEditText().setFocusableInTouchMode(!this.S.U());
        }
        if (this.Q.f82576r.getEditText() != null) {
            this.Q.f82576r.getEditText().setFocusableInTouchMode(!this.S.U());
        }
        if (this.S.U()) {
            this.Q.f82577s.setOnClickListener(new pb(this));
            this.Q.f82576r.setOnClickListener(new qb(this));
        }
    }

    /* access modifiers changed from: private */
    public void a3(k<WirelessMloInfoBean> kVar) {
        TextView textView;
        int i10;
        int i11 = 8;
        if (kVar == null || kVar.c() == null || kVar.c().getMlo() == null) {
            this.Q.f82567i.setVisibility(0);
            TextView b10 = this.Q.f82561c.getRoot();
            if (this.S.U()) {
                i11 = 0;
            }
            b10.setVisibility(i11);
            this.Q.f82566h.setVisibility(4);
            this.Q.f82571m.setVisibility(4);
            return;
        }
        WirelessMloBean mlo = kVar.c().getMlo();
        this.X = mlo.getBand();
        H3();
        this.Y = mlo.isEnableHideSsid();
        this.f71202b1.setBand(this.X);
        this.f71202b1.setBandList(mlo.getBandList());
        this.f71202b1.setHideSSID(this.Y);
        this.Z = mlo.getEncryptionMode();
        this.f71202b1.setEncryptionMode(mlo.getEncryptionMode());
        this.Q.f82560b.setActionChecked(mlo.isEnable());
        if (!Objects.equals(this.Q.f82577s.getText(), mlo.getSsid()) || !Objects.equals(this.Q.f82576r.getText(), mlo.getPassword())) {
            this.Q.f82577s.setText(mlo.getSsid());
            this.Q.f82577s.setSelectionEnd();
            this.Q.f82576r.setText(mlo.getPassword());
            E3(!this.S.Z() && !TextUtils.isEmpty(mlo.getPassword()) && mlo.getPassword().length() >= 8);
        }
        boolean equals = "owe".equals(this.f71202b1.getEncryptionMode());
        this.Q.f82575q.setVisibility(equals ? 0 : 4);
        this.Q.f82576r.setVisibility(equals ? 4 : 0);
        this.Q.f82572n.setVisibility(equals ? 8 : 0);
        this.Q.f82574p.setVisibility(equals ? 0 : 8);
        U2();
        V2(Boolean.valueOf(T2()));
        if (mlo.isEnable()) {
            this.S.c1();
            this.Q.f82567i.setVisibility(8);
            this.Q.f82566h.setVisibility(0);
            TextView b11 = this.Q.f82562d.getRoot();
            if (this.S.U()) {
                i11 = 0;
            }
            b11.setVisibility(i11);
            this.Q.f82571m.setVisibility(0);
        } else {
            this.Q.f82571m.setVisibility(4);
        }
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            menuItem.setVisible(this.S.S0() && this.S.P0() && this.Q.f82567i.getVisibility() != 0);
        }
        if (!this.S.c0()) {
            textView = this.Q.f82572n;
            i10 = this.S.H() ? R.string.wireless_password_biazil_warning : R.string.wireless_password_recommend_set;
        } else if (this.S.Z()) {
            this.Q.f82572n.setText(getString(R.string.wireless_psw_length_isp_tip_strong, new Object[]{Integer.valueOf(this.S.w())}));
            return;
        } else {
            textView = this.Q.f82572n;
            i10 = R.string.wireless_password_isp_tip;
        }
        textView.setText(i10);
    }

    private void b3() {
        TextView textView;
        int i10;
        l2(R.string.onboarding_mlo_network_title);
        g<Intent> y32 = y3();
        this.Q.f82565g.setOnClickListener(new vb(this));
        this.Q.f82560b.setActionCheckedChangeListener(new wb(this));
        this.Q.f82573o.setOnClickListener(new za(this, y32));
        this.Q.f82575q.setOnClickListener(new ab(this));
        this.Q.f82570l.setOnClickListener(new bb(this));
        Y2();
        if (this.S.H()) {
            this.Q.f82576r.setPasswordTextIndicator(getString(R.string.common_password_tip, new Object[]{8}), getString(R.string.common_password_uppercase_letter), getString(R.string.common_password_lowercase_letter), getString(R.string.common_password_number), (String) null);
            this.Q.f82576r.z0(false);
            textView = this.Q.f82574p;
            i10 = R.string.wireless_password_biazil_tip;
        } else if (this.S.i0()) {
            textView = this.Q.f82574p;
            i10 = R.string.wireless_none_password_onz_warning_tip_new;
        } else {
            textView = this.Q.f82574p;
            i10 = R.string.wireless_none_password_warning_tip;
        }
        textView.setText(i10);
        Z2();
        com.tplink.design.util.accessibility.g.g(this.Q.f82570l).g().r(new cb(this));
        com.tplink.design.util.accessibility.g.g(this.Q.f82575q).g();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CharSequence c3(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        SpannableString spannableString = new SpannableString(charSequence.toString().replace("\n", ""));
        if (charSequence instanceof Spanned) {
            TextUtils.copySpansFrom((Spanned) charSequence, i10, Math.min(i11, spannableString.length()), (Class) null, spannableString, 0);
        }
        return spannableString;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean d3(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(this);
        this.Q.f82577s.getEditText().clearFocus();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(View view, boolean z10) {
        if (!z10) {
            S2(false, true);
        } else {
            this.Q.f82576r.setSelectionEnd();
        }
        if (this.S.H() && this.Q.f82576r.getVisibility() == 0) {
            this.Q.f82576r.z0(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean f3(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(this);
        this.Q.f82576r.getEditText().clearFocus();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(View view, boolean z10) {
        if (z10 || !this.Q.f82560b.I()) {
            this.Q.f82577s.setSelectionEnd();
        } else {
            S2(true, true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(View view) {
        if (this.f71203i1 == null) {
            this.f71203i1 = new c();
        }
        if (!this.f71203i1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessMloSettingHomeActivity", "lambda$initManagerFeature$7", new Object[]{view}))) {
            onPageReadOnly(this.Q.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(View view) {
        if (this.f71203i1 == null) {
            this.f71203i1 = new c();
        }
        if (!this.f71203i1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessMloSettingHomeActivity", "lambda$initManagerFeature$8", new Object[]{view}))) {
            onPageReadOnly(this.Q.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(View view) {
        if (this.f71203i1 == null) {
            this.f71203i1 = new c();
        }
        if (!this.f71203i1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessMloSettingHomeActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.S.U()) {
                onPageReadOnly(this.Q.getRoot());
                return;
            }
            k f10 = this.S.F().f();
            if (f10 == null || f10.c() == null || ((WirelessMloInfoBean) f10.c()).getMlo() == null) {
                nk.b.D(getString(R.string.wireless_failed_to_set_wireless), this.Q.getRoot());
                return;
            }
            int i10 = 8;
            this.Q.f82567i.setVisibility(8);
            MenuItem menuItem = this.W;
            if (menuItem != null) {
                menuItem.setVisible(this.S.S0() && this.S.P0() && this.Q.f82567i.getVisibility() != 0);
            }
            this.Q.f82566h.setVisibility(0);
            TextView b10 = this.Q.f82562d.getRoot();
            if (this.S.U()) {
                i10 = 0;
            }
            b10.setVisibility(i10);
            this.Q.f82571m.setVisibility(0);
            this.Q.f82560b.setActionChecked(true);
            K3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k3(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.S.U()) {
            onPageReadOnly(this.Q.getRoot());
            this.Q.f82560b.getActionSwitch().toggle();
            return;
        }
        boolean z12 = false;
        this.Q.f82571m.setVisibility(z10 ? 0 : 4);
        this.f71202b1.setEnable5G1(Boolean.valueOf(z10 && this.X.contains("band5")));
        WirelessSettingAdvancedBean wirelessSettingAdvancedBean = this.f71202b1;
        if (z10 && this.X.contains("band6")) {
            z12 = true;
        }
        wirelessSettingAdvancedBean.setEnable6G1(Boolean.valueOf(z12));
        if (z10) {
            K3();
        } else {
            V2(Boolean.valueOf(T2()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(g gVar, View view) {
        if (this.f71203i1 == null) {
            this.f71203i1 = new c();
        }
        if (!this.f71203i1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessMloSettingHomeActivity", "lambda$initView$3", new Object[]{view}))) {
            W2(gVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(View view) {
        if (this.f71203i1 == null) {
            this.f71203i1 = new c();
        }
        if (!this.f71203i1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessMloSettingHomeActivity", "lambda$initView$4", new Object[]{view}))) {
            if (this.S.U()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                R2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(View view) {
        if (this.f71203i1 == null) {
            this.f71203i1 = new c();
        }
        if (!this.f71203i1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessMloSettingHomeActivity", "lambda$initView$5", new Object[]{view}))) {
            B3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String o3() {
        return q7.s(this, this.Q.f82570l.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            WirelessSettingAdvancedBean wirelessSettingAdvancedBean = (WirelessSettingAdvancedBean) b10.getSerializableExtra(WirelessAdvancedSettingActivity.f71132y1);
            this.f71202b1 = wirelessSettingAdvancedBean;
            this.X = wirelessSettingAdvancedBean.getBand();
            H3();
            this.Y = this.f71202b1.isHideSSID();
            WirelessSettingAdvancedBean wirelessSettingAdvancedBean2 = this.f71202b1;
            if (!(wirelessSettingAdvancedBean2 == null || wirelessSettingAdvancedBean2.getEncryptionMode() == null || this.f71202b1.getEncryptionMode().equals(this.Z))) {
                I3();
            }
            V2(Boolean.valueOf(T2()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(TPModalBottomSheet tPModalBottomSheet) {
        Fragment s02 = B0().s0(f71200v1);
        if (s02 != null) {
            B0().u().B(s02).q();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void r3(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f71201x1 == null) {
            f71201x1 = new c();
        }
        if (!f71201x1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessMloSettingHomeActivity", "lambda$showMloDescribeDialog$17", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String s3(tq tqVar) {
        return q7.s(this, tqVar.f85552f.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t3(TPModalBottomSheet tPModalBottomSheet, View view) {
        tq a10 = tq.a(view);
        a10.f85551e.setOnClickListener(new kb(tPModalBottomSheet));
        com.tplink.design.util.accessibility.g.g(a10.f85552f).m(true).r(new lb(this, a10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(DialogInterface dialogInterface, int i10) {
        J3(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v3(DialogInterface dialogInterface, int i10) {
        J3(true);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void x3(WirelessInfoBean wirelessInfoBean) {
    }

    private g<Intent> y3() {
        return registerForActivityResult(new b.n(), new db(this));
    }

    private boolean z3() {
        if (!this.Q.f82560b.I()) {
            this.S.H0(false);
        } else if (!U2()) {
            V2(Boolean.FALSE);
            return true;
        } else if (this.S.O0()) {
            F3();
        } else {
            J3(true);
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (k2) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(k2.class);
        b3();
        this.S.I0();
        this.S.J0().j(this, new rb(this));
        this.S.F().j(this, new sb(this));
        this.S.D().j(this, new tb());
        this.S.z().j(this, new ub(this));
        this.S.K0().j(this, new ub(this));
    }

    public void onBackPressed() {
        com.tplink.libtputility.platform.a.m(this);
        if (this.W == null || !T2()) {
            super.onBackPressed();
        } else {
            Z1();
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        boolean z10 = false;
        MenuItem item = menu.getItem(0);
        this.W = item;
        item.setEnabled(T2());
        MenuItem menuItem = this.W;
        if (this.S.S0() && this.S.P0() && this.Q.f82567i.getVisibility() != 0) {
            z10 = true;
        }
        menuItem.setVisible(z10);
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
        i4 c10 = i4.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
