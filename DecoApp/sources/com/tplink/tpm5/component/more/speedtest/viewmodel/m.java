package com.tplink.tpm5.component.more.speedtest.viewmodel;

import android.graphics.Bitmap;
import java.util.concurrent.Callable;

public final /* synthetic */ class m implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f65377a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bitmap f65378b;

    public /* synthetic */ m(q qVar, Bitmap bitmap) {
        this.f65377a = qVar;
        this.f65378b = bitmap;
    }

    public final Object call() {
        return this.f65377a.e0(this.f65378b);
    }
}
