package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import java.util.concurrent.Callable;

public final /* synthetic */ class c implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f25948a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f25949b;

    public /* synthetic */ c(Context context, Intent intent) {
        this.f25948a = context;
        this.f25949b = intent;
    }

    public final Object call() {
        return Integer.valueOf(ServiceStarter.getInstance().startMessagingService(this.f25948a, this.f25949b));
    }
}
