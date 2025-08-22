package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class x0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshRouterWanSettingFragment f77680a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77681b;

    public /* synthetic */ x0(MeshRouterWanSettingFragment meshRouterWanSettingFragment, TPTextField tPTextField) {
        this.f77680a = meshRouterWanSettingFragment;
        this.f77681b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f77680a.L2(this.f77681b, view, z10);
    }
}
