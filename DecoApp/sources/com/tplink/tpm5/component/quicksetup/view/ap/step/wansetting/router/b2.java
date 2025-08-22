package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class b2 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshVlanSettingFragment f77523a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77524b;

    public /* synthetic */ b2(MeshVlanSettingFragment meshVlanSettingFragment, TPTextField tPTextField) {
        this.f77523a = meshVlanSettingFragment;
        this.f77524b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f77523a.G4(this.f77524b, view, z10);
    }
}
