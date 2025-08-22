package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class j0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshDslWanFragment f77388a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77389b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77390c;

    public /* synthetic */ j0(MeshDslWanFragment meshDslWanFragment, TPTextField tPTextField, TPTextField tPTextField2) {
        this.f77388a = meshDslWanFragment;
        this.f77389b = tPTextField;
        this.f77390c = tPTextField2;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f77388a.u4(this.f77389b, this.f77390c, view, z10);
    }
}
