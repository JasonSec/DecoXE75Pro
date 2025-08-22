package com.tplink.apps.feature.smart.onboarding.view.step.quicksetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceQsViewModel;
import com.tplink.design.util.accessibility.g;
import sb.c;
import sb.d;
import y8.z;

public class IoTDeviceQsInfoFragment extends IoTBaseFragment<z, IoTDeviceQsViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private z f41479n;

    /* renamed from: o  reason: collision with root package name */
    private IotClientBean f41480o;

    /* renamed from: p  reason: collision with root package name */
    private a f41481p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f41482q = false;

    /* renamed from: r  reason: collision with root package name */
    private c f41483r;

    interface a {
        void a(IotClientBean iotClientBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(String str) {
        this.f41482q = true;
        this.f41480o.setSpace_id(str);
        this.f41479n.f53333d.setContentText(((IoTDeviceQsViewModel) this.f41092j).t(str, requireContext()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(View view) {
        if (this.f41483r == null) {
            this.f41483r = new c();
        }
        if (!this.f41483r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/quicksetup/IoTDeviceQsInfoFragment", "lambda$initView$1", new Object[]{view})) && this.f41095m != null) {
            this.f41095m.g(IoTDeviceSpaceSettingFragment.O1(this.f41480o, true, new o(this)), IoTDeviceSpaceSettingFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1(String str) {
        this.f41482q = true;
        this.f41480o.setName(str);
        this.f41479n.f53334e.setContentText(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(View view) {
        if (this.f41483r == null) {
            this.f41483r = new c();
        }
        if (!this.f41483r.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/quicksetup/IoTDeviceQsInfoFragment", "lambda$initView$3", new Object[]{view})) && this.f41095m != null) {
            this.f41095m.g(IoTDeviceNameSettingFragment.E1(this.f41480o, true, new l(this)), IoTDeviceNameSettingFragment.class.getSimpleName());
        }
    }

    public static IoTDeviceQsInfoFragment F1(IotClientBean iotClientBean, a aVar) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("iot_device", iotClientBean);
        IoTDeviceQsInfoFragment ioTDeviceQsInfoFragment = new IoTDeviceQsInfoFragment();
        ioTDeviceQsInfoFragment.G1(aVar);
        ioTDeviceQsInfoFragment.setArguments(bundle);
        return ioTDeviceQsInfoFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: A1 */
    public z q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        z d10 = z.d(layoutInflater, viewGroup, false);
        this.f41479n = d10;
        j1(d10.f53335f.f22378b);
        return this.f41479n;
    }

    public void G1(a aVar) {
        this.f41481p = aVar;
    }

    public boolean m() {
        if (this.f41095m == null) {
            return super.m();
        }
        if (this.f41482q) {
            this.f41481p.a(this.f41480o);
        }
        this.f41095m.e();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceQsViewModel> p1() {
        return IoTDeviceQsViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        if (getArguments() != null && getArguments().containsKey("iot_device")) {
            this.f41480o = (IotClientBean) getArguments().getSerializable("iot_device");
        }
    }

    /* access modifiers changed from: protected */
    public void r1() {
        g.g(this.f41479n.f53332c).m(true);
        IotClientBean iotClientBean = this.f41480o;
        if (iotClientBean != null) {
            this.f41479n.f53333d.setContentText(((IoTDeviceQsViewModel) this.f41092j).t(iotClientBean.getSpace_id(), requireContext()));
            this.f41479n.f53334e.setContentText(this.f41480o.getName());
        }
        this.f41479n.f53333d.setOnClickListener(new m(this));
        this.f41479n.f53334e.setOnClickListener(new n(this));
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }
}
