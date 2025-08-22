package com.tplink.tpm5.component.quicksetup.view.tss.step.softap;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.ap.step.softap.MeshWiFiConnectFragment;

public class MeshTssWifiConnectFragment extends MeshWiFiConnectFragment {
    @NonNull
    public static MeshTssWifiConnectFragment P3(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshTssWifiConnectFragment meshTssWifiConnectFragment = new MeshTssWifiConnectFragment();
        meshTssWifiConnectFragment.setArguments(bundle);
        return meshTssWifiConnectFragment;
    }

    /* access modifiers changed from: protected */
    public boolean M3() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void o3() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.G(new com.tplink.tpm5.component.quicksetup.view.tss.flow.b());
        }
    }
}
