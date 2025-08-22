package com.tplink.apps.feature.smart.onboarding.view.step.devicesetting;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.extensions.spannable.TPSpannableStringBuilder;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.e;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTOnboardingFlowBaseViewModel;
import sb.c;
import sb.d;
import y8.i0;

public class IoTDeviceUnableConfigFragment extends IoTBaseFragment<i0, IoTOnboardingFlowBaseViewModel> {

    /* renamed from: q  reason: collision with root package name */
    public static final String f41172q = "addIoTDeviceFail";

    /* renamed from: n  reason: collision with root package name */
    private boolean f41173n;

    /* renamed from: o  reason: collision with root package name */
    private a f41174o;

    /* renamed from: p  reason: collision with root package name */
    private c f41175p;

    public interface a {
        void a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A1(View view) {
        a aVar;
        if (this.f41175p == null) {
            this.f41175p = new c();
        }
        if (!this.f41175p.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/devicesetting/IoTDeviceUnableConfigFragment", "lambda$initView$1", new Object[]{view})) && this.f41095m != null && (aVar = this.f41174o) != null) {
            aVar.a();
            this.f41095m.e();
        }
    }

    public static IoTDeviceUnableConfigFragment B1(a aVar, com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar, boolean z10) {
        Bundle bundle = new Bundle();
        b.g(bundle, cVar);
        IoTDeviceUnableConfigFragment ioTDeviceUnableConfigFragment = new IoTDeviceUnableConfigFragment();
        bundle.putBoolean(f41172q, z10);
        ioTDeviceUnableConfigFragment.C1(aVar);
        ioTDeviceUnableConfigFragment.setArguments(bundle);
        return ioTDeviceUnableConfigFragment;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z1(View view) {
        if (this.f41175p == null) {
            this.f41175p = new c();
        }
        if (!this.f41175p.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/devicesetting/IoTDeviceUnableConfigFragment", "lambda$initView$0", new Object[]{view}))) {
            m();
        }
    }

    public void C1(a aVar) {
        this.f41174o = aVar;
    }

    /* access modifiers changed from: protected */
    public Class<IoTOnboardingFlowBaseViewModel> p1() {
        return IoTOnboardingFlowBaseViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        if (getArguments() != null && getArguments().containsKey(f41172q)) {
            this.f41173n = getArguments().getBoolean(f41172q, false);
        }
    }

    /* access modifiers changed from: protected */
    public void r1() {
        e eVar = new e(((i0) this.f28066b).getRoot());
        IoTPageViewModel.b b02 = new IoTPageViewModel.b().q0(c.i.mp_iot_network_unstable_tip).Z(c.f.mp_svg_nav_cross).Y(new f(this)).L(c.h.mp_iot_ic_connect_cloud_fail).d0(c.i.mp_iot_common_try_again).b0(new g(this));
        if (this.f41173n) {
            b02.S(new TPSpannableStringBuilder(getString(c.i.mp_iot_quicksetup_make_sure_phone_connect_device, this.f41093k.getIotDeviceSSID())));
        }
        eVar.c(b02.I());
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }

    /* access modifiers changed from: protected */
    /* renamed from: y1 */
    public i0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        i0 d10 = i0.d(layoutInflater, viewGroup, false);
        q1();
        return d10;
    }
}
