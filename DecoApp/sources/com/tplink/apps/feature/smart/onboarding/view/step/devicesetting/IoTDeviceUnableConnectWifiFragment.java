package com.tplink.apps.feature.smart.onboarding.view.step.devicesetting;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.e;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceCommunicationViewModel;
import sb.c;
import sb.d;
import y8.i0;

public class IoTDeviceUnableConnectWifiFragment extends IoTBaseFragment<i0, IoTDeviceCommunicationViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private c f41176n;

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(View view) {
        if (this.f41176n == null) {
            this.f41176n = new c();
        }
        if (!this.f41176n.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/devicesetting/IoTDeviceUnableConnectWifiFragment", "lambda$initView$0", new Object[]{view}))) {
            m();
        }
    }

    public static IoTDeviceUnableConnectWifiFragment z1(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        b.g(bundle, cVar);
        IoTDeviceUnableConnectWifiFragment ioTDeviceUnableConnectWifiFragment = new IoTDeviceUnableConnectWifiFragment();
        ioTDeviceUnableConnectWifiFragment.setArguments(bundle);
        return ioTDeviceUnableConnectWifiFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String L0() {
        if (!((IoTDeviceCommunicationViewModel) this.f41092j).K()) {
            return "KasaOnBoardingSetQuickSetupInfoFailed";
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceCommunicationViewModel> p1() {
        return IoTDeviceCommunicationViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
    }

    /* access modifiers changed from: protected */
    public void r1() {
        new e(((i0) this.f28066b).getRoot()).c(new IoTPageViewModel.b().q0(c.i.mp_iot_unable_connect_network).Z(c.f.mp_svg_nav_cross).Y(new h(this)).n0(c.f.mp_iot_layout_iot_onboarding_unconnect_wifi_tips).I());
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }

    /* access modifiers changed from: protected */
    /* renamed from: x1 */
    public i0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        i0 d10 = i0.d(layoutInflater, viewGroup, false);
        q1();
        return d10;
    }
}
