package com.tplink.apps.feature.smart.onboarding.view.step.placementguide;

import android.os.Bundle;
import android.view.View;
import com.tplink.apps.design.view.flow.c;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.AbstractPagerContainerFragment;
import com.tplink.apps.design.view.flow.template.d;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;

public class PlacementGuidePagerFragment extends AbstractPagerContainerFragment<DefaultPagerPageViewModel<IoTPageViewModel>, IoTPageViewModel> {

    /* renamed from: t  reason: collision with root package name */
    private static final String f41429t = "is_from_onboarding";

    /* renamed from: q  reason: collision with root package name */
    private IoTOnboardingDeviceModel f41430q;

    /* renamed from: r  reason: collision with root package name */
    protected c<IoTOnboardingCriteria, OnboardingStep> f41431r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f41432s = false;

    public static PlacementGuidePagerFragment x1(c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        return y1(cVar, false);
    }

    public static PlacementGuidePagerFragment y1(c<IoTOnboardingCriteria, OnboardingStep> cVar, boolean z10) {
        Bundle bundle = new Bundle();
        b.g(bundle, cVar);
        bundle.putBoolean(f41429t, z10);
        PlacementGuidePagerFragment placementGuidePagerFragment = new PlacementGuidePagerFragment();
        placementGuidePagerFragment.setArguments(bundle);
        return placementGuidePagerFragment;
    }

    public void j(View view) {
        e eVar = this.f29644k;
        if (eVar != null) {
            eVar.o(view);
        }
    }

    public boolean m() {
        e eVar;
        if (s1() >= 0 || (eVar = this.f29644k) == null) {
            return super.m();
        }
        eVar.s();
        return true;
    }

    public d<DefaultPagerPageViewModel<IoTPageViewModel>, IoTPageViewModel> r() {
        c<IoTOnboardingCriteria, OnboardingStep> d10 = b.d(getArguments(), IoTOnboardingCriteria.class, OnboardingStep.class);
        this.f41431r = d10;
        if (!(d10 == null || d10.b().getDeviceModel() == null)) {
            this.f41430q = this.f41431r.b().getDeviceModel();
        }
        if (getArguments() != null && getArguments().containsKey(f41429t)) {
            this.f41432s = getArguments().getBoolean(f41429t, false);
        }
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.f41430q;
        if (ioTOnboardingDeviceModel == null) {
            return null;
        }
        return a.a(ioTOnboardingDeviceModel, this.f41432s);
    }

    /* access modifiers changed from: protected */
    public boolean t1() {
        return false;
    }
}
