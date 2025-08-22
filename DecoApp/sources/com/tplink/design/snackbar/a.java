package com.tplink.design.snackbar;

import android.view.View;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPSnackBar f46758a;

    public /* synthetic */ a(TPSnackBar tPSnackBar) {
        this.f46758a = tPSnackBar;
    }

    public final void onClick(View view) {
        TPSnackBar.l(this.f46758a, view);
    }
}
