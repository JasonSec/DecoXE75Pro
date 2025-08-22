package com.tplink.apps.feature.smart.onboarding.view.step.quicksetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.adapter.k;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.quicksetup.IoTDeviceNameSettingFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceQsViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import sb.c;
import sb.d;
import y8.o;

public class IoTDeviceAddedListFragment extends IoTBaseFragment<o, IoTDeviceQsViewModel> {

    /* renamed from: q  reason: collision with root package name */
    public static final String f41467q = "add_multi_iot_device";
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public k f41468n;

    /* renamed from: o  reason: collision with root package name */
    private o f41469o;

    /* renamed from: p  reason: collision with root package name */
    private c f41470p;

    class a implements k.a {
        a() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d(IotClientBean iotClientBean) {
            ((IoTDeviceQsViewModel) IoTDeviceAddedListFragment.this.f41092j).P(iotClientBean);
            IoTDeviceAddedListFragment.this.f41468n.p(new ArrayList(((IoTDeviceQsViewModel) IoTDeviceAddedListFragment.this.f41092j).q()));
        }

        public void a(View view) {
            IotClientBean iotClientBean = (IotClientBean) view.getTag();
            if (iotClientBean != null && IoTDeviceAddedListFragment.this.f41095m != null) {
                IoTDeviceAddedListFragment.this.f41095m.g(IoTDeviceQsInfoFragment.F1(iotClientBean, new i(this)), IoTDeviceQsInfoFragment.class.getSimpleName());
            }
        }

        public void b(View view) {
            IotClientBean iotClientBean = (IotClientBean) view.getTag();
            if (iotClientBean != null) {
                ((IoTDeviceQsViewModel) IoTDeviceAddedListFragment.this.f41092j).B(iotClientBean);
            }
        }
    }

    private void G1() {
        TPSnackBar.a aVar = new TPSnackBar.a(this.f41469o.getRoot(), getString(c.i.mp_iot_network_unstable_tip));
        aVar.U(true);
        aVar.a().q();
        this.f41469o.f53104e.setVisibility(0);
        this.f41469o.f53105f.setText(c.i.mp_iot_common_retry);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(View view) {
        if (this.f41470p == null) {
            this.f41470p = new sb.c();
        }
        if (!this.f41470p.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/quicksetup/IoTDeviceAddedListFragment", "lambda$initView$1", new Object[]{view}))) {
            this.f41095m.g(IoTDeviceQsSettingFragment.A1(((IoTDeviceQsViewModel) this.f41092j).w().isEmpty() ? new ArrayList(((IoTDeviceQsViewModel) this.f41092j).q()) : new ArrayList(((IoTDeviceQsViewModel) this.f41092j).w()), true), IoTDeviceQsSettingFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (this.f41470p == null) {
            this.f41470p = new sb.c();
        }
        if (!this.f41470p.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/quicksetup/IoTDeviceAddedListFragment", "lambda$initView$2", new Object[]{view})) && (eVar = this.f41095m) != null) {
            eVar.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(Void voidR) {
        G1();
    }

    public static IoTDeviceAddedListFragment K1(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        b.g(bundle, cVar);
        IoTDeviceAddedListFragment ioTDeviceAddedListFragment = new IoTDeviceAddedListFragment();
        ioTDeviceAddedListFragment.setArguments(bundle);
        return ioTDeviceAddedListFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: F1 */
    public o q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        o d10 = o.d(layoutInflater, viewGroup, false);
        this.f41469o = d10;
        j1(d10.f53106g.f22378b);
        this.f41469o.f53106g.f22378b.setNavigationIcon(c.f.mp_svg_nav_cross);
        this.f41469o.f53106g.f22378b.setNavigationContentDescription(c.i.mp_iot_talkback_close);
        return this.f41469o;
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceQsViewModel> p1() {
        return IoTDeviceQsViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        ((IoTDeviceQsViewModel) this.f41092j).C();
    }

    /* access modifiers changed from: protected */
    public void r1() {
        g.g(this.f41469o.f53103d).m(true);
        if (((IoTDeviceQsViewModel) this.f41092j).q().size() != 1 || this.f41095m == null) {
            k kVar = new k(requireContext(), new ArrayList(((IoTDeviceQsViewModel) this.f41092j).q()));
            this.f41468n = kVar;
            kVar.setHasStableIds(true);
            this.f41468n.o(new a());
            this.f41469o.f53103d.setText(getString(c.i.mp_iot_smart_iot_device_added, Integer.valueOf(((IoTDeviceQsViewModel) this.f41092j).q().size())));
            this.f41469o.f53102c.setAdapter(this.f41468n);
            this.f41469o.f53105f.setOnClickListener(new f(this));
            this.f41469o.f53104e.setOnClickListener(new g(this));
            return;
        }
        this.f41095m.g(IoTDeviceNameSettingFragment.E1(((IoTDeviceQsViewModel) this.f41092j).q().get(0), false, (IoTDeviceNameSettingFragment.b) null), IoTDeviceNameSettingFragment.class.getSimpleName());
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceQsViewModel) this.f41092j).x().j(this, new h(this));
    }
}
