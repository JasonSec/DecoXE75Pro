package com.tplink.design.searchview.internal;

import android.view.View;

public final /* synthetic */ class c implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPMaterialSearchView f46705a;

    public /* synthetic */ c(TPMaterialSearchView tPMaterialSearchView) {
        this.f46705a = tPMaterialSearchView;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f46705a.q(view, z10);
    }
}
