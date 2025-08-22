package com.tplink.apps.feature.smart.onboarding.view.step.tss.quicksetup;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.c;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.tss.guide.IoTDeviceTssTapoGuideFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceTssAddViewModel;
import java.util.List;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import y8.p;
import z8.a;

public class IoTDeviceTssAddFragment extends IoTBaseFragment<p, IoTDeviceTssAddViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private static final String f41671n = "pag/iotonboarding/smart_iot_onboarding_communication.pag";

    private void A1() {
        if (this.f41095m != null) {
            this.f41095m.g(IoTDeviceTssAddFailedFragment.J1(this.f41094l), IoTDeviceTssAddFailedFragment.class.getSimpleName());
        }
    }

    private void B1() {
        if (this.f41095m != null) {
            this.f41094l.b().setAddedIoTDeviceIdList(((IoTDeviceTssAddViewModel) this.f41092j).C());
            this.f41095m.V(this.f41094l);
            this.f41095m.l();
        }
    }

    private void C1() {
        if (this.f41095m != null) {
            this.f41095m.g(new IoTDeviceTssTapoGuideFragment(), IoTDeviceTssTapoGuideFragment.class.getSimpleName());
        }
    }

    private boolean D1(@NonNull List<DeviceIotTssBean> list) {
        int b10 = a.b(list.get(0));
        for (DeviceIotTssBean b11 : list) {
            if (a.b(b11) != b10) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(Boolean bool) {
        int size = ((IoTDeviceTssAddViewModel) this.f41092j).C().size();
        if (((IoTDeviceTssAddViewModel) this.f41092j).A().size() + size < this.f41094l.b().getTssIotDeviceList().size()) {
            A1();
        } else if (size > 0) {
            B1();
        } else {
            C1();
        }
    }

    @NonNull
    public static IoTDeviceTssAddFragment G1(c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        b.g(bundle, cVar);
        IoTDeviceTssAddFragment ioTDeviceTssAddFragment = new IoTDeviceTssAddFragment();
        ioTDeviceTssAddFragment.setArguments(bundle);
        return ioTDeviceTssAddFragment;
    }

    private boolean H1(List<DeviceIotTssBean> list) {
        if (!((IoTDeviceTssAddViewModel) this.f41092j).H() || list == null) {
            return false;
        }
        return list.size() == 1 || D1(list);
    }

    private int z1() {
        List<DeviceIotTssBean> tssIotDeviceList = this.f41094l.b().getTssIotDeviceList();
        if (tssIotDeviceList == null || tssIotDeviceList.isEmpty()) {
            return c.h.mp_iot_ill_tss_default_device_icon;
        }
        if (tssIotDeviceList.size() != 1 && !D1(tssIotDeviceList)) {
            return c.h.mp_iot_ill_tss_default_device_icon;
        }
        IoTOnboardingDeviceModel c10 = a.c(tssIotDeviceList.get(0));
        return c10 == IoTOnboardingDeviceModel.UNSUPPORT_DEVICE_TYPE ? c.h.mp_iot_ill_tss_default_device_icon : c10.getDeviceImageRes();
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceTssAddViewModel> p1() {
        return IoTDeviceTssAddViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        ((IoTDeviceTssAddViewModel) this.f41092j).G(this.f41094l.b().getNetworkType(), this.f41094l.b().getTssIotDeviceList());
    }

    /* access modifiers changed from: protected */
    public void r1() {
        j1(((p) this.f28066b).f53134f);
        ((p) this.f28066b).f53134f.setNavigationIcon(c.f.mp_svg_nav_cross);
        ((p) this.f28066b).f53134f.setNavigationContentDescription(c.i.mp_iot_talkback_close);
        ((p) this.f28066b).f53131c.setText(c.i.mp_iot_quicksetup_connect_to_deco_network);
        PAGFile Load = PAGFile.Load(getResources().getAssets(), f41671n);
        List<DeviceIotTssBean> tssIotDeviceList = this.f41094l.b().getTssIotDeviceList();
        if (getContext() == null || !H1(tssIotDeviceList)) {
            Load.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), z1())));
        } else {
            ((IoTDeviceTssAddViewModel) this.f41092j).T(getContext(), a.a(tssIotDeviceList.get(0)), new f(Load));
        }
        ((p) this.f28066b).f53132d.setComposition(Load);
        ((p) this.f28066b).f53132d.setRepeatCount(0);
        ((p) this.f28066b).f53132d.play();
        ((IoTDeviceTssAddViewModel) this.f41092j).t();
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceTssAddViewModel) this.f41092j).y().j(getViewLifecycleOwner(), new g(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: y1 */
    public p q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return p.d(layoutInflater, viewGroup, false);
    }
}
