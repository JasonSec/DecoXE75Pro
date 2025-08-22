package com.google.firebase.messaging;

import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;

public final /* synthetic */ class i implements FirebaseInstanceIdInternal.NewTokenListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f25967a;

    public /* synthetic */ i(FirebaseMessaging firebaseMessaging) {
        this.f25967a = firebaseMessaging;
    }

    public final void onNewToken(String str) {
        this.f25967a.lambda$new$0(str);
    }
}
