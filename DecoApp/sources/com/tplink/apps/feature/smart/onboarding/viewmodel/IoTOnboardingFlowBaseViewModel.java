package com.tplink.apps.feature.smart.onboarding.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;

@HiltViewModel
public class IoTOnboardingFlowBaseViewModel extends BaseSavedStateViewModel {

    /* renamed from: c  reason: collision with root package name */
    protected IoTOnboardingCriteria f41997c;

    /* renamed from: d  reason: collision with root package name */
    protected IoTOnboardingDeviceModel f41998d;

    @Inject
    public IoTOnboardingFlowBaseViewModel(m0 m0Var) {
        super(m0Var);
    }

    public IoTOnboardingDeviceModel g() {
        return this.f41998d;
    }

    public IoTOnboardingCriteria h() {
        return this.f41997c;
    }

    public void i(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.f41998d = ioTOnboardingDeviceModel;
    }

    public void j(IoTOnboardingCriteria ioTOnboardingCriteria) {
        this.f41997c = ioTOnboardingCriteria;
        if (ioTOnboardingCriteria != null) {
            this.f41998d = ioTOnboardingCriteria.getDeviceModel();
        }
    }
}
