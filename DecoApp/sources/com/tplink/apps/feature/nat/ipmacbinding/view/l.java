package com.tplink.apps.feature.nat.ipmacbinding.view;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class l implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BindingDetailFragment f32651a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f32652b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f32653c;

    public /* synthetic */ l(BindingDetailFragment bindingDetailFragment, TPTextField tPTextField, boolean z10) {
        this.f32651a = bindingDetailFragment;
        this.f32652b = tPTextField;
        this.f32653c = z10;
    }

    public final void onFocusChange(View view, boolean z10) {
        BindingDetailFragment.J1(this.f32651a, this.f32652b, this.f32653c, view, z10);
    }
}
