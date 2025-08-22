package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.isp;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshPPPOEAdvancedBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsMacCloneBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshMacCloneFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.u0;
import gk.vt;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class MeshWanIspAdvancedSettingFragment extends BaseMvvmModalSheet<vt> {
    private static final String V2 = "EXTRA_DIAL_TYPE";

    /* renamed from: w3  reason: collision with root package name */
    private static final String f77574w3 = "EXTRA_CONTAIN_VLAN";
    private c O2;
    private QsVlanBean V1;

    /* renamed from: b2  reason: collision with root package name */
    private QsMacCloneBean f77575b2;

    /* renamed from: i2  reason: collision with root package name */
    private MeshPPPOEAdvancedBean f77576i2;

    /* renamed from: v2  reason: collision with root package name */
    private v f77577v2;

    /* renamed from: w2  reason: collision with root package name */
    private String f77578w2 = "pppoe";

    /* renamed from: x2  reason: collision with root package name */
    private String f77579x2 = MeshRouterWanIspDetailFragment.B;

    /* renamed from: y2  reason: collision with root package name */
    private boolean f77580y2 = false;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            MeshWanIspAdvancedSettingFragment meshWanIspAdvancedSettingFragment = MeshWanIspAdvancedSettingFragment.this;
            meshWanIspAdvancedSettingFragment.h2(Boolean.valueOf(((vt) meshWanIspAdvancedSettingFragment.Y).f86062f.f81375e.getVisibility() == 8 || !TextUtils.isEmpty(((vt) MeshWanIspAdvancedSettingFragment.this.Y).f86062f.f81374d.getText().trim()) || !TextUtils.isEmpty(((vt) MeshWanIspAdvancedSettingFragment.this.Y).f86062f.f81373c.getText().trim())));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void C3(@NonNull TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new a());
    }

    @NonNull
    private MeshPPPOEAdvancedBean E3() {
        String str;
        MeshPPPOEAdvancedBean meshPPPOEAdvancedBean = new MeshPPPOEAdvancedBean();
        boolean I = ((vt) this.Y).f86062f.f81372b.I();
        meshPPPOEAdvancedBean.setAdvancedEnable(I);
        if (I) {
            meshPPPOEAdvancedBean.setServiceName(((vt) this.Y).f86062f.f81374d.getText());
            str = ((vt) this.Y).f86062f.f81373c.getText();
        } else {
            str = null;
            meshPPPOEAdvancedBean.setServiceName((String) null);
        }
        meshPPPOEAdvancedBean.setServerName(str);
        return meshPPPOEAdvancedBean;
    }

    private void F3() {
        MeshMacCloneFragment.I3(this.f77575b2).show(getChildFragmentManager(), MeshMacCloneFragment.class.getName());
    }

    private void G3() {
        MeshWanIspVlanSettingFragment.x4(getArguments(), this.V1).show(getChildFragmentManager(), MeshWanIspVlanSettingFragment.class.getName());
    }

    private void H3(boolean z10) {
        Boolean bool;
        int i10 = 0;
        if (z10) {
            bool = Boolean.valueOf(!TextUtils.isEmpty(((vt) this.Y).f86062f.f81374d.getText().trim()) || !TextUtils.isEmpty(((vt) this.Y).f86062f.f81373c.getText().trim()));
        } else {
            bool = Boolean.TRUE;
        }
        h2(bool);
        TPConstraintCardView tPConstraintCardView = ((vt) this.Y).f86062f.f81375e;
        if (!z10) {
            i10 = 8;
        }
        tPConstraintCardView.setVisibility(i10);
    }

    private void I3() {
        if (getArguments() != null) {
            this.f77578w2 = getArguments().getString(V2, "pppoe");
            this.f77579x2 = getArguments().getString(MeshRouterWanIspDetailFragment.C, MeshRouterWanIspDetailFragment.B);
            this.f77580y2 = getArguments().getBoolean(f77574w3, false);
        }
        if (this.f77580y2) {
            this.V1 = this.f77577v2.M().f();
        }
        this.f77576i2 = this.f77577v2.A().f();
        this.f77575b2 = this.f77577v2.t().f();
    }

    private void J3() {
        ((vt) this.Y).f86059c.setVisibility(8);
        if (!this.f77577v2.h0() || !this.f77580y2) {
            ((vt) this.Y).f86063g.setVisibility(8);
        } else {
            ((vt) this.Y).f86063g.setTitleText(this.f77577v2.j0() ? R.string.advanced_iptv_vlan_title : R.string.quicksetup_vlan_setting_vlan);
            ((vt) this.Y).f86063g.setContentText(K3(this.V1) ? R.string.common_on : R.string.common_off);
            ((vt) this.Y).f86063g.setOnClickListener(new u(this));
        }
        boolean z10 = false;
        if (this.f77577v2.d0()) {
            S3();
            ((vt) this.Y).f86061e.setOnClickListener(new v(this));
        } else {
            ((vt) this.Y).f86061e.setVisibility(8);
            ((vt) this.Y).f86063g.K(false);
        }
        if (!"pppoe".equals(this.f77578w2) || !this.f77577v2.e0() || !MeshRouterWanIspDetailFragment.B.equals(this.f77579x2)) {
            ((vt) this.Y).f86062f.getRoot().setVisibility(8);
            return;
        }
        ((vt) this.Y).f86062f.getRoot().setVisibility(0);
        C3(((vt) this.Y).f86062f.f81374d);
        C3(((vt) this.Y).f86062f.f81373c);
        ((vt) this.Y).f86062f.f81372b.getActionSwitch().setOnUserCheckedChangeListener(new w(this));
        MeshPPPOEAdvancedBean meshPPPOEAdvancedBean = this.f77576i2;
        if (meshPPPOEAdvancedBean != null && meshPPPOEAdvancedBean.isAdvancedEnable()) {
            z10 = true;
        }
        H3(z10);
        T3();
    }

    private boolean K3(QsVlanBean qsVlanBean) {
        if (qsVlanBean == null) {
            return false;
        }
        return this.f77577v2.j0() ? qsVlanBean.isEnable() || qsVlanBean.isIptvEnable() : qsVlanBean.isEnable();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(View view) {
        if (this.O2 == null) {
            this.O2 = new c();
        }
        if (!this.O2.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/isp/MeshWanIspAdvancedSettingFragment", "lambda$initView$0", new Object[]{view}))) {
            G3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(View view) {
        if (this.O2 == null) {
            this.O2 = new c();
        }
        if (!this.O2.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/isp/MeshWanIspAdvancedSettingFragment", "lambda$initView$1", new Object[]{view}))) {
            F3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            H3(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(QsVlanBean qsVlanBean) {
        if (qsVlanBean != null) {
            this.V1 = qsVlanBean;
        }
        ((vt) this.Y).f86063g.setContentText(K3(this.V1) ? R.string.common_on : R.string.common_off);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(QsMacCloneBean qsMacCloneBean) {
        if (qsMacCloneBean != null) {
            this.f77575b2 = qsMacCloneBean;
        }
        S3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(MeshPPPOEAdvancedBean meshPPPOEAdvancedBean) {
        if (meshPPPOEAdvancedBean != null) {
            this.f77576i2 = meshPPPOEAdvancedBean;
        }
        T3();
    }

    @NonNull
    public static MeshWanIspAdvancedSettingFragment R3(String str, String str2, boolean z10, List<DslIspProfileBean> list) {
        Bundle bundle = new Bundle();
        bundle.putString(V2, str);
        bundle.putString(MeshRouterWanIspDetailFragment.C, str2);
        bundle.putBoolean(f77574w3, z10);
        bundle.putParcelableArrayList(MeshRouterWanIspSettingFragment.f77567v, (ArrayList) list);
        MeshWanIspAdvancedSettingFragment meshWanIspAdvancedSettingFragment = new MeshWanIspAdvancedSettingFragment();
        meshWanIspAdvancedSettingFragment.setArguments(bundle);
        return meshWanIspAdvancedSettingFragment;
    }

    private void S3() {
        QsMacCloneBean qsMacCloneBean = this.f77575b2;
        if (qsMacCloneBean == null || !qsMacCloneBean.isEnable()) {
            ((vt) this.Y).f86061e.setContentText((int) R.string.telephony_voice_mail_setting_default);
        } else {
            ((vt) this.Y).f86061e.setContentText(this.f77575b2.getMac());
        }
    }

    private void T3() {
        MeshPPPOEAdvancedBean meshPPPOEAdvancedBean = this.f77576i2;
        if (meshPPPOEAdvancedBean != null) {
            ((vt) this.Y).f86062f.f81372b.setActionChecked(meshPPPOEAdvancedBean.isAdvancedEnable());
            String str = "";
            ((vt) this.Y).f86062f.f81374d.setText(this.f77576i2.getServiceName() == null ? str : this.f77576i2.getServiceName());
            TPTextField tPTextField = ((vt) this.Y).f86062f.f81373c;
            if (this.f77576i2.getServerName() != null) {
                str = this.f77576i2.getServerName();
            }
            tPTextField.setText(str);
        }
    }

    private void U3() {
        if (this.f77580y2) {
            this.f77577v2.M().j(this, new r(this));
        }
        this.f77577v2.t().j(this, new s(this));
        this.f77577v2.A().j(this, new t(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: D3 */
    public vt G2(@NonNull View view, @Nullable Bundle bundle) {
        return vt.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        setCancelable(false);
        a2(false);
        R1(false);
        C2(Integer.valueOf(R.string.mp_ad_advance_settings));
        o2(Integer.valueOf(R.string.common_done));
        S1(Integer.valueOf(R.layout.sheet_wan_advanced_setting));
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        if (this.f77580y2) {
            this.f77577v2.D0(this.V1);
        }
        this.f77577v2.v0(this.f77575b2);
        this.f77577v2.w0(E3());
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f77577v2 = (v) new w0(getActivity() == null ? this : getActivity(), (w0.b) new u0(getActivity())).a(v.class);
        I3();
        J3();
        U3();
    }
}
