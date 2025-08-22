package com.tplink.base.module;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.FileProvider;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.zxing.client.result.k;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public final class q {

    /* renamed from: a  reason: collision with root package name */
    private static final String f45225a = "com.blankj.utilcode.util.PermissionUtils$PermissionActivity";

    /* renamed from: b  reason: collision with root package name */
    private static final a f45226b = new a();
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: c  reason: collision with root package name */
    private static Application f45227c;

    static class a implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a  reason: collision with root package name */
        final LinkedList<Activity> f45228a = new LinkedList<>();

        /* renamed from: b  reason: collision with root package name */
        final Map<Object, d> f45229b = new HashMap();

        /* renamed from: c  reason: collision with root package name */
        final Map<Activity, Set<c>> f45230c = new HashMap();

        /* renamed from: d  reason: collision with root package name */
        private int f45231d = 0;

        /* renamed from: e  reason: collision with root package name */
        private int f45232e = 0;

        /* renamed from: f  reason: collision with root package name */
        private boolean f45233f = false;

        a() {
        }

        private void c(Activity activity) {
            Iterator<Map.Entry<Activity, Set<c>>> it2 = this.f45230c.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry next = it2.next();
                if (next.getKey() == activity) {
                    for (c onActivityDestroyed : (Set) next.getValue()) {
                        onActivityDestroyed.onActivityDestroyed(activity);
                    }
                    it2.remove();
                }
            }
        }

        private static void d(Activity activity) {
            InputMethodManager inputMethodManager;
            if (activity != null && (inputMethodManager = (InputMethodManager) q.c().getSystemService("input_method")) != null) {
                String[] strArr = {"mLastSrvView", "mCurRootView", "mServedView", "mNextServedView"};
                for (int i10 = 0; i10 < 4; i10++) {
                    try {
                        Field declaredField = InputMethodManager.class.getDeclaredField(strArr[i10]);
                        if (declaredField != null) {
                            if (!declaredField.isAccessible()) {
                                declaredField.setAccessible(true);
                            }
                            Object obj = declaredField.get(inputMethodManager);
                            if (obj instanceof View) {
                                if (((View) obj).getRootView() == activity.getWindow().getDecorView().getRootView()) {
                                    declaredField.set(inputMethodManager, (Object) null);
                                }
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        private Activity f() {
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object invoke = cls.getMethod("currentActivityThread", new Class[0]).invoke((Object) null, new Object[0]);
                Field declaredField = cls.getDeclaredField("mActivityList");
                declaredField.setAccessible(true);
                Map map = (Map) declaredField.get(invoke);
                if (map == null) {
                    return null;
                }
                for (Object next : map.values()) {
                    Class<?> cls2 = next.getClass();
                    Field declaredField2 = cls2.getDeclaredField("paused");
                    declaredField2.setAccessible(true);
                    if (!declaredField2.getBoolean(next)) {
                        Field declaredField3 = cls2.getDeclaredField("activity");
                        declaredField3.setAccessible(true);
                        return (Activity) declaredField3.get(next);
                    }
                }
                return null;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e10) {
                e10.printStackTrace();
            }
        }

        private void g(boolean z10) {
            d next;
            if (!this.f45229b.isEmpty()) {
                Iterator<d> it2 = this.f45229b.values().iterator();
                while (it2.hasNext() && (next = it2.next()) != null) {
                    if (z10) {
                        next.a();
                    } else {
                        next.b();
                    }
                }
            }
        }

        private void j(Activity activity) {
            if (!q.f45225a.equals(activity.getClass().getName())) {
                if (this.f45228a.contains(activity)) {
                    if (!this.f45228a.getLast().equals(activity)) {
                        this.f45228a.remove(activity);
                    } else {
                        return;
                    }
                }
                this.f45228a.addLast(activity);
            }
        }

        /* access modifiers changed from: package-private */
        public void a(Activity activity, c cVar) {
            Set set;
            if (activity != null && cVar != null) {
                if (!this.f45230c.containsKey(activity)) {
                    set = new HashSet();
                    this.f45230c.put(activity, set);
                } else {
                    set = this.f45230c.get(activity);
                    if (set.contains(cVar)) {
                        return;
                    }
                }
                set.add(cVar);
            }
        }

        /* access modifiers changed from: package-private */
        public void b(Object obj, d dVar) {
            this.f45229b.put(obj, dVar);
        }

        /* access modifiers changed from: package-private */
        public Activity e() {
            Activity last;
            if (!this.f45228a.isEmpty() && (last = this.f45228a.getLast()) != null) {
                return last;
            }
            Activity f10 = f();
            if (f10 != null) {
                j(f10);
            }
            return f10;
        }

        /* access modifiers changed from: package-private */
        public void h(Activity activity) {
            if (activity != null) {
                this.f45230c.remove(activity);
            }
        }

        /* access modifiers changed from: package-private */
        public void i(Object obj) {
            this.f45229b.remove(obj);
        }

        public void onActivityCreated(Activity activity, Bundle bundle) {
            j(activity);
        }

        public void onActivityDestroyed(Activity activity) {
            this.f45228a.remove(activity);
            c(activity);
            d(activity);
        }

        public void onActivityPaused(Activity activity) {
        }

        public void onActivityResumed(Activity activity) {
            j(activity);
            if (this.f45233f) {
                this.f45233f = false;
                g(true);
            }
        }

        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        public void onActivityStarted(Activity activity) {
            if (!this.f45233f) {
                j(activity);
            }
            int i10 = this.f45232e;
            if (i10 < 0) {
                this.f45232e = i10 + 1;
            } else {
                this.f45231d++;
            }
        }

        public void onActivityStopped(Activity activity) {
            if (activity.isChangingConfigurations()) {
                this.f45232e--;
                return;
            }
            int i10 = this.f45231d - 1;
            this.f45231d = i10;
            if (i10 <= 0) {
                this.f45233f = true;
                g(false);
            }
        }
    }

    public static final class b extends FileProvider {
        public boolean onCreate() {
            q.k(getContext());
            return true;
        }
    }

    public interface c {
        void onActivityDestroyed(Activity activity);
    }

    public interface d {
        void a();

        void b();
    }

    private q() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    static a a() {
        return f45226b;
    }

    static LinkedList<Activity> b() {
        return f45226b.f45228a;
    }

    public static Application c() {
        Application application = f45227c;
        if (application != null) {
            return application;
        }
        Application d10 = d();
        j(d10);
        return d10;
    }

    private static Application d() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object invoke = cls.getMethod("getApplication", new Class[0]).invoke(cls.getMethod("currentActivityThread", new Class[0]).invoke((Object) null, new Object[0]), new Object[0]);
            if (invoke != null) {
                return (Application) invoke;
            }
            throw new NullPointerException("u should init first");
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            e10.printStackTrace();
            throw new NullPointerException("u should init first");
        }
    }

    public static String e() {
        return ("android " + Build.VERSION.RELEASE).toLowerCase();
    }

    public static String f() {
        String str;
        String str2 = Build.BRAND;
        if (str2 == null || (str = Build.MODEL) == null) {
            return "";
        }
        return str2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str;
    }

    public static String g(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        String simCountryIso = telephonyManager.getSimCountryIso();
        if (simCountryIso == null || simCountryIso.isEmpty()) {
            simCountryIso = telephonyManager.getNetworkCountryIso();
        }
        if (simCountryIso == null || simCountryIso.isEmpty()) {
            simCountryIso = context.getResources().getConfiguration().locale.getCountry();
        }
        return simCountryIso.toUpperCase(Locale.ROOT);
    }

    static Context h() {
        if (!l()) {
            return c();
        }
        Activity e10 = f45226b.e();
        return e10 == null ? c() : e10;
    }

    public static int i(Context context) {
        return context.getResources().getConfiguration().uiMode & 48;
    }

    public static void j(Application application) {
        if (f45227c == null) {
            if (application == null) {
                application = d();
            }
            f45227c = application;
            f45227c.registerActivityLifecycleCallbacks(f45226b);
        } else if (application != null && application.getClass() != f45227c.getClass()) {
            Application application2 = f45227c;
            a aVar = f45226b;
            application2.unregisterActivityLifecycleCallbacks(aVar);
            aVar.f45228a.clear();
            f45227c = application;
            application.registerActivityLifecycleCallbacks(aVar);
        }
    }

    public static void k(Context context) {
        j(context == null ? d() : (Application) context.getApplicationContext());
    }

    public static boolean l() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) c().getSystemService("activity");
        if (!(activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null || runningAppProcesses.size() == 0)) {
            for (ActivityManager.RunningAppProcessInfo next : runningAppProcesses) {
                if (next.importance == 100) {
                    return next.processName.equals(c().getPackageName());
                }
            }
        }
        return false;
    }

    public static boolean m(Context context) {
        return i(context) == 32;
    }

    public static boolean n() {
        return !Arrays.asList(new String[]{"AF", "DZ", "BH", "CN", "IR", "IQ", "JO", "KW", k.f26953r, "LY", "MA", "OM", "QA", "SA", "SD", "TJ", "AE", "TN", "EG", "SY", "KP", "IN"}).contains(g(c()));
    }
}
