package com.tplink.design.button;

import android.view.View;

public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPIndeterminateProgressButton f46184a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f46185b;

    public /* synthetic */ g(TPIndeterminateProgressButton tPIndeterminateProgressButton, View.OnClickListener onClickListener) {
        this.f46184a = tPIndeterminateProgressButton;
        this.f46185b = onClickListener;
    }

    public final void onClick(View view) {
        TPIndeterminateProgressButton.Q(this.f46184a, this.f46185b, view);
    }
}
