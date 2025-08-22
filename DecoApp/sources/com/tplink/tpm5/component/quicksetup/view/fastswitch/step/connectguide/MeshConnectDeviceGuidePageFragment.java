package com.tplink.tpm5.component.quicksetup.view.fastswitch.step.connectguide;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.pager.DefaultPagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.AbstractPagerContainerFragment;
import com.tplink.tpm5.component.onboarding.template.c;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePageViewModel;
import yj.a;

public class MeshConnectDeviceGuidePageFragment extends AbstractPagerContainerFragment<DefaultPagerPageViewModel<MeshGuidePageViewModel>, MeshGuidePageViewModel> {

    /* renamed from: r  reason: collision with root package name */
    private b<MeshOnboardingCriteria> f78128r;

    /* renamed from: s  reason: collision with root package name */
    private OnboardingDeviceModel f78129s;

    /* renamed from: t  reason: collision with root package name */
    private EnumOperationMode f78130t;

    @NonNull
    public static MeshConnectDeviceGuidePageFragment t1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshConnectDeviceGuidePageFragment meshConnectDeviceGuidePageFragment = new MeshConnectDeviceGuidePageFragment();
        meshConnectDeviceGuidePageFragment.setArguments(bundle);
        return meshConnectDeviceGuidePageFragment;
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        b<MeshOnboardingCriteria> bVar = this.f78128r;
        if (bVar != null) {
            com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        }
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        Class<MeshOnboardingCriteria> cls = MeshOnboardingCriteria.class;
        this.f78128r = bundle != null ? com.tplink.tpm5.component.onboarding.content.b.e(bundle, cls) : com.tplink.tpm5.component.onboarding.content.b.e(getArguments(), cls);
        super.onViewCreated(view, bundle);
    }

    public c<DefaultPagerPageViewModel<MeshGuidePageViewModel>, MeshGuidePageViewModel> r() {
        b<MeshOnboardingCriteria> bVar = this.f78128r;
        if (bVar != null) {
            this.f78129s = bVar.b().getDeviceModel();
            this.f78130t = this.f78128r.b().getAppOnboardingMode();
        }
        return new a(this.f78129s, this.f78130t);
    }
}
