package com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting;

import android.view.View;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;

public final /* synthetic */ class z implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshReOnboardingAliasInfoFragment f78260a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OnboardingDeviceModel f78261b;

    public /* synthetic */ z(MeshReOnboardingAliasInfoFragment meshReOnboardingAliasInfoFragment, OnboardingDeviceModel onboardingDeviceModel) {
        this.f78260a = meshReOnboardingAliasInfoFragment;
        this.f78261b = onboardingDeviceModel;
    }

    public final void onClick(View view) {
        this.f78260a.v2(this.f78261b, view);
    }
}
