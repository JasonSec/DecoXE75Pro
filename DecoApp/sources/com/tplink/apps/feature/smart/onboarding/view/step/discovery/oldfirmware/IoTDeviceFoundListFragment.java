package com.tplink.apps.feature.smart.onboarding.view.step.discovery.oldfirmware;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.adapter.q;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceFoundViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import java.util.List;
import sb.c;
import sb.d;
import y8.q;

public class IoTDeviceFoundListFragment extends IoTBaseFragment<q, IoTDeviceFoundViewModel> {
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public com.tplink.apps.feature.smart.onboarding.adapter.q f41224n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public q f41225o;

    /* renamed from: p  reason: collision with root package name */
    private c f41226p;

    class a implements q.a {
        a() {
        }

        public void a(View view) {
            IotClientBean iotClientBean = (IotClientBean) view.getTag();
            if (iotClientBean != null) {
                ((IoTDeviceFoundViewModel) IoTDeviceFoundListFragment.this.f41092j).N(iotClientBean);
                IoTDeviceFoundListFragment.this.f41224n.t(((IoTDeviceFoundViewModel) IoTDeviceFoundListFragment.this.f41092j).A());
            }
            IoTDeviceFoundListFragment.this.f41225o.f53154b.setEnabled(!((IoTDeviceFoundViewModel) IoTDeviceFoundListFragment.this.f41092j).A().isEmpty());
        }

        public void b(View view) {
            IotClientBean iotClientBean = (IotClientBean) view.getTag();
            if (iotClientBean != null) {
                ((IoTDeviceFoundViewModel) IoTDeviceFoundListFragment.this.f41092j).F(iotClientBean);
            }
        }
    }

    private int H1(IotClientBean iotClientBean) {
        return iotClientBean == null ? c.h.mp_iot_ill_iotdevice_smart_device : com.tplink.apps.feature.smart.onboarding.view.utils.a.j(requireContext(), iotClientBean);
    }

    private String I1(IotClientBean iotClientBean) {
        String name = iotClientBean.getName();
        return TextUtils.isEmpty(name) ? com.tplink.apps.feature.smart.onboarding.view.utils.a.k(iotClientBean) : name;
    }

    private void J1() {
        TPSnackBar.a aVar = new TPSnackBar.a(this.f41225o.getRoot(), getString(c.i.mp_iot_network_unstable_tip));
        aVar.U(true);
        aVar.a().q();
        this.f41225o.f53154b.setText(c.i.mp_iot_common_retry);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (this.f41226p == null) {
            this.f41226p = new sb.c();
        }
        if (!this.f41226p.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/oldfirmware/IoTDeviceFoundListFragment", "lambda$initView$1", new Object[]{view})) && (eVar = this.f41095m) != null) {
            eVar.t();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view) {
        if (this.f41226p == null) {
            this.f41226p = new sb.c();
        }
        if (!this.f41226p.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/oldfirmware/IoTDeviceFoundListFragment", "lambda$initView$2", new Object[]{view})) && this.f41095m != null) {
            this.f41095m.g(IoTDeviceAddFragment.z1(this.f41094l), IoTDeviceAddFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(List list, View view) {
        if (this.f41226p == null) {
            this.f41226p = new sb.c();
        }
        if (!this.f41226p.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/discovery/oldfirmware/IoTDeviceFoundListFragment", "lambda$initView$3", new Object[]{view}))) {
            ((IoTDeviceFoundViewModel) this.f41092j).F((IotClientBean) list.get(0));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(Void voidR) {
        J1();
    }

    public static IoTDeviceFoundListFragment O1(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        b.g(bundle, cVar);
        IoTDeviceFoundListFragment ioTDeviceFoundListFragment = new IoTDeviceFoundListFragment();
        ioTDeviceFoundListFragment.setArguments(bundle);
        return ioTDeviceFoundListFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: G1 */
    public y8.q q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        y8.q d10 = y8.q.d(layoutInflater, viewGroup, false);
        this.f41225o = d10;
        j1(d10.f53165m.f22378b);
        return this.f41225o;
    }

    public boolean m() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar == null) {
            return super.m();
        }
        eVar.s();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceFoundViewModel> p1() {
        return IoTDeviceFoundViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        ((IoTDeviceFoundViewModel) this.f41092j).G();
    }

    /* access modifiers changed from: protected */
    public void r1() {
        int i10;
        Button button;
        g.g(((y8.q) this.f28066b).f53155c).m(true);
        this.f41225o.f53165m.f22378b.setNavigationIcon(c.f.mp_svg_nav_cross);
        this.f41225o.f53165m.f22378b.setNavigationContentDescription(c.i.mp_iot_talkback_close);
        List<IotClientBean> x10 = ((IoTDeviceFoundViewModel) this.f41092j).x();
        if (!x10.isEmpty()) {
            int i11 = 8;
            if (x10.size() == 1) {
                this.f41225o.f53163k.setVisibility(0);
                this.f41225o.f53157e.setVisibility(8);
                this.f41225o.f53156d.setImageResource(H1(x10.get(0)));
                this.f41225o.f53155c.setText(c.i.mp_iot_smart_iot_device_found_single);
                this.f41225o.f53160h.setText(I1(x10.get(0)));
                String mac = x10.get(0).getMac();
                if (mac == null) {
                    mac = "";
                }
                this.f41225o.f53159g.setText(getString(c.i.mp_iot_message_new_device_content_mac, mac));
                TextView textView = this.f41225o.f53159g;
                if (!mac.isEmpty()) {
                    i11 = 0;
                }
                textView.setVisibility(i11);
                button = this.f41225o.f53154b;
                i10 = c.i.mp_iot_iot_profile_add_product_title;
            } else {
                this.f41225o.f53163k.setVisibility(8);
                this.f41225o.f53157e.setVisibility(0);
                this.f41225o.f53155c.setText(getString(c.i.mp_iot_smart_iot_device_found_multi, Integer.valueOf(x10.size())));
                button = this.f41225o.f53154b;
                i10 = c.i.mp_iot_smart_iot_device_add;
            }
            button.setText(i10);
            this.f41225o.f53164l.setOnClickListener(new b(this));
            this.f41225o.f53154b.setOnClickListener(new c(this));
            com.tplink.apps.feature.smart.onboarding.adapter.q qVar = new com.tplink.apps.feature.smart.onboarding.adapter.q(requireContext(), x10);
            this.f41224n = qVar;
            qVar.setHasStableIds(true);
            this.f41224n.s(new a());
            this.f41225o.f53158f.setAdapter(this.f41224n);
            this.f41225o.f53161i.setOnClickListener(new d(this, x10));
        } else if (this.f41095m != null) {
            this.f41095m.g(IoTDeviceNotFoundFragment.E1(this.f41094l.b().isCoordinatorReset(), this.f41093k), IoTDeviceNotFoundFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceFoundViewModel) this.f41092j).s().j(this, new e(this));
    }
}
