package com.tplink.tpm5.component.quicksetup.view.re.step.tss;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.common.alias.MeshDeviceAliasInfoBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import com.tplink.tpm5.component.quicksetup.viewmodel.re.s0;
import gk.kb;
import java.util.Collections;

public class MeshReTssAliasInfoFragment extends MeshDeviceAliasInfoBaseFragment<s0> {
    @NonNull
    public static MeshReTssAliasInfoFragment F2(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshReTssAliasInfoFragment meshReTssAliasInfoFragment = new MeshReTssAliasInfoFragment();
        meshReTssAliasInfoFragment.setArguments(bundle);
        return meshReTssAliasInfoFragment;
    }

    /* access modifiers changed from: protected */
    public void B1() {
        if (getActivity() == null) {
            super.B1();
            return;
        }
        getActivity().setResult(MeshOnboardingActivity.f76510x1);
        getActivity().finish();
    }

    /* access modifiers changed from: protected */
    public void U1() {
        if (this.f77844r == 1) {
            this.f77846t.get(0).setNickname(this.f77845s);
        }
        ((s0) this.f77872l).C(this.f77846t);
        if (this.f77877q != null) {
            this.f77877q.g(MeshReTssAliasSettingFragment.O1(this.f77876p), MeshReTssAliasSettingFragment.class.getName());
        }
    }

    /* access modifiers changed from: protected */
    public void a2() {
        j1(((kb) this.f21616j).f83194q.f22378b);
        ((kb) this.f21616j).f83194q.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_arrow_start);
        ((kb) this.f21616j).f83194q.f22378b.setNavigationContentDescription((int) R.string.talkback_back);
    }

    /* access modifiers changed from: protected */
    public boolean c2() {
        return ((s0) this.f77872l).u();
    }

    public boolean m() {
        B1();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<s0> r1() {
        return s0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        super.t1();
        for (TssDeviceBean next : this.f77876p.b().getTssDeviceList()) {
            DiscoveredDeviceAliasBean discoveredDeviceAliasBean = new DiscoveredDeviceAliasBean(next.getDeviceId(), next.getDeviceDisplayMacAddress(), next.getDeviceModel(), next.getLocalDevice());
            QsNickNameBean qsNickNameBean = new QsNickNameBean();
            qsNickNameBean.setNickname("custom");
            qsNickNameBean.setCustomNickname(d.c(discoveredDeviceAliasBean.getMac()));
            discoveredDeviceAliasBean.setNickname(qsNickNameBean);
            this.f77846t.add(discoveredDeviceAliasBean);
        }
        Collections.sort(this.f77846t);
    }
}
