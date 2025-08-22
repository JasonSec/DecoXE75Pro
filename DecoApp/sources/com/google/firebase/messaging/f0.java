package com.google.firebase.messaging;

import com.google.firebase.messaging.WithinAppServiceConnection;

public final /* synthetic */ class f0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WithinAppServiceConnection.BindRequest f25961a;

    public /* synthetic */ f0(WithinAppServiceConnection.BindRequest bindRequest) {
        this.f25961a = bindRequest;
    }

    public final void run() {
        this.f25961a.lambda$arrangeTimeout$0();
    }
}
