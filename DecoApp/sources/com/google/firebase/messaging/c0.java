package com.google.firebase.messaging;

import android.content.Context;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;

public final /* synthetic */ class c0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f25950a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ScheduledExecutorService f25951b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f25952c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Metadata f25953d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ GmsRpc f25954e;

    public /* synthetic */ c0(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, Metadata metadata, GmsRpc gmsRpc) {
        this.f25950a = context;
        this.f25951b = scheduledExecutorService;
        this.f25952c = firebaseMessaging;
        this.f25953d = metadata;
        this.f25954e = gmsRpc;
    }

    public final Object call() {
        return TopicsSubscriber.lambda$createInstance$0(this.f25950a, this.f25951b, this.f25952c, this.f25953d, this.f25954e);
    }
}
