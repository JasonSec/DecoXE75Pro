package com.tplink.apps.feature.smart.onboarding.view.step.installguide;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.app.b;
import androidx.core.content.ContextCompat;
import b.b;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceInstallGuideViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import sb.c;
import sb.d;
import y8.i0;

public class IoTDeviceEnableBlePermissionFragment extends IoTBaseFragment<i0, IoTDeviceInstallGuideViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private boolean f41258n = true;

    /* renamed from: o  reason: collision with root package name */
    private boolean f41259o = true;

    /* renamed from: p  reason: collision with root package name */
    private g<String[]> f41260p;

    /* renamed from: q  reason: collision with root package name */
    private c f41261q;

    private void A1(List<String> list, String str) {
        if (ContextCompat.checkSelfPermission(requireContext(), str) != 0) {
            list.add(str);
        }
    }

    private void B1() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar != null) {
            eVar.e();
            ((IoTDeviceInstallGuideViewModel) this.f41092j).y();
        }
    }

    private void D1() {
        if (ContextCompat.checkSelfPermission(requireContext(), "android.permission.BLUETOOTH_SCAN") == 0 && ContextCompat.checkSelfPermission(requireContext(), "android.permission.BLUETOOTH_CONNECT") == 0) {
            B1();
        }
    }

    private void E1() {
        if (getActivity() != null) {
            startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getActivity().getPackageName())));
        }
    }

    @RequiresApi(api = 31)
    private void F1() {
        if (this.f41259o) {
            ArrayList arrayList = new ArrayList();
            A1(arrayList, "android.permission.BLUETOOTH_SCAN");
            A1(arrayList, "android.permission.BLUETOOTH_CONNECT");
            this.f41260p.b((String[]) arrayList.toArray(new String[0]));
            this.f41259o = false;
        } else if (ContextCompat.checkSelfPermission(requireContext(), "android.permission.BLUETOOTH_SCAN") == 0 && ContextCompat.checkSelfPermission(requireContext(), "android.permission.BLUETOOTH_CONNECT") == 0) {
            B1();
        } else if (!b.r(requireActivity(), "android.permission.BLUETOOTH_SCAN") || !b.r(requireActivity(), "android.permission.BLUETOOTH_CONNECT")) {
            K1();
        } else {
            ArrayList arrayList2 = new ArrayList();
            A1(arrayList2, "android.permission.BLUETOOTH_SCAN");
            A1(arrayList2, "android.permission.BLUETOOTH_CONNECT");
            this.f41260p.b((String[]) arrayList2.toArray(new String[0]));
        }
    }

    /* access modifiers changed from: private */
    public void G1(Map<String, Boolean> map) {
        boolean z10 = true;
        boolean z11 = true;
        for (Map.Entry next : map.entrySet()) {
            if ("android.permission.BLUETOOTH_SCAN".equals(next.getKey())) {
                if (Boolean.FALSE.equals(next.getValue())) {
                    z10 = false;
                }
            } else if ("android.permission.BLUETOOTH_CONNECT".equals(next.getKey()) && Boolean.FALSE.equals(next.getValue())) {
                z11 = false;
            }
        }
        if (!z10 || !z11) {
            K1();
        } else {
            B1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(View view) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (this.f41261q == null) {
            this.f41261q = new c();
        }
        if (!this.f41261q.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/IoTDeviceEnableBlePermissionFragment", "lambda$initView$0", new Object[]{view})) && (eVar = this.f41095m) != null) {
            eVar.s();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f41261q == null) {
            this.f41261q = new c();
        }
        if (!this.f41261q.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/IoTDeviceEnableBlePermissionFragment", "lambda$initView$1", new Object[]{view}))) {
            F1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(DialogInterface dialogInterface, int i10) {
        E1();
    }

    private void K1() {
        new x2.b(requireContext()).m(c.i.mp_iot_mesh_onboarding_nearby_devices_permission_allow_content).B(c.i.mp_iot_common_go_to_settings, new a(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public i0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return i0.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        if (!this.f41258n) {
            D1();
        }
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        this.f41258n = false;
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceInstallGuideViewModel> p1() {
        return IoTDeviceInstallGuideViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        this.f41260p = registerForActivityResult(new b.l(), new b(this));
    }

    /* access modifiers changed from: protected */
    @RequiresApi(api = 31)
    public void r1() {
        new com.tplink.apps.feature.smart.onboarding.view.template.e(((i0) this.f28066b).getRoot()).c(new IoTPageViewModel.b().q0(c.i.mp_iot_mesh_onboarding_grand_nearby_devices_find_deco).T(c.i.mp_iot_mesh_onboarding_nearby_devices_permission_tip).Z(c.f.mp_svg_nav_cross).Y(new c(this)).L(c.h.mp_iot_ill_onboarding_turn_on_ble_permission).d0(c.i.mp_iot_mesh_onboarding_nearby_devices_permission_allow).b0(new d(this)).I());
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }
}
