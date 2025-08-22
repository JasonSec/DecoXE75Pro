package com.tplink.tpm5.component.quicksetup.view.fastswitch.step.restart;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.fastswitch.v;
import gk.fb;

public class MeshFastSwitchRestartFragment extends MeshOnboardingBaseFragment<fb, v> {
    @NonNull
    public static MeshFastSwitchRestartFragment D1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshFastSwitchRestartFragment meshFastSwitchRestartFragment = new MeshFastSwitchRestartFragment();
        meshFastSwitchRestartFragment.setArguments(bundle);
        return meshFastSwitchRestartFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public fb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return fb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<v> r1() {
        return v.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        if (this.f77877q != null) {
            com.tplink.tpm5.component.quicksetup.view.fastswitch.flow.b bVar = new com.tplink.tpm5.component.quicksetup.view.fastswitch.flow.b();
            bVar.l(0, OnboardingStep.FAST_SWITCH_RESTART);
            this.f77877q.G(bVar);
            this.f77877q.l();
        }
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
