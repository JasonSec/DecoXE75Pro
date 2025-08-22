package com.android.billingclient.api;

import android.app.Activity;
import android.os.Bundle;
import android.os.ResultReceiver;
import java.util.concurrent.Callable;

public final /* synthetic */ class h2 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f18277a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bundle f18278b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Activity f18279c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ResultReceiver f18280d;

    public /* synthetic */ h2(f fVar, Bundle bundle, Activity activity, ResultReceiver resultReceiver) {
        this.f18277a = fVar;
        this.f18278b = bundle;
        this.f18279c = activity;
        this.f18280d = resultReceiver;
    }

    public final Object call() {
        this.f18277a.c0(this.f18278b, this.f18279c, this.f18280d);
        return null;
    }
}
