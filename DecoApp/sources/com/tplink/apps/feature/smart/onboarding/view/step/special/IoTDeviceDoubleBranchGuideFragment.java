package com.tplink.apps.feature.smart.onboarding.view.step.special;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.basic.switchs.NumberOfSmartSwitchDataModel;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import org.jetbrains.annotations.NotNull;
import sb.d;
import y8.i0;

public class IoTDeviceDoubleBranchGuideFragment extends BaseMvvmFragment<i0> {

    /* renamed from: l  reason: collision with root package name */
    private static final int f41580l = c.C0348c.mp_iot_svg_wireinguide_switchs_threeway_how_many_switches;

    /* renamed from: j  reason: collision with root package name */
    protected e<IoTOnboardingCriteria, OnboardingStep> f41581j;

    /* renamed from: k  reason: collision with root package name */
    private sb.c f41582k;

    private void s1() {
        if (this.f41581j != null) {
            TwoSwitchGuideFragment x12 = TwoSwitchGuideFragment.x1();
            x12.F(this.f41581j);
            this.f41581j.g(x12, TwoSwitchGuideFragment.class.getName());
        }
    }

    private void t1() {
        NumberOfSmartSwitchDataModel.NumberOfSwitchUserInstalling b10 = NumberOfSmartSwitchDataModel.a().b();
        if (b10 == NumberOfSmartSwitchDataModel.NumberOfSwitchUserInstalling.ONE) {
            e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41581j;
            if (eVar != null) {
                eVar.l();
            }
        } else if (b10 == NumberOfSmartSwitchDataModel.NumberOfSwitchUserInstalling.TWO) {
            s1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u1(View view) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (this.f41582k == null) {
            this.f41582k = new sb.c();
        }
        if (!this.f41582k.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/special/IoTDeviceDoubleBranchGuideFragment", "lambda$onViewCreated$0", new Object[]{view})) && (eVar = this.f41581j) != null) {
            eVar.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v1(View view) {
        if (this.f41582k == null) {
            this.f41582k = new sb.c();
        }
        if (!this.f41582k.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/special/IoTDeviceDoubleBranchGuideFragment", "lambda$onViewCreated$1", new Object[]{view}))) {
            s1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w1(View view) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (this.f41582k == null) {
            this.f41582k = new sb.c();
        }
        if (!this.f41582k.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/special/IoTDeviceDoubleBranchGuideFragment", "lambda$onViewCreated$2", new Object[]{view})) && (eVar = this.f41581j) != null) {
            eVar.s();
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
    }

    public boolean m() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41581j;
        if (eVar == null) {
            return super.m();
        }
        eVar.s();
        return true;
    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof e) {
            this.f41581j = (e) context;
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        new com.tplink.apps.feature.smart.onboarding.view.template.e(view).c(new IoTPageViewModel.b().q0(c.i.mp_iot_quicksetup_switch_three_way_how_many_switches_title).T(c.i.mp_iot_quicksetup_switch_three_way_how_many_switches_detail).d0(c.i.mp_iot_quicksetup_switch_three_way_how_many_switches_button_one).i0(c.i.mp_iot_quicksetup_switch_three_way_how_many_switches_button_two).b0(new a(this)).h0(new b(this)).Y(new c(this)).J(f41580l).K(c.b.iot_onboarding_bg_image_mask_color).I());
        t1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: r1 */
    public i0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return i0.d(layoutInflater, viewGroup, false);
    }
}
