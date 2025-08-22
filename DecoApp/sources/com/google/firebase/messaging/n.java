package com.google.firebase.messaging;

import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.RequestDeduplicator;
import com.google.firebase.messaging.Store;

public final /* synthetic */ class n implements RequestDeduplicator.GetTokenRequest {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f25972a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f25973b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Store.Token f25974c;

    public /* synthetic */ n(FirebaseMessaging firebaseMessaging, String str, Store.Token token) {
        this.f25972a = firebaseMessaging;
        this.f25973b = str;
        this.f25974c = token;
    }

    public final Task start() {
        return this.f25972a.lambda$blockingGetToken$10(this.f25973b, this.f25974c);
    }
}
