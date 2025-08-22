package com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Selection;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPIndicatorInnerErrorTextField;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.k0;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import gk.cm;
import gk.rb;
import gk.tq;
import java.util.Objects;

public class MeshWifiSettingFragment extends MeshOnboardingBaseFragment<rb, k0> {

    /* renamed from: t  reason: collision with root package name */
    protected static final int f77763t = 1;

    /* renamed from: u  reason: collision with root package name */
    protected static final int f77764u = 2;

    /* renamed from: v  reason: collision with root package name */
    protected static final int f77765v = 3;

    /* renamed from: w  reason: collision with root package name */
    private static sb.c f77766w;

    /* renamed from: r  reason: collision with root package name */
    protected int f77767r = 1;

    /* renamed from: s  reason: collision with root package name */
    private sb.c f77768s;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            MeshWifiSettingFragment meshWifiSettingFragment = MeshWifiSettingFragment.this;
            meshWifiSettingFragment.B2(((rb) meshWifiSettingFragment.f21616j).f84998y);
            MeshWifiSettingFragment.this.t3();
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
            MeshWifiSettingFragment meshWifiSettingFragment;
            TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField;
            t1.c u22;
            MeshWifiSettingFragment meshWifiSettingFragment2 = MeshWifiSettingFragment.this;
            meshWifiSettingFragment2.z2(((rb) meshWifiSettingFragment2.f21616j).f84997x);
            MeshWifiSettingFragment.this.t3();
            boolean z10 = false;
            if (((k0) MeshWifiSettingFragment.this.f77872l).c0()) {
                meshWifiSettingFragment = MeshWifiSettingFragment.this;
                u22 = meshWifiSettingFragment.f21616j;
            } else if (editable.toString().length() < ((k0) MeshWifiSettingFragment.this.f77872l).N()) {
                meshWifiSettingFragment = MeshWifiSettingFragment.this;
                u22 = meshWifiSettingFragment.f21616j;
            } else {
                PwdLUDSScoreUtil.Level r10 = PwdLUDSScoreUtil.r(editable.toString());
                ((rb) MeshWifiSettingFragment.this.f21616j).f84997x.setPasswordIndicator(MeshWifiSettingFragment.this.getString(PwdLUDSScoreUtil.s(r10)), r10.getMinValue());
                meshWifiSettingFragment = MeshWifiSettingFragment.this;
                tPIndicatorInnerErrorTextField = ((rb) meshWifiSettingFragment.f21616j).f84997x;
                z10 = true;
                meshWifiSettingFragment.v3(tPIndicatorInnerErrorTextField, z10);
            }
            tPIndicatorInnerErrorTextField = ((rb) u22).f84997x;
            meshWifiSettingFragment.v3(tPIndicatorInnerErrorTextField, z10);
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
            MeshWifiSettingFragment meshWifiSettingFragment = MeshWifiSettingFragment.this;
            meshWifiSettingFragment.B2(((rb) meshWifiSettingFragment.f21616j).f84995v);
            MeshWifiSettingFragment.this.t3();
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
            MeshWifiSettingFragment meshWifiSettingFragment;
            TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField;
            t1.c e22;
            MeshWifiSettingFragment meshWifiSettingFragment2 = MeshWifiSettingFragment.this;
            meshWifiSettingFragment2.z2(((rb) meshWifiSettingFragment2.f21616j).f84994u);
            MeshWifiSettingFragment.this.t3();
            boolean z10 = false;
            if (((k0) MeshWifiSettingFragment.this.f77872l).c0()) {
                meshWifiSettingFragment = MeshWifiSettingFragment.this;
                e22 = meshWifiSettingFragment.f21616j;
            } else if (editable.toString().length() < ((k0) MeshWifiSettingFragment.this.f77872l).N()) {
                meshWifiSettingFragment = MeshWifiSettingFragment.this;
                e22 = meshWifiSettingFragment.f21616j;
            } else {
                PwdLUDSScoreUtil.Level r10 = PwdLUDSScoreUtil.r(editable.toString());
                ((rb) MeshWifiSettingFragment.this.f21616j).f84994u.setPasswordIndicator(MeshWifiSettingFragment.this.getString(PwdLUDSScoreUtil.s(r10)), r10.getMinValue());
                meshWifiSettingFragment = MeshWifiSettingFragment.this;
                tPIndicatorInnerErrorTextField = ((rb) meshWifiSettingFragment.f21616j).f84994u;
                z10 = true;
                meshWifiSettingFragment.v3(tPIndicatorInnerErrorTextField, z10);
            }
            tPIndicatorInnerErrorTextField = ((rb) e22).f84994u;
            meshWifiSettingFragment.v3(tPIndicatorInnerErrorTextField, z10);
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
            MeshWifiSettingFragment meshWifiSettingFragment = MeshWifiSettingFragment.this;
            meshWifiSettingFragment.B2(((rb) meshWifiSettingFragment.f21616j).E);
            MeshWifiSettingFragment.this.t3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class f implements TextWatcher {
        f() {
        }

        public void afterTextChanged(Editable editable) {
            MeshWifiSettingFragment meshWifiSettingFragment;
            TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField;
            t1.c n22;
            MeshWifiSettingFragment meshWifiSettingFragment2 = MeshWifiSettingFragment.this;
            meshWifiSettingFragment2.z2(((rb) meshWifiSettingFragment2.f21616j).D);
            MeshWifiSettingFragment.this.t3();
            boolean z10 = false;
            if (((k0) MeshWifiSettingFragment.this.f77872l).c0()) {
                meshWifiSettingFragment = MeshWifiSettingFragment.this;
                n22 = meshWifiSettingFragment.f21616j;
            } else if (editable.toString().length() < ((k0) MeshWifiSettingFragment.this.f77872l).N()) {
                meshWifiSettingFragment = MeshWifiSettingFragment.this;
                n22 = meshWifiSettingFragment.f21616j;
            } else {
                PwdLUDSScoreUtil.Level r10 = PwdLUDSScoreUtil.r(editable.toString());
                ((rb) MeshWifiSettingFragment.this.f21616j).D.setPasswordIndicator(MeshWifiSettingFragment.this.getString(PwdLUDSScoreUtil.s(r10)), r10.getMinValue());
                meshWifiSettingFragment = MeshWifiSettingFragment.this;
                tPIndicatorInnerErrorTextField = ((rb) meshWifiSettingFragment.f21616j).D;
                z10 = true;
                meshWifiSettingFragment.v3(tPIndicatorInnerErrorTextField, z10);
            }
            tPIndicatorInnerErrorTextField = ((rb) n22).D;
            meshWifiSettingFragment.v3(tPIndicatorInnerErrorTextField, z10);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void E2() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshWifiCreateFragment.K3(this.f77876p), MeshWifiCreateFragment.class.getSimpleName());
        }
    }

    private void F2(String str, String str2, String str3, String str4) {
        ((k0) this.f77872l).u(((rb) this.f21616j).f84998y.getText(), ((rb) this.f21616j).f84997x.getText(), str, str2, str3, str4);
        requireActivity().getWindow().clearFlags(8192);
        if (!((k0) this.f77872l).a0() || ((k0) this.f77872l).W()) {
            E2();
        } else {
            D2();
        }
    }

    private void G2() {
        if (!C2(((rb) this.f21616j).f84998y) || !A2(((rb) this.f21616j).f84997x)) {
            ((rb) this.f21616j).f84999z.setEnabled(false);
            return;
        }
        ((rb) this.f21616j).f84999z.setEnabled(true);
        if (this.f77876p.b().getMeshInfoBean().isWirelessBand6gSupport()) {
            this.f77767r = 2;
            ((rb) this.f21616j).f84984k.setVisibility(0);
            ((rb) this.f21616j).f84988o.setVisibility(8);
            ((rb) this.f21616j).B.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_arrow_start);
            ((rb) this.f21616j).B.f22378b.setNavigationContentDescription((int) R.string.talkback_back);
            M2();
        } else if (this.f77876p.b().getMeshInfoBean().isWirelessMloSupport()) {
            this.f77767r = 3;
            ((rb) this.f21616j).f84982i.setVisibility(0);
            ((rb) this.f21616j).f84988o.setVisibility(8);
            ((rb) this.f21616j).B.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_arrow_start);
            ((rb) this.f21616j).B.f22378b.setNavigationContentDescription((int) R.string.talkback_back);
            P2();
        } else {
            F2((String) null, (String) null, (String) null, (String) null);
            return;
        }
        s3();
    }

    private void I2() {
        if (!C2(((rb) this.f21616j).E) || !A2(((rb) this.f21616j).D)) {
            ((rb) this.f21616j).f84999z.setEnabled(false);
            return;
        }
        ((rb) this.f21616j).f84999z.setEnabled(true);
        if (this.f77876p.b().getMeshInfoBean().isWirelessMloSupport()) {
            ((rb) this.f21616j).f84982i.setVisibility(0);
            ((rb) this.f21616j).f84984k.setVisibility(8);
            this.f77767r = 3;
            ((rb) this.f21616j).B.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_arrow_start);
            ((rb) this.f21616j).B.f22378b.setNavigationContentDescription((int) R.string.talkback_back);
            P2();
            return;
        }
        F2((String) null, (String) null, ((rb) this.f21616j).E.getText(), ((rb) this.f21616j).D.getText());
    }

    private void K2() {
        if (!C2(((rb) this.f21616j).f84995v) || !A2(((rb) this.f21616j).f84994u)) {
            ((rb) this.f21616j).f84999z.setEnabled(false);
            return;
        }
        ((rb) this.f21616j).f84999z.setEnabled(true);
        F2(((rb) this.f21616j).f84995v.getText(), ((rb) this.f21616j).f84994u.getText(), ((rb) this.f21616j).E.getText(), ((rb) this.f21616j).D.getText());
    }

    private void M2() {
        ((rb) this.f21616j).E.V(new e());
        boolean z10 = false;
        if (((rb) this.f21616j).E.getEditText() != null) {
            ((rb) this.f21616j).E.getEditText().setFilters(new InputFilter[]{new h0()});
        }
        ((rb) this.f21616j).D.V(new f());
        if (((rb) this.f21616j).E.getEditText() != null) {
            ((rb) this.f21616j).E.getEditText().setOnFocusChangeListener(new s0(this));
        }
        if (((rb) this.f21616j).D.getEditText() != null) {
            ((rb) this.f21616j).D.getEditText().setImeOptions(6);
            ((rb) this.f21616j).D.getEditText().setOnFocusChangeListener(new u0(this));
            ((rb) this.f21616j).D.getEditText().setOnEditorActionListener(new v0(this));
        }
        if (TextUtils.isEmpty(((rb) this.f21616j).E.getText())) {
            ((rb) this.f21616j).E.setText(((rb) this.f21616j).f84998y.getText() + "_6GHz");
            C2(((rb) this.f21616j).E);
        }
        if (TextUtils.isEmpty(((rb) this.f21616j).D.getText())) {
            T t10 = this.f21616j;
            ((rb) t10).D.setText(((rb) t10).f84997x.getText());
            A2(((rb) this.f21616j).D);
        }
        if (((rb) this.f21616j).E.getEditText() != null) {
            Selection.setSelection(((rb) this.f21616j).E.getEditText().getText(), ((rb) this.f21616j).E.getText().length());
            ((rb) this.f21616j).E.getEditText().requestFocus();
        }
        T t11 = this.f21616j;
        TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = ((rb) t11).D;
        if (!TextUtils.isEmpty(((rb) t11).D.getText()) && ((rb) this.f21616j).D.getText().length() >= ((k0) this.f77872l).N() && !((k0) this.f77872l).c0()) {
            z10 = true;
        }
        v3(tPIndicatorInnerErrorTextField, z10);
        S2(((rb) this.f21616j).D);
    }

    private void N2() {
        if (T2()) {
            ((k0) this.f77872l).y0(true);
            if (!this.f77876p.b().getMeshInfoBean().isWireless6gSyncAfcSupport()) {
                ((rb) this.f21616j).f84975b.setVisibility(0);
                ((rb) this.f21616j).f84977d.setActionCheckedChangeListener(new q0(this));
                ((rb) this.f21616j).f84979f.setOnClickListener(new r0(this));
                return;
            }
        }
        ((rb) this.f21616j).f84975b.setVisibility(8);
    }

    private void O2() {
        if (this.f77876p.b().getMeshInfoBean() != null && this.f77876p.b().getMeshInfoBean().getExtraInfoBean() != null && this.f77876p.b().getMeshInfoBean().getExtraInfoBean().isDefaultWifiSetting()) {
            ((rb) this.f21616j).f84998y.setText(this.f77876p.b().getMeshInfoBean().getExtraInfoBean().getSsid());
            ((rb) this.f21616j).f84997x.setText(this.f77876p.b().getMeshInfoBean().getExtraInfoBean().getPassword());
            t3();
        }
    }

    private void P2() {
        ((rb) this.f21616j).f84995v.V(new c());
        EditText editText = ((rb) this.f21616j).f84995v.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new y0(this));
        boolean z10 = false;
        if (((rb) this.f21616j).f84995v.getEditText() != null) {
            ((rb) this.f21616j).f84995v.getEditText().setFilters(new InputFilter[]{new z0()});
        }
        ((rb) this.f21616j).f84994u.V(new d());
        if (((rb) this.f21616j).f84995v.getEditText() != null) {
            ((rb) this.f21616j).f84995v.getEditText().setOnFocusChangeListener(new a1(this));
        }
        if (((rb) this.f21616j).f84994u.getEditText() != null) {
            ((rb) this.f21616j).f84994u.getEditText().setImeOptions(6);
            ((rb) this.f21616j).f84994u.getEditText().setOnFocusChangeListener(new b1(this));
            ((rb) this.f21616j).f84994u.getEditText().setOnEditorActionListener(new i0(this));
        }
        if (TextUtils.isEmpty(((rb) this.f21616j).f84995v.getText())) {
            ((rb) this.f21616j).f84995v.setText(((rb) this.f21616j).f84998y.getText() + "_MLO");
            C2(((rb) this.f21616j).f84995v);
        }
        if (TextUtils.isEmpty(((rb) this.f21616j).f84994u.getText())) {
            T t10 = this.f21616j;
            ((rb) t10).f84994u.setText(((rb) t10).f84997x.getText());
            A2(((rb) this.f21616j).f84994u);
        }
        if (((rb) this.f21616j).f84995v.getEditText() != null) {
            Selection.setSelection(((rb) this.f21616j).f84995v.getEditText().getText(), ((rb) this.f21616j).f84995v.getText().length());
            ((rb) this.f21616j).f84995v.getEditText().requestFocus();
        }
        ((rb) this.f21616j).f84993t.setOnClickListener(new j0(this));
        T t11 = this.f21616j;
        TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = ((rb) t11).f84994u;
        if (!TextUtils.isEmpty(((rb) t11).f84994u.getText()) && ((rb) this.f21616j).f84994u.getText().length() >= ((k0) this.f77872l).N() && !((k0) this.f77872l).c0()) {
            z10 = true;
        }
        v3(tPIndicatorInnerErrorTextField, z10);
        S2(((rb) this.f21616j).f84994u);
    }

    private void Q2() {
        ((rb) this.f21616j).f84998y.V(new a());
        if (((rb) this.f21616j).f84998y.getEditText() != null) {
            ((rb) this.f21616j).f84998y.getEditText().setFilters(new InputFilter[]{new w0()});
        }
        if (((rb) this.f21616j).f84998y.getEditText() != null) {
            ((rb) this.f21616j).f84998y.getEditText().setOnFocusChangeListener(new x0(this));
        }
    }

    private void R2() {
        ((rb) this.f21616j).f84997x.V(new b());
        if (((rb) this.f21616j).f84997x.getEditText() != null) {
            ((rb) this.f21616j).f84997x.getEditText().setImeOptions(6);
            ((rb) this.f21616j).f84997x.getEditText().setOnFocusChangeListener(new n0(this));
            ((rb) this.f21616j).f84997x.getEditText().setOnEditorActionListener(new o0(this));
        }
        S2(((rb) this.f21616j).f84997x);
        v3(((rb) this.f21616j).f84997x, false);
    }

    private void S2(TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField) {
        if (((k0) this.f77872l).Y()) {
            TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField2 = tPIndicatorInnerErrorTextField;
            tPIndicatorInnerErrorTextField2.setPasswordTextIndicator(getString(R.string.common_password_tip, 8), getString(R.string.common_password_uppercase_letter), getString(R.string.common_password_lowercase_letter), getString(R.string.common_password_number), (String) null);
            tPIndicatorInnerErrorTextField.z0(true);
        }
    }

    private boolean T2() {
        return this.f77876p.b().getMeshInfoBean().isAfcSupport() && ((k0) this.f77872l).d0();
    }

    private boolean U2(@NonNull TPInnerErrorTextField tPInnerErrorTextField) {
        String text = tPInnerErrorTextField.getText();
        if (text.matches(((k0) this.f77872l).I())) {
            return true;
        }
        tPInnerErrorTextField.setError((CharSequence) getString(com.tplink.tpm5.component.quicksetup.view.common.d.p(text) ? R.string.wireless_password_isp_error_tip : R.string.wireless_psw_invalid));
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CharSequence V2(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        SpannableString spannableString = new SpannableString(charSequence.toString().replace("\n", ""));
        if (charSequence instanceof Spanned) {
            TextUtils.copySpansFrom((Spanned) charSequence, i10, Math.min(i11, spannableString.length()), (Class) null, spannableString, 0);
        }
        return spannableString;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(View view, boolean z10) {
        TPInnerErrorTextField tPInnerErrorTextField = ((rb) this.f21616j).E;
        if (z10) {
            Selection.setSelection(tPInnerErrorTextField.getEditText().getText(), ((rb) this.f21616j).E.getText().length());
            return;
        }
        C2(tPInnerErrorTextField);
        t3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(View view, boolean z10) {
        TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = ((rb) this.f21616j).D;
        if (z10) {
            Selection.setSelection(tPIndicatorInnerErrorTextField.getEditText().getText(), ((rb) this.f21616j).D.getText().length());
            return;
        }
        A2(tPIndicatorInnerErrorTextField);
        t3();
        T t10 = this.f21616j;
        v3(((rb) t10).D, !TextUtils.isEmpty(((rb) t10).D.getText()) && ((rb) this.f21616j).D.getText().length() >= ((k0) this.f77872l).N() && !((k0) this.f77872l).c0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean Y2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(requireActivity());
        ((rb) this.f21616j).D.getEditText().clearFocus();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            ((k0) this.f77872l).y0(z10);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a3(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f77766w == null) {
            f77766w = new sb.c();
        }
        if (!f77766w.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wifisetting/MeshWifiSettingFragment", "lambda$initAfcView$2", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void b3(TPModalBottomSheet tPModalBottomSheet, View view) {
        cm a10 = cm.a(view);
        a10.f81093e.setOnClickListener(new m0(tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f81092d);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(View view) {
        if (this.f77768s == null) {
            this.f77768s = new sb.c();
        }
        if (!this.f77768s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wifisetting/MeshWifiSettingFragment", "lambda$initAfcView$4", new Object[]{view}))) {
            new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).z(false).A(R.drawable.mp_svg_nav_info).m(R.drawable.mp_svg_cross_circle_surface).j(R.string.talkback_close).f(R.layout.sheet_afc_work_guide).g(new p0()).L(getChildFragmentManager(), "AfcWorkGuideSheet");
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CharSequence d3(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        SpannableString spannableString = new SpannableString(charSequence.toString().replace("\n", ""));
        if (charSequence instanceof Spanned) {
            TextUtils.copySpansFrom((Spanned) charSequence, i10, Math.min(i11, spannableString.length()), (Class) null, spannableString, 0);
        }
        return spannableString;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(View view, boolean z10) {
        TPInnerErrorTextField tPInnerErrorTextField = ((rb) this.f21616j).f84995v;
        if (z10) {
            Selection.setSelection(tPInnerErrorTextField.getEditText().getText(), ((rb) this.f21616j).f84995v.getText().length());
            return;
        }
        C2(tPInnerErrorTextField);
        t3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(View view, boolean z10) {
        TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = ((rb) this.f21616j).f84994u;
        if (z10) {
            Selection.setSelection(tPIndicatorInnerErrorTextField.getEditText().getText(), ((rb) this.f21616j).f84994u.getText().length());
            return;
        }
        A2(tPIndicatorInnerErrorTextField);
        t3();
        T t10 = this.f21616j;
        v3(((rb) t10).f84994u, !TextUtils.isEmpty(((rb) t10).f84994u.getText()) && ((rb) this.f21616j).f84994u.getText().length() >= ((k0) this.f77872l).N() && !((k0) this.f77872l).c0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean g3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(requireActivity());
        ((rb) this.f21616j).f84994u.getEditText().clearFocus();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(View view) {
        if (this.f77768s == null) {
            this.f77768s = new sb.c();
        }
        if (!this.f77768s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wifisetting/MeshWifiSettingFragment", "lambda$initMloEditView$14", new Object[]{view}))) {
            u3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(View view, boolean z10) {
        if (!z10) {
            C2(((rb) this.f21616j).f84995v);
            t3();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CharSequence j3(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        SpannableString spannableString = new SpannableString(charSequence.toString().replace("\n", ""));
        if (charSequence instanceof Spanned) {
            TextUtils.copySpansFrom((Spanned) charSequence, i10, Math.min(i11, spannableString.length()), (Class) null, spannableString, 0);
        }
        return spannableString;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k3(View view, boolean z10) {
        TPInnerErrorTextField tPInnerErrorTextField = ((rb) this.f21616j).f84998y;
        if (z10) {
            Selection.setSelection(tPInnerErrorTextField.getEditText().getText(), ((rb) this.f21616j).f84998y.getText().length());
            return;
        }
        C2(tPInnerErrorTextField);
        t3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(View view, boolean z10) {
        TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = ((rb) this.f21616j).f84997x;
        if (z10) {
            Selection.setSelection(tPIndicatorInnerErrorTextField.getEditText().getText(), ((rb) this.f21616j).f84997x.getText().length());
            return;
        }
        A2(tPIndicatorInnerErrorTextField);
        t3();
        T t10 = this.f21616j;
        v3(((rb) t10).f84997x, !TextUtils.isEmpty(((rb) t10).f84997x.getText()) && ((rb) this.f21616j).f84997x.getText().length() >= ((k0) this.f77872l).N() && !((k0) this.f77872l).c0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean m3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(requireActivity());
        ((rb) this.f21616j).f84997x.getEditText().clearFocus();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(View view) {
        if (this.f77768s == null) {
            this.f77768s = new sb.c();
        }
        if (!this.f77768s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wifisetting/MeshWifiSettingFragment", "lambda$initView$0", new Object[]{view}))) {
            L2();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void o3(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f77766w == null) {
            f77766w = new sb.c();
        }
        if (!f77766w.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wifisetting/MeshWifiSettingFragment", "lambda$showMloHelpDialog$19", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void p3(TPModalBottomSheet tPModalBottomSheet, View view) {
        tq a10 = tq.a(view);
        a10.f85551e.setOnClickListener(new l0(tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f85552f);
    }

    private boolean q3() {
        int i10 = this.f77767r;
        return i10 == 3 || i10 == 2;
    }

    @NonNull
    public static MeshWifiSettingFragment r3(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshWifiSettingFragment meshWifiSettingFragment = new MeshWifiSettingFragment();
        meshWifiSettingFragment.setArguments(bundle);
        return meshWifiSettingFragment;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x005f, code lost:
        if (((gk.rb) r4.f21616j).E.k0() == false) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0077, code lost:
        if (((gk.rb) r4.f21616j).D.k0() == false) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0098, code lost:
        if (((gk.rb) r4.f21616j).f84995v.k0() == false) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00b0, code lost:
        if (((gk.rb) r4.f21616j).f84994u.k0() == false) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0021, code lost:
        if (((gk.rb) r4.f21616j).f84998y.k0() == false) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0039, code lost:
        if (((gk.rb) r4.f21616j).f84997x.k0() == false) goto L_0x003c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void t3() {
        /*
            r4 = this;
            int r0 = r4.f77767r
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L_0x0041
            T r0 = r4.f21616j
            r3 = r0
            gk.rb r3 = (gk.rb) r3
            android.widget.Button r3 = r3.f84999z
            gk.rb r0 = (gk.rb) r0
            com.tplink.design.text.TPInnerErrorTextField r0 = r0.f84998y
            boolean r0 = r0.j0()
            if (r0 == 0) goto L_0x0023
            T r0 = r4.f21616j
            gk.rb r0 = (gk.rb) r0
            com.tplink.design.text.TPInnerErrorTextField r0 = r0.f84998y
            boolean r0 = r0.k0()
            if (r0 == 0) goto L_0x003c
        L_0x0023:
            T r0 = r4.f21616j
            gk.rb r0 = (gk.rb) r0
            com.tplink.design.text.TPIndicatorInnerErrorTextField r0 = r0.f84997x
            boolean r0 = r0.j0()
            if (r0 == 0) goto L_0x003b
            T r0 = r4.f21616j
            gk.rb r0 = (gk.rb) r0
            com.tplink.design.text.TPIndicatorInnerErrorTextField r0 = r0.f84997x
            boolean r0 = r0.k0()
            if (r0 == 0) goto L_0x003c
        L_0x003b:
            r1 = r2
        L_0x003c:
            r3.setEnabled(r1)
            goto L_0x00b3
        L_0x0041:
            r3 = 2
            if (r0 != r3) goto L_0x007a
            T r0 = r4.f21616j
            r3 = r0
            gk.rb r3 = (gk.rb) r3
            android.widget.Button r3 = r3.f84999z
            gk.rb r0 = (gk.rb) r0
            com.tplink.design.text.TPInnerErrorTextField r0 = r0.E
            boolean r0 = r0.j0()
            if (r0 == 0) goto L_0x0061
            T r0 = r4.f21616j
            gk.rb r0 = (gk.rb) r0
            com.tplink.design.text.TPInnerErrorTextField r0 = r0.E
            boolean r0 = r0.k0()
            if (r0 == 0) goto L_0x003c
        L_0x0061:
            T r0 = r4.f21616j
            gk.rb r0 = (gk.rb) r0
            com.tplink.design.text.TPIndicatorInnerErrorTextField r0 = r0.D
            boolean r0 = r0.j0()
            if (r0 == 0) goto L_0x003b
            T r0 = r4.f21616j
            gk.rb r0 = (gk.rb) r0
            com.tplink.design.text.TPIndicatorInnerErrorTextField r0 = r0.D
            boolean r0 = r0.k0()
            if (r0 == 0) goto L_0x003c
            goto L_0x003b
        L_0x007a:
            r3 = 3
            if (r0 != r3) goto L_0x00b3
            T r0 = r4.f21616j
            r3 = r0
            gk.rb r3 = (gk.rb) r3
            android.widget.Button r3 = r3.f84999z
            gk.rb r0 = (gk.rb) r0
            com.tplink.design.text.TPInnerErrorTextField r0 = r0.f84995v
            boolean r0 = r0.j0()
            if (r0 == 0) goto L_0x009a
            T r0 = r4.f21616j
            gk.rb r0 = (gk.rb) r0
            com.tplink.design.text.TPInnerErrorTextField r0 = r0.f84995v
            boolean r0 = r0.k0()
            if (r0 == 0) goto L_0x003c
        L_0x009a:
            T r0 = r4.f21616j
            gk.rb r0 = (gk.rb) r0
            com.tplink.design.text.TPIndicatorInnerErrorTextField r0 = r0.f84994u
            boolean r0 = r0.j0()
            if (r0 == 0) goto L_0x003b
            T r0 = r4.f21616j
            gk.rb r0 = (gk.rb) r0
            com.tplink.design.text.TPIndicatorInnerErrorTextField r0 = r0.f84994u
            boolean r0 = r0.k0()
            if (r0 == 0) goto L_0x003c
            goto L_0x003b
        L_0x00b3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting.MeshWifiSettingFragment.t3():void");
    }

    private void u3() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_nav_help).z(false).m(R.drawable.mp_svg_nav_cross).j(R.string.talkback_close).f(R.layout.sheet_network_mlo_guide).g(new t0()).L(getParentFragmentManager(), "sheetNetworkMloHelp");
    }

    /* access modifiers changed from: private */
    public void v3(TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField, boolean z10) {
        if (!((k0) this.f77872l).Y()) {
            tPIndicatorInnerErrorTextField.y0(z10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0046, code lost:
        if (A2(((gk.rb) r4.f21616j).D) != false) goto L_0x0023;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0067, code lost:
        if (A2(((gk.rb) r4.f21616j).f84994u) != false) goto L_0x0023;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0021, code lost:
        if (A2(((gk.rb) r4.f21616j).f84997x) != false) goto L_0x0023;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void y2() {
        /*
            r4 = this;
            int r0 = r4.f77767r
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L_0x0028
            T r0 = r4.f21616j
            r3 = r0
            gk.rb r3 = (gk.rb) r3
            android.widget.Button r3 = r3.f84999z
            gk.rb r0 = (gk.rb) r0
            com.tplink.design.text.TPInnerErrorTextField r0 = r0.f84998y
            boolean r0 = r4.C2(r0)
            if (r0 == 0) goto L_0x0024
            T r0 = r4.f21616j
            gk.rb r0 = (gk.rb) r0
            com.tplink.design.text.TPIndicatorInnerErrorTextField r0 = r0.f84997x
            boolean r0 = r4.A2(r0)
            if (r0 == 0) goto L_0x0024
        L_0x0023:
            r1 = r2
        L_0x0024:
            r3.setEnabled(r1)
            goto L_0x006a
        L_0x0028:
            r3 = 2
            if (r0 != r3) goto L_0x0049
            T r0 = r4.f21616j
            r3 = r0
            gk.rb r3 = (gk.rb) r3
            android.widget.Button r3 = r3.f84999z
            gk.rb r0 = (gk.rb) r0
            com.tplink.design.text.TPInnerErrorTextField r0 = r0.E
            boolean r0 = r4.C2(r0)
            if (r0 == 0) goto L_0x0024
            T r0 = r4.f21616j
            gk.rb r0 = (gk.rb) r0
            com.tplink.design.text.TPIndicatorInnerErrorTextField r0 = r0.D
            boolean r0 = r4.A2(r0)
            if (r0 == 0) goto L_0x0024
            goto L_0x0023
        L_0x0049:
            r3 = 3
            if (r0 != r3) goto L_0x006a
            T r0 = r4.f21616j
            r3 = r0
            gk.rb r3 = (gk.rb) r3
            android.widget.Button r3 = r3.f84999z
            gk.rb r0 = (gk.rb) r0
            com.tplink.design.text.TPInnerErrorTextField r0 = r0.f84995v
            boolean r0 = r4.C2(r0)
            if (r0 == 0) goto L_0x0024
            T r0 = r4.f21616j
            gk.rb r0 = (gk.rb) r0
            com.tplink.design.text.TPIndicatorInnerErrorTextField r0 = r0.f84994u
            boolean r0 = r4.A2(r0)
            if (r0 == 0) goto L_0x0024
            goto L_0x0023
        L_0x006a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting.MeshWifiSettingFragment.y2():void");
    }

    public boolean A2(@NonNull TPInnerErrorTextField tPInnerErrorTextField) {
        int i10;
        String string;
        String text = tPInnerErrorTextField.getText();
        if (!TextUtils.isEmpty(text)) {
            if (text.length() > ((k0) this.f77872l).M(q3(), text)) {
                string = getString(R.string.please_enter_from_to_characters, Integer.valueOf(((k0) this.f77872l).N()), Integer.valueOf(((k0) this.f77872l).M(q3(), text)));
            } else {
                if (com.tplink.tpm5.component.quicksetup.view.common.d.q(text)) {
                    i10 = R.string.wireless_psw_invalid;
                } else if (text.length() >= ((k0) this.f77872l).N()) {
                    if (!((k0) this.f77872l).g0() || !((k0) this.f77872l).c0()) {
                        if (((k0) this.f77872l).g0() && !com.tplink.tpm5.component.quicksetup.view.common.d.o(text)) {
                            i10 = R.string.wireless_password_isp_error_tip;
                        }
                    } else if (!U2(tPInnerErrorTextField)) {
                        return false;
                    }
                    if (((k0) this.f77872l).Y() && !com.tplink.tpm5.component.quicksetup.view.common.d.i(text)) {
                        i10 = R.string.wireless_password_brazil_error_tip;
                    } else if (text.endsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR) || text.startsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
                        tPInnerErrorTextField.setHelperText(getString(R.string.wireless_password_start_end_with_space_tip));
                        return true;
                    } else {
                        tPInnerErrorTextField.setError((CharSequence) null);
                        return true;
                    }
                }
                string = getString(i10);
            }
            tPInnerErrorTextField.setError((CharSequence) string);
            return false;
        }
        string = ((k0) this.f77872l).H();
        tPInnerErrorTextField.setError((CharSequence) string);
        return false;
    }

    public void B2(@NonNull TPInnerErrorTextField tPInnerErrorTextField) {
        String str;
        int i10;
        String text = tPInnerErrorTextField.getText();
        if (!TextUtils.isEmpty(text) && !vd.b.q(text)) {
            i10 = R.string.wireless_ssid_over_length_tip;
        } else if (TextUtils.isEmpty(text) || !text.startsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
            str = null;
            tPInnerErrorTextField.setError((CharSequence) str);
        } else {
            i10 = R.string.wireless_network_name_start_with_space_error_tip;
        }
        str = getString(i10);
        tPInnerErrorTextField.setError((CharSequence) str);
    }

    public boolean C2(@NonNull TPInnerErrorTextField tPInnerErrorTextField) {
        int i10;
        String text = tPInnerErrorTextField.getText();
        if (TextUtils.isEmpty(text)) {
            i10 = R.string.wireless_ssid_empty_notice;
        } else if (!TextUtils.isEmpty(text) && !vd.b.q(text)) {
            i10 = R.string.wireless_ssid_over_length_tip;
        } else if (!TextUtils.isEmpty(text) && text.startsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
            i10 = R.string.wireless_network_name_start_with_space_error_tip;
        } else if (text.endsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
            tPInnerErrorTextField.setHelperText(getString(R.string.wireless_ssid_end_with_space_tip));
            return true;
        } else {
            tPInnerErrorTextField.setError((CharSequence) null);
            return true;
        }
        tPInnerErrorTextField.setError((CharSequence) getString(i10));
        return false;
    }

    /* access modifiers changed from: protected */
    public void D2() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshAutoUpdateFragment.R1(this.f77876p), MeshAutoUpdateFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: protected */
    public void H2() {
        this.f77767r = 1;
        ((rb) this.f21616j).f84984k.setVisibility(8);
        ((rb) this.f21616j).f84988o.setVisibility(0);
        ((rb) this.f21616j).B.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((rb) this.f21616j).B.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        y2();
    }

    /* access modifiers changed from: protected */
    public void J2() {
        int i10;
        TPMaterialToolBar tPMaterialToolBar;
        ((rb) this.f21616j).f84982i.setVisibility(8);
        if (this.f77876p.b().getMeshInfoBean().isWirelessBand6gSupport()) {
            this.f77767r = 2;
            ((rb) this.f21616j).f84984k.setVisibility(0);
            ((rb) this.f21616j).B.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_arrow_start);
            tPMaterialToolBar = ((rb) this.f21616j).B.f22378b;
            i10 = R.string.talkback_back;
        } else {
            this.f77767r = 1;
            ((rb) this.f21616j).f84988o.setVisibility(0);
            ((rb) this.f21616j).B.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
            tPMaterialToolBar = ((rb) this.f21616j).B.f22378b;
            i10 = R.string.talkback_close;
        }
        tPMaterialToolBar.setNavigationContentDescription(i10);
        y2();
        s3();
    }

    /* access modifiers changed from: protected */
    public void L2() {
        int i10 = this.f77767r;
        if (i10 == 1) {
            G2();
        } else if (i10 == 2) {
            I2();
        } else if (i10 == 3) {
            K2();
        }
    }

    public boolean m() {
        int i10 = this.f77767r;
        if (i10 == 2) {
            H2();
            return true;
        } else if (i10 != 3) {
            return super.m();
        } else {
            J2();
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public Class<k0> r1() {
        return k0.class;
    }

    /* access modifiers changed from: protected */
    public void s3() {
        if (g.q(((rb) this.f21616j).getRoot().getContext())) {
            int i10 = this.f77767r;
            g.b(i10 == 3 ? ((rb) this.f21616j).f84981h : i10 == 2 ? ((rb) this.f21616j).f84987n : ((rb) this.f21616j).f84991r);
        }
    }

    /* access modifiers changed from: protected */
    public void t1() {
        ((k0) this.f77872l).V(this.f77875o.B0());
        ((k0) this.f77872l).T(this.f77875o.g0());
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((rb) this.f21616j).B.f22378b);
        ((rb) this.f21616j).B.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((rb) this.f21616j).B.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((rb) this.f21616j).f84989p.setText(((k0) this.f77872l).g0() ? R.string.quicksetup_create_new_network_content : R.string.quicksetup_create_new_network_create_your_network_content);
        ((rb) this.f21616j).f84990q.setText(((k0) this.f77872l).O());
        ((rb) this.f21616j).f84986m.setText(((k0) this.f77872l).O());
        N2();
        Q2();
        R2();
        ((rb) this.f21616j).f84999z.setEnabled(false);
        ((rb) this.f21616j).f84999z.setOnClickListener(new k0(this));
        O2();
        g.g(((rb) this.f21616j).f84979f).g();
        g.g(((rb) this.f21616j).f84993t).g();
        T t10 = this.f21616j;
        g.x(((rb) t10).B.f22378b, ((rb) t10).f84991r);
    }

    /* access modifiers changed from: protected */
    /* renamed from: x2 */
    public rb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        requireActivity().getWindow().addFlags(8192);
        return rb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }

    public void z2(@NonNull TPInnerErrorTextField tPInnerErrorTextField) {
        String text = tPInnerErrorTextField.getText();
        tPInnerErrorTextField.setError((CharSequence) text.length() > ((k0) this.f77872l).M(q3(), text) ? getString(R.string.please_enter_from_to_characters, Integer.valueOf(((k0) this.f77872l).N()), Integer.valueOf(((k0) this.f77872l).M(q3(), text))) : (TextUtils.isEmpty(text) || !com.tplink.tpm5.component.quicksetup.view.common.d.q(text)) ? null : getString(R.string.wireless_psw_invalid));
    }
}
