package com.tplink.tpm5.component.more.wireless.viewmodel;

import android.graphics.Bitmap;
import java.util.concurrent.Callable;

public final /* synthetic */ class w implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a0 f71897a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f71898b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Bitmap f71899c;

    public /* synthetic */ w(a0 a0Var, String str, Bitmap bitmap) {
        this.f71897a = a0Var;
        this.f71898b = str;
        this.f71899c = bitmap;
    }

    public final Object call() {
        return this.f71897a.P(this.f71898b, this.f71899c);
    }
}
