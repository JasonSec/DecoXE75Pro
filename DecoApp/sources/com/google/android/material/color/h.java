package com.google.android.material.color;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.core.os.BuildCompat;
import com.google.android.material.color.i;
import com.google.android.material.color.utilities.b0;
import com.google.android.material.color.utilities.k6;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import v2.a;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private static final int[] f23361a = {a.c.dynamicColorThemeOverlay};

    /* renamed from: b  reason: collision with root package name */
    private static final c f23362b;
    @SuppressLint({"PrivateApi"})

    /* renamed from: c  reason: collision with root package name */
    private static final c f23363c;

    /* renamed from: d  reason: collision with root package name */
    private static final Map<String, c> f23364d;

    /* renamed from: e  reason: collision with root package name */
    private static final Map<String, c> f23365e;

    /* renamed from: f  reason: collision with root package name */
    private static final int f23366f = 0;

    class a implements c {
        a() {
        }

        public boolean isSupported() {
            return true;
        }
    }

    class b implements c {

        /* renamed from: a  reason: collision with root package name */
        private Long f23367a;

        b() {
        }

        public boolean isSupported() {
            if (this.f23367a == null) {
                try {
                    Method declaredMethod = Build.class.getDeclaredMethod("getLong", new Class[]{String.class});
                    declaredMethod.setAccessible(true);
                    this.f23367a = Long.valueOf(((Long) declaredMethod.invoke((Object) null, new Object[]{"ro.build.version.oneui"})).longValue());
                } catch (Exception unused) {
                    this.f23367a = -1L;
                }
            }
            return this.f23367a.longValue() >= 40100;
        }
    }

    private interface c {
        boolean isSupported();
    }

    private static class d implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a  reason: collision with root package name */
        private final i f23368a;

        d(@NonNull i iVar) {
            this.f23368a = iVar;
        }

        public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        }

        public void onActivityDestroyed(@NonNull Activity activity) {
        }

        public void onActivityPaused(@NonNull Activity activity) {
        }

        public void onActivityPreCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
            h.j(activity, this.f23368a);
        }

        public void onActivityResumed(@NonNull Activity activity) {
        }

        public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        }

        public void onActivityStarted(@NonNull Activity activity) {
        }

        public void onActivityStopped(@NonNull Activity activity) {
        }
    }

    public interface e {
        void a(@NonNull Activity activity);
    }

    public interface f {
        boolean a(@NonNull Activity activity, @StyleRes int i10);
    }

    static {
        a aVar = new a();
        f23362b = aVar;
        b bVar = new b();
        f23363c = bVar;
        HashMap hashMap = new HashMap();
        hashMap.put("fcnt", aVar);
        hashMap.put("google", aVar);
        hashMap.put("hmd global", aVar);
        hashMap.put("infinix", aVar);
        hashMap.put("infinix mobility limited", aVar);
        hashMap.put("itel", aVar);
        hashMap.put("kyocera", aVar);
        hashMap.put("lenovo", aVar);
        hashMap.put("lge", aVar);
        hashMap.put("motorola", aVar);
        hashMap.put("nothing", aVar);
        hashMap.put("oneplus", aVar);
        hashMap.put("oppo", aVar);
        hashMap.put("realme", aVar);
        hashMap.put("robolectric", aVar);
        hashMap.put("samsung", bVar);
        hashMap.put("sharp", aVar);
        hashMap.put("sony", aVar);
        hashMap.put("tcl", aVar);
        hashMap.put("tecno", aVar);
        hashMap.put("tecno mobile limited", aVar);
        hashMap.put("vivo", aVar);
        hashMap.put("wingtech", aVar);
        hashMap.put("xiaomi", aVar);
        f23364d = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("asus", aVar);
        hashMap2.put("jio", aVar);
        f23365e = Collections.unmodifiableMap(hashMap2);
    }

    private h() {
    }

    @Deprecated
    public static void a(@NonNull Activity activity) {
        i(activity);
    }

    @Deprecated
    public static void b(@NonNull Activity activity, @StyleRes int i10) {
        j(activity, new i.c().i(i10).e());
    }

    @Deprecated
    public static void c(@NonNull Activity activity, @NonNull f fVar) {
        j(activity, new i.c().h(fVar).e());
    }

    public static void d(@NonNull Application application) {
        h(application, new i.c().e());
    }

    @Deprecated
    public static void e(@NonNull Application application, @StyleRes int i10) {
        h(application, new i.c().i(i10).e());
    }

    @Deprecated
    public static void f(@NonNull Application application, @StyleRes int i10, @NonNull f fVar) {
        h(application, new i.c().i(i10).h(fVar).e());
    }

    @Deprecated
    public static void g(@NonNull Application application, @NonNull f fVar) {
        h(application, new i.c().h(fVar).e());
    }

    public static void h(@NonNull Application application, @NonNull i iVar) {
        application.registerActivityLifecycleCallbacks(new d(iVar));
    }

    public static void i(@NonNull Activity activity) {
        j(activity, new i.c().e());
    }

    public static void j(@NonNull Activity activity, @NonNull i iVar) {
        if (l()) {
            int k10 = iVar.d() == null ? iVar.g() == 0 ? k(activity) : iVar.g() : 0;
            if (iVar.f().a(activity, k10)) {
                if (iVar.d() != null) {
                    k6 k6Var = new k6(b0.b(iVar.d().intValue()), !com.google.android.material.resources.b.b(activity, a.c.isLightTheme, true), 0.0d);
                    e a10 = e.a();
                    if (a10 == null || !a10.c(activity, m.a(k6Var))) {
                        return;
                    }
                } else {
                    r.a(activity, k10);
                }
                iVar.e().a(activity);
            }
        }
    }

    private static int k(@NonNull Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f23361a);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    @SuppressLint({"DefaultLocale"})
    @ChecksSdkIntAtLeast(api = 31)
    public static boolean l() {
        if (Build.VERSION.SDK_INT < 31) {
            return false;
        }
        if (BuildCompat.k()) {
            return true;
        }
        c cVar = f23364d.get(Build.MANUFACTURER.toLowerCase());
        if (cVar == null) {
            cVar = f23365e.get(Build.BRAND.toLowerCase());
        }
        return cVar != null && cVar.isSupported();
    }

    @NonNull
    public static Context m(@NonNull Context context) {
        return n(context, 0);
    }

    @NonNull
    public static Context n(@NonNull Context context, @StyleRes int i10) {
        if (!l()) {
            return context;
        }
        if (i10 == 0) {
            i10 = k(context);
        }
        return i10 == 0 ? context : new ContextThemeWrapper(context, i10);
    }
}
