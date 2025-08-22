package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class j implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshDslWanFragment f77385a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77386b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77387c;

    public /* synthetic */ j(MeshDslWanFragment meshDslWanFragment, TPTextField tPTextField, TPTextField tPTextField2) {
        this.f77385a = meshDslWanFragment;
        this.f77386b = tPTextField;
        this.f77387c = tPTextField2;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f77385a.y4(this.f77386b, this.f77387c, view, z10);
    }
}
