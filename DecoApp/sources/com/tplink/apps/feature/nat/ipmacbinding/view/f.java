package com.tplink.apps.feature.nat.ipmacbinding.view;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class f implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AddCustomBindingItemSheet f32644a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f32645b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f32646c;

    public /* synthetic */ f(AddCustomBindingItemSheet addCustomBindingItemSheet, TPTextField tPTextField, boolean z10) {
        this.f32644a = addCustomBindingItemSheet;
        this.f32645b = tPTextField;
        this.f32646c = z10;
    }

    public final void onFocusChange(View view, boolean z10) {
        AddCustomBindingItemSheet.K3(this.f32644a, this.f32645b, this.f32646c, view, z10);
    }
}
