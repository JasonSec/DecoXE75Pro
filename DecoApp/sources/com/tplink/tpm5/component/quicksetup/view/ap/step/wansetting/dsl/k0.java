package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class k0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshDslWanFragment f77392a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77393b;

    public /* synthetic */ k0(MeshDslWanFragment meshDslWanFragment, TPTextField tPTextField) {
        this.f77392a = meshDslWanFragment;
        this.f77393b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f77392a.v4(this.f77393b, view, z10);
    }
}
