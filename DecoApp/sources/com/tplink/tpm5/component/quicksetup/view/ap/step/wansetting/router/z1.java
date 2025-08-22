package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class z1 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshVlanSettingFragment f77690a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77691b;

    public /* synthetic */ z1(MeshVlanSettingFragment meshVlanSettingFragment, TPTextField tPTextField) {
        this.f77690a = meshVlanSettingFragment;
        this.f77691b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f77690a.E4(this.f77691b, view, z10);
    }
}
