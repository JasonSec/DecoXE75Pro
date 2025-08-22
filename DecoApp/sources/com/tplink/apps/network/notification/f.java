package com.tplink.apps.network.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.TypedValue;
import androidx.annotation.DrawableRes;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.apps.network.notification.model.CustomIconRes;
import com.tplink.apps.network.notification.model.SmallIconRes;
import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u0005B3\b\u0007\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016\u0012\b\b\u0001\u0010\u001a\u001a\u00020\b\u0012\b\b\u0001\u0010\u001b\u001a\u00020\b\u0012\u0006\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0016\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rJ0\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0004R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001c¨\u0006 "}, d2 = {"Lcom/tplink/apps/network/notification/f;", "", "Lcom/tplink/apps/network/notification/model/CloudMessageBean;", "cloudMessageBean", "", "a", "Landroid/content/Context;", "context", "", "d", "", "Lcom/tplink/apps/network/notification/h;", "b", "Lya/a;", "channelMetaData", "c", "Landroid/content/Intent;", "intent", "notificationId", "notifyChannel", "Lkotlin/d1;", "e", "", "Ljava/util/Set;", "handlerList", "I", "customIconRes", "smallIconRes", "Ljava/lang/String;", "defaultTitle", "<init>", "(Ljava/util/Set;IILjava/lang/String;)V", "notification_release"}, k = 1, mv = {1, 7, 1})
public final class f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Set<h> f44649a;

    /* renamed from: b  reason: collision with root package name */
    private final int f44650b;

    /* renamed from: c  reason: collision with root package name */
    private final int f44651c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f44652d;

    @EntryPoint
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bç\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/notification/f$a;", "", "", "token", "Lkotlin/d1;", "b", "notification_release"}, k = 1, mv = {1, 7, 1})
    @InstallIn({cl.a.class})
    public interface a {
        void b(@NotNull String str);
    }

    @Inject
    public f(@NotNull Set<h> set, @CustomIconRes @DrawableRes int i10, @DrawableRes @SmallIconRes int i11, @NotNull String str) {
        f0.p(set, "handlerList");
        f0.p(str, "defaultTitle");
        this.f44649a = set;
        this.f44650b = i10;
        this.f44651c = i11;
        this.f44652d = str;
    }

    private final String a(CloudMessageBean cloudMessageBean) {
        String title = cloudMessageBean.getTitle();
        return title == null || title.length() == 0 ? this.f44652d : cloudMessageBean.getTitle();
    }

    private final int d(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(16843827, typedValue, true);
        return ContextCompat.getColor(context, typedValue.resourceId);
    }

    @NotNull
    public final List<h> b() {
        return CollectionsKt___CollectionsKt.Q5(this.f44649a);
    }

    @NotNull
    public final String c(@NotNull Context context, @NotNull ya.a aVar) {
        f0.p(context, "context");
        f0.p(aVar, "channelMetaData");
        Object systemService = context.getSystemService("notification");
        f0.n(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        String g10 = aVar.g();
        if (Build.VERSION.SDK_INT >= 26 && notificationManager.getNotificationChannel(g10) == null) {
            NotificationChannel notificationChannel = new NotificationChannel(g10, context.getString(aVar.h()), 3);
            notificationChannel.enableLights(true);
            notificationChannel.setLightColor(-16711936);
            notificationChannel.setLockscreenVisibility(0);
            notificationChannel.setShowBadge(true);
            notificationChannel.setBypassDnd(false);
            notificationChannel.setDescription(context.getString(aVar.f()));
            notificationManager.createNotificationChannel(notificationChannel);
        }
        return g10;
    }

    public final void e(@NotNull Context context, @NotNull CloudMessageBean cloudMessageBean, @Nullable Intent intent, int i10, @NotNull String str) {
        f0.p(context, "context");
        f0.p(cloudMessageBean, "cloudMessageBean");
        f0.p(str, "notifyChannel");
        Object systemService = context.getSystemService("notification");
        f0.n(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        NotificationCompat.e eVar = new NotificationCompat.e(context, str);
        int i11 = Build.VERSION.SDK_INT;
        boolean z10 = true;
        eVar.P(a(cloudMessageBean)).O(cloudMessageBean.getContent()).A0(cloudMessageBean.getSubTitle()).z0(new NotificationCompat.c()).H0(System.currentTimeMillis()).r0(true).J(d(context)).D(true);
        eVar.D(true).t0(this.f44651c).k0(0).T(-1);
        if (intent != null) {
            intent.setPackage(context.getPackageName());
            if (i11 < 31) {
                z10 = false;
            }
            eVar.N(PendingIntent.getActivity(context, i10, intent, z10 ? 167772160 : 134217728));
        }
        Notification h10 = eVar.h();
        f0.o(h10, "builder.build()");
        h10.flags |= 16;
        notificationManager.notify(i10, h10);
    }
}
