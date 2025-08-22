package com.google.firebase.messaging;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class a0 implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RequestDeduplicator f25943a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f25944b;

    public /* synthetic */ a0(RequestDeduplicator requestDeduplicator, String str) {
        this.f25943a = requestDeduplicator;
        this.f25944b = str;
    }

    public final Object then(Task task) {
        return this.f25943a.lambda$getOrStartGetTokenRequest$0(this.f25944b, task);
    }
}
