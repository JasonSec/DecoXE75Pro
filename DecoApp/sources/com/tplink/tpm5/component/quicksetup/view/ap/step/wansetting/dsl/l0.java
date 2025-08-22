package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class l0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshDslWanFragment f77395a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77396b;

    public /* synthetic */ l0(MeshDslWanFragment meshDslWanFragment, TPTextField tPTextField) {
        this.f77395a = meshDslWanFragment;
        this.f77396b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f77395a.w4(this.f77396b, view, z10);
    }
}
