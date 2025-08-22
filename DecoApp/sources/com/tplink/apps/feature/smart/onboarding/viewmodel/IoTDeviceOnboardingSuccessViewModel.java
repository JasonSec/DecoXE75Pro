package com.tplink.apps.feature.smart.onboarding.viewmodel;

import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.tss.repository.h;
import com.tplink.apps.feature.smart.onboarding.bean.analysis.DeviceInfoBean;
import com.tplink.apps.feature.smart.onboarding.bean.analysis.IotOnBoardingAnalysisBean;
import dagger.hilt.android.lifecycle.HiltViewModel;
import i5.a;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import k5.b;

@HiltViewModel
public class IoTDeviceOnboardingSuccessViewModel extends IoTOnboardingFlowBaseViewModel {

    /* renamed from: e  reason: collision with root package name */
    private final b f41953e;

    /* renamed from: f  reason: collision with root package name */
    private final h f41954f;

    @Inject
    public IoTDeviceOnboardingSuccessViewModel(m0 m0Var, b bVar, h hVar) {
        super(m0Var);
        this.f41953e = bVar;
        this.f41954f = hVar;
    }

    public void k(@NonNull List<IotClientBean> list, String str) {
        a d02 = this.f41953e.d0();
        DeviceInfoBean deviceInfoBean = new DeviceInfoBean(d02.b(), d02.f(), d02.e());
        ArrayList arrayList = new ArrayList();
        for (IotClientBean type_name : list) {
            arrayList.add(new DeviceInfoBean(type_name.getType_name(), str));
        }
        e("CategoryIoTQuickSetup", "ActionComplete", new IotOnBoardingAnalysisBean(deviceInfoBean, (List<DeviceInfoBean>) arrayList).toString());
        this.f41954f.b("Tapo");
    }
}
