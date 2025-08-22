package com.google.firebase.crashlytics.internal;

import com.google.firebase.crashlytics.internal.model.StaticSessionData;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;

public final /* synthetic */ class b implements Deferred.DeferredHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f25903a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f25904b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f25905c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ StaticSessionData f25906d;

    public /* synthetic */ b(String str, String str2, long j10, StaticSessionData staticSessionData) {
        this.f25903a = str;
        this.f25904b = str2;
        this.f25905c = j10;
        this.f25906d = staticSessionData;
    }

    public final void handle(Provider provider) {
        ((CrashlyticsNativeComponent) provider.get()).prepareNativeSession(this.f25903a, this.f25904b, this.f25905c, this.f25906d);
    }
}
