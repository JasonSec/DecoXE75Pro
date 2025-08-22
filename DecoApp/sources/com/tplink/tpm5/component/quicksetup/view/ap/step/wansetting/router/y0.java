package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class y0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshRouterWanSettingFragment f77685a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77686b;

    public /* synthetic */ y0(MeshRouterWanSettingFragment meshRouterWanSettingFragment, TPTextField tPTextField) {
        this.f77685a = meshRouterWanSettingFragment;
        this.f77686b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f77685a.N2(this.f77686b, view, z10);
    }
}
