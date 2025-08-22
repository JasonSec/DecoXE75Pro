package com.tplink.tpm5.component.quicksetup.view.re.step.tss;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.tplink.tpm5.component.account.feedback.view.CommonWebActivity;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.alias.MeshDeviceAliasFailedBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.re.s0;
import java.util.List;

public class MeshReTssAliasFailedFragment extends MeshDeviceAliasFailedBaseFragment<s0> {
    @NonNull
    public static MeshReTssAliasFailedFragment O1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshReTssAliasFailedFragment meshReTssAliasFailedFragment = new MeshReTssAliasFailedFragment();
        meshReTssAliasFailedFragment.setArguments(bundle);
        return meshReTssAliasFailedFragment;
    }

    /* access modifiers changed from: protected */
    public List<DiscoveredDeviceAliasBean> F1() {
        return ((s0) this.f77872l).o();
    }

    /* access modifiers changed from: protected */
    public List<DiscoveredDeviceAliasBean> G1() {
        return ((s0) this.f77872l).q();
    }

    /* access modifiers changed from: protected */
    public void H1() {
        Intent intent = new Intent(requireActivity(), CommonWebActivity.class);
        intent.putExtra("url", "https://www.tp-link.com/en/support/faq/1447/?app=deco");
        startActivity(intent);
    }

    /* access modifiers changed from: protected */
    public void I1() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.e();
        }
        ((s0) this.f77872l).j();
    }

    /* access modifiers changed from: protected */
    public Class<s0> r1() {
        return s0.class;
    }
}
