package com.tplink.apps.feature.smart.onboarding.view.step.quicksetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.space.IotInfoBean;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceQsViewModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import y8.a0;

public class IoTDeviceQsSettingFragment extends IoTBaseFragment<a0, IoTDeviceQsViewModel> {

    /* renamed from: q  reason: collision with root package name */
    private static final String f41484q = "pag/iotonboarding/smart_iot_onboarding_pair.pag";

    /* renamed from: n  reason: collision with root package name */
    private a0 f41485n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f41486o;

    /* renamed from: p  reason: collision with root package name */
    private final List<IotClientBean> f41487p = new ArrayList();

    public static IoTDeviceQsSettingFragment A1(List<IotClientBean> list, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("iot_device", (Serializable) list);
        bundle.putBoolean(IoTDeviceAddedListFragment.f41467q, z10);
        IoTDeviceQsSettingFragment ioTDeviceQsSettingFragment = new IoTDeviceQsSettingFragment();
        ioTDeviceQsSettingFragment.setArguments(bundle);
        return ioTDeviceQsSettingFragment;
    }

    private void B1() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f41487p) {
            IotInfoBean iotInfoBean = new IotInfoBean();
            iotInfoBean.setSpaceId(next.getSpace_id());
            iotInfoBean.setModule(next.getModule());
            iotInfoBean.setCategory(next.getCategory());
            iotInfoBean.setIotDeviceId(next.getIot_client_id());
            arrayList.add(iotInfoBean);
        }
        ((IoTDeviceQsViewModel) this.f41092j).L(arrayList, this.f41487p);
    }

    private void y1() {
        ArrayList arrayList;
        if (getArguments() != null) {
            if (getArguments().containsKey("iot_device") && (arrayList = (ArrayList) getArguments().getSerializable("iot_device")) != null && !arrayList.isEmpty()) {
                this.f41487p.clear();
                this.f41487p.addAll(arrayList);
            }
            if (getArguments().containsKey(IoTDeviceAddedListFragment.f41467q)) {
                this.f41486o = getArguments().getBoolean(IoTDeviceAddedListFragment.f41467q, false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z1(Void voidR) {
        if (((IoTDeviceQsViewModel) this.f41092j).E()) {
            e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
            if (eVar != null) {
                eVar.e();
            }
            ((IoTDeviceQsViewModel) this.f41092j).M(this.f41486o);
            return;
        }
        e<IoTOnboardingCriteria, OnboardingStep> eVar2 = this.f41095m;
        if (eVar2 != null) {
            eVar2.l();
        }
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceQsViewModel> p1() {
        return IoTDeviceQsViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        y1();
        B1();
    }

    /* access modifiers changed from: protected */
    public void r1() {
        PAGView pAGView = new PAGView(requireContext());
        pAGView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f41485n.f52703d.addView(pAGView);
        pAGView.setComposition(PAGFile.Load(getResources().getAssets(), f41484q));
        pAGView.setRepeatCount(0);
        pAGView.play();
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceQsViewModel) this.f41092j).y().j(this, new p(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: x1 */
    public a0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        a0 d10 = a0.d(layoutInflater, viewGroup, false);
        this.f41485n = d10;
        j1(d10.f52704e);
        return this.f41485n;
    }
}
