package androidx.core.app;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.c;
import androidx.core.app.NotificationCompat;
import androidx.core.content.i0;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
class e3 implements z {

    /* renamed from: a  reason: collision with root package name */
    private final Context f8448a;

    /* renamed from: b  reason: collision with root package name */
    private final Notification.Builder f8449b;

    /* renamed from: c  reason: collision with root package name */
    private final NotificationCompat.e f8450c;

    /* renamed from: d  reason: collision with root package name */
    private RemoteViews f8451d;

    /* renamed from: e  reason: collision with root package name */
    private RemoteViews f8452e;

    /* renamed from: f  reason: collision with root package name */
    private final List<Bundle> f8453f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final Bundle f8454g = new Bundle();

    /* renamed from: h  reason: collision with root package name */
    private int f8455h;

    /* renamed from: i  reason: collision with root package name */
    private RemoteViews f8456i;

    e3(NotificationCompat.e eVar) {
        int i10;
        this.f8450c = eVar;
        this.f8448a = eVar.f8275a;
        this.f8449b = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(eVar.f8275a, eVar.L) : new Notification.Builder(eVar.f8275a);
        Notification notification = eVar.U;
        this.f8449b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f8283i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f8279e).setContentText(eVar.f8280f).setContentInfo(eVar.f8285k).setContentIntent(eVar.f8281g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f8282h, (notification.flags & 128) != 0).setLargeIcon(eVar.f8284j).setNumber(eVar.f8286l).setProgress(eVar.f8295u, eVar.f8296v, eVar.f8297w);
        this.f8449b.setSubText(eVar.f8292r).setUsesChronometer(eVar.f8289o).setPriority(eVar.f8287m);
        Iterator<NotificationCompat.Action> it2 = eVar.f8276b.iterator();
        while (it2.hasNext()) {
            b(it2.next());
        }
        Bundle bundle = eVar.E;
        if (bundle != null) {
            this.f8454g.putAll(bundle);
        }
        int i11 = Build.VERSION.SDK_INT;
        this.f8451d = eVar.I;
        this.f8452e = eVar.J;
        this.f8449b.setShowWhen(eVar.f8288n);
        this.f8449b.setLocalOnly(eVar.A).setGroup(eVar.f8298x).setGroupSummary(eVar.f8299y).setSortKey(eVar.f8300z);
        this.f8455h = eVar.Q;
        this.f8449b.setCategory(eVar.D).setColor(eVar.F).setVisibility(eVar.G).setPublicVersion(eVar.H).setSound(notification.sound, notification.audioAttributes);
        List<String> e10 = i11 < 28 ? e(g(eVar.f8277c), eVar.X) : eVar.X;
        if (e10 != null && !e10.isEmpty()) {
            for (String addPerson : e10) {
                this.f8449b.addPerson(addPerson);
            }
        }
        this.f8456i = eVar.K;
        if (eVar.f8278d.size() > 0) {
            Bundle bundle2 = eVar.t().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i12 = 0; i12 < eVar.f8278d.size(); i12++) {
                bundle4.putBundle(Integer.toString(i12), g3.j(eVar.f8278d.get(i12)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            eVar.t().putBundle("android.car.EXTENSIONS", bundle2);
            this.f8454g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i13 = Build.VERSION.SDK_INT;
        Icon icon = eVar.W;
        if (icon != null) {
            this.f8449b.setSmallIcon(icon);
        }
        this.f8449b.setExtras(eVar.E).setRemoteInputHistory(eVar.f8294t);
        RemoteViews remoteViews = eVar.I;
        if (remoteViews != null) {
            this.f8449b.setCustomContentView(remoteViews);
        }
        RemoteViews remoteViews2 = eVar.J;
        if (remoteViews2 != null) {
            this.f8449b.setCustomBigContentView(remoteViews2);
        }
        RemoteViews remoteViews3 = eVar.K;
        if (remoteViews3 != null) {
            this.f8449b.setCustomHeadsUpContentView(remoteViews3);
        }
        if (i13 >= 26) {
            Notification.Builder unused = this.f8449b.setBadgeIconType(eVar.M).setSettingsText(eVar.f8293s).setShortcutId(eVar.N).setTimeoutAfter(eVar.P).setGroupAlertBehavior(eVar.Q);
            if (eVar.C) {
                Notification.Builder unused2 = this.f8449b.setColorized(eVar.B);
            }
            if (!TextUtils.isEmpty(eVar.L)) {
                this.f8449b.setSound((Uri) null).setDefaults(0).setLights(0, 0, 0).setVibrate((long[]) null);
            }
        }
        if (i13 >= 28) {
            Iterator<u3> it3 = eVar.f8277c.iterator();
            while (it3.hasNext()) {
                Notification.Builder unused3 = this.f8449b.addPerson(it3.next().k());
            }
        }
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 29) {
            Notification.Builder unused4 = this.f8449b.setAllowSystemGeneratedContextualActions(eVar.S);
            Notification.Builder unused5 = this.f8449b.setBubbleMetadata(NotificationCompat.d.k(eVar.T));
            i0 i0Var = eVar.O;
            if (i0Var != null) {
                Notification.Builder unused6 = this.f8449b.setLocusId(i0Var.c());
            }
        }
        if (i14 >= 31 && (i10 = eVar.R) != 0) {
            Notification.Builder unused7 = this.f8449b.setForegroundServiceBehavior(i10);
        }
        if (eVar.V) {
            if (this.f8450c.f8299y) {
                this.f8455h = 2;
            } else {
                this.f8455h = 1;
            }
            this.f8449b.setVibrate((long[]) null);
            this.f8449b.setSound((Uri) null);
            int i15 = notification.defaults & -2 & -3;
            notification.defaults = i15;
            this.f8449b.setDefaults(i15);
            if (i14 >= 26) {
                if (TextUtils.isEmpty(this.f8450c.f8298x)) {
                    this.f8449b.setGroup(NotificationCompat.Q0);
                }
                Notification.Builder unused8 = this.f8449b.setGroupAlertBehavior(this.f8455h);
            }
        }
    }

    private void b(NotificationCompat.Action action) {
        IconCompat f10 = action.f();
        Notification.Action.Builder builder = new Notification.Action.Builder(f10 != null ? f10.J() : null, action.j(), action.a());
        if (action.g() != null) {
            for (RemoteInput addRemoteInput : RemoteInput.d(action.g())) {
                builder.addRemoteInput(addRemoteInput);
            }
        }
        Bundle bundle = action.d() != null ? new Bundle(action.d()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", action.b());
        int i10 = Build.VERSION.SDK_INT;
        builder.setAllowGeneratedReplies(action.b());
        bundle.putInt("android.support.action.semanticAction", action.h());
        if (i10 >= 28) {
            Notification.Action.Builder unused = builder.setSemanticAction(action.h());
        }
        if (i10 >= 29) {
            Notification.Action.Builder unused2 = builder.setContextual(action.l());
        }
        if (i10 >= 31) {
            Notification.Action.Builder unused3 = builder.setAuthenticationRequired(action.k());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", action.i());
        builder.addExtras(bundle);
        this.f8449b.addAction(builder.build());
    }

    @Nullable
    private static List<String> e(@Nullable List<String> list, @Nullable List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        c cVar = new c(list.size() + list2.size());
        cVar.addAll(list);
        cVar.addAll(list2);
        return new ArrayList(cVar);
    }

    @Nullable
    private static List<String> g(@Nullable List<u3> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (u3 j10 : list) {
            arrayList.add(j10.j());
        }
        return arrayList;
    }

    private void h(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults = notification.defaults & -2 & -3;
    }

    public Notification.Builder a() {
        return this.f8449b;
    }

    public Notification c() {
        Bundle n10;
        RemoteViews x10;
        RemoteViews v10;
        NotificationCompat.k kVar = this.f8450c.f8291q;
        if (kVar != null) {
            kVar.b(this);
        }
        RemoteViews w10 = kVar != null ? kVar.w(this) : null;
        Notification d10 = d();
        if (!(w10 == null && (w10 = this.f8450c.I) == null)) {
            d10.contentView = w10;
        }
        if (!(kVar == null || (v10 = kVar.v(this)) == null)) {
            d10.bigContentView = v10;
        }
        if (!(kVar == null || (x10 = this.f8450c.f8291q.x(this)) == null)) {
            d10.headsUpContentView = x10;
        }
        if (!(kVar == null || (n10 = NotificationCompat.n(d10)) == null)) {
            kVar.a(n10);
        }
        return d10;
    }

    /* access modifiers changed from: protected */
    public Notification d() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f8449b.build();
        }
        Notification build = this.f8449b.build();
        if (this.f8455h != 0) {
            if (!(build.getGroup() == null || (build.flags & 512) == 0 || this.f8455h != 2)) {
                h(build);
            }
            if (build.getGroup() != null && (build.flags & 512) == 0 && this.f8455h == 1) {
                h(build);
            }
        }
        return build;
    }

    /* access modifiers changed from: package-private */
    public Context f() {
        return this.f8448a;
    }
}
