package com.tplink.design.snackbar;

import android.view.View;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPSnackBar f46759a;

    public /* synthetic */ b(TPSnackBar tPSnackBar) {
        this.f46759a = tPSnackBar;
    }

    public final void onClick(View view) {
        TPSnackBar.m(this.f46759a, view);
    }
}
