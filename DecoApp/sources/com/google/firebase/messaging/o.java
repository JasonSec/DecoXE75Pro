package com.google.firebase.messaging;

import com.google.android.gms.tasks.TaskCompletionSource;

public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f25975a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f25976b;

    public /* synthetic */ o(FirebaseMessaging firebaseMessaging, TaskCompletionSource taskCompletionSource) {
        this.f25975a = firebaseMessaging;
        this.f25976b = taskCompletionSource;
    }

    public final void run() {
        this.f25975a.lambda$deleteToken$5(this.f25976b);
    }
}
