package com.tplink.apps.feature.smart.onboarding.view.step.wifiscan;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.adapter.t;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IotDeviceScanInfoBean;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceWifiScanViewModel;
import com.tplink.design.dialog.b;
import com.tplink.design.util.accessibility.g;
import java.util.List;
import sb.c;
import sb.d;
import y8.w;

public class IoTDeviceNetworkListFragment extends IoTBaseFragment<w, IoTDeviceWifiScanViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private t f41687n;

    /* renamed from: o  reason: collision with root package name */
    private w f41688o;

    /* renamed from: p  reason: collision with root package name */
    private c f41689p;

    /* access modifiers changed from: private */
    public /* synthetic */ void A1(View view) {
        if (this.f41689p == null) {
            this.f41689p = new c();
        }
        if (!this.f41689p.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/wifiscan/IoTDeviceNetworkListFragment", "lambda$initView$1", new Object[]{view})) && this.f41095m != null) {
            this.f41095m.g(new IoTDeviceNetworkIdentifyFragment(), IoTDeviceNetworkIdentifyFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(View view) {
        if (this.f41689p == null) {
            this.f41689p = new c();
        }
        if (!this.f41689p.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/wifiscan/IoTDeviceNetworkListFragment", "lambda$initView$2", new Object[]{view}))) {
            IotDeviceScanInfoBean iotDeviceScanInfoBean = (IotDeviceScanInfoBean) view.getTag();
            if (iotDeviceScanInfoBean != null && com.tplink.apps.feature.smart.onboarding.bean.d.g(getContext()) && this.f41095m != null) {
                E1(iotDeviceScanInfoBean.getSsid());
                ((IoTDeviceWifiScanViewModel) this.f41092j).C(requireContext());
                this.f41095m.V(this.f41094l);
                this.f41095m.l();
            } else if (this.f41095m != null) {
                this.f41095m.g(IoTDeviceNetworkConnectGuideFragment.G1(this.f41094l), IoTDeviceNetworkConnectGuideFragment.class.getSimpleName());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(Boolean bool) {
        if (bool != null) {
            b.d();
            if (bool.booleanValue()) {
                this.f41687n.l(((IoTDeviceWifiScanViewModel) this.f41092j).q());
            } else if (this.f41095m != null) {
                this.f41095m.g(IoTDeviceNetworkConnectGuideFragment.G1(this.f41094l), IoTDeviceNetworkConnectGuideFragment.class.getSimpleName());
            }
        }
    }

    public static IoTDeviceNetworkListFragment D1(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        com.tplink.apps.design.view.flow.content.b.g(bundle, cVar);
        IoTDeviceNetworkListFragment ioTDeviceNetworkListFragment = new IoTDeviceNetworkListFragment();
        ioTDeviceNetworkListFragment.setArguments(bundle);
        return ioTDeviceNetworkListFragment;
    }

    public void E1(String str) {
        com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar = this.f41094l;
        if (cVar != null) {
            cVar.b().setIotDeviceSSid(str);
        }
    }

    public boolean m() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar != null) {
            eVar.s();
        }
        return super.m();
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menu.clear();
        menuInflater.inflate(c.g.mp_iot_menu_rescan, menu);
    }

    public void onDestroy() {
        super.onDestroy();
        V v10 = this.f41092j;
        if (v10 != null) {
            ((IoTDeviceWifiScanViewModel) v10).C(requireContext());
        }
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
            if (eVar != null) {
                eVar.s();
            }
        } else if (menuItem.getItemId() == c.d.rescan) {
            if (com.tplink.apps.feature.smart.onboarding.bean.d.g(getContext())) {
                ((IoTDeviceWifiScanViewModel) this.f41092j).z(requireContext());
                b.n(requireContext(), (Integer) null, (CharSequence) null);
            } else if (this.f41095m != null) {
                this.f41095m.g(IoTDeviceNetworkConnectGuideFragment.G1(this.f41094l), IoTDeviceNetworkConnectGuideFragment.class.getSimpleName());
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceWifiScanViewModel> p1() {
        return IoTDeviceWifiScanViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        ((IoTDeviceWifiScanViewModel) this.f41092j).u(this.f41094l.b());
        List<IotDeviceScanInfoBean> q10 = ((IoTDeviceWifiScanViewModel) this.f41092j).q();
        if (q10.isEmpty() && this.f41095m != null) {
            this.f41095m.g(IoTDeviceNetworkConnectGuideFragment.G1(this.f41094l), IoTDeviceNetworkConnectGuideFragment.class.getSimpleName());
        } else if (q10.size() != 1) {
            ((IoTDeviceWifiScanViewModel) this.f41092j).v(requireContext());
        } else if (this.f41095m != null) {
            E1(q10.get(0).getSsid());
            this.f41095m.V(this.f41094l);
            this.f41095m.l();
        }
    }

    /* access modifiers changed from: protected */
    public void r1() {
        g.g(this.f41688o.f53296f).m(true);
        this.f41688o.f53293c.setOnClickListener(new e(this));
        t tVar = new t(((IoTDeviceWifiScanViewModel) this.f41092j).q());
        this.f41687n = tVar;
        tVar.setHasStableIds(true);
        this.f41687n.j(new f(this));
        this.f41688o.f53295e.setAdapter(this.f41687n);
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceWifiScanViewModel) this.f41092j).r().j(this, new g(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: z1 */
    public w q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        w d10 = w.d(layoutInflater, viewGroup, false);
        this.f41688o = d10;
        j1(d10.f53297g.f22378b);
        return this.f41688o;
    }
}
