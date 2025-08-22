package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire;

import android.os.Bundle;
import android.view.View;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.AbstractPagerContainerFragment;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.d;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;

public class DefaultWireInGuideFragment extends AbstractPagerContainerFragment<DefaultPagerPageViewModel<IoTPageViewModel>, IoTPageViewModel> implements d {

    /* renamed from: q  reason: collision with root package name */
    private d.a f41341q;

    /* renamed from: r  reason: collision with root package name */
    private IoTOnboardingDeviceModel f41342r;

    private void x1() {
        if (getArguments() != null) {
            this.f41342r = (IoTOnboardingDeviceModel) getArguments().getSerializable("deviceModel");
        }
    }

    public static DefaultWireInGuideFragment y1(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("deviceModel", ioTOnboardingDeviceModel);
        DefaultWireInGuideFragment defaultWireInGuideFragment = new DefaultWireInGuideFragment();
        defaultWireInGuideFragment.setArguments(bundle);
        return defaultWireInGuideFragment;
    }

    public void M(d.a aVar) {
        this.f41341q = aVar;
    }

    public void j(View view) {
        d.a aVar = this.f41341q;
        if (aVar == null || this.f29644k == null) {
            super.j(view);
        } else {
            aVar.R();
        }
    }

    public boolean m() {
        i();
        return true;
    }

    public com.tplink.apps.design.view.flow.template.d<DefaultPagerPageViewModel<IoTPageViewModel>, IoTPageViewModel> r() {
        x1();
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.f41342r;
        if (ioTOnboardingDeviceModel == null) {
            return null;
        }
        return c.a(ioTOnboardingDeviceModel);
    }

    /* access modifiers changed from: protected */
    public boolean t1() {
        return false;
    }
}
