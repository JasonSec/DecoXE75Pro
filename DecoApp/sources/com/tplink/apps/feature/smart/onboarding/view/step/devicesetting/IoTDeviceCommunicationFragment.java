package com.tplink.apps.feature.smart.onboarding.view.step.devicesetting;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.view.flow.c;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.IoTDeviceUnableConnectFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceCommunicationViewModel;
import java.util.Objects;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;
import y8.p;

public class IoTDeviceCommunicationFragment extends IoTBaseFragment<p, IoTDeviceCommunicationViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private static final String f41171n = "pag/iotonboarding/smart_iot_onboarding_communication.pag";

    /* access modifiers changed from: private */
    public void B1(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            ((IoTDeviceCommunicationViewModel) this.f41092j).Y(requireContext());
            return;
        }
        ((IoTDeviceCommunicationViewModel) this.f41092j).t();
        if (this.f41095m != null) {
            this.f41095m.g(IoTDeviceUnableConnectWifiFragment.z1(this.f41094l), IoTDeviceUnableConnectWifiFragment.class.getSimpleName());
        }
    }

    private void C1() {
        IoTKasaDeviceInheritFragment.Y2().show(getChildFragmentManager(), IoTKasaDeviceInheritFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public void D1(Integer num) {
        ((IoTDeviceCommunicationViewModel) this.f41092j).t();
        if (this.f41095m != null && num != null) {
            if (num.intValue() == 2 || num.intValue() == 3) {
                this.f41095m.g(IoTDeviceUnableConnectFragment.Y1(this.f41094l, (IoTDeviceUnableConnectFragment.b) null, num.intValue()), IoTDeviceUnableConnectFragment.class.getSimpleName());
            }
        }
    }

    /* access modifiers changed from: private */
    public void E1(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            this.f41094l.b().setInherit(((IoTDeviceCommunicationViewModel) this.f41092j).J());
            this.f41094l.b().setNeedGetInherit(((IoTDeviceCommunicationViewModel) this.f41092j).H());
            e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
            if (eVar != null) {
                eVar.V(this.f41094l);
                this.f41095m.l();
                return;
            }
            return;
        }
        ((IoTDeviceCommunicationViewModel) this.f41092j).t();
        if (this.f41095m != null) {
            this.f41095m.g(IoTDeviceUnableConnectWifiFragment.z1(this.f41094l), IoTDeviceUnableConnectWifiFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(Void voidR) {
        C1();
    }

    public static IoTDeviceCommunicationFragment G1(c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        b.g(bundle, cVar);
        IoTDeviceCommunicationFragment ioTDeviceCommunicationFragment = new IoTDeviceCommunicationFragment();
        ioTDeviceCommunicationFragment.setArguments(bundle);
        return ioTDeviceCommunicationFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: A1 */
    public p q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return p.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void H1(String str, int i10) {
        PAGFile Load = PAGFile.Load(getResources().getAssets(), str);
        Load.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), this.f41093k.getDeviceImageRes())));
        ((p) this.f28066b).f53132d.setComposition(Load);
        ((p) this.f28066b).f53132d.setRepeatCount(i10);
        g7.b J0 = J0();
        PAGView pAGView = ((p) this.f28066b).f53132d;
        Objects.requireNonNull(pAGView);
        J0.post(new a(pAGView));
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        H1(f41171n, 0);
        ((IoTDeviceCommunicationViewModel) this.f41092j).z();
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceCommunicationViewModel> p1() {
        return IoTDeviceCommunicationViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        ((IoTDeviceCommunicationViewModel) this.f41092j).C(this.f41094l.b());
    }

    /* access modifiers changed from: protected */
    public void r1() {
        j1(((p) this.f28066b).f53134f);
        ((p) this.f28066b).f53131c.setText(c.i.mp_iot_quicksetup_connect_to_deco_network);
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceCommunicationViewModel) this.f41092j).w().j(this, new b(this));
        ((IoTDeviceCommunicationViewModel) this.f41092j).y().j(this, new c(this));
        ((IoTDeviceCommunicationViewModel) this.f41092j).B().j(this, new d(this));
        ((IoTDeviceCommunicationViewModel) this.f41092j).A().j(this, new e(this));
    }
}
