package com.google.firebase.messaging;

import android.content.Intent;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FcmLifecycleCallbacks f25959a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f25960b;

    public /* synthetic */ f(FcmLifecycleCallbacks fcmLifecycleCallbacks, Intent intent) {
        this.f25959a = fcmLifecycleCallbacks;
        this.f25960b = intent;
    }

    public final void run() {
        this.f25959a.lambda$onActivityCreated$0(this.f25960b);
    }
}
