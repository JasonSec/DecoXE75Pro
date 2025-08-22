package com.google.firebase.messaging;

import com.google.android.gms.tasks.OnSuccessListener;

public final /* synthetic */ class k implements OnSuccessListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f25969a;

    public /* synthetic */ k(FirebaseMessaging firebaseMessaging) {
        this.f25969a = firebaseMessaging;
    }

    public final void onSuccess(Object obj) {
        this.f25969a.lambda$new$2((TopicsSubscriber) obj);
    }
}
