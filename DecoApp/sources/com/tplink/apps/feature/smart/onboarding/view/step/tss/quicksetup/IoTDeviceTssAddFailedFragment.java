package com.tplink.apps.feature.smart.onboarding.view.step.tss.quicksetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.tss.model.TssResourceBean;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.adapter.z;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.tss.guide.IoTDeviceTssTapoGuideFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceTssAddViewModel;
import com.tplink.design.util.accessibility.g;
import sb.c;
import sb.d;
import y8.d0;

public class IoTDeviceTssAddFailedFragment extends IoTBaseFragment<d0, IoTDeviceTssAddViewModel> {

    /* renamed from: o  reason: collision with root package name */
    private static final String f41668o = "FeedbackType";

    /* renamed from: p  reason: collision with root package name */
    private static final int f41669p = 1;

    /* renamed from: n  reason: collision with root package name */
    private c f41670n;

    private void C1() {
        if (this.f41095m != null) {
            this.f41094l.b().setAddedIoTDeviceIdList(((IoTDeviceTssAddViewModel) this.f41092j).C());
            this.f41095m.V(this.f41094l);
            this.f41095m.l();
        }
    }

    private void D1() {
        if (this.f41095m != null) {
            this.f41095m.g(new IoTDeviceTssTapoGuideFragment(), IoTDeviceTssTapoGuideFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(ImageView imageView, TssResourceBean tssResourceBean) {
        ((IoTDeviceTssAddViewModel) this.f41092j).S(imageView, tssResourceBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(ImageView imageView, TssResourceBean tssResourceBean) {
        ((IoTDeviceTssAddViewModel) this.f41092j).S(imageView, tssResourceBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f41670n == null) {
            this.f41670n = new c();
        }
        if (!this.f41670n.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/tss/quicksetup/IoTDeviceTssAddFailedFragment", "lambda$initView$2", new Object[]{view}))) {
            if (((IoTDeviceTssAddViewModel) this.f41092j).I()) {
                ((IoTDeviceTssAddViewModel) this.f41092j).t();
            } else {
                ((IoTDeviceTssAddViewModel) this.f41092j).u();
            }
            e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
            if (eVar != null) {
                eVar.e();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(View view) {
        if (this.f41670n == null) {
            this.f41670n = new c();
        }
        if (!this.f41670n.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/tss/quicksetup/IoTDeviceTssAddFailedFragment", "lambda$initView$3", new Object[]{view}))) {
            Bundle bundle = new Bundle();
            bundle.putInt("FeedbackType", 1);
            V0("tplink://modular.platform/feature/account/feedback", bundle, (Integer) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f41670n == null) {
            this.f41670n = new c();
        }
        if (!this.f41670n.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/tss/quicksetup/IoTDeviceTssAddFailedFragment", "lambda$initView$4", new Object[]{view}))) {
            if (((IoTDeviceTssAddViewModel) this.f41092j).C().isEmpty()) {
                D1();
            } else {
                C1();
            }
        }
    }

    @NonNull
    public static IoTDeviceTssAddFailedFragment J1(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        b.g(bundle, cVar);
        IoTDeviceTssAddFailedFragment ioTDeviceTssAddFailedFragment = new IoTDeviceTssAddFailedFragment();
        ioTDeviceTssAddFailedFragment.setArguments(bundle);
        return ioTDeviceTssAddFailedFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public d0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return d0.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceTssAddViewModel> p1() {
        return IoTDeviceTssAddViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
    }

    /* access modifiers changed from: protected */
    public void r1() {
        g.g(((d0) this.f28066b).f52802o).m(true);
        j1(((d0) this.f28066b).f52803p.f22378b);
        ((d0) this.f28066b).f52803p.f22378b.setNavigationIcon(c.f.mp_svg_nav_cross);
        ((d0) this.f28066b).f52803p.f22378b.setNavigationContentDescription(c.i.mp_iot_talkback_close);
        if (!((IoTDeviceTssAddViewModel) this.f41092j).C().isEmpty() || !((IoTDeviceTssAddViewModel) this.f41092j).A().isEmpty()) {
            ((d0) this.f28066b).f52793f.setVisibility(8);
            ((d0) this.f28066b).f52800m.setVisibility(0);
            z zVar = new z(false, ((IoTDeviceTssAddViewModel) this.f41092j).z(), new a(this));
            ((d0) this.f28066b).f52790c.setAdapter(zVar);
            z zVar2 = new z(true, ((IoTDeviceTssAddViewModel) this.f41092j).B(), new b(this));
            ((d0) this.f28066b).f52792e.setAdapter(zVar2);
            ((d0) this.f28066b).f52802o.setText(getString(c.i.mp_iot_tss_v2_easy_mesh_controller_alias_some_failed, Integer.valueOf(zVar.getItemCount()), Integer.valueOf(zVar.getItemCount() + zVar2.getItemCount())));
            ((d0) this.f28066b).f52795h.setText(c.i.mp_iot_tss_v2_iot_devices_failed_tip);
            ((d0) this.f28066b).f52804q.setText(c.i.mp_iot_tss_v2_iot_devices_retry_failed);
            ((d0) this.f28066b).f52794g.setVisibility(8);
            ((d0) this.f28066b).f52799l.setVisibility(0);
        }
        ((d0) this.f28066b).f52804q.setOnClickListener(new c(this));
        ((d0) this.f28066b).f52794g.setOnClickListener(new d(this));
        ((d0) this.f28066b).f52799l.setOnClickListener(new e(this));
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }
}
