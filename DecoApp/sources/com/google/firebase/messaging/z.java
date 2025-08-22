package com.google.firebase.messaging;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

public final /* synthetic */ class z implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f25985a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f25986b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f25987c;

    public /* synthetic */ z(Context context, boolean z10, TaskCompletionSource taskCompletionSource) {
        this.f25985a = context;
        this.f25986b = z10;
        this.f25987c = taskCompletionSource;
    }

    public final void run() {
        ProxyNotificationInitializer.lambda$setEnableProxyNotification$0(this.f25985a, this.f25986b, this.f25987c);
    }
}
