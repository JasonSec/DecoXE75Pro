package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class w0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshRouterWanSettingFragment f77676a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77677b;

    public /* synthetic */ w0(MeshRouterWanSettingFragment meshRouterWanSettingFragment, TPTextField tPTextField) {
        this.f77676a = meshRouterWanSettingFragment;
        this.f77677b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f77676a.P2(this.f77677b, view, z10);
    }
}
