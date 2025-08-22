package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class i implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshDslWanFragment f77381a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77382b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77383c;

    public /* synthetic */ i(MeshDslWanFragment meshDslWanFragment, TPTextField tPTextField, TPTextField tPTextField2) {
        this.f77381a = meshDslWanFragment;
        this.f77382b = tPTextField;
        this.f77383c = tPTextField2;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f77381a.x4(this.f77382b, this.f77383c, view, z10);
    }
}
