package com.tplink.tpm5.component.core.lifecycle;

import android.app.Activity;
import com.tplink.design.snackbar.TPSnackBar;
import gm.l;

public final /* synthetic */ class n implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f60644a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f60645b;

    public /* synthetic */ n(o oVar, Activity activity) {
        this.f60644a = oVar;
        this.f60645b = activity;
    }

    public final Object invoke(Object obj) {
        return this.f60644a.y(this.f60645b, (TPSnackBar.a) obj);
    }
}
