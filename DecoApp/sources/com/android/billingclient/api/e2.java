package com.android.billingclient.api;

import android.os.Bundle;
import java.util.concurrent.Callable;

public final /* synthetic */ class e2 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f18236a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f18237b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f18238c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f18239d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ BillingFlowParams f18240e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Bundle f18241f;

    public /* synthetic */ e2(f fVar, int i10, String str, String str2, BillingFlowParams billingFlowParams, Bundle bundle) {
        this.f18236a = fVar;
        this.f18237b = i10;
        this.f18238c = str;
        this.f18239d = str2;
        this.f18240e = billingFlowParams;
        this.f18241f = bundle;
    }

    public final Object call() {
        return this.f18236a.R(this.f18237b, this.f18238c, this.f18239d, this.f18240e, this.f18241f);
    }
}
