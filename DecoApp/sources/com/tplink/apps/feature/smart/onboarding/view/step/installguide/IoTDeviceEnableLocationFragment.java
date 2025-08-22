package com.tplink.apps.feature.smart.onboarding.view.step.installguide;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.b;
import androidx.core.content.ContextCompat;
import b.b;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.d;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceInstallGuideViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import sb.c;
import y8.i0;

public class IoTDeviceEnableLocationFragment extends IoTBaseFragment<i0, IoTDeviceInstallGuideViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private boolean f41262n = true;

    /* renamed from: o  reason: collision with root package name */
    private boolean f41263o = true;

    /* renamed from: p  reason: collision with root package name */
    private g<String[]> f41264p;

    /* renamed from: q  reason: collision with root package name */
    private final View.OnClickListener f41265q = new h(this);

    /* renamed from: r  reason: collision with root package name */
    private final View.OnClickListener f41266r = new i(this);

    /* renamed from: s  reason: collision with root package name */
    private final View.OnClickListener f41267s = new j(this);

    /* renamed from: t  reason: collision with root package name */
    private c f41268t;

    private void C1(List<String> list, String str) {
        if (ContextCompat.checkSelfPermission(requireContext(), str) != 0) {
            list.add(str);
        }
    }

    private void E1() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (d.j(requireContext()) && ContextCompat.checkSelfPermission(requireContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0 && ContextCompat.checkSelfPermission(requireContext(), "android.permission.ACCESS_FINE_LOCATION") == 0 && (eVar = this.f41095m) != null) {
            eVar.e();
            ((IoTDeviceInstallGuideViewModel) this.f41092j).y();
        }
    }

    private void F1() {
        if (getActivity() != null) {
            requireActivity().startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getActivity().getPackageName())));
        }
    }

    private void G1() {
        if (this.f41263o) {
            ArrayList arrayList = new ArrayList();
            C1(arrayList, "android.permission.ACCESS_COARSE_LOCATION");
            C1(arrayList, "android.permission.ACCESS_FINE_LOCATION");
            this.f41264p.b((String[]) arrayList.toArray(new String[0]));
            this.f41263o = false;
        } else if (ContextCompat.checkSelfPermission(requireContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0 && ContextCompat.checkSelfPermission(requireContext(), "android.permission.ACCESS_FINE_LOCATION") == 0) {
            if (!d.j(requireContext())) {
                O1();
                return;
            }
            e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
            if (eVar != null) {
                eVar.e();
                ((IoTDeviceInstallGuideViewModel) this.f41092j).y();
            }
        } else if (!b.r(requireActivity(), "android.permission.ACCESS_COARSE_LOCATION") || !b.r(requireActivity(), "android.permission.ACCESS_FINE_LOCATION")) {
            P1();
        } else {
            ArrayList arrayList2 = new ArrayList();
            C1(arrayList2, "android.permission.ACCESS_COARSE_LOCATION");
            C1(arrayList2, "android.permission.ACCESS_FINE_LOCATION");
            this.f41264p.b((String[]) arrayList2.toArray(new String[0]));
        }
    }

    /* access modifiers changed from: private */
    public void H1(Map<String, Boolean> map) {
        boolean z10 = true;
        boolean z11 = true;
        for (Map.Entry next : map.entrySet()) {
            if ("android.permission.ACCESS_COARSE_LOCATION".equals(next.getKey())) {
                if (Boolean.FALSE.equals(next.getValue())) {
                    z10 = false;
                }
            } else if ("android.permission.ACCESS_FINE_LOCATION".equals(next.getKey()) && Boolean.FALSE.equals(next.getValue())) {
                z11 = false;
            }
        }
        if (!z10 || !z11) {
            P1();
        } else {
            G1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f41268t == null) {
            this.f41268t = new c();
        }
        if (!this.f41268t.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/IoTDeviceEnableLocationFragment", "lambda$new$0", new Object[]{view}))) {
            m();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f41268t == null) {
            this.f41268t = new c();
        }
        if (!this.f41268t.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/IoTDeviceEnableLocationFragment", "lambda$new$1", new Object[]{view}))) {
            ((IoTDeviceInstallGuideViewModel) this.f41092j).x(Boolean.TRUE);
            e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
            if (eVar != null) {
                eVar.e();
                ((IoTDeviceInstallGuideViewModel) this.f41092j).y();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        if (this.f41268t == null) {
            this.f41268t = new c();
        }
        if (!this.f41268t.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/IoTDeviceEnableLocationFragment", "lambda$new$2", new Object[]{view}))) {
            G1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(DialogInterface dialogInterface, int i10) {
        requireActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(DialogInterface dialogInterface, int i10) {
        F1();
    }

    public static IoTDeviceEnableLocationFragment N1() {
        return new IoTDeviceEnableLocationFragment();
    }

    private void O1() {
        View inflate = LayoutInflater.from(getActivity()).inflate(c.f.mp_iot_layout_top_image_dlg, (ViewGroup) null);
        ((TextView) inflate.findViewById(c.d.description_title_tv)).setText(c.i.mp_iot_location_access_title);
        ((TextView) inflate.findViewById(c.d.description_tips_tv)).setText(c.i.mp_iot_location_access_content);
        new x2.b(requireContext()).M(inflate).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.i.mp_iot_common_go_to_settings, new f(this)).a().show();
    }

    private void P1() {
        new x2.b(requireContext()).L(c.f.mp_iot_layout_top_image_dlg).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.i.mp_iot_common_go_to_settings, new g(this)).a().show();
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public i0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return i0.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        if (!this.f41262n) {
            E1();
        }
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        this.f41262n = false;
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceInstallGuideViewModel> p1() {
        return IoTDeviceInstallGuideViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        this.f41264p = registerForActivityResult(new b.l(), new e(this));
    }

    /* access modifiers changed from: protected */
    public void r1() {
        new com.tplink.apps.feature.smart.onboarding.view.template.e(((i0) this.f28066b).getRoot()).c(new IoTPageViewModel.b().q0(c.i.mp_iot_turn_on_location_title).T(c.i.mp_iot_turn_on_location_content).Y(this.f41265q).L(c.h.mp_iot_ill_location_iot_onboarding).d0(c.k.common_enabled).b0(this.f41267s).V(c.k.common_skip).W(this.f41266r).I());
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }
}
