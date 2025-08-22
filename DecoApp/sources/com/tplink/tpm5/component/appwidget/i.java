package com.tplink.tpm5.component.appwidget;

import android.app.AlarmManager;
import android.app.KeyguardManager;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import com.google.firebase.messaging.Constants;
import com.tplink.tpm5.base.lifecycle.e;
import com.tplink.tpm5.component.account.welcome.view.WelcomeActivity;
import com.tplink.tpm5.component.appwidget.guest.NetworkGuestProvider;
import com.tplink.tpm5.component.appwidget.parentcontrol.normal.ParentControlProvider;
import com.tplink.tpm5.component.appwidget.parentcontrol.small.ParentControlSmallProvider;
import com.tplink.tpm5.component.appwidget.speed.NetworkSpeedProvider;
import com.tplink.tpm5.component.appwidget.topology.NetworkTopologyProvider;
import com.tplink.tpm5.component.appwidget.vpn.VpnProvider;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import td.a;

public class i {
    public static final int A = 2011;
    public static final int B = 2012;
    public static final int C = 2013;
    public static final int D = 2014;
    public static final int E = 2015;
    public static final int F = 2016;
    public static final int G = 10000;
    public static final String H = "widget_create_profile_dialog";
    public static final int I = 0;
    public static final int J = 1;
    public static final int K = 2;
    public static final int L = 3;
    public static final int M = 4;
    public static final int N = 5;

    /* renamed from: a  reason: collision with root package name */
    public static final String f60152a = "component.appwidget.action.NETWORK_TOPOLOGY_PASSIVE_WIDGET_UPDATE_ACTION";

    /* renamed from: b  reason: collision with root package name */
    public static final String f60153b = "component.appwidget.action.GUEST_NETWORK_PASSIVE_WIDGET_UPDATE_ACTION";

    /* renamed from: c  reason: collision with root package name */
    public static final String f60154c = "component.appwidget.action.GUEST_NETWORK_SHOW_PASSWORD_ACTION";

    /* renamed from: d  reason: collision with root package name */
    public static final String f60155d = "component.appwidget.action.GUEST_NETWORK_SWITCH_ENABLE_ACTION";

    /* renamed from: e  reason: collision with root package name */
    public static final String f60156e = "component.appwidget.action.NETWORK_SPEED_PASSIVE_WIDGET_UPDATE_ACTION";

    /* renamed from: f  reason: collision with root package name */
    public static final String f60157f = "component.appwidget.action.PARENT_CONTROL_PASSIVE_WIDGET_UPDATE_ACTION";

    /* renamed from: g  reason: collision with root package name */
    public static final String f60158g = "component.appwidget.action.VPN_PASSIVE_WIDGET_UPDATE_ACTION";

    /* renamed from: h  reason: collision with root package name */
    public static final String f60159h = "component.appwidget.action.VPN_SWITCH_ENABLE_ACTION";

    /* renamed from: i  reason: collision with root package name */
    public static final String f60160i = "component.appwidget.action.APP_WIDGET_LAUNCHER_ACTION";

    /* renamed from: j  reason: collision with root package name */
    public static final int f60161j = 1001;

    /* renamed from: k  reason: collision with root package name */
    public static final int f60162k = 1000;

    /* renamed from: l  reason: collision with root package name */
    public static final int f60163l = 1002;

    /* renamed from: m  reason: collision with root package name */
    public static final int f60164m = 1003;

    /* renamed from: n  reason: collision with root package name */
    public static final int f60165n = 1004;

    /* renamed from: o  reason: collision with root package name */
    public static final int f60166o = 1005;

    /* renamed from: p  reason: collision with root package name */
    public static final int f60167p = 2000;

    /* renamed from: q  reason: collision with root package name */
    public static final int f60168q = 2001;

    /* renamed from: r  reason: collision with root package name */
    public static final int f60169r = 2002;

    /* renamed from: s  reason: collision with root package name */
    public static final int f60170s = 2003;

    /* renamed from: t  reason: collision with root package name */
    public static final int f60171t = 2004;

    /* renamed from: u  reason: collision with root package name */
    public static final int f60172u = 2005;

    /* renamed from: v  reason: collision with root package name */
    public static final int f60173v = 2006;

    /* renamed from: w  reason: collision with root package name */
    public static final int f60174w = 2007;

    /* renamed from: x  reason: collision with root package name */
    public static final int f60175x = 2008;

    /* renamed from: y  reason: collision with root package name */
    public static final int f60176y = 2009;

    /* renamed from: z  reason: collision with root package name */
    public static final int f60177z = 2010;

    private i() {
    }

    public static void a(Context context, String str, Class<?> cls, int i10) {
        Intent intent = new Intent();
        intent.setAction(str);
        intent.addFlags(32);
        intent.setComponent(new ComponentName(context, cls));
        intent.setPackage(context.getPackageName());
        ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, i10, intent, k()));
    }

    public static void b(Context context, int i10, String str, Class<?> cls, int i11) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        long elapsedRealtime = SystemClock.elapsedRealtime() + ((long) i10);
        Intent intent = new Intent();
        intent.setAction(str);
        intent.addFlags(32);
        intent.setComponent(new ComponentName(context, cls));
        intent.setPackage(context.getPackageName());
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i11, intent, l());
        if (!t() || alarmManager.canScheduleExactAlarms()) {
            alarmManager.setExact(2, elapsedRealtime, broadcast);
            return;
        }
        a.f("android s(12) permission(exactAlarm) not allowed");
        alarmManager.set(2, elapsedRealtime, broadcast);
    }

    public static void c(Context context) {
        if (s(context) && !e.r()) {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.HOME");
            intent.setFlags(268468224);
            context.startActivity(intent);
            Process.killProcess(Process.myPid());
            System.exit(0);
        }
    }

    public static void d(Context context) {
        Intent intent = new Intent("android.appwidget.action.APPWIDGET_UPDATE");
        intent.addFlags(32);
        intent.setPackage(context.getPackageName());
        intent.putExtra("force_fresh", true);
        androidx.localbroadcastmanager.content.a.b(context).d(intent);
    }

    public static void e(Context context, ComponentName componentName) {
        Intent intent = new Intent("android.appwidget.action.APPWIDGET_UPDATE");
        intent.addFlags(32);
        intent.putExtra("force_fresh", true);
        intent.setComponent(componentName);
        androidx.localbroadcastmanager.content.a.b(context).d(intent);
    }

    public static int f() {
        return 268435456;
    }

    public static int g(int i10) {
        int i11 = 2;
        while ((i11 * 70) - 30 < i10) {
            i11++;
        }
        return i11 - 1;
    }

    public static long h(ExecutorService executorService) {
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
        if (threadPoolExecutor == null) {
            return 0;
        }
        return threadPoolExecutor.getCompletedTaskCount();
    }

    public static PendingIntent i(Context context, int i10, Class<?> cls, Class<?> cls2, Bundle bundle, boolean z10) {
        Intent intent = new Intent();
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        if (z10) {
            intent.putExtra("dstClazz", cls.getCanonicalName());
        }
        intent.setAction(f60160i);
        intent.setComponent(new ComponentName(context, cls2));
        return PendingIntent.getBroadcast(context, i10, intent, l());
    }

    public static PendingIntent j(Context context, int i10, Class<?> cls, String str) {
        Intent intent = new Intent();
        intent.setAction(str);
        intent.setPackage(context.getPackageName());
        intent.setComponent(new ComponentName(context, cls));
        return PendingIntent.getBroadcast(context, i10, intent, l());
    }

    public static int k() {
        return t() ? 301989888 : 268435456;
    }

    public static int l() {
        return t() ? 167772160 : 134217728;
    }

    public static int m(ExecutorService executorService) {
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
        if (threadPoolExecutor == null) {
            return 0;
        }
        return threadPoolExecutor.getPoolSize();
    }

    public static int n(ExecutorService executorService) {
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
        if (threadPoolExecutor == null) {
            return 0;
        }
        return threadPoolExecutor.getQueue().size();
    }

    public static int o(ExecutorService executorService) {
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
        if (threadPoolExecutor == null) {
            return 0;
        }
        return threadPoolExecutor.getActiveCount();
    }

    public static long p(ExecutorService executorService) {
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
        if (threadPoolExecutor == null) {
            return 0;
        }
        return threadPoolExecutor.getTaskCount();
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void q(android.app.Activity r4, android.content.Intent r5, boolean r6) {
        /*
            if (r4 == 0) goto L_0x00a2
            if (r5 == 0) goto L_0x00a2
            android.os.Bundle r0 = r5.getExtras()
            if (r0 != 0) goto L_0x000c
            goto L_0x00a2
        L_0x000c:
            android.os.Bundle r5 = r5.getExtras()
            java.lang.String r0 = "dstClazz"
            r1 = 0
            java.lang.String r0 = r5.getString(r0, r1)
            java.lang.Class<com.tplink.tpm5.component.more.wireless.view.WirelessGuestHomeActivity> r2 = com.tplink.tpm5.component.more.wireless.view.WirelessGuestHomeActivity.class
            java.lang.String r3 = r2.getCanonicalName()
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L_0x002c
            android.content.Intent r1 = new android.content.Intent
            r1.<init>(r4, r2)
        L_0x0028:
            r1.putExtras(r5)
            goto L_0x0073
        L_0x002c:
            java.lang.Class<com.tplink.tpm5.component.network.device.view.DeviceListActivity> r2 = com.tplink.tpm5.component.network.device.view.DeviceListActivity.class
            java.lang.String r3 = r2.getCanonicalName()
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L_0x003e
            android.content.Intent r1 = new android.content.Intent
            r1.<init>(r4, r2)
            goto L_0x0073
        L_0x003e:
            java.lang.Class<com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsActivity> r2 = com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsActivity.class
            java.lang.String r3 = r2.getCanonicalName()
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L_0x0050
            android.content.Intent r1 = new android.content.Intent
            r1.<init>(r4, r2)
            goto L_0x0028
        L_0x0050:
            java.lang.Class<com.tplink.tpm5.component.parentalcontrol.tm.view.insight.ParentControlTMInsightsActivity> r2 = com.tplink.tpm5.component.parentalcontrol.tm.view.insight.ParentControlTMInsightsActivity.class
            java.lang.String r3 = r2.getCanonicalName()
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L_0x0062
            android.content.Intent r1 = new android.content.Intent
            r1.<init>(r4, r2)
            goto L_0x0028
        L_0x0062:
            java.lang.Class<com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity> r2 = com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity.class
            java.lang.String r3 = r2.getCanonicalName()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x0073
            android.content.Intent r1 = new android.content.Intent
            r1.<init>(r4, r2)
        L_0x0073:
            if (r1 != 0) goto L_0x008c
            java.lang.String r0 = "widget_create_profile_dialog"
            r2 = 0
            boolean r0 = r5.getBoolean(r0, r2)
            if (r0 == 0) goto L_0x008c
            boolean r0 = r4 instanceof com.tplink.tpm5.component.account.welcome.view.WelcomeActivity
            if (r0 == 0) goto L_0x008c
            android.content.Intent r1 = new android.content.Intent
            java.lang.Class<com.tplink.tpm5.component.dashboard.view.MainActivity> r0 = com.tplink.tpm5.component.dashboard.view.MainActivity.class
            r1.<init>(r4, r0)
            r1.putExtras(r5)
        L_0x008c:
            if (r1 == 0) goto L_0x009d
            if (r6 == 0) goto L_0x0096
            r5 = 131072(0x20000, float:1.83671E-40)
            r1.setFlags(r5)
            goto L_0x009a
        L_0x0096:
            r5 = 1
            com.tplink.tpm5.base.lifecycle.e.A(r5)
        L_0x009a:
            r4.startActivity(r1)
        L_0x009d:
            if (r6 == 0) goto L_0x00a2
            r4.finish()
        L_0x00a2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.appwidget.i.q(android.app.Activity, android.content.Intent, boolean):void");
    }

    public static void r(Context context, Bundle bundle) {
        Intent intent = new Intent(context, WelcomeActivity.class);
        intent.setFlags(f());
        intent.addFlags(67108864);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        context.startActivity(intent);
    }

    public static boolean s(Context context) {
        return AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, NetworkGuestProvider.class)).length == 0 && AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, NetworkSpeedProvider.class)).length == 0 && AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, NetworkTopologyProvider.class)).length == 0 && AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, ParentControlProvider.class)).length == 0 && AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, ParentControlSmallProvider.class)).length == 0 && AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, VpnProvider.class)).length == 0;
    }

    private static boolean t() {
        return Build.VERSION.SDK_INT >= 31;
    }

    public static boolean u(Context context) {
        return (((PowerManager) context.getSystemService("power")).isInteractive() || !((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) && (((DisplayManager) context.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION)).getDisplay(0).getState() == 2);
    }

    public static void v(Context context) {
        NetworkTopologyProvider networkTopologyProvider = new NetworkTopologyProvider();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(f60152a);
        intentFilter.addAction("android.appwidget.action.APPWIDGET_UPDATE");
        intentFilter.addAction(f60160i);
        NetworkSpeedProvider networkSpeedProvider = new NetworkSpeedProvider();
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction(f60156e);
        intentFilter2.addAction("android.appwidget.action.APPWIDGET_UPDATE");
        intentFilter2.addAction(f60160i);
        NetworkGuestProvider networkGuestProvider = new NetworkGuestProvider();
        IntentFilter intentFilter3 = new IntentFilter();
        intentFilter3.addAction(f60153b);
        intentFilter3.addAction(f60155d);
        intentFilter3.addAction(f60154c);
        intentFilter3.addAction("android.appwidget.action.APPWIDGET_UPDATE");
        intentFilter3.addAction(f60160i);
        ParentControlProvider parentControlProvider = new ParentControlProvider();
        IntentFilter intentFilter4 = new IntentFilter();
        intentFilter4.addAction(f60157f);
        intentFilter4.addAction("android.appwidget.action.APPWIDGET_UPDATE");
        intentFilter4.addAction(f60160i);
        ParentControlSmallProvider parentControlSmallProvider = new ParentControlSmallProvider();
        IntentFilter intentFilter5 = new IntentFilter();
        intentFilter5.addAction(f60157f);
        intentFilter5.addAction("android.appwidget.action.APPWIDGET_UPDATE");
        intentFilter5.addAction(f60160i);
        VpnProvider vpnProvider = new VpnProvider();
        IntentFilter intentFilter6 = new IntentFilter();
        intentFilter6.addAction(f60158g);
        intentFilter6.addAction(f60159h);
        intentFilter6.addAction("android.appwidget.action.APPWIDGET_UPDATE");
        intentFilter6.addAction(f60160i);
        androidx.localbroadcastmanager.content.a.b(context).c(networkTopologyProvider, intentFilter);
        androidx.localbroadcastmanager.content.a.b(context).c(networkSpeedProvider, intentFilter2);
        androidx.localbroadcastmanager.content.a.b(context).c(networkGuestProvider, intentFilter3);
        androidx.localbroadcastmanager.content.a.b(context).c(parentControlProvider, intentFilter4);
        androidx.localbroadcastmanager.content.a.b(context).c(parentControlSmallProvider, intentFilter5);
        androidx.localbroadcastmanager.content.a.b(context).c(vpnProvider, intentFilter6);
    }
}
