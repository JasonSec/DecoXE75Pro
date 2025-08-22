package com.tplink.apps.feature.smart.onboarding.view.step.discovery.oldfirmware;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceFoundViewModel;
import com.tplink.design.util.accessibility.g;
import java.util.List;
import sb.c;
import sb.d;
import y8.r;

public class IoTDeviceHueBridgeFoundListFragment extends IoTBaseFragment<r, IoTDeviceFoundViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private c f41228n;

    /* access modifiers changed from: private */
    public /* synthetic */ void A1(View view) {
        IotClientBean iotClientBean;
        if (this.f41228n == null) {
            this.f41228n = new c();
        }
        if (!this.f41228n.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/oldfirmware/IoTDeviceHueBridgeFoundListFragment", "lambda$initView$1", new Object[]{view})) && (iotClientBean = (IotClientBean) view.getTag()) != null && this.f41095m != null) {
            this.f41095m.g(IoTDeviceHueBridgePairFragment.F1(this.f41094l, iotClientBean.getIot_client_id()), IoTDeviceHueBridgePairFragment.class.getSimpleName());
        }
    }

    public static IoTDeviceHueBridgeFoundListFragment B1(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        b.g(bundle, cVar);
        IoTDeviceHueBridgeFoundListFragment ioTDeviceHueBridgeFoundListFragment = new IoTDeviceHueBridgeFoundListFragment();
        ioTDeviceHueBridgeFoundListFragment.setArguments(bundle);
        return ioTDeviceHueBridgeFoundListFragment;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z1(View view) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (this.f41228n == null) {
            this.f41228n = new c();
        }
        if (!this.f41228n.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/oldfirmware/IoTDeviceHueBridgeFoundListFragment", "lambda$initView$0", new Object[]{view})) && (eVar = this.f41095m) != null) {
            eVar.t();
        }
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceFoundViewModel> p1() {
        return IoTDeviceFoundViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
    }

    /* access modifiers changed from: protected */
    public void r1() {
        g.g(((r) this.f28066b).f53188c).m(true);
        j1(((r) this.f28066b).f53192g.f22378b);
        List<IotClientBean> y10 = ((IoTDeviceFoundViewModel) this.f41092j).y();
        if (y10.isEmpty()) {
            if (this.f41095m != null) {
                this.f41095m.g(IoTDeviceNotFoundFragment.E1(false, this.f41093k), IoTDeviceNotFoundFragment.class.getSimpleName());
            }
        } else if (y10.size() != 1) {
            ((r) this.f28066b).f53188c.setText(getString(c.i.mp_iot_smart_iot_device_found_multi, Integer.valueOf(y10.size())));
            ((r) this.f28066b).f53191f.setOnClickListener(new f(this));
            com.tplink.apps.feature.smart.onboarding.adapter.r rVar = new com.tplink.apps.feature.smart.onboarding.adapter.r(requireContext(), y10);
            ((r) this.f28066b).f53190e.setAdapter(rVar);
            rVar.i(new g(this));
        } else if (this.f41095m != null) {
            this.f41095m.g(IoTDeviceHueBridgePairFragment.F1(this.f41094l, y10.get(0).getIot_client_id()), IoTDeviceHueBridgePairFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }

    /* access modifiers changed from: protected */
    /* renamed from: y1 */
    public r q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return r.d(layoutInflater, viewGroup, false);
    }
}
