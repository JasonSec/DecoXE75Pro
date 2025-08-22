package com.tplink.tpm5.component.quicksetup.view.re.step.installguide;

import ak.a;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.pager.DefaultPagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.AbstractPagerContainerFragment;
import com.tplink.tpm5.component.onboarding.template.c;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePageViewModel;

public class MeshReOnboardingInstallGuideFragment extends AbstractPagerContainerFragment<DefaultPagerPageViewModel<MeshGuidePageViewModel>, MeshGuidePageViewModel> {

    /* renamed from: t  reason: collision with root package name */
    private static final String f78344t = "tagAutoMeshGuide";

    /* renamed from: u  reason: collision with root package name */
    private static final String f78345u = "tagDevicePlacementGuide";

    /* renamed from: r  reason: collision with root package name */
    private OnboardingDeviceModel f78346r;

    /* renamed from: s  reason: collision with root package name */
    private b<MeshOnboardingCriteria> f78347s;

    @NonNull
    public static MeshReOnboardingInstallGuideFragment t1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshReOnboardingInstallGuideFragment meshReOnboardingInstallGuideFragment = new MeshReOnboardingInstallGuideFragment();
        meshReOnboardingInstallGuideFragment.setArguments(bundle);
        return meshReOnboardingInstallGuideFragment;
    }

    @NonNull
    public static MeshReOnboardingInstallGuideFragment u1(b<MeshOnboardingCriteria> bVar, boolean z10) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        bundle.putBoolean(f78344t, z10);
        MeshReOnboardingInstallGuideFragment meshReOnboardingInstallGuideFragment = new MeshReOnboardingInstallGuideFragment();
        meshReOnboardingInstallGuideFragment.setArguments(bundle);
        return meshReOnboardingInstallGuideFragment;
    }

    @NonNull
    public static MeshReOnboardingInstallGuideFragment v1(boolean z10, b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        bundle.putBoolean(f78345u, z10);
        MeshReOnboardingInstallGuideFragment meshReOnboardingInstallGuideFragment = new MeshReOnboardingInstallGuideFragment();
        meshReOnboardingInstallGuideFragment.setArguments(bundle);
        return meshReOnboardingInstallGuideFragment;
    }

    public boolean m() {
        d dVar;
        if (r1() >= 0 || (dVar = this.f75302m) == null) {
            return super.m();
        }
        dVar.t();
        return true;
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        b<MeshOnboardingCriteria> bVar = this.f78347s;
        if (bVar != null) {
            com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        }
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        Class<MeshOnboardingCriteria> cls = MeshOnboardingCriteria.class;
        this.f78347s = bundle != null ? com.tplink.tpm5.component.onboarding.content.b.e(bundle, cls) : com.tplink.tpm5.component.onboarding.content.b.e(getArguments(), cls);
        super.onViewCreated(view, bundle);
    }

    public c<DefaultPagerPageViewModel<MeshGuidePageViewModel>, MeshGuidePageViewModel> r() {
        b<MeshOnboardingCriteria> bVar = this.f78347s;
        if (!(bVar == null || bVar.b().getDeviceModel() == null)) {
            this.f78346r = this.f78347s.b().getDeviceModel();
        }
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = new MeshOnboardingAttachmentBean(this.f78346r);
        if (getArguments() != null) {
            meshOnboardingAttachmentBean.setAutoMeshGuide(getArguments().getBoolean(f78344t, false));
        }
        b<MeshOnboardingCriteria> bVar2 = this.f78347s;
        if (bVar2 != null) {
            meshOnboardingAttachmentBean.setQsMasterResult(bVar2.b().getMasterResult());
            meshOnboardingAttachmentBean.setReAddNewDevice(this.f78347s.b().isReAddNewDevice());
            meshOnboardingAttachmentBean.setEasyMeshSetup(this.f78347s.b().isEasyMeshSetup());
        }
        if (getArguments() == null || !getArguments().getBoolean(f78345u, false)) {
            OnboardingDeviceModel onboardingDeviceModel = this.f78346r;
            if (onboardingDeviceModel == null) {
                return null;
            }
            return a.a(onboardingDeviceModel, meshOnboardingAttachmentBean);
        }
        OnboardingDeviceModel onboardingDeviceModel2 = this.f78346r;
        if (onboardingDeviceModel2 == null) {
            return null;
        }
        return new bk.a(onboardingDeviceModel2, true);
    }
}
