package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.design.view.flow.template.g;
import com.tplink.apps.extensions.spannable.TPSpannableStringBuilder;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.extensions.spannable.b;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class CommonModalBaseFragment extends BaseMvvmFragment implements g {

    /* renamed from: j  reason: collision with root package name */
    private e<IoTOnboardingCriteria, OnboardingStep> f41297j;

    /* renamed from: k  reason: collision with root package name */
    private IoTPageViewModel f41298k;

    /* renamed from: l  reason: collision with root package name */
    private IoTOnboardingDeviceModel f41299l;

    /* renamed from: m  reason: collision with root package name */
    private int f41300m;

    /* renamed from: n  reason: collision with root package name */
    private c f41301n;

    private void q1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f41300m = arguments.getInt("layoutId");
            this.f41299l = (IoTOnboardingDeviceModel) arguments.getSerializable("deviceModel");
        }
        this.f41298k = (IoTPageViewModel) b.b(arguments, "EXTRA_PAGE_VIEW_MODEL", IoTPageViewModel.class);
    }

    private TPSpannableStringBuilder r1() {
        if (this.f41299l == null) {
            return null;
        }
        a H = a.H();
        Context context = getContext();
        com.tplink.apps.extensions.spannable.b a10 = new b.a().f(Integer.valueOf(c.b.dark_gray)).g(1).a();
        int resetTipsTextRes = this.f41299l.getResetTipsTextRes();
        int i10 = c.i.mp_iot_quicksetup_smart_bulb_snitall_guide_desc_3_attributed_params_on;
        int i11 = c.i.mp_iot_quicksetup_smart_bulb_snitall_guide_desc_3_attributed_params_off;
        return H.d(context, a10, getString(resetTipsTextRes, getString(i10), getString(i11), getString(i10), getString(c.i.mp_iot_quicksetup_smart_bulb)), getString(i10), getString(i11), getString(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s1(View view) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (this.f41301n == null) {
            this.f41301n = new sb.c();
        }
        if (!this.f41301n.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/CommonModalBaseFragment", "lambda$onViewCreated$0", new Object[]{view})) && (eVar = this.f41297j) != null) {
            eVar.o(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t1(View view) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (this.f41301n == null) {
            this.f41301n = new sb.c();
        }
        if (!this.f41301n.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/CommonModalBaseFragment", "lambda$onViewCreated$1", new Object[]{view})) && (eVar = this.f41297j) != null) {
            eVar.e();
        }
    }

    public static CommonModalBaseFragment u1(IoTOnboardingDeviceModel ioTOnboardingDeviceModel, IoTPageViewModel ioTPageViewModel, int i10) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("deviceModel", ioTOnboardingDeviceModel);
        bundle.putInt("layoutId", i10);
        com.tplink.apps.design.view.flow.content.b.e(bundle, "EXTRA_PAGE_VIEW_MODEL", ioTPageViewModel);
        CommonModalBaseFragment commonModalBaseFragment = new CommonModalBaseFragment();
        commonModalBaseFragment.setArguments(bundle);
        return commonModalBaseFragment;
    }

    public static CommonModalBaseFragment v1(IoTPageViewModel ioTPageViewModel, int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("layoutId", i10);
        com.tplink.apps.design.view.flow.content.b.e(bundle, "EXTRA_PAGE_VIEW_MODEL", ioTPageViewModel);
        CommonModalBaseFragment commonModalBaseFragment = new CommonModalBaseFragment();
        commonModalBaseFragment.setArguments(bundle);
        return commonModalBaseFragment;
    }

    public void F(e eVar) {
        this.f41297j = eVar;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
    }

    public boolean m() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41297j;
        if (eVar == null) {
            return true;
        }
        eVar.e();
        return true;
    }

    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        q1();
        return layoutInflater.inflate(this.f41300m, viewGroup, false);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f41298k != null) {
            com.tplink.apps.feature.smart.onboarding.view.template.e eVar = new com.tplink.apps.feature.smart.onboarding.view.template.e(view);
            IoTPageViewModel I = new IoTPageViewModel.b(this.f41298k).S(r1()).e0(new a(this)).Y(new b(this)).I();
            this.f41298k = I;
            eVar.c(I);
        }
    }

    /* access modifiers changed from: protected */
    public t1.c q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return null;
    }
}
