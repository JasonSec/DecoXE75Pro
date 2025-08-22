package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY})
final class j {

    /* renamed from: a  reason: collision with root package name */
    private static final String f8500a = "ActivityRecreator";

    /* renamed from: b  reason: collision with root package name */
    protected static final Class<?> f8501b;

    /* renamed from: c  reason: collision with root package name */
    protected static final Field f8502c = b();

    /* renamed from: d  reason: collision with root package name */
    protected static final Field f8503d = f();

    /* renamed from: e  reason: collision with root package name */
    protected static final Method f8504e;

    /* renamed from: f  reason: collision with root package name */
    protected static final Method f8505f;

    /* renamed from: g  reason: collision with root package name */
    protected static final Method f8506g;

    /* renamed from: h  reason: collision with root package name */
    private static final Handler f8507h = new Handler(Looper.getMainLooper());

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f8508a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Object f8509b;

        a(d dVar, Object obj) {
            this.f8508a = dVar;
            this.f8509b = obj;
        }

        public void run() {
            this.f8508a.f8514a = this.f8509b;
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Application f8510a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f8511b;

        b(Application application, d dVar) {
            this.f8510a = application;
            this.f8511b = dVar;
        }

        public void run() {
            this.f8510a.unregisterActivityLifecycleCallbacks(this.f8511b);
        }
    }

    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f8512a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Object f8513b;

        c(Object obj, Object obj2) {
            this.f8512a = obj;
            this.f8513b = obj2;
        }

        public void run() {
            try {
                Method method = j.f8504e;
                if (method != null) {
                    method.invoke(this.f8512a, new Object[]{this.f8513b, Boolean.FALSE, "AppCompat recreation"});
                    return;
                }
                j.f8505f.invoke(this.f8512a, new Object[]{this.f8513b, Boolean.FALSE});
            } catch (RuntimeException e10) {
                if (e10.getClass() == RuntimeException.class && e10.getMessage() != null && e10.getMessage().startsWith("Unable to stop")) {
                    throw e10;
                }
            } catch (Throwable th2) {
                Log.e(j.f8500a, "Exception while invoking performStopActivity", th2);
            }
        }
    }

    private static final class d implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a  reason: collision with root package name */
        Object f8514a;

        /* renamed from: b  reason: collision with root package name */
        private Activity f8515b;

        /* renamed from: c  reason: collision with root package name */
        private final int f8516c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f8517d = false;

        /* renamed from: e  reason: collision with root package name */
        private boolean f8518e = false;

        /* renamed from: f  reason: collision with root package name */
        private boolean f8519f = false;

        d(@NonNull Activity activity) {
            this.f8515b = activity;
            this.f8516c = activity.hashCode();
        }

        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        public void onActivityDestroyed(Activity activity) {
            if (this.f8515b == activity) {
                this.f8515b = null;
                this.f8518e = true;
            }
        }

        public void onActivityPaused(Activity activity) {
            if (this.f8518e && !this.f8519f && !this.f8517d && j.h(this.f8514a, this.f8516c, activity)) {
                this.f8519f = true;
                this.f8514a = null;
            }
        }

        public void onActivityResumed(Activity activity) {
        }

        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        public void onActivityStarted(Activity activity) {
            if (this.f8515b == activity) {
                this.f8517d = true;
            }
        }

        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> a10 = a();
        f8501b = a10;
        f8504e = d(a10);
        f8505f = c(a10);
        f8506g = e(a10);
    }

    private j() {
    }

    private static Class<?> a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", new Class[]{IBinder.class, Boolean.TYPE});
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", new Class[]{IBinder.class, Boolean.TYPE, String.class});
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method e(Class<?> cls) {
        Class<Configuration> cls2 = Configuration.class;
        Class<List> cls3 = List.class;
        if (g() && cls != null) {
            try {
                Class cls4 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", new Class[]{IBinder.class, cls3, cls3, Integer.TYPE, cls4, cls2, cls2, cls4, cls4});
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 == 26 || i10 == 27;
    }

    protected static boolean h(Object obj, int i10, Activity activity) {
        try {
            Object obj2 = f8503d.get(activity);
            if (obj2 == obj) {
                if (activity.hashCode() == i10) {
                    f8507h.postAtFrontOfQueue(new c(f8502c.get(activity), obj2));
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            Log.e(f8500a, "Exception while fetching field values", th2);
            return false;
        }
    }

    static boolean i(@NonNull Activity activity) {
        Object obj;
        Application application;
        d dVar;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        } else if (g() && f8506g == null) {
            return false;
        } else {
            if (f8505f == null && f8504e == null) {
                return false;
            }
            try {
                Object obj2 = f8503d.get(activity);
                if (obj2 == null || (obj = f8502c.get(activity)) == null) {
                    return false;
                }
                application = activity.getApplication();
                dVar = new d(activity);
                application.registerActivityLifecycleCallbacks(dVar);
                Handler handler = f8507h;
                handler.post(new a(dVar, obj2));
                if (g()) {
                    Method method = f8506g;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, new Object[]{obj2, null, null, 0, bool, null, null, bool, bool});
                } else {
                    activity.recreate();
                }
                handler.post(new b(application, dVar));
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
    }
}
