package com.tplink.apps.network.notification;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.firebase.messaging.RemoteMessage;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b&\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ0\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fJ&\u0010\u0011\u001a\u0004\u0018\u00010\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0012\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0012H&J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH$J\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H$J\"\u0010\u0019\u001a\u00020\u00182\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H$J\u0012\u0010\u001a\u001a\u00020\u00182\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH$J\u0012\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¨\u0006\u001f"}, d2 = {"Lcom/tplink/apps/network/notification/h;", "", "Landroid/content/Context;", "context", "Lcom/google/firebase/messaging/RemoteMessage;", "remoteMessage", "", "isAppOnline", "isAppForeground", "Lcom/tplink/apps/network/notification/f;", "notificationManager", "i", "Landroid/content/Intent;", "intent", "h", "Lcom/tplink/apps/network/notification/model/CloudMessageBean;", "cloudMessageBean", "d", "", "", "f", "Lya/a;", "c", "b", "Lkotlin/d1;", "a", "g", "", "e", "<init>", "()V", "notification_release"}, k = 1, mv = {1, 7, 1})
public abstract class h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f44657a = new a((u) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f44658b = "extra_cloud_message_data";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/network/notification/h$a;", "", "", "EXTRA_CLOUD_MESSAGE_DATA", "Ljava/lang/String;", "<init>", "()V", "notification_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* access modifiers changed from: protected */
    public abstract void a(@Nullable CloudMessageBean cloudMessageBean, boolean z10, boolean z11);

    /* access modifiers changed from: protected */
    @Nullable
    public abstract CloudMessageBean b(@Nullable RemoteMessage remoteMessage);

    /* access modifiers changed from: protected */
    @Nullable
    public abstract ya.a c(@Nullable CloudMessageBean cloudMessageBean);

    @Nullable
    public abstract Intent d(@Nullable Context context, @Nullable CloudMessageBean cloudMessageBean, boolean z10);

    /* access modifiers changed from: protected */
    public int e(@Nullable CloudMessageBean cloudMessageBean) {
        return (int) System.currentTimeMillis();
    }

    @Nullable
    public abstract List<String> f();

    /* access modifiers changed from: protected */
    public abstract void g(@Nullable CloudMessageBean cloudMessageBean);

    public final boolean h(@NotNull Intent intent) {
        CloudMessageBean cloudMessageBean;
        f0.p(intent, "intent");
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return true;
        }
        if (extras.containsKey(f44658b)) {
            Serializable serializable = extras.getSerializable(f44658b);
            cloudMessageBean = serializable instanceof CloudMessageBean ? (CloudMessageBean) serializable : null;
        } else {
            cloudMessageBean = b(new RemoteMessage(extras));
        }
        if (cloudMessageBean == null || f() == null) {
            return false;
        }
        List<String> f10 = f();
        f0.m(f10);
        if (!f10.contains(cloudMessageBean.getMessageType())) {
            return false;
        }
        g(cloudMessageBean);
        return true;
    }

    public final boolean i(@NotNull Context context, @Nullable RemoteMessage remoteMessage, boolean z10, boolean z11, @NotNull f fVar) {
        ya.a c10;
        f0.p(context, "context");
        f0.p(fVar, "notificationManager");
        CloudMessageBean b10 = b(remoteMessage);
        if (b10 == null || f() == null) {
            return false;
        }
        List<String> f10 = f();
        f0.m(f10);
        if (!f10.contains(b10.getMessageType())) {
            return false;
        }
        a(b10, z10, z11);
        if (z11 || (c10 = c(b10)) == null) {
            return true;
        }
        Intent d10 = d(context, b10, z10);
        if (d10 != null) {
            d10.putExtra(f44658b, b10);
        }
        fVar.e(context, b10, d10, e(b10), fVar.c(context, c10));
        return true;
    }
}
