package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class d implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f25955a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f25956b;

    public /* synthetic */ d(Context context, Intent intent) {
        this.f25955a = context;
        this.f25956b = intent;
    }

    public final Object then(Task task) {
        return FcmBroadcastProcessor.lambda$startMessagingService$2(this.f25955a, this.f25956b, task);
    }
}
