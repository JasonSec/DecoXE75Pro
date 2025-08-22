package com.google.firebase.heartbeatinfo;

import android.content.Context;
import com.google.firebase.inject.Provider;

public final /* synthetic */ class d implements Provider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f25930a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f25931b;

    public /* synthetic */ d(Context context, String str) {
        this.f25930a = context;
        this.f25931b = str;
    }

    public final Object get() {
        return DefaultHeartBeatController.lambda$new$2(this.f25930a, this.f25931b);
    }
}
