package com.tplink.tpm5.base.startup;

import android.content.Context;
import java.lang.Thread;

public final /* synthetic */ class c implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f21651a;

    public /* synthetic */ c(Context context) {
        this.f21651a = context;
    }

    public final void uncaughtException(Thread thread, Throwable th2) {
        TPSDKInitializer.lambda$create$1(this.f21651a, thread, th2);
    }
}
