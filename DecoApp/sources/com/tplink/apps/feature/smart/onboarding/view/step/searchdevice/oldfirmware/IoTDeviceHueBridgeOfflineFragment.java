package com.tplink.apps.feature.smart.onboarding.view.step.searchdevice.oldfirmware;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.iot.client.model.EnumIotInetStatus;
import com.tplink.apps.data.iot.client.model.base.hue.HueBridgeBean;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceSearchViewModel;
import com.tplink.design.dialog.b;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import pb.b;
import sb.c;
import y8.d;

public class IoTDeviceHueBridgeOfflineFragment extends IoTBaseFragment<d, IoTDeviceSearchViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private d f41551n;

    /* renamed from: o  reason: collision with root package name */
    private String f41552o;

    /* renamed from: p  reason: collision with root package name */
    private HueBridgeBean f41553p;

    /* renamed from: q  reason: collision with root package name */
    private a f41554q;

    /* renamed from: r  reason: collision with root package name */
    private c f41555r;

    public interface a {
        void a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1(View view) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (this.f41555r == null) {
            this.f41555r = new c();
        }
        if (!this.f41555r.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/searchdevice/oldfirmware/IoTDeviceHueBridgeOfflineFragment", "lambda$initView$1", new Object[]{view})) && (eVar = this.f41095m) != null && this.f41554q != null) {
            eVar.e();
            this.f41554q.a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(View view) {
        if (this.f41555r == null) {
            this.f41555r = new c();
        }
        if (!this.f41555r.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/searchdevice/oldfirmware/IoTDeviceHueBridgeOfflineFragment", "lambda$initView$2", new Object[]{view}))) {
            N1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(View view) {
        if (this.f41555r == null) {
            this.f41555r = new c();
        }
        if (!this.f41555r.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/searchdevice/oldfirmware/IoTDeviceHueBridgeOfflineFragment", "lambda$initView$3", new Object[]{view}))) {
            N1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(Boolean bool) {
        b.d();
        if (Boolean.TRUE.equals(bool)) {
            e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
            if (eVar != null) {
                eVar.t();
                return;
            }
            return;
        }
        TPSnackBar.u(getString(c.k.common_failed), this.f41551n.getRoot());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(DialogInterface dialogInterface, int i10) {
        if (this.f41553p != null) {
            b.l(requireContext());
            ((IoTDeviceSearchViewModel) this.f41092j).G(this.f41553p);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(DialogInterface dialogInterface, int i10) {
        ((d) this.f28066b).f52785g.setInProgress(false);
    }

    public static IoTDeviceHueBridgeOfflineFragment J1(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar, HueBridgeBean hueBridgeBean, a aVar) {
        Bundle bundle = new Bundle();
        com.tplink.apps.design.view.flow.content.b.g(bundle, cVar);
        bundle.putSerializable("hue_iot_bridge_bean", hueBridgeBean);
        IoTDeviceHueBridgeOfflineFragment ioTDeviceHueBridgeOfflineFragment = new IoTDeviceHueBridgeOfflineFragment();
        ioTDeviceHueBridgeOfflineFragment.K1(aVar);
        ioTDeviceHueBridgeOfflineFragment.setArguments(bundle);
        return ioTDeviceHueBridgeOfflineFragment;
    }

    private void L1() {
        this.f41551n.f52786h.setVisibility(0);
        this.f41551n.f52785g.setVisibility(8);
        this.f41551n.f52784f.setVisibility(0);
        this.f41551n.f52783e.setVisibility(8);
        this.f41551n.f52780b.setImageResource(c.h.mp_iot_ill_hue_bridge_disconnect);
        this.f41551n.f52781c.setText(c.i.mp_iot_smart_hue_bridge_offline_content);
    }

    private void M1() {
        this.f41551n.f52786h.setVisibility(8);
        this.f41551n.f52785g.setVisibility(0);
        this.f41551n.f52784f.setVisibility(8);
        this.f41551n.f52783e.setVisibility(0);
        this.f41551n.f52780b.setImageResource(c.h.mp_iot_ill_found_hue_bridge);
        this.f41551n.f52781c.setText(c.i.mp_iot_smart_hue_bridge_reset_content);
    }

    private void N1() {
        String str = this.f41552o;
        if (str != null) {
            new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).B(c.k.common_remove, new f(this)).r(c.k.common_cancel, new g(this)).n(getString(c.i.mp_iot_smart_iot_device_remove_hue_bridge, str)).O();
        }
    }

    private void O1() {
        HueBridgeBean hueBridgeBean = this.f41553p;
        if (hueBridgeBean != null) {
            EnumIotInetStatus inet_status = hueBridgeBean.getInet_status();
            if (inet_status == EnumIotInetStatus.RESET) {
                M1();
            } else if (inet_status == EnumIotInetStatus.OFFLINE) {
                L1();
            }
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public d q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        d d10 = d.d(layoutInflater, viewGroup, false);
        this.f41551n = d10;
        j1(d10.f52787i.f22378b);
        return this.f41551n;
    }

    public void K1(a aVar) {
        this.f41554q = aVar;
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceSearchViewModel> p1() {
        return IoTDeviceSearchViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        if (getArguments() != null) {
            if (getArguments().containsKey("hue_iot_bridge_bean")) {
                this.f41553p = (HueBridgeBean) getArguments().getSerializable("hue_iot_bridge_bean");
            }
            HueBridgeBean hueBridgeBean = this.f41553p;
            if (hueBridgeBean != null) {
                this.f41552o = hueBridgeBean.getIot_client_id();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void r1() {
        g.g(this.f41551n.f52782d).m(true);
        this.f41551n.f52786h.setOnClickListener(new b(this));
        this.f41551n.f52785g.setOnClickListener(new c(this));
        this.f41551n.f52784f.setOnClickListener(new d(this));
        O1();
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceSearchViewModel) this.f41092j).x().j(this, new e(this));
    }
}
