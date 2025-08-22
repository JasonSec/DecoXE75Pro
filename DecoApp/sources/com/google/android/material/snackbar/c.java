package com.google.android.material.snackbar;

import android.view.View;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Snackbar f25026a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f25027b;

    public /* synthetic */ c(Snackbar snackbar, View.OnClickListener onClickListener) {
        this.f25026a = snackbar;
        this.f25027b = onClickListener;
    }

    public final void onClick(View view) {
        this.f25026a.B0(this.f25027b, view);
    }
}
