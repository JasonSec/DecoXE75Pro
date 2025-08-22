package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.MeshPPPOEAdvancedBean;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.u0;
import gk.dl;

public class MeshPPPoEAdvancedFragment extends BaseMvvmModalSheet<dl> {

    /* renamed from: i2  reason: collision with root package name */
    private static final String f77447i2 = "pppoe_advanced_bean";
    private MeshPPPOEAdvancedBean V1;

    /* renamed from: b2  reason: collision with root package name */
    private v f77448b2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            MeshPPPoEAdvancedFragment meshPPPoEAdvancedFragment = MeshPPPoEAdvancedFragment.this;
            meshPPPoEAdvancedFragment.h2(Boolean.valueOf(!TextUtils.isEmpty(((dl) meshPPPoEAdvancedFragment.Y).f81374d.getText().trim()) || !TextUtils.isEmpty(((dl) MeshPPPoEAdvancedFragment.this.Y).f81373c.getText().trim())));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void A3(boolean z10) {
        Boolean bool;
        int i10 = 0;
        if (z10) {
            bool = Boolean.valueOf(!TextUtils.isEmpty(((dl) this.Y).f81374d.getText().trim()) || !TextUtils.isEmpty(((dl) this.Y).f81373c.getText().trim()));
        } else {
            bool = Boolean.TRUE;
        }
        h2(bool);
        ((dl) this.Y).f81374d.setVisibility(z10 ? 0 : 8);
        TPTextField tPTextField = ((dl) this.Y).f81373c;
        if (!z10) {
            i10 = 8;
        }
        tPTextField.setVisibility(i10);
    }

    private void B3() {
        if (getArguments() != null) {
            this.V1 = (MeshPPPOEAdvancedBean) getArguments().getSerializable(f77447i2);
        }
    }

    private void C3() {
        ((dl) this.Y).f81372b.setActionChecked(this.V1.isAdvancedEnable());
        ((dl) this.Y).f81374d.setText(this.V1.getServiceName() == null ? "" : this.V1.getServiceName());
        if (((dl) this.Y).f81374d.getEditText() != null) {
            ((dl) this.Y).f81374d.getEditText().setSelection(this.V1.getServiceName() == null ? 0 : this.V1.getServiceName().length());
        }
        A3(this.V1.isAdvancedEnable());
        ((dl) this.Y).f81372b.getActionSwitch().setOnUserCheckedChangeListener(new i0(this));
        y3(((dl) this.Y).f81374d);
        y3(((dl) this.Y).f81373c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(TPModalBottomSheet tPModalBottomSheet) {
        this.f77448b2.w0(new MeshPPPOEAdvancedBean(((dl) this.Y).f81372b.getActionSwitch().isChecked(), ((dl) this.Y).f81374d.getText(), ((dl) this.Y).f81373c.getText()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(CompoundButton compoundButton, boolean z10, boolean z11) {
        A3(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(MeshPPPOEAdvancedBean meshPPPOEAdvancedBean) {
        dismiss();
    }

    @NonNull
    public static MeshPPPoEAdvancedFragment G3(MeshPPPOEAdvancedBean meshPPPOEAdvancedBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f77447i2, meshPPPOEAdvancedBean);
        MeshPPPoEAdvancedFragment meshPPPoEAdvancedFragment = new MeshPPPoEAdvancedFragment();
        meshPPPoEAdvancedFragment.setArguments(bundle);
        return meshPPPoEAdvancedFragment;
    }

    private void H3() {
        this.f77448b2.A().j(this, new g0(this));
    }

    private void y3(@NonNull TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new a());
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        C2(Integer.valueOf(R.string.pppoe_advanced_optional_settings));
        o2(Integer.valueOf(R.string.common_done));
        S1(Integer.valueOf(R.layout.layout_pppoe_options_setting));
        V1(new h0(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f77448b2 = (v) new w0((a1) requireActivity(), (w0.b) new u0(requireActivity())).a(v.class);
        B3();
        C3();
        H3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: z3 */
    public dl G2(@NonNull View view, @Nullable Bundle bundle) {
        return dl.a(view);
    }
}
