package com.tplink.apps.feature.smart.onboarding.view.step.discovery.oldfirmware;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.base.hue.HueBridgeBean;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.utils.a;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceFoundViewModel;
import com.tplink.design.util.accessibility.g;
import sb.c;
import sb.d;
import y8.s;

public class IoTDeviceHueBridgePairFragment extends IoTBaseFragment<s, IoTDeviceFoundViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private String f41232n;

    /* renamed from: o  reason: collision with root package name */
    private HueBridgeBean f41233o;

    /* renamed from: p  reason: collision with root package name */
    private c f41234p;

    private String A1(IotClientBean iotClientBean) {
        String name = iotClientBean.getName();
        return TextUtils.isEmpty(name) ? a.k(iotClientBean) : name;
    }

    private void B1() {
        HueBridgeBean hueBridgeBean;
        if (this.f41095m != null && (hueBridgeBean = this.f41233o) != null) {
            this.f41095m.g(IoTDeviceHueBridgePairFairedFragment.C1(this.f41094l, hueBridgeBean.getIot_client_id()), IoTDeviceHueBridgePairFairedFragment.class.getSimpleName());
        }
    }

    private void C1() {
        if (this.f41095m != null) {
            this.f41094l.b().setHueBridgeId(this.f41233o.getIot_client_id());
            this.f41095m.V(this.f41094l);
            this.f41095m.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1(View view) {
        if (this.f41234p == null) {
            this.f41234p = new c();
        }
        if (!this.f41234p.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/oldfirmware/IoTDeviceHueBridgePairFragment", "lambda$initView$1", new Object[]{view})) && this.f41233o != null) {
            z1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(Boolean bool) {
        ((s) this.f28066b).f53207h.setInProgress(false);
        if (Boolean.TRUE.equals(bool)) {
            C1();
        } else {
            B1();
        }
    }

    public static IoTDeviceHueBridgePairFragment F1(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("hue_iot_bridge_id", str);
        b.g(bundle, cVar);
        IoTDeviceHueBridgePairFragment ioTDeviceHueBridgePairFragment = new IoTDeviceHueBridgePairFragment();
        ioTDeviceHueBridgePairFragment.setArguments(bundle);
        return ioTDeviceHueBridgePairFragment;
    }

    private void z1() {
        if (((IoTDeviceFoundViewModel) this.f41092j).H(this.f41233o.getIot_client_id())) {
            C1();
        } else {
            ((IoTDeviceFoundViewModel) this.f41092j).M(this.f41233o.getIot_client_id());
        }
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceFoundViewModel> p1() {
        return IoTDeviceFoundViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        if (getArguments() != null) {
            if (getArguments().containsKey("hue_iot_bridge_id")) {
                this.f41232n = getArguments().getString("hue_iot_bridge_id");
            }
            this.f41233o = ((IoTDeviceFoundViewModel) this.f41092j).z(this.f41232n);
        }
    }

    /* access modifiers changed from: protected */
    public void r1() {
        g.g(((s) this.f28066b).f53206g).m(true);
        j1(((s) this.f28066b).f53208i.f22378b);
        ((s) this.f28066b).f53207h.setOnClickListener(new k(this));
        HueBridgeBean hueBridgeBean = this.f41233o;
        if (hueBridgeBean != null) {
            ((s) this.f28066b).f53204e.setText(A1(hueBridgeBean));
            ((s) this.f28066b).f53203d.setText(getString(c.i.mp_iot_message_new_device_content_mac, this.f41233o.getMac()));
        }
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceFoundViewModel) this.f41092j).r().j(this, new j(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: y1 */
    public s q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        s d10 = s.d(layoutInflater, viewGroup, false);
        j1(d10.f53208i.f22378b);
        return d10;
    }
}
