package com.tplink.apps.feature.smart.onboarding.view.step.discovery.newfirmware;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.view.flow.c;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.devicesetting.IoTDeviceUnableConfigFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceNewFirmwareAddViewModel;
import java.util.Objects;
import org.libpag.PAGFile;
import y8.p;

public class IoTDeviceNewFirmwareAddFragment extends IoTBaseFragment<p, IoTDeviceNewFirmwareAddViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private static final String f41217n = "pag/iotonboarding/smart_iot_onboarding_pair.pag";

    /* access modifiers changed from: private */
    public /* synthetic */ void A1() {
        ((IoTDeviceNewFirmwareAddViewModel) this.f41092j).p(requireContext());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            ((IoTDeviceNewFirmwareAddViewModel) this.f41092j).u();
        } else if (this.f41095m != null) {
            this.f41095m.g(IoTDeviceUnableConfigFragment.B1(new a(this), this.f41094l, false), IoTDeviceUnableConfigFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(Boolean bool) {
        Boolean bool2 = Boolean.TRUE;
        if (bool2.equals(bool)) {
            if (this.f41095m != null) {
                if (!((IoTDeviceNewFirmwareAddViewModel) this.f41092j).x()) {
                    this.f41094l.b().setAddedIoTDeviceIdList(((IoTDeviceNewFirmwareAddViewModel) this.f41092j).s());
                    this.f41095m.V(this.f41094l);
                }
                if (bool2.equals(this.f41094l.b().isInherit())) {
                    c<IoTOnboardingCriteria, OnboardingStep> c10 = new c.b(this.f41094l).d(OnboardingStep.IOT_QUICK_SETUP).c();
                    this.f41094l = c10;
                    this.f41095m.V(c10);
                }
                this.f41095m.l();
            }
        } else if (this.f41095m != null) {
            IoTDeviceNewFirmwareAddViewModel ioTDeviceNewFirmwareAddViewModel = (IoTDeviceNewFirmwareAddViewModel) this.f41092j;
            Objects.requireNonNull(ioTDeviceNewFirmwareAddViewModel);
            this.f41095m.g(IoTDeviceUnableConfigFragment.B1(new d(ioTDeviceNewFirmwareAddViewModel), this.f41094l, false), IoTDeviceUnableConfigFragment.class.getSimpleName());
        }
    }

    public static IoTDeviceNewFirmwareAddFragment D1(c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        b.g(bundle, cVar);
        IoTDeviceNewFirmwareAddFragment ioTDeviceNewFirmwareAddFragment = new IoTDeviceNewFirmwareAddFragment();
        ioTDeviceNewFirmwareAddFragment.setArguments(bundle);
        return ioTDeviceNewFirmwareAddFragment;
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceNewFirmwareAddViewModel> p1() {
        return IoTDeviceNewFirmwareAddViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        ((IoTDeviceNewFirmwareAddViewModel) this.f41092j).w(this.f41094l.b());
        ((IoTDeviceNewFirmwareAddViewModel) this.f41092j).p(requireContext());
    }

    /* access modifiers changed from: protected */
    public void r1() {
        j1(((p) this.f28066b).f53134f);
        ((p) this.f28066b).f53132d.setComposition(PAGFile.Load(getResources().getAssets(), f41217n));
        ((p) this.f28066b).f53132d.setRepeatCount(0);
        ((p) this.f28066b).f53132d.play();
        ((p) this.f28066b).f53131c.setText(c.i.mp_iot_smart_iot_device_pairing);
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceNewFirmwareAddViewModel) this.f41092j).r().j(this, new b(this));
        ((IoTDeviceNewFirmwareAddViewModel) this.f41092j).v().j(this, new c(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: z1 */
    public p q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return p.d(layoutInflater, viewGroup, false);
    }
}
