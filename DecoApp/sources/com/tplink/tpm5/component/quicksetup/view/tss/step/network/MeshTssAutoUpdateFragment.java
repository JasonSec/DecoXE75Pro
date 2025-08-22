package com.tplink.tpm5.component.quicksetup.view.tss.step.network;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting.MeshAutoUpdateFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting.MeshWifiCreateFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.k0;
import java.util.TimeZone;

public class MeshTssAutoUpdateFragment extends MeshAutoUpdateFragment {
    @NonNull
    public static MeshTssAutoUpdateFragment U1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshTssAutoUpdateFragment meshTssAutoUpdateFragment = new MeshTssAutoUpdateFragment();
        meshTssAutoUpdateFragment.setArguments(bundle);
        return meshTssAutoUpdateFragment;
    }

    /* access modifiers changed from: protected */
    public void K1(AutoUpdateBean autoUpdateBean, TimeZone timeZone) {
        d<MeshOnboardingCriteria> dVar;
        Fragment fragment;
        Class cls;
        ((k0) this.f77872l).t(autoUpdateBean, timeZone);
        if (this.f77877q != null) {
            if (this.f77876p.b().isTssSyncGatewayConfigSetup()) {
                fragment = MeshTssUnplugRouterFragment.G1(this.f77876p);
                dVar = this.f77877q;
                cls = MeshTssUnplugRouterFragment.class;
            } else {
                fragment = MeshWifiCreateFragment.K3(this.f77876p);
                dVar = this.f77877q;
                cls = MeshWifiCreateFragment.class;
            }
            dVar.g(fragment, cls.getSimpleName());
        }
    }
}
