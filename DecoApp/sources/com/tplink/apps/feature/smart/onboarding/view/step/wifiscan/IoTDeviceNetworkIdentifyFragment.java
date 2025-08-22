package com.tplink.apps.feature.smart.onboarding.view.step.wifiscan;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.extensions.spannable.TPSpannableStringBuilder;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.extensions.spannable.b;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceWifiScanViewModel;
import sb.c;
import sb.d;
import y8.h0;

public class IoTDeviceNetworkIdentifyFragment extends IoTBaseFragment<h0, IoTDeviceWifiScanViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private c f41686n;

    private TPSpannableStringBuilder y1() {
        if (((IoTDeviceWifiScanViewModel) this.f41092j).g() == null) {
            return null;
        }
        return a.H().d(getContext(), new b.a().f(Integer.valueOf(c.b.dark_gray)).g(1).a(), getString(c.i.mp_iot_quicksetup_connect_device_network_content_common, ((IoTDeviceWifiScanViewModel) this.f41092j).g().getIotDeviceSSID()), ((IoTDeviceWifiScanViewModel) this.f41092j).g().getIotDeviceSSID());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z1(View view) {
        if (this.f41686n == null) {
            this.f41686n = new sb.c();
        }
        if (!this.f41686n.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/wifiscan/IoTDeviceNetworkIdentifyFragment", "lambda$initView$0", new Object[]{view}))) {
            m();
        }
    }

    public boolean m() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar == null) {
            return super.m();
        }
        eVar.e();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceWifiScanViewModel> p1() {
        return IoTDeviceWifiScanViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
    }

    /* access modifiers changed from: protected */
    public void r1() {
        new com.tplink.apps.feature.smart.onboarding.view.template.e(((h0) this.f28066b).getRoot()).c(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_how_to_identify_device).S(y1()).l0(c.i.mp_iot_quicksetup_connect_to_deco_detail).L(c.h.mp_iot_ill_ssid_identify_guide).Y(new d(this)).I());
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }

    /* access modifiers changed from: protected */
    /* renamed from: x1 */
    public h0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return h0.d(layoutInflater, viewGroup, false);
    }
}
