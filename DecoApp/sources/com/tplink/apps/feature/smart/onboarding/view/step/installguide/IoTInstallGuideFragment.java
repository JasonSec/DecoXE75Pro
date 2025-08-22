package com.tplink.apps.feature.smart.onboarding.view.step.installguide;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import b.b;
import com.tplink.apps.architecture.f;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.a;
import com.tplink.apps.design.view.flow.c;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IotDeviceScanInfoBean;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceInstallGuideViewModel;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.libtpwifi.l;
import java.util.ArrayList;
import java.util.List;
import y8.b;

public class IoTInstallGuideFragment extends IoTBaseFragment<b, IoTDeviceInstallGuideViewModel> implements e<IoTOnboardingCriteria, OnboardingStep> {

    /* renamed from: n  reason: collision with root package name */
    private TPIndeterminateProgressButton f41269n;

    /* renamed from: o  reason: collision with root package name */
    private g<Intent> f41270o;

    /* renamed from: p  reason: collision with root package name */
    private Context f41271p;

    private void E1() {
        int l10 = ((IoTDeviceInstallGuideViewModel) this.f41092j).l(requireContext());
        if (l10 == 1) {
            I1();
        } else if (l10 == 2) {
            R1();
        } else if (l10 != 3) {
            e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
            if (eVar != null) {
                eVar.l();
            }
        } else {
            H1();
        }
    }

    private void F1() {
        if (((IoTDeviceInstallGuideViewModel) this.f41092j).u() && this.f41095m != null) {
            X1(this.f41094l.b(), new ArrayList());
            this.f41095m.V(this.f41094l);
            this.f41095m.l();
        } else if (this.f41093k.isBleSupported()) {
            E1();
        } else {
            G1();
        }
    }

    private void G1() {
        int m10 = ((IoTDeviceInstallGuideViewModel) this.f41092j).m(requireContext());
        if (m10 == 1) {
            I1();
        } else if (m10 != 2) {
            U1();
        } else {
            S1();
        }
    }

    private void H1() {
        if (this.f41095m != null) {
            this.f41095m.g(new IoTDeviceEnableBlePermissionFragment(), IoTDeviceEnableBlePermissionFragment.class.getSimpleName());
        }
    }

    private void I1() {
        if (this.f41095m != null) {
            this.f41095m.g(IoTDeviceEnableLocationFragment.N1(), IoTDeviceEnableLocationFragment.class.getName());
            W1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
            if (eVar != null) {
                eVar.l();
                return;
            }
            return;
        }
        W1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(List list) {
        if (this.f41095m != null) {
            X1(this.f41094l.b(), list);
            this.f41095m.V(this.f41094l);
            this.f41095m.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(Void voidR) {
        TPIndeterminateProgressButton tPIndeterminateProgressButton = this.f41269n;
        if (tPIndeterminateProgressButton != null) {
            tPIndeterminateProgressButton.setInProgress(true);
        }
        T1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(DialogInterface dialogInterface, int i10) {
        W1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(DialogInterface dialogInterface, int i10) {
        this.f41270o.b(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(DialogInterface dialogInterface, int i10) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar != null) {
            eVar.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(DialogInterface dialogInterface, int i10) {
        V1();
    }

    public static IoTInstallGuideFragment Q1(c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        com.tplink.apps.design.view.flow.content.b.g(bundle, cVar);
        IoTInstallGuideFragment ioTInstallGuideFragment = new IoTInstallGuideFragment();
        ioTInstallGuideFragment.setArguments(bundle);
        return ioTInstallGuideFragment;
    }

    private void R1() {
        View inflate = LayoutInflater.from(requireContext()).inflate(c.f.mp_iot_layout_top_image_dlg, (ViewGroup) null);
        ((ImageView) inflate.findViewById(c.d.description_iv)).setImageResource(c.h.mp_iot_ill_ble_permission);
        ((TextView) inflate.findViewById(c.d.description_title_tv)).setText(c.i.mp_iot_quicksetup_no_bluetooth_open_bluetooth);
        ((TextView) inflate.findViewById(c.d.description_tips_tv)).setText(c.i.mp_iot_quicksetup_turn_on_bluetootht);
        new x2.b(requireContext()).M(inflate).r(c.k.common_cancel, new l(this)).B(c.k.common_turn_on, new m(this)).a().show();
    }

    private void T1() {
        V v10 = this.f41092j;
        if (v10 == null || !((IoTDeviceInstallGuideViewModel) v10).v() || ((IoTDeviceInstallGuideViewModel) this.f41092j).t()) {
            l();
        } else {
            F1();
        }
    }

    private void U1() {
        l.s().E();
        ((IoTDeviceInstallGuideViewModel) this.f41092j).q(requireContext());
    }

    private void V1() {
        if (l.s().B()) {
            z0();
        } else if (Build.VERSION.SDK_INT >= 29) {
            try {
                startActivity(new Intent("android.settings.panel.action.WIFI"));
            } catch (ActivityNotFoundException unused) {
                startActivity(new Intent("android.settings.WIFI_SETTINGS"));
            }
        } else {
            l.s().C();
        }
    }

    private void W1() {
        TPIndeterminateProgressButton tPIndeterminateProgressButton = this.f41269n;
        if (tPIndeterminateProgressButton != null) {
            tPIndeterminateProgressButton.setInProgress(false);
        }
    }

    private void X1(IoTOnboardingCriteria ioTOnboardingCriteria, List<IotDeviceScanInfoBean> list) {
        if (ioTOnboardingCriteria != null) {
            ioTOnboardingCriteria.setScanResults(list);
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public b q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return b.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void S1() {
        W1();
        View inflate = LayoutInflater.from(requireContext()).inflate(c.f.mp_iot_layout_top_image_dlg, (ViewGroup) null);
        ((ImageView) inflate.findViewById(c.d.description_iv)).setImageResource(c.h.mp_iot_ill_wifi_permission);
        ((TextView) inflate.findViewById(c.d.description_title_tv)).setText(c.i.mp_iot_quicksetup_no_wifi_open);
        ((TextView) inflate.findViewById(c.d.description_tips_tv)).setText(c.i.mp_iot_quicksetup_enable_wifi_tips);
        new x2.b(requireContext()).M(inflate).r(c.k.common_cancel, new n(this)).B(c.i.mp_iot_quicksetup_turn_on_wifi, new o(this)).a().show();
    }

    public void V(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar != null) {
            eVar.V(cVar);
        }
    }

    public void d() {
    }

    public void e() {
        if (getChildFragmentManager().B0() > 0) {
            getChildFragmentManager().r1();
        }
    }

    public void g(Fragment fragment, String str) {
        f0 u10 = getChildFragmentManager().u();
        FragmentManager childFragmentManager = getChildFragmentManager();
        int i10 = c.d.content;
        Fragment r02 = childFragmentManager.r0(i10);
        if (r02 != null && r02.isAdded() && r02.isVisible()) {
            u10.y(r02);
        }
        (fragment.isAdded() ? u10.T(fragment) : u10.g(i10, fragment, str).o(str)).r();
    }

    public void l() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar != null) {
            eVar.l();
        }
    }

    public boolean m() {
        return f.a(this);
    }

    public void m0(a<IoTOnboardingCriteria, OnboardingStep> aVar) {
    }

    public void o(View view) {
        if (view instanceof TPIndeterminateProgressButton) {
            this.f41269n = (TPIndeterminateProgressButton) view;
        }
        T1();
    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.f41271p = context.getApplicationContext();
    }

    public void onDetach() {
        V v10 = this.f41092j;
        if (v10 != null) {
            ((IoTDeviceInstallGuideViewModel) v10).z(this.f41271p);
        }
        super.onDetach();
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceInstallGuideViewModel> p1() {
        return IoTDeviceInstallGuideViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        ((IoTDeviceInstallGuideViewModel) this.f41092j).s(requireContext());
        this.f41270o = registerForActivityResult(new b.n(), new p(this));
    }

    /* access modifiers changed from: protected */
    public void r1() {
        IoTInstallGuidePagerFragment x12 = IoTInstallGuidePagerFragment.x1(this.f41094l);
        x12.F(this);
        g(x12, IoTInstallGuidePagerFragment.class.getSimpleName());
    }

    public void s() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar != null) {
            eVar.t();
        }
    }

    public void t() {
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceInstallGuideViewModel) this.f41092j).o().j(getViewLifecycleOwner(), new q(this));
        ((IoTDeviceInstallGuideViewModel) this.f41092j).p().j(this, new r(this));
    }
}
