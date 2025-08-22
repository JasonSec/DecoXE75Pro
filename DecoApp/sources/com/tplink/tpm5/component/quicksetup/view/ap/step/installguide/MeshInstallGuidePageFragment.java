package com.tplink.tpm5.component.quicksetup.view.ap.step.installguide;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.pager.DefaultPagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.AbstractPagerContainerFragment;
import com.tplink.tpm5.component.onboarding.template.c;
import com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePageViewModel;

public class MeshInstallGuidePageFragment extends AbstractPagerContainerFragment<DefaultPagerPageViewModel<MeshGuidePageViewModel>, MeshGuidePageViewModel> {

    /* renamed from: r  reason: collision with root package name */
    private b<MeshOnboardingCriteria> f76782r;

    /* renamed from: s  reason: collision with root package name */
    private EnumOperationMode f76783s = EnumOperationMode.MODE_ROUTER;

    /* renamed from: t  reason: collision with root package name */
    private OnboardingDeviceModel f76784t = OnboardingDeviceModel.M5;

    @NonNull
    private MeshOnboardingAttachmentBean t1() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = new MeshOnboardingAttachmentBean(this.f76784t, this.f76783s);
        b<MeshOnboardingCriteria> bVar = this.f76782r;
        if (bVar != null) {
            meshOnboardingAttachmentBean.setPoEMode(bVar.b().isPoEMode());
        }
        b<MeshOnboardingCriteria> bVar2 = this.f76782r;
        if (!(bVar2 == null || bVar2.b().getMeshInfoBean() == null)) {
            MeshInfoBean meshInfoBean = this.f76782r.b().getMeshInfoBean();
            if (!(meshInfoBean.getNegotiationResult() == null || meshInfoBean.getNegotiationResult().getExtraInfo() == null || meshInfoBean.getNegotiationResult().getExtraInfo().getExtraIsp() == null)) {
                meshOnboardingAttachmentBean.setExtraIsp(meshInfoBean.getNegotiationResult().getExtraInfo().getExtraIsp());
            }
        }
        return meshOnboardingAttachmentBean;
    }

    @NonNull
    public static MeshInstallGuidePageFragment u1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshInstallGuidePageFragment meshInstallGuidePageFragment = new MeshInstallGuidePageFragment();
        meshInstallGuidePageFragment.setArguments(bundle);
        return meshInstallGuidePageFragment;
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        b<MeshOnboardingCriteria> bVar = this.f76782r;
        if (bVar != null) {
            com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        }
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        Class<MeshOnboardingCriteria> cls = MeshOnboardingCriteria.class;
        this.f76782r = bundle != null ? com.tplink.tpm5.component.onboarding.content.b.e(bundle, cls) : com.tplink.tpm5.component.onboarding.content.b.e(getArguments(), cls);
        super.onViewCreated(view, bundle);
    }

    public c<DefaultPagerPageViewModel<MeshGuidePageViewModel>, MeshGuidePageViewModel> r() {
        b<MeshOnboardingCriteria> bVar = this.f76782r;
        if (!(bVar == null || bVar.b().getDeviceModel() == null)) {
            this.f76784t = this.f76782r.b().getDeviceModel();
        }
        b<MeshOnboardingCriteria> bVar2 = this.f76782r;
        if (!(bVar2 == null || bVar2.b().getAppOnboardingMode() == null)) {
            this.f76783s = this.f76782r.b().getAppOnboardingMode();
        }
        return a.a(this.f76784t, this.f76783s, t1());
    }
}
