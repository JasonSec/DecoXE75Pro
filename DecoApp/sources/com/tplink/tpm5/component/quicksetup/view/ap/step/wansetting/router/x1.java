package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class x1 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshVlanSettingFragment f77682a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77683b;

    public /* synthetic */ x1(MeshVlanSettingFragment meshVlanSettingFragment, TPTextField tPTextField) {
        this.f77682a = meshVlanSettingFragment;
        this.f77683b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f77682a.D4(this.f77683b, view, z10);
    }
}
