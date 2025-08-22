package com.tplink.design.snackbar;

import android.widget.TextView;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TextView f46760a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPSnackBar f46761b;

    public /* synthetic */ c(TextView textView, TPSnackBar tPSnackBar) {
        this.f46760a = textView;
        this.f46761b = tPSnackBar;
    }

    public final void run() {
        TPSnackBar.n(this.f46760a, this.f46761b);
    }
}
