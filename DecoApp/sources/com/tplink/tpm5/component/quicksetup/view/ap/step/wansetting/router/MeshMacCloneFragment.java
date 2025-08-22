package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsMacCloneBean;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.u0;
import gk.eq;
import mk.b;
import sb.c;

public class MeshMacCloneFragment extends BaseMvvmModalSheet<eq> {
    private QsMacCloneBean V1 = null;

    /* renamed from: b2  reason: collision with root package name */
    private v f77443b2;

    /* renamed from: i2  reason: collision with root package name */
    private b f77444i2;

    /* renamed from: v2  reason: collision with root package name */
    private c f77445v2;

    private class a extends b {
        public a(EditText editText) {
            super(editText);
        }

        public void afterTextChanged(Editable editable) {
            super.afterTextChanged(editable);
            ((eq) MeshMacCloneFragment.this.Y).f81712c.setError((CharSequence) null);
            MeshMacCloneFragment meshMacCloneFragment = MeshMacCloneFragment.this;
            meshMacCloneFragment.h2(Boolean.valueOf(meshMacCloneFragment.A3()));
        }
    }

    /* access modifiers changed from: private */
    public boolean A3() {
        boolean z10 = !((eq) this.Y).f81711b.getActionRadio().isChecked();
        QsMacCloneBean qsMacCloneBean = this.V1;
        boolean z11 = qsMacCloneBean != null && qsMacCloneBean.isEnable();
        if (z10 == z11) {
            return z11 && !TextUtils.equals(((eq) this.Y).f81712c.getText(), this.V1.getMac());
        }
        return true;
    }

    @NonNull
    private QsMacCloneBean B3() {
        QsMacCloneBean qsMacCloneBean = new QsMacCloneBean();
        boolean z10 = !((eq) this.Y).f81711b.getActionRadio().isChecked();
        qsMacCloneBean.setEnable(z10);
        if (z10) {
            qsMacCloneBean.setCloneMode("custom");
            qsMacCloneBean.setMac(((eq) this.Y).f81712c.getText());
        }
        return qsMacCloneBean;
    }

    private void C3() {
        InputMethodManager inputMethodManager;
        FragmentActivity activity = getActivity();
        if (activity != null && (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) != null && inputMethodManager.isActive() && activity.getCurrentFocus() != null) {
            inputMethodManager.hideSoftInputFromWindow(activity.getCurrentFocus().getWindowToken(), 2);
        }
    }

    private void D3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.V1 = (QsMacCloneBean) arguments.getSerializable(com.tplink.tpm5.component.quicksetup.view.common.c.Q);
        }
    }

    private void E3() {
        QsMacCloneBean qsMacCloneBean = this.V1;
        if (qsMacCloneBean == null || !qsMacCloneBean.isEnable()) {
            J3(false);
        } else {
            String mac = this.V1.getMac();
            J3(true);
            if (d.n(mac)) {
                ((eq) this.Y).f81712c.setText(mac);
                if (((eq) this.Y).f81712c.getEditText() != null) {
                    ((eq) this.Y).f81712c.getEditText().setSelection(mac.length());
                }
            }
        }
        ((eq) this.Y).f81711b.getActionRadio().setClickable(false);
        ((eq) this.Y).f81711b.setOnClickListener(new e0(this));
        ((eq) this.Y).f81715f.getActionRadio().setClickable(false);
        ((eq) this.Y).f81715f.setOnClickListener(new f0(this));
        if (this.f77444i2 == null) {
            a aVar = new a(((eq) this.Y).f81712c.getEditText());
            this.f77444i2 = aVar;
            ((eq) this.Y).f81712c.addTextChangedListener(aVar);
        }
        h2(Boolean.valueOf(A3()));
        g.x(W0(), ((eq) this.Y).f81716g);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(TPModalBottomSheet tPModalBottomSheet) {
        if (z3()) {
            this.f77443b2.v0(B3());
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.f77445v2 == null) {
            this.f77445v2 = new c();
        }
        if (!this.f77445v2.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshMacCloneFragment", "lambda$initView$1", new Object[]{view}))) {
            J3(false);
            C3();
            ((eq) this.Y).f81712c.setError((CharSequence) null);
            h2(Boolean.valueOf(A3()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(View view) {
        if (this.f77445v2 == null) {
            this.f77445v2 = new c();
        }
        if (!this.f77445v2.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshMacCloneFragment", "lambda$initView$2", new Object[]{view}))) {
            J3(true);
            h2(Boolean.valueOf(A3()));
        }
    }

    @NonNull
    public static MeshMacCloneFragment I3(QsMacCloneBean qsMacCloneBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(com.tplink.tpm5.component.quicksetup.view.common.c.Q, qsMacCloneBean);
        MeshMacCloneFragment meshMacCloneFragment = new MeshMacCloneFragment();
        meshMacCloneFragment.setArguments(bundle);
        return meshMacCloneFragment;
    }

    private void J3(boolean z10) {
        ((eq) this.Y).f81711b.setActionChecked(!z10);
        ((eq) this.Y).f81715f.setActionChecked(z10);
        int i10 = 0;
        ((eq) this.Y).f81713d.setVisibility(z10 ? 0 : 8);
        TPTextField tPTextField = ((eq) this.Y).f81712c;
        if (!z10) {
            i10 = 8;
        }
        tPTextField.setVisibility(i10);
    }

    private boolean z3() {
        if (!(!((eq) this.Y).f81711b.getActionRadio().isChecked()) || d.n(((eq) this.Y).f81712c.getText().trim())) {
            ((eq) this.Y).f81712c.setError((CharSequence) null);
            return true;
        }
        ((eq) this.Y).f81712c.setError((CharSequence) getString(R.string.quicksetup_ip_setting_mac_invalid));
        return false;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        setCancelable(false);
        a2(false);
        R1(false);
        C2(Integer.valueOf(R.string.address_detail_mac_address));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        o2(Integer.valueOf(R.string.common_done));
        V1(new d0(this));
        S1(Integer.valueOf(R.layout.sheet_mesh_ap_onboarding_mac_clone));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f77443b2 = (v) new w0((a1) requireActivity(), (w0.b) new u0(requireActivity())).a(v.class);
        D3();
        E3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: y3 */
    public eq G2(@NonNull View view, @Nullable Bundle bundle) {
        return eq.a(view);
    }
}
