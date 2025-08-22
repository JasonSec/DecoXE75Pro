package com.google.firebase.messaging;

import com.google.android.gms.tasks.TaskCompletionSource;

public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f25977a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f25978b;

    public /* synthetic */ p(FirebaseMessaging firebaseMessaging, TaskCompletionSource taskCompletionSource) {
        this.f25977a = firebaseMessaging;
        this.f25978b = taskCompletionSource;
    }

    public final void run() {
        this.f25977a.lambda$deleteToken$6(this.f25978b);
    }
}
