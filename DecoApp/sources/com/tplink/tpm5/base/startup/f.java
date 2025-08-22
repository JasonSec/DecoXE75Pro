package com.tplink.tpm5.base.startup;

import android.content.Context;
import ol.a;

public final /* synthetic */ class f implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPSDKInitializer f21652a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f21653b;

    public /* synthetic */ f(TPSDKInitializer tPSDKInitializer, Context context) {
        this.f21652a = tPSDKInitializer;
        this.f21653b = context;
    }

    public final void run() {
        this.f21652a.lambda$contextInitialize$3(this.f21653b);
    }
}
