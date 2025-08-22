package com.tplink.apps.feature.smart.onboarding.view.step.special;

import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.AbstractPagerContainerFragment;
import com.tplink.apps.design.view.flow.template.d;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;

public class TwoSwitchGuideFragment extends AbstractPagerContainerFragment<DefaultPagerPageViewModel<IoTPageViewModel>, IoTPageViewModel> {
    public static TwoSwitchGuideFragment x1() {
        return new TwoSwitchGuideFragment();
    }

    public boolean m() {
        e eVar;
        if (s1() >= 0 || (eVar = this.f29644k) == null) {
            return super.m();
        }
        eVar.e();
        return true;
    }

    public void p() {
        e eVar = this.f29644k;
        if (eVar != null) {
            eVar.e();
        } else {
            z0();
        }
    }

    public d r() {
        return new t();
    }

    /* access modifiers changed from: protected */
    public boolean t1() {
        return false;
    }
}
