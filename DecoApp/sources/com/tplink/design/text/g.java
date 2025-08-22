package com.tplink.design.text;

import android.view.View;

public final /* synthetic */ class g implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPTextField f46854a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View.OnFocusChangeListener f46855b;

    public /* synthetic */ g(TPTextField tPTextField, View.OnFocusChangeListener onFocusChangeListener) {
        this.f46854a = tPTextField;
        this.f46855b = onFocusChangeListener;
    }

    public final void onFocusChange(View view, boolean z10) {
        TPTextField.addFocusChangeListener$lambda$0(this.f46854a, this.f46855b, view, z10);
    }
}
