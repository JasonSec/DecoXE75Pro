package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class r0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshRouterWanSettingFragment f77658a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77659b;

    public /* synthetic */ r0(MeshRouterWanSettingFragment meshRouterWanSettingFragment, TPTextField tPTextField) {
        this.f77658a = meshRouterWanSettingFragment;
        this.f77659b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f77658a.W2(this.f77659b, view, z10);
    }
}
