package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.MeshPPPOEAdvancedBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsMacCloneBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanIPv6Bean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.isp.MeshWanIspVlanSettingFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.u0;
import gk.dl;
import gk.vt;
import sb.c;
import sb.d;

public class MeshAdvancedSettingFragment extends BaseMvvmModalSheet<vt> {
    private static final String V2 = "EXTRA_DIAL_TYPE";
    private c O2;
    private QsVlanBean V1;

    /* renamed from: b2  reason: collision with root package name */
    private QsMacCloneBean f77409b2;

    /* renamed from: i2  reason: collision with root package name */
    private MeshPPPOEAdvancedBean f77410i2;

    /* renamed from: v2  reason: collision with root package name */
    private QsWanIPv6Bean f77411v2;

    /* renamed from: w2  reason: collision with root package name */
    private v f77412w2;

    /* renamed from: x2  reason: collision with root package name */
    private String f77413x2 = "dynamic_ip";
    /* access modifiers changed from: private */

    /* renamed from: y2  reason: collision with root package name */
    public dl f77414y2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            MeshAdvancedSettingFragment meshAdvancedSettingFragment = MeshAdvancedSettingFragment.this;
            meshAdvancedSettingFragment.h2(Boolean.valueOf(meshAdvancedSettingFragment.f77414y2.f81375e.getVisibility() == 8 || !TextUtils.isEmpty(MeshAdvancedSettingFragment.this.f77414y2.f81374d.getText().trim()) || !TextUtils.isEmpty(MeshAdvancedSettingFragment.this.f77414y2.f81373c.getText().trim())));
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
        MeshIPv6SettingFragment.B4(this.f77411v2, this.f77413x2).show(getChildFragmentManager(), MeshIPv6SettingFragment.class.getName());
    }

    private void G3() {
        MeshMacCloneFragment.I3(this.f77409b2).show(getChildFragmentManager(), MeshMacCloneFragment.class.getName());
    }

    private void H3() {
        Class cls;
        FragmentManager fragmentManager;
        TPModalBottomSheet tPModalBottomSheet;
        if (this.f77412w2.Z()) {
            tPModalBottomSheet = MeshWanIspVlanSettingFragment.x4(getArguments(), this.V1);
            fragmentManager = getChildFragmentManager();
            cls = MeshWanIspVlanSettingFragment.class;
        } else {
            tPModalBottomSheet = MeshVlanSettingFragment.O4(this.V1);
            fragmentManager = getChildFragmentManager();
            cls = MeshVlanSettingFragment.class;
        }
        tPModalBottomSheet.show(fragmentManager, cls.getName());
    }

    private void I3(boolean z10) {
        Boolean bool;
        int i10 = 0;
        if (z10) {
            bool = Boolean.valueOf(!TextUtils.isEmpty(this.f77414y2.f81374d.getText().trim()) || !TextUtils.isEmpty(this.f77414y2.f81373c.getText().trim()));
        } else {
            bool = Boolean.TRUE;
        }
        h2(bool);
        TPConstraintCardView tPConstraintCardView = this.f77414y2.f81375e;
        if (!z10) {
            i10 = 8;
        }
        tPConstraintCardView.setVisibility(i10);
    }

    private void J3() {
        if (getArguments() != null) {
            this.f77413x2 = getArguments().getString(V2, "dynamic_ip");
        }
        this.V1 = this.f77412w2.M().f();
        this.f77410i2 = this.f77412w2.A().f();
        this.f77409b2 = this.f77412w2.t().f();
    }

    private void K3() {
        if (this.f77412w2.h0()) {
            ((vt) this.Y).f86063g.setTitleText(this.f77412w2.j0() ? R.string.advanced_iptv_vlan_title : R.string.quicksetup_vlan_setting_vlan);
            ((vt) this.Y).f86063g.setContentText(L3(this.V1) ? R.string.common_on : R.string.common_off);
            ((vt) this.Y).f86063g.setOnClickListener(new a(this));
        } else {
            ((vt) this.Y).f86063g.setVisibility(8);
        }
        boolean z10 = false;
        if (this.f77412w2.d0()) {
            W3();
            ((vt) this.Y).f86061e.setOnClickListener(new b(this));
        } else {
            ((vt) this.Y).f86061e.setVisibility(8);
            ((vt) this.Y).f86063g.K(false);
        }
        V3();
        this.f77414y2 = ((vt) this.Y).f86062f;
        if ("pppoe".equals(this.f77413x2) && this.f77412w2.e0()) {
            ((vt) this.Y).f86062f.getRoot().setVisibility(0);
            C3(this.f77414y2.f81374d);
            C3(this.f77414y2.f81373c);
            this.f77414y2.f81372b.getActionSwitch().setOnUserCheckedChangeListener(new c(this));
            MeshPPPOEAdvancedBean meshPPPOEAdvancedBean = this.f77410i2;
            if (meshPPPOEAdvancedBean != null && meshPPPOEAdvancedBean.isAdvancedEnable()) {
                z10 = true;
            }
            I3(z10);
            X3();
        }
    }

    private boolean L3(QsVlanBean qsVlanBean) {
        if (qsVlanBean == null) {
            return false;
        }
        return this.f77412w2.j0() ? qsVlanBean.isEnable() || qsVlanBean.isIptvEnable() : qsVlanBean.isEnable();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(View view) {
        if (this.O2 == null) {
            this.O2 = new c();
        }
        if (!this.O2.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshAdvancedSettingFragment", "lambda$initView$0", new Object[]{view}))) {
            H3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(View view) {
        if (this.O2 == null) {
            this.O2 = new c();
        }
        if (!this.O2.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshAdvancedSettingFragment", "lambda$initView$1", new Object[]{view}))) {
            G3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            I3(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(View view) {
        if (this.O2 == null) {
            this.O2 = new c();
        }
        if (!this.O2.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshAdvancedSettingFragment", "lambda$showIpv6View$3", new Object[]{view}))) {
            F3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(QsVlanBean qsVlanBean) {
        if (qsVlanBean != null) {
            this.V1 = qsVlanBean;
        }
        ((vt) this.Y).f86063g.setContentText(L3(this.V1) ? R.string.common_on : R.string.common_off);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(QsMacCloneBean qsMacCloneBean) {
        if (qsMacCloneBean != null) {
            this.f77409b2 = qsMacCloneBean;
        }
        W3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(MeshPPPOEAdvancedBean meshPPPOEAdvancedBean) {
        if (meshPPPOEAdvancedBean != null) {
            this.f77410i2 = meshPPPOEAdvancedBean;
        }
        X3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(QsWanIPv6Bean qsWanIPv6Bean) {
        if (qsWanIPv6Bean != null) {
            this.f77411v2 = qsWanIPv6Bean;
        }
        V3();
    }

    @NonNull
    public static MeshAdvancedSettingFragment U3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(V2, str);
        MeshAdvancedSettingFragment meshAdvancedSettingFragment = new MeshAdvancedSettingFragment();
        meshAdvancedSettingFragment.setArguments(bundle);
        return meshAdvancedSettingFragment;
    }

    private void V3() {
        if (this.f77412w2.c0()) {
            td.a.f("onb ipv6 support");
            boolean z10 = false;
            ((vt) this.Y).f86059c.setVisibility(0);
            ((vt) this.Y).f86060d.setOnClickListener(new h(this));
            TPTwoLineItemView tPTwoLineItemView = ((vt) this.Y).f86060d;
            Boolean bool = Boolean.TRUE;
            QsWanIPv6Bean qsWanIPv6Bean = this.f77411v2;
            if (qsWanIPv6Bean != null && qsWanIPv6Bean.getEnableIpv6().booleanValue()) {
                z10 = true;
            }
            tPTwoLineItemView.setContentText(bool.equals(Boolean.valueOf(z10)) ? R.string.common_on : R.string.common_off);
            return;
        }
        td.a.f("onb ipv6 not support");
        ((vt) this.Y).f86059c.setVisibility(8);
    }

    private void W3() {
        QsMacCloneBean qsMacCloneBean = this.f77409b2;
        if (qsMacCloneBean == null || !qsMacCloneBean.isEnable()) {
            ((vt) this.Y).f86061e.setContentText((int) R.string.telephony_voice_mail_setting_default);
        } else {
            ((vt) this.Y).f86061e.setContentText(this.f77409b2.getMac());
        }
    }

    private void X3() {
        MeshPPPOEAdvancedBean meshPPPOEAdvancedBean = this.f77410i2;
        if (meshPPPOEAdvancedBean != null) {
            this.f77414y2.f81372b.setActionChecked(meshPPPOEAdvancedBean.isAdvancedEnable());
            String str = "";
            this.f77414y2.f81374d.setText(this.f77410i2.getServiceName() == null ? str : this.f77410i2.getServiceName());
            TPTextField tPTextField = this.f77414y2.f81373c;
            if (this.f77410i2.getServerName() != null) {
                str = this.f77410i2.getServerName();
            }
            tPTextField.setText(str);
        }
    }

    private void Y3() {
        this.f77412w2.M().j(getViewLifecycleOwner(), new d(this));
        this.f77412w2.t().j(getViewLifecycleOwner(), new e(this));
        this.f77412w2.A().j(getViewLifecycleOwner(), new f(this));
        this.f77412w2.C().j(this, new g(this));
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
        C2(Integer.valueOf(R.string.onboarding_optimize_advanced_settings));
        o2(Integer.valueOf(R.string.common_done));
        S1(Integer.valueOf(R.layout.sheet_wan_advanced_setting));
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        v vVar;
        QsWanIPv6Bean qsWanIPv6Bean;
        super.onDismiss(dialogInterface);
        this.f77412w2.D0(this.V1);
        this.f77412w2.v0(this.f77409b2);
        this.f77412w2.w0(E3());
        if (!this.f77412w2.c0() || ((vt) this.Y).f86059c.getVisibility() != 0) {
            vVar = this.f77412w2;
            qsWanIPv6Bean = null;
        } else {
            vVar = this.f77412w2;
            qsWanIPv6Bean = this.f77411v2;
        }
        vVar.x0(qsWanIPv6Bean);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f77412w2 = (v) new w0(getActivity() == null ? this : getActivity(), (w0.b) new u0(getActivity())).a(v.class);
        J3();
        K3();
        Y3();
    }
}
