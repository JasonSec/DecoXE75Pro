package com.tplink.design.button;

import android.view.View;

public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPProgressButton f46186a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f46187b;

    public /* synthetic */ h(TPProgressButton tPProgressButton, View.OnClickListener onClickListener) {
        this.f46186a = tPProgressButton;
        this.f46187b = onClickListener;
    }

    public final void onClick(View view) {
        TPProgressButton.L(this.f46186a, this.f46187b, view);
    }
}
