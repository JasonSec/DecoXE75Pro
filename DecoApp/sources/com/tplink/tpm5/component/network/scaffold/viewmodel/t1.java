package com.tplink.tpm5.component.network.scaffold.viewmodel;

import android.graphics.Bitmap;
import java.util.concurrent.Callable;

public final /* synthetic */ class t1 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u1 f75130a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bitmap f75131b;

    public /* synthetic */ t1(u1 u1Var, Bitmap bitmap) {
        this.f75130a = u1Var;
        this.f75131b = bitmap;
    }

    public final Object call() {
        return this.f75130a.f(this.f75131b);
    }
}
