package com.tplink.tpm5.component.quicksetup.view.tss.step.controller.setup;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.devicesetting.MeshCustomLocationFragment;
import com.tplink.tpm5.component.quicksetup.view.common.alias.MeshDeviceAliasInfoBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting.MeshReOnboardingAliasSelectFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.i0;
import gk.kb;
import java.util.Collections;

public class EasyMeshTssAliasInfoFragment extends MeshDeviceAliasInfoBaseFragment<i0> {
    /* access modifiers changed from: private */
    public /* synthetic */ void I2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        U1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(DiscoveredDeviceAliasBean discoveredDeviceAliasBean, QsNickNameBean qsNickNameBean) {
        u2(qsNickNameBean, discoveredDeviceAliasBean);
        this.f77848v.p();
    }

    @NonNull
    public static EasyMeshTssAliasInfoFragment L2(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshTssAliasInfoFragment easyMeshTssAliasInfoFragment = new EasyMeshTssAliasInfoFragment();
        easyMeshTssAliasInfoFragment.setArguments(bundle);
        return easyMeshTssAliasInfoFragment;
    }

    /* access modifiers changed from: protected */
    public void U1() {
        if (this.f77844r == 1) {
            this.f77846t.get(0).setNickname(this.f77845s);
        }
        ((i0) this.f77872l).A(this.f77846t);
        if (this.f77877q != null) {
            this.f77877q.g(EasyMeshTssAliasSettingFragment.K1(this.f77876p), EasyMeshTssAliasSettingFragment.class.getName());
        }
    }

    /* access modifiers changed from: protected */
    public void Y1() {
        super.Y1();
        ((kb) this.f21616j).f83184g.setVisibility(8);
        ((kb) this.f21616j).f83191n.setText(R.string.tss_v2_easy_mesh_controller_alias_title);
        ((kb) this.f21616j).f83190m.setText(R.string.tss_v2_easy_mesh_controller_alias_content);
        ((kb) this.f21616j).f83193p.setText(R.string.tss_v2_easy_mesh_controller_alias_tip);
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        super.Z1();
        ((kb) this.f21616j).f83191n.setText(R.string.easy_mesh_device_alias_info_title);
        ((kb) this.f21616j).f83190m.setText(R.string.easy_mesh_device_alias_info_subtitle);
    }

    /* access modifiers changed from: protected */
    public boolean c2() {
        return ((i0) this.f77872l).s();
    }

    /* access modifiers changed from: protected */
    public Class<i0> r1() {
        return i0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        super.t1();
        for (TssDeviceBean next : this.f77876p.b().getTssDeviceList()) {
            DiscoveredDeviceAliasBean discoveredDeviceAliasBean = new DiscoveredDeviceAliasBean(next.getDeviceId(), next.getDeviceDisplayMacAddress(), next.getDeviceModel(), next.getLocalDevice());
            discoveredDeviceAliasBean.setCountryCode(next.getCountryCode());
            discoveredDeviceAliasBean.setBrandType(next.getBrandType());
            QsNickNameBean qsNickNameBean = new QsNickNameBean();
            qsNickNameBean.setNickname("custom");
            qsNickNameBean.setCustomNickname(d.b(discoveredDeviceAliasBean.getBrandType(), discoveredDeviceAliasBean.getMac()));
            discoveredDeviceAliasBean.setNickname(qsNickNameBean);
            this.f77846t.add(discoveredDeviceAliasBean);
        }
        Collections.sort(this.f77846t);
    }

    /* access modifiers changed from: protected */
    public void y2() {
        new x2.b(requireContext()).J(R.string.tss_v2_easy_mesh_controller_alias_not_set_title).m(R.string.tss_v2_easy_mesh_controller_alias_not_set_message).B(R.string.quick_setup_continue_anyway, new c(this)).r(R.string.common_cancel, new d()).O();
    }

    /* access modifiers changed from: protected */
    public void z2(@NonNull DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        MeshReOnboardingAliasSelectFragment D3 = MeshReOnboardingAliasSelectFragment.D3(discoveredDeviceAliasBean.getNickname(), c2());
        D3.G3(new b(this, discoveredDeviceAliasBean));
        D3.show(getChildFragmentManager(), MeshCustomLocationFragment.class.getName());
    }
}
