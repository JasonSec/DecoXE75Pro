package com.tplink.tpm5.component.quicksetup.view.tss.step.agent.setup;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.common.alias.MeshDeviceAliasInfoBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.a0;
import java.util.Collections;

public class EasyMeshTssAgentAliasFragment extends MeshDeviceAliasInfoBaseFragment<a0> {
    @NonNull
    public static EasyMeshTssAgentAliasFragment F2(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshTssAgentAliasFragment easyMeshTssAgentAliasFragment = new EasyMeshTssAgentAliasFragment();
        easyMeshTssAgentAliasFragment.setArguments(bundle);
        return easyMeshTssAgentAliasFragment;
    }

    /* access modifiers changed from: protected */
    public void U1() {
        if (this.f77844r == 1) {
            this.f77846t.get(0).setNickname(this.f77845s);
        }
        ((a0) this.f77872l).m(this.f77846t);
        if (this.f77877q != null) {
            this.f77877q.g(EasyMeshTssAgentSetupFragment.c3(this.f77876p), EasyMeshTssAgentSetupFragment.class.getName());
        }
    }

    /* access modifiers changed from: protected */
    public boolean c2() {
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<a0> r1() {
        return a0.class;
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
