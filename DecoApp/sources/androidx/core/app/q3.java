package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.support.v4.app.INotificationSideChannel;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class q3 {

    /* renamed from: c  reason: collision with root package name */
    private static final String f8531c = "NotifManCompat";

    /* renamed from: d  reason: collision with root package name */
    private static final String f8532d = "checkOpNoThrow";

    /* renamed from: e  reason: collision with root package name */
    private static final String f8533e = "OP_POST_NOTIFICATION";

    /* renamed from: f  reason: collision with root package name */
    public static final String f8534f = "android.support.useSideChannel";

    /* renamed from: g  reason: collision with root package name */
    public static final String f8535g = "android.support.BIND_NOTIFICATION_SIDE_CHANNEL";

    /* renamed from: h  reason: collision with root package name */
    static final int f8536h = 19;

    /* renamed from: i  reason: collision with root package name */
    private static final int f8537i = 1000;

    /* renamed from: j  reason: collision with root package name */
    private static final int f8538j = 6;

    /* renamed from: k  reason: collision with root package name */
    private static final String f8539k = "enabled_notification_listeners";

    /* renamed from: l  reason: collision with root package name */
    private static final Object f8540l = new Object();
    @GuardedBy("sEnabledNotificationListenersLock")

    /* renamed from: m  reason: collision with root package name */
    private static String f8541m = null;
    @GuardedBy("sEnabledNotificationListenersLock")

    /* renamed from: n  reason: collision with root package name */
    private static Set<String> f8542n = new HashSet();

    /* renamed from: o  reason: collision with root package name */
    private static final Object f8543o = new Object();
    @GuardedBy("sLock")

    /* renamed from: p  reason: collision with root package name */
    private static d f8544p = null;

    /* renamed from: q  reason: collision with root package name */
    public static final int f8545q = -1000;

    /* renamed from: r  reason: collision with root package name */
    public static final int f8546r = 0;

    /* renamed from: s  reason: collision with root package name */
    public static final int f8547s = 1;

    /* renamed from: t  reason: collision with root package name */
    public static final int f8548t = 2;

    /* renamed from: u  reason: collision with root package name */
    public static final int f8549u = 3;

    /* renamed from: v  reason: collision with root package name */
    public static final int f8550v = 4;

    /* renamed from: w  reason: collision with root package name */
    public static final int f8551w = 5;

    /* renamed from: a  reason: collision with root package name */
    private final Context f8552a;

    /* renamed from: b  reason: collision with root package name */
    private final NotificationManager f8553b;

    private static class a implements e {

        /* renamed from: a  reason: collision with root package name */
        final String f8554a;

        /* renamed from: b  reason: collision with root package name */
        final int f8555b;

        /* renamed from: c  reason: collision with root package name */
        final String f8556c;

        /* renamed from: d  reason: collision with root package name */
        final boolean f8557d;

        a(String str) {
            this.f8554a = str;
            this.f8555b = 0;
            this.f8556c = null;
            this.f8557d = true;
        }

        a(String str, int i10, String str2) {
            this.f8554a = str;
            this.f8555b = i10;
            this.f8556c = str2;
            this.f8557d = false;
        }

        public void a(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            if (this.f8557d) {
                iNotificationSideChannel.cancelAll(this.f8554a);
            } else {
                iNotificationSideChannel.cancel(this.f8554a, this.f8555b, this.f8556c);
            }
        }

        @NonNull
        public String toString() {
            return "CancelTask[" + "packageName:" + this.f8554a + ", id:" + this.f8555b + ", tag:" + this.f8556c + ", all:" + this.f8557d + "]";
        }
    }

    private static class b implements e {

        /* renamed from: a  reason: collision with root package name */
        final String f8558a;

        /* renamed from: b  reason: collision with root package name */
        final int f8559b;

        /* renamed from: c  reason: collision with root package name */
        final String f8560c;

        /* renamed from: d  reason: collision with root package name */
        final Notification f8561d;

        b(String str, int i10, String str2, Notification notification) {
            this.f8558a = str;
            this.f8559b = i10;
            this.f8560c = str2;
            this.f8561d = notification;
        }

        public void a(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            iNotificationSideChannel.notify(this.f8558a, this.f8559b, this.f8560c, this.f8561d);
        }

        @NonNull
        public String toString() {
            return "NotifyTask[" + "packageName:" + this.f8558a + ", id:" + this.f8559b + ", tag:" + this.f8560c + "]";
        }
    }

    private static class c {

        /* renamed from: a  reason: collision with root package name */
        final ComponentName f8562a;

        /* renamed from: b  reason: collision with root package name */
        final IBinder f8563b;

        c(ComponentName componentName, IBinder iBinder) {
            this.f8562a = componentName;
            this.f8563b = iBinder;
        }
    }

    private static class d implements Handler.Callback, ServiceConnection {

        /* renamed from: f  reason: collision with root package name */
        private static final int f8564f = 0;

        /* renamed from: g  reason: collision with root package name */
        private static final int f8565g = 1;

        /* renamed from: h  reason: collision with root package name */
        private static final int f8566h = 2;

        /* renamed from: i  reason: collision with root package name */
        private static final int f8567i = 3;

        /* renamed from: a  reason: collision with root package name */
        private final Context f8568a;

        /* renamed from: b  reason: collision with root package name */
        private final HandlerThread f8569b;

        /* renamed from: c  reason: collision with root package name */
        private final Handler f8570c;

        /* renamed from: d  reason: collision with root package name */
        private final Map<ComponentName, a> f8571d = new HashMap();

        /* renamed from: e  reason: collision with root package name */
        private Set<String> f8572e = new HashSet();

        private static class a {

            /* renamed from: a  reason: collision with root package name */
            final ComponentName f8573a;

            /* renamed from: b  reason: collision with root package name */
            boolean f8574b = false;

            /* renamed from: c  reason: collision with root package name */
            INotificationSideChannel f8575c;

            /* renamed from: d  reason: collision with root package name */
            ArrayDeque<e> f8576d = new ArrayDeque<>();

            /* renamed from: e  reason: collision with root package name */
            int f8577e = 0;

            a(ComponentName componentName) {
                this.f8573a = componentName;
            }
        }

        d(Context context) {
            this.f8568a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.f8569b = handlerThread;
            handlerThread.start();
            this.f8570c = new Handler(handlerThread.getLooper(), this);
        }

        private boolean a(a aVar) {
            if (aVar.f8574b) {
                return true;
            }
            boolean bindService = this.f8568a.bindService(new Intent(q3.f8535g).setComponent(aVar.f8573a), this, 33);
            aVar.f8574b = bindService;
            if (bindService) {
                aVar.f8577e = 0;
            } else {
                Log.w(q3.f8531c, "Unable to bind to listener " + aVar.f8573a);
                this.f8568a.unbindService(this);
            }
            return aVar.f8574b;
        }

        private void b(a aVar) {
            if (aVar.f8574b) {
                this.f8568a.unbindService(this);
                aVar.f8574b = false;
            }
            aVar.f8575c = null;
        }

        private void c(e eVar) {
            j();
            for (a next : this.f8571d.values()) {
                next.f8576d.add(eVar);
                g(next);
            }
        }

        private void d(ComponentName componentName) {
            a aVar = this.f8571d.get(componentName);
            if (aVar != null) {
                g(aVar);
            }
        }

        private void e(ComponentName componentName, IBinder iBinder) {
            a aVar = this.f8571d.get(componentName);
            if (aVar != null) {
                aVar.f8575c = INotificationSideChannel.Stub.asInterface(iBinder);
                aVar.f8577e = 0;
                g(aVar);
            }
        }

        private void f(ComponentName componentName) {
            a aVar = this.f8571d.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        private void g(a aVar) {
            if (Log.isLoggable(q3.f8531c, 3)) {
                Log.d(q3.f8531c, "Processing component " + aVar.f8573a + ", " + aVar.f8576d.size() + " queued tasks");
            }
            if (!aVar.f8576d.isEmpty()) {
                if (!a(aVar) || aVar.f8575c == null) {
                    i(aVar);
                    return;
                }
                while (true) {
                    e peek = aVar.f8576d.peek();
                    if (peek == null) {
                        break;
                    }
                    try {
                        if (Log.isLoggable(q3.f8531c, 3)) {
                            Log.d(q3.f8531c, "Sending task " + peek);
                        }
                        peek.a(aVar.f8575c);
                        aVar.f8576d.remove();
                    } catch (DeadObjectException unused) {
                        if (Log.isLoggable(q3.f8531c, 3)) {
                            Log.d(q3.f8531c, "Remote service has died: " + aVar.f8573a);
                        }
                    } catch (RemoteException e10) {
                        Log.w(q3.f8531c, "RemoteException communicating with " + aVar.f8573a, e10);
                    }
                }
                if (!aVar.f8576d.isEmpty()) {
                    i(aVar);
                }
            }
        }

        private void i(a aVar) {
            if (!this.f8570c.hasMessages(3, aVar.f8573a)) {
                int i10 = aVar.f8577e + 1;
                aVar.f8577e = i10;
                if (i10 > 6) {
                    Log.w(q3.f8531c, "Giving up on delivering " + aVar.f8576d.size() + " tasks to " + aVar.f8573a + " after " + aVar.f8577e + " retries");
                    aVar.f8576d.clear();
                    return;
                }
                int i11 = (1 << (i10 - 1)) * 1000;
                if (Log.isLoggable(q3.f8531c, 3)) {
                    Log.d(q3.f8531c, "Scheduling retry for " + i11 + " ms");
                }
                this.f8570c.sendMessageDelayed(this.f8570c.obtainMessage(3, aVar.f8573a), (long) i11);
            }
        }

        private void j() {
            Set<String> q10 = q3.q(this.f8568a);
            if (!q10.equals(this.f8572e)) {
                this.f8572e = q10;
                List<ResolveInfo> queryIntentServices = this.f8568a.getPackageManager().queryIntentServices(new Intent().setAction(q3.f8535g), 0);
                HashSet<ComponentName> hashSet = new HashSet<>();
                for (ResolveInfo next : queryIntentServices) {
                    if (q10.contains(next.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = next.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (next.serviceInfo.permission != null) {
                            Log.w(q3.f8531c, "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet.add(componentName);
                        }
                    }
                }
                for (ComponentName componentName2 : hashSet) {
                    if (!this.f8571d.containsKey(componentName2)) {
                        if (Log.isLoggable(q3.f8531c, 3)) {
                            Log.d(q3.f8531c, "Adding listener record for " + componentName2);
                        }
                        this.f8571d.put(componentName2, new a(componentName2));
                    }
                }
                Iterator<Map.Entry<ComponentName, a>> it2 = this.f8571d.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry next2 = it2.next();
                    if (!hashSet.contains(next2.getKey())) {
                        if (Log.isLoggable(q3.f8531c, 3)) {
                            Log.d(q3.f8531c, "Removing listener record for " + next2.getKey());
                        }
                        b((a) next2.getValue());
                        it2.remove();
                    }
                }
            }
        }

        public void h(e eVar) {
            this.f8570c.obtainMessage(0, eVar).sendToTarget();
        }

        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                c((e) message.obj);
                return true;
            } else if (i10 == 1) {
                c cVar = (c) message.obj;
                e(cVar.f8562a, cVar.f8563b);
                return true;
            } else if (i10 == 2) {
                f((ComponentName) message.obj);
                return true;
            } else if (i10 != 3) {
                return false;
            } else {
                d((ComponentName) message.obj);
                return true;
            }
        }

        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable(q3.f8531c, 3)) {
                Log.d(q3.f8531c, "Connected to service " + componentName);
            }
            this.f8570c.obtainMessage(1, new c(componentName, iBinder)).sendToTarget();
        }

        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable(q3.f8531c, 3)) {
                Log.d(q3.f8531c, "Disconnected from service " + componentName);
            }
            this.f8570c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    private interface e {
        void a(INotificationSideChannel iNotificationSideChannel) throws RemoteException;
    }

    private q3(Context context) {
        this.f8552a = context;
        this.f8553b = (NotificationManager) context.getSystemService("notification");
    }

    private void E(e eVar) {
        synchronized (f8543o) {
            if (f8544p == null) {
                f8544p = new d(this.f8552a.getApplicationContext());
            }
            f8544p.h(eVar);
        }
    }

    private static boolean F(Notification notification) {
        Bundle n10 = NotificationCompat.n(notification);
        return n10 != null && n10.getBoolean(f8534f);
    }

    @NonNull
    public static q3 p(@NonNull Context context) {
        return new q3(context);
    }

    @NonNull
    public static Set<String> q(@NonNull Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), f8539k);
        synchronized (f8540l) {
            if (string != null) {
                if (!string.equals(f8541m)) {
                    String[] split = string.split(":", -1);
                    HashSet hashSet = new HashSet(split.length);
                    for (String unflattenFromString : split) {
                        ComponentName unflattenFromString2 = ComponentName.unflattenFromString(unflattenFromString);
                        if (unflattenFromString2 != null) {
                            hashSet.add(unflattenFromString2.getPackageName());
                        }
                    }
                    f8542n = hashSet;
                    f8541m = string;
                }
            }
            set = f8542n;
        }
        return set;
    }

    @NonNull
    public List<NotificationChannel> A() {
        return Build.VERSION.SDK_INT >= 26 ? this.f8553b.getNotificationChannels() : Collections.emptyList();
    }

    @NonNull
    public List<a1> B() {
        if (Build.VERSION.SDK_INT >= 26) {
            List<NotificationChannel> A = A();
            if (!A.isEmpty()) {
                ArrayList arrayList = new ArrayList(A.size());
                for (NotificationChannel a1Var : A) {
                    arrayList.add(new a1(a1Var));
                }
                return arrayList;
            }
        }
        return Collections.emptyList();
    }

    @RequiresPermission("android.permission.POST_NOTIFICATIONS")
    public void C(int i10, @NonNull Notification notification) {
        D((String) null, i10, notification);
    }

    @RequiresPermission("android.permission.POST_NOTIFICATIONS")
    public void D(@Nullable String str, int i10, @NonNull Notification notification) {
        if (F(notification)) {
            E(new b(this.f8552a.getPackageName(), i10, str, notification));
            this.f8553b.cancel(str, i10);
            return;
        }
        this.f8553b.notify(str, i10, notification);
    }

    public boolean a() {
        return this.f8553b.areNotificationsEnabled();
    }

    public void b(int i10) {
        c((String) null, i10);
    }

    public void c(@Nullable String str, int i10) {
        this.f8553b.cancel(str, i10);
    }

    public void d() {
        this.f8553b.cancelAll();
    }

    public void e(@NonNull NotificationChannel notificationChannel) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f8553b.createNotificationChannel(notificationChannel);
        }
    }

    public void f(@NonNull a1 a1Var) {
        e(a1Var.m());
    }

    public void g(@NonNull NotificationChannelGroup notificationChannelGroup) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f8553b.createNotificationChannelGroup(notificationChannelGroup);
        }
    }

    public void h(@NonNull h1 h1Var) {
        g(h1Var.f());
    }

    public void i(@NonNull List<NotificationChannelGroup> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f8553b.createNotificationChannelGroups(list);
        }
    }

    public void j(@NonNull List<h1> list) {
        if (Build.VERSION.SDK_INT >= 26 && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(list.size());
            for (h1 f10 : list) {
                arrayList.add(f10.f());
            }
            this.f8553b.createNotificationChannelGroups(arrayList);
        }
    }

    public void k(@NonNull List<NotificationChannel> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f8553b.createNotificationChannels(list);
        }
    }

    public void l(@NonNull List<a1> list) {
        if (Build.VERSION.SDK_INT >= 26 && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(list.size());
            for (a1 m10 : list) {
                arrayList.add(m10.m());
            }
            this.f8553b.createNotificationChannels(arrayList);
        }
    }

    public void m(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f8553b.deleteNotificationChannel(str);
        }
    }

    public void n(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f8553b.deleteNotificationChannelGroup(str);
        }
    }

    public void o(@NonNull Collection<String> collection) {
        if (Build.VERSION.SDK_INT >= 26) {
            for (NotificationChannel notificationChannel : this.f8553b.getNotificationChannels()) {
                if (!collection.contains(notificationChannel.getId()) && (Build.VERSION.SDK_INT < 30 || !collection.contains(notificationChannel.getParentChannelId()))) {
                    this.f8553b.deleteNotificationChannel(notificationChannel.getId());
                }
            }
        }
    }

    public int r() {
        return this.f8553b.getImportance();
    }

    @Nullable
    public NotificationChannel s(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f8553b.getNotificationChannel(str);
        }
        return null;
    }

    @Nullable
    public NotificationChannel t(@NonNull String str, @NonNull String str2) {
        return Build.VERSION.SDK_INT >= 30 ? this.f8553b.getNotificationChannel(str, str2) : s(str);
    }

    @Nullable
    public a1 u(@NonNull String str) {
        NotificationChannel s10;
        if (Build.VERSION.SDK_INT < 26 || (s10 = s(str)) == null) {
            return null;
        }
        return new a1(s10);
    }

    @Nullable
    public a1 v(@NonNull String str, @NonNull String str2) {
        NotificationChannel t10;
        if (Build.VERSION.SDK_INT < 26 || (t10 = t(str, str2)) == null) {
            return null;
        }
        return new a1(t10);
    }

    @Nullable
    public NotificationChannelGroup w(@NonNull String str) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            return this.f8553b.getNotificationChannelGroup(str);
        }
        if (i10 >= 26) {
            for (NotificationChannelGroup next : y()) {
                if (next.getId().equals(str)) {
                    return next;
                }
            }
        }
        return null;
    }

    @Nullable
    public h1 x(@NonNull String str) {
        NotificationChannelGroup w10;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            NotificationChannelGroup w11 = w(str);
            if (w11 != null) {
                return new h1(w11);
            }
            return null;
        } else if (i10 < 26 || (w10 = w(str)) == null) {
            return null;
        } else {
            return new h1(w10, A());
        }
    }

    @NonNull
    public List<NotificationChannelGroup> y() {
        return Build.VERSION.SDK_INT >= 26 ? this.f8553b.getNotificationChannelGroups() : Collections.emptyList();
    }

    @NonNull
    public List<h1> z() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            List<NotificationChannelGroup> y10 = y();
            if (!y10.isEmpty()) {
                List<NotificationChannel> emptyList = i10 >= 28 ? Collections.emptyList() : A();
                ArrayList arrayList = new ArrayList(y10.size());
                for (NotificationChannelGroup next : y10) {
                    arrayList.add(Build.VERSION.SDK_INT >= 28 ? new h1(next) : new h1(next, emptyList));
                }
                return arrayList;
            }
        }
        return Collections.emptyList();
    }
}
