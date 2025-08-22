package com.tplink.apps.network.notification;

import android.content.Context;
import com.google.firebase.messaging.RemoteMessage;
import com.tplink.apps.network.notification.f;
import dagger.hilt.android.AndroidEntryPoint;
import dagger.hilt.android.c;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/network/notification/AppFirebaseMessagingService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "", "token", "Lkotlin/d1;", "onNewToken", "Lcom/google/firebase/messaging/RemoteMessage;", "remoteMessage", "onMessageReceived", "", "Lcom/tplink/apps/network/notification/h;", "d", "Ljava/util/Set;", "f", "()Ljava/util/Set;", "h", "(Ljava/util/Set;)V", "handlerList", "Lcom/tplink/apps/network/notification/f;", "e", "Lcom/tplink/apps/network/notification/f;", "g", "()Lcom/tplink/apps/network/notification/f;", "i", "(Lcom/tplink/apps/network/notification/f;)V", "notificationManager", "<init>", "()V", "a", "notification_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class AppFirebaseMessagingService extends Hilt_AppFirebaseMessagingService {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f44637f = new a((u) null);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final String f44638g = "AppFirebaseMessagingService";
    @Inject

    /* renamed from: d  reason: collision with root package name */
    public Set<h> f44639d;
    @Inject

    /* renamed from: e  reason: collision with root package name */
    public f f44640e;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/network/notification/AppFirebaseMessagingService$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "notification_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @NotNull
    public final Set<h> f() {
        Set<h> set = this.f44639d;
        if (set != null) {
            return set;
        }
        f0.S("handlerList");
        return null;
    }

    @NotNull
    public final f g() {
        f fVar = this.f44640e;
        if (fVar != null) {
            return fVar;
        }
        f0.S("notificationManager");
        return null;
    }

    public final void h(@NotNull Set<h> set) {
        f0.p(set, "<set-?>");
        this.f44639d = set;
    }

    public final void i(@NotNull f fVar) {
        f0.p(fVar, "<set-?>");
        this.f44640e = fVar;
    }

    public void onMessageReceived(@NotNull RemoteMessage remoteMessage) {
        f0.p(remoteMessage, "remoteMessage");
        td.a.e(f44638g, "From: " + remoteMessage.getFrom());
        td.a.e(f44638g, "Data: " + remoteMessage.getData());
        td.a.e(f44638g, "app online : " + com.tplink.apps.architecture.lifecycle.a.k());
        for (h i10 : f()) {
            if (i10.i(this, remoteMessage, com.tplink.apps.architecture.lifecycle.a.k(), com.tplink.apps.architecture.lifecycle.a.j(), g())) {
                return;
            }
        }
    }

    public void onNewToken(@NotNull String str) {
        f0.p(str, "token");
        super.onNewToken(str);
        td.a.e(f44638g, "onNewToken");
        try {
            td.a.e(f44638g, "token: " + str);
            Context applicationContext = getApplicationContext();
            if (applicationContext != null) {
                ((f.a) c.d(applicationContext, f.a.class)).b(str);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
