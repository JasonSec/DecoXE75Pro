package com.tplink.apps.network.notification;

import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import java.util.Set;
import sl.a;

@QualifierMetadata
@DaggerGenerated
public final class b implements xk.b<AppFirebaseMessagingService> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Set<h>> f44644a;

    /* renamed from: b  reason: collision with root package name */
    private final a<f> f44645b;

    public b(a<Set<h>> aVar, a<f> aVar2) {
        this.f44644a = aVar;
        this.f44645b = aVar2;
    }

    public static xk.b<AppFirebaseMessagingService> a(a<Set<h>> aVar, a<f> aVar2) {
        return new b(aVar, aVar2);
    }

    @InjectedFieldSignature("com.tplink.apps.network.notification.AppFirebaseMessagingService.handlerList")
    public static void b(AppFirebaseMessagingService appFirebaseMessagingService, Set<h> set) {
        appFirebaseMessagingService.f44639d = set;
    }

    @InjectedFieldSignature("com.tplink.apps.network.notification.AppFirebaseMessagingService.notificationManager")
    public static void d(AppFirebaseMessagingService appFirebaseMessagingService, f fVar) {
        appFirebaseMessagingService.f44640e = fVar;
    }

    /* renamed from: c */
    public void injectMembers(AppFirebaseMessagingService appFirebaseMessagingService) {
        b(appFirebaseMessagingService, this.f44644a.get());
        d(appFirebaseMessagingService, this.f44645b.get());
    }
}
