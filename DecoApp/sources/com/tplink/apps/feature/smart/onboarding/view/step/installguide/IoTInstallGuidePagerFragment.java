package com.tplink.apps.feature.smart.onboarding.view.step.installguide;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.tplink.apps.design.view.flow.c;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.AbstractPagerContainerFragment;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.d;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.a;

public class IoTInstallGuidePagerFragment extends AbstractPagerContainerFragment<DefaultPagerPageViewModel<IoTPageViewModel>, IoTPageViewModel> implements d.a {

    /* renamed from: q  reason: collision with root package name */
    private IoTOnboardingDeviceModel f41272q;

    /* renamed from: r  reason: collision with root package name */
    protected c<IoTOnboardingCriteria, OnboardingStep> f41273r;

    public static IoTInstallGuidePagerFragment x1(c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        b.g(bundle, cVar);
        IoTInstallGuidePagerFragment ioTInstallGuidePagerFragment = new IoTInstallGuidePagerFragment();
        ioTInstallGuidePagerFragment.setArguments(bundle);
        return ioTInstallGuidePagerFragment;
    }

    public void R() {
        e eVar = this.f29644k;
        if (eVar != null) {
            eVar.e();
        }
        f();
    }

    public void j(View view) {
        e eVar = this.f29644k;
        if (eVar != null) {
            eVar.o(view);
        }
    }

    public void k(String str) {
        if (str.equals(a.f41834a)) {
            Fragment b10 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.c.b(this.f41272q);
            if (b10 instanceof d) {
                ((d) b10).M(this);
            }
            v1(b10, str);
            return;
        }
        super.k(str);
    }

    public boolean m() {
        e eVar;
        if (s1() >= 0 || (eVar = this.f29644k) == null) {
            return super.m();
        }
        eVar.s();
        return true;
    }

    public com.tplink.apps.design.view.flow.template.d<DefaultPagerPageViewModel<IoTPageViewModel>, IoTPageViewModel> r() {
        c<IoTOnboardingCriteria, OnboardingStep> d10 = b.d(getArguments(), IoTOnboardingCriteria.class, OnboardingStep.class);
        this.f41273r = d10;
        if (!(d10 == null || d10.b().getDeviceModel() == null)) {
            this.f41272q = this.f41273r.b().getDeviceModel();
        }
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.f41272q;
        if (ioTOnboardingDeviceModel == null) {
            return null;
        }
        return k.a(ioTOnboardingDeviceModel);
    }

    /* access modifiers changed from: protected */
    public boolean t1() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void v1(Fragment fragment, String str) {
        super.v1(fragment, str);
    }
}
