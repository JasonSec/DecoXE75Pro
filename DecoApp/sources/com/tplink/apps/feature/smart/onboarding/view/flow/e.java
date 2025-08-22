package com.tplink.apps.feature.smart.onboarding.view.flow;

import com.tplink.apps.design.view.flow.b;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final b<IoTOnboardingCriteria, OnboardingStep> f41047a;

    private e(IoTOnboardingDeviceModel ioTOnboardingDeviceModel, boolean z10) {
        this.f41047a = z10 ? new f() : ioTOnboardingDeviceModel.getAddDeviceType().getOnboardingFlow();
    }

    public static e a(IoTOnboardingDeviceModel ioTOnboardingDeviceModel, boolean z10) {
        return new e(ioTOnboardingDeviceModel, z10);
    }

    public b<IoTOnboardingCriteria, OnboardingStep> b() {
        b<IoTOnboardingCriteria, OnboardingStep> bVar = this.f41047a;
        return bVar == null ? new b() : bVar;
    }
}
