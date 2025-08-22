package com.google.firebase.messaging;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.Store;

public final /* synthetic */ class h implements SuccessContinuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f25964a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f25965b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Store.Token f25966c;

    public /* synthetic */ h(FirebaseMessaging firebaseMessaging, String str, Store.Token token) {
        this.f25964a = firebaseMessaging;
        this.f25965b = str;
        this.f25966c = token;
    }

    public final Task then(Object obj) {
        return this.f25964a.lambda$blockingGetToken$9(this.f25965b, this.f25966c, (String) obj);
    }
}
