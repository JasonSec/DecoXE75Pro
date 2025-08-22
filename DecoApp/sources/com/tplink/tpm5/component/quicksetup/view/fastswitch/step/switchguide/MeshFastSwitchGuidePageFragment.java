package com.tplink.tpm5.component.quicksetup.view.fastswitch.step.switchguide;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.pager.DefaultPagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.AbstractPagerContainerFragment;
import com.tplink.tpm5.component.onboarding.template.c;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePageViewModel;
import zj.a;

public class MeshFastSwitchGuidePageFragment extends AbstractPagerContainerFragment<DefaultPagerPageViewModel<MeshGuidePageViewModel>, MeshGuidePageViewModel> {

    /* renamed from: u  reason: collision with root package name */
    private static final String f78196u = "EXTRA_INTERNET_WELL";

    /* renamed from: v  reason: collision with root package name */
    private static final String f78197v = "EXTRA_TSS_DEVICE_COUNT";

    /* renamed from: r  reason: collision with root package name */
    private boolean f78198r = true;

    /* renamed from: s  reason: collision with root package name */
    private int f78199s = 0;

    /* renamed from: t  reason: collision with root package name */
    private b<MeshOnboardingCriteria> f78200t;

    private void v1() {
        if (this.f78199s <= 0 || getActivity() == null) {
            p();
            return;
        }
        getActivity().setResult(MeshOnboardingActivity.f76510x1);
        getActivity().finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w1(DialogInterface dialogInterface, int i10) {
        super.f();
        dialogInterface.dismiss();
    }

    @NonNull
    public static MeshFastSwitchGuidePageFragment y1(boolean z10, int i10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f78196u, z10);
        bundle.putInt(f78197v, i10);
        MeshFastSwitchGuidePageFragment meshFastSwitchGuidePageFragment = new MeshFastSwitchGuidePageFragment();
        meshFastSwitchGuidePageFragment.setArguments(bundle);
        return meshFastSwitchGuidePageFragment;
    }

    private void z1() {
        new x2.b(requireContext()).d(false).J(R.string.fast_switch_select_title).m(R.string.fast_switch_select_message_new).B(R.string.iot_lights_device_not_compatible_continue_text, new a(this)).r(R.string.common_cancel, new b()).O();
    }

    public void f() {
        if (q1() == 0 && this.f78199s == 1) {
            z1();
        } else {
            super.f();
        }
    }

    public void i() {
        if (r1() < 0) {
            v1();
        } else {
            super.i();
        }
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        b<MeshOnboardingCriteria> bVar = this.f78200t;
        if (bVar != null) {
            com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        }
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        Class<MeshOnboardingCriteria> cls = MeshOnboardingCriteria.class;
        this.f78200t = bundle != null ? com.tplink.tpm5.component.onboarding.content.b.e(bundle, cls) : com.tplink.tpm5.component.onboarding.content.b.e(getArguments(), cls);
        super.onViewCreated(view, bundle);
    }

    public c<DefaultPagerPageViewModel<MeshGuidePageViewModel>, MeshGuidePageViewModel> r() {
        boolean z10 = false;
        if (getArguments() != null) {
            this.f78198r = getArguments().getBoolean(f78196u, true);
            this.f78199s = getArguments().getInt(f78197v, 0);
        }
        boolean z11 = this.f78198r;
        if (this.f78199s > 0) {
            z10 = true;
        }
        return new a(z11, z10);
    }
}
