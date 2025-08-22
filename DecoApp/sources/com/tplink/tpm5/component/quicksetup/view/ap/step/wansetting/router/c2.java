package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class c2 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshVlanSettingFragment f77528a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77529b;

    public /* synthetic */ c2(MeshVlanSettingFragment meshVlanSettingFragment, TPTextField tPTextField) {
        this.f77528a = meshVlanSettingFragment;
        this.f77529b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f77528a.F4(this.f77529b, view, z10);
    }
}
