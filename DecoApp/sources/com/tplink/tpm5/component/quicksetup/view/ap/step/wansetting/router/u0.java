package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class u0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshRouterWanSettingFragment f77668a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77669b;

    public /* synthetic */ u0(MeshRouterWanSettingFragment meshRouterWanSettingFragment, TPTextField tPTextField) {
        this.f77668a = meshRouterWanSettingFragment;
        this.f77669b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f77668a.M2(this.f77669b, view, z10);
    }
}
