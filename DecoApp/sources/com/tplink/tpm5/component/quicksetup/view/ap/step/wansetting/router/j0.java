package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class j0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshRouterWanSettingFragment f77632a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77633b;

    public /* synthetic */ j0(MeshRouterWanSettingFragment meshRouterWanSettingFragment, TPTextField tPTextField) {
        this.f77632a = meshRouterWanSettingFragment;
        this.f77633b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f77632a.O2(this.f77633b, view, z10);
    }
}
