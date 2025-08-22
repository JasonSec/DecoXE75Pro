package com.tplink.tpm5.component.quicksetup.view.tss.step.remove;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.fastswitch.step.removedevice.MeshFastSwitchRemoveDeviceFragment;

public class MeshFastSwitchTssRemoveDeviceFragment extends MeshFastSwitchRemoveDeviceFragment {
    @NonNull
    public static MeshFastSwitchTssRemoveDeviceFragment R1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshFastSwitchTssRemoveDeviceFragment meshFastSwitchTssRemoveDeviceFragment = new MeshFastSwitchTssRemoveDeviceFragment();
        meshFastSwitchTssRemoveDeviceFragment.setArguments(bundle);
        return meshFastSwitchTssRemoveDeviceFragment;
    }

    /* access modifiers changed from: protected */
    public String I1() {
        return this.f77876p.b().getTssApDevice().getDeviceId();
    }
}
