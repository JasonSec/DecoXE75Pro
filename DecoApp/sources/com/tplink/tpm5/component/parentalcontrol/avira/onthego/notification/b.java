package com.tplink.tpm5.component.parentalcontrol.avira.onthego.notification;

import com.tplink.apps.network.notification.f;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import sl.a;

@QualifierMetadata
@DaggerGenerated
public final class b implements xk.b<AlarmReceiver> {

    /* renamed from: a  reason: collision with root package name */
    private final a<f> f75655a;

    public b(a<f> aVar) {
        this.f75655a = aVar;
    }

    public static xk.b<AlarmReceiver> a(a<f> aVar) {
        return new b(aVar);
    }

    @InjectedFieldSignature("com.tplink.tpm5.component.parentalcontrol.avira.onthego.notification.AlarmReceiver.notificationGenericManager")
    public static void c(AlarmReceiver alarmReceiver, f fVar) {
        alarmReceiver.f75654d = fVar;
    }

    /* renamed from: b */
    public void injectMembers(AlarmReceiver alarmReceiver) {
        c(alarmReceiver, this.f75655a.get());
    }
}
