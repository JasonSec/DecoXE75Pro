package com.tplink.apps.feature.smart.onboarding.view.step.discovery.oldfirmware;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.iot.client.model.base.hue.HueBridgeBean;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceFoundViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import sb.c;
import sb.d;
import y8.s;

public class IoTDeviceHueBridgePairFairedFragment extends IoTBaseFragment<s, IoTDeviceFoundViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private String f41229n;

    /* renamed from: o  reason: collision with root package name */
    private HueBridgeBean f41230o;

    /* renamed from: p  reason: collision with root package name */
    private c f41231p;

    /* access modifiers changed from: private */
    public /* synthetic */ void A1(View view) {
        HueBridgeBean hueBridgeBean;
        if (this.f41231p == null) {
            this.f41231p = new c();
        }
        if (!this.f41231p.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/oldfirmware/IoTDeviceHueBridgePairFairedFragment", "lambda$initView$1", new Object[]{view})) && (hueBridgeBean = this.f41230o) != null) {
            ((IoTDeviceFoundViewModel) this.f41092j).M(hueBridgeBean.getIot_client_id());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(Boolean bool) {
        ((s) this.f28066b).f53207h.setInProgress(false);
        if (Boolean.TRUE.equals(bool)) {
            z1();
        } else {
            TPSnackBar.u(getString(c.k.common_failed), ((s) this.f28066b).getRoot());
        }
    }

    public static IoTDeviceHueBridgePairFairedFragment C1(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("hue_iot_bridge_id", str);
        b.g(bundle, cVar);
        IoTDeviceHueBridgePairFairedFragment ioTDeviceHueBridgePairFairedFragment = new IoTDeviceHueBridgePairFairedFragment();
        ioTDeviceHueBridgePairFairedFragment.setArguments(bundle);
        return ioTDeviceHueBridgePairFairedFragment;
    }

    private void z1() {
        if (this.f41095m != null) {
            this.f41094l.b().setHueBridgeId(this.f41230o.getIot_client_id());
            this.f41095m.V(this.f41094l);
            this.f41095m.l();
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
                this.f41229n = getArguments().getString("hue_iot_bridge_id");
            }
            this.f41230o = ((IoTDeviceFoundViewModel) this.f41092j).z(this.f41229n);
        }
    }

    /* access modifiers changed from: protected */
    public void r1() {
        g.g(((s) this.f28066b).f53206g).m(true);
        ((s) this.f28066b).f53206g.setText(c.i.mp_iot_smart_iot_device_hue_bridge_pair_failed_title);
        ((s) this.f28066b).f53205f.setText(c.i.mp_iot_smart_hue_bridge_pair_failed_content);
        ((s) this.f28066b).f53202c.setImageResource(c.h.mp_iot_ill_hue_bridge_disconnect);
        ((s) this.f28066b).f53207h.setDefaultText(c.i.mp_iot_common_try_again);
        ((s) this.f28066b).f53204e.setVisibility(8);
        ((s) this.f28066b).f53203d.setVisibility(8);
        ((s) this.f28066b).f53207h.setOnClickListener(new h(this));
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceFoundViewModel) this.f41092j).r().j(this, new i(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: y1 */
    public s q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        s d10 = s.d(layoutInflater, viewGroup, false);
        j1(d10.f53208i.f22378b);
        return d10;
    }
}
