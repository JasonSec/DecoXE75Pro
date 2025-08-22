package com.tplink.apps.feature.smart.onboarding.view.step.discovery.oldfirmware;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.c;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceFoundViewModel;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import td.a;
import y8.n;

public class IoTDeviceAddFragment extends IoTBaseFragment<n, IoTDeviceFoundViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private static final String f41222n = "IoTDeviceAddFragment";

    /* renamed from: o  reason: collision with root package name */
    private static final String f41223o = "pag/iotonboarding/smart_iot_onboarding_pair.pag";

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(Boolean bool) {
        if (!Boolean.TRUE.equals(bool)) {
            a.e(f41222n, "Add IoT Device Fail");
            e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
            if (eVar != null) {
                eVar.e();
            }
        } else if (this.f41095m != null) {
            this.f41094l.b().setAddedIoTDeviceIdList(((IoTDeviceFoundViewModel) this.f41092j).u());
            this.f41095m.V(this.f41094l);
            this.f41095m.l();
        }
    }

    public static IoTDeviceAddFragment z1(c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        b.g(bundle, cVar);
        IoTDeviceAddFragment ioTDeviceAddFragment = new IoTDeviceAddFragment();
        ioTDeviceAddFragment.setArguments(bundle);
        return ioTDeviceAddFragment;
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceFoundViewModel> p1() {
        return IoTDeviceFoundViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        ((IoTDeviceFoundViewModel) this.f41092j).o();
    }

    /* access modifiers changed from: protected */
    public void r1() {
        PAGView pAGView = new PAGView(requireContext());
        pAGView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        ((n) this.f28066b).f53074b.addView(pAGView);
        pAGView.setComposition(PAGFile.Load(getResources().getAssets(), f41223o));
        pAGView.setRepeatCount(0);
        pAGView.play();
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceFoundViewModel) this.f41092j).t().j(this, new a(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: x1 */
    public n q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        n d10 = n.d(layoutInflater, viewGroup, false);
        j1(d10.f53076d.f22378b);
        d10.f53076d.f22378b.setNavigationIcon(c.f.mp_svg_nav_cross);
        d10.f53076d.f22378b.setNavigationContentDescription(c.i.mp_iot_talkback_close);
        return d10;
    }
}
