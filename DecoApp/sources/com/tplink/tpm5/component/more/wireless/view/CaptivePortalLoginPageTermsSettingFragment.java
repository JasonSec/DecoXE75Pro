package com.tplink.tpm5.component.more.wireless.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import gk.xm;
import x2.b;

public class CaptivePortalLoginPageTermsSettingFragment extends TPModalBottomSheet {
    /* access modifiers changed from: private */
    public xm X = null;
    private a0 Y;
    private int Z;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            if (editable.toString().length() < 1 || editable.toString().length() > 500) {
                CaptivePortalLoginPageTermsSettingFragment.this.X.f86471b.setError((CharSequence) CaptivePortalLoginPageTermsSettingFragment.this.getString(R.string.common_input_length_limit, 1, 500));
                return;
            }
            CaptivePortalLoginPageTermsSettingFragment.this.X.f86471b.setError((CharSequence) "");
            CaptivePortalLoginPageTermsSettingFragment.this.N2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public void N2() {
        this.Y.i0(this.X.f86473d.I(), this.X.f86471b.getText());
    }

    private void O2() {
        C2(Integer.valueOf(R.string.about_item_title_terms));
        Y1(TPModalBottomSheet.ScreenType.HALF_SCREEN);
        U1(Boolean.FALSE);
        a2(false);
        setCancelable(false);
        R1(false);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(R.string.common_close));
        V1(new u2(this));
        S1(Integer.valueOf(R.layout.sheet_captive_portal_terms_setting));
    }

    private void P2() {
        if (W0() != null) {
            W0().getTitleView().setClickable(false);
        }
        this.X.f86473d.setActionCheckedChangeListener(new v2(this));
        U2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(TPModalBottomSheet tPModalBottomSheet) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(CompoundButton compoundButton, boolean z10, boolean z11) {
        this.X.f86474e.setVisibility(z10 ? 0 : 8);
        if (z11) {
            N2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        this.X.f86473d.setActionChecked(false);
        N2();
        dismiss();
    }

    private void U2() {
        int i10 = (getResources().getDisplayMetrics().heightPixels * 2) / 3;
        this.Z = i10;
        a0 a0Var = this.Y;
        if (a0Var != null) {
            a0Var.g0(new n(a0.C, Integer.valueOf(i10)));
        }
    }

    private void V2() {
        new b(requireContext()).m(R.string.captive_portal_terms_contents_check_tip).B(R.string.iot_lights_device_not_compatible_continue_text, new s2(this)).r(R.string.common_cancel, new t2()).d(false).O();
    }

    /* access modifiers changed from: private */
    public void W2(CaptivePortalBean.LoginPageBean loginPageBean) {
        if (!(loginPageBean == null || loginPageBean.getTerms() == null)) {
            this.X.f86473d.setActionChecked(loginPageBean.getTerms().isEnable());
            if (loginPageBean.getTerms().getPopContents() != null) {
                this.X.f86471b.setText(loginPageBean.getTerms().getPopContents() == null ? "" : loginPageBean.getTerms().getPopContents());
            }
            if (this.X.f86471b.getEditText() != null) {
                this.X.f86471b.getEditText().setSelection(this.X.f86471b.getText().length());
            }
        }
        this.X.f86471b.addTextChangedListener(new a());
    }

    public void L1(@NonNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.X = xm.a(view);
        a0 a0Var = (a0) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(a0.class);
        this.Y = a0Var;
        a0Var.s().j(getViewLifecycleOwner(), new w2(this));
        P2();
    }

    public void dismiss() {
        if (!this.X.f86473d.I() || (this.X.f86471b.getText().length() >= 1 && this.X.f86471b.getText().length() <= 500)) {
            super.dismiss();
        } else {
            V2();
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        O2();
        super.onCreate(bundle);
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        a0 a0Var = this.Y;
        if (a0Var != null) {
            a0Var.g0(new n(a0.C, Integer.valueOf(-this.Z)));
        }
        super.onDismiss(dialogInterface);
    }
}
