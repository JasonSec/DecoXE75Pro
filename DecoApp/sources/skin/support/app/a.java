package skin.support.app;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.appcompat.app.s;
import androidx.collection.c;
import androidx.core.view.ViewCompat;
import androidx.core.view.t3;
import androidx.core.view.u5;
import eq.b;
import hq.d;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Set;
import java.util.WeakHashMap;
import skin.support.annotation.NonSkinnable;
import skin.support.annotation.Skinnable;
import skin.support.content.res.e;
import skin.support.content.res.i;
import skin.support.content.res.k;
import skin.support.widget.h;

public class a extends eq.a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: g  reason: collision with root package name */
    private static final String f103903g = "SkinActivityLifecycle";

    /* renamed from: h  reason: collision with root package name */
    private static volatile a f103904h;

    /* renamed from: b  reason: collision with root package name */
    private WeakHashMap<Context, C0742a> f103905b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public WeakReference<Activity> f103906c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f103907d = true;

    /* renamed from: e  reason: collision with root package name */
    private boolean f103908e = true;

    /* renamed from: f  reason: collision with root package name */
    private final Set<String> f103909f = new c();

    /* renamed from: skin.support.app.a$a  reason: collision with other inner class name */
    private class C0742a implements b {

        /* renamed from: a  reason: collision with root package name */
        private final Context f103910a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f103911b = false;

        C0742a(Context context) {
            this.f103910a = context;
        }

        public void a(eq.a aVar, Object obj) {
            if (a.this.f103906c == null || this.f103910a == a.this.f103906c.get() || !(this.f103910a instanceof Activity)) {
                b();
            } else {
                this.f103911b = true;
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            d.c(a.f103903g, "Context: " + this.f103910a + " updateSkinForce");
            Context context = this.f103910a;
            if (context != null) {
                if ((context instanceof Activity) && a.this.p(context)) {
                    a.this.w((Activity) this.f103910a);
                    a.this.u((Activity) this.f103910a);
                    ((Activity) this.f103910a).invalidateOptionsMenu();
                }
                a.this.m(this.f103910a).D1();
                Context context2 = this.f103910a;
                if (context2 instanceof h) {
                    ((h) context2).applySkin();
                }
                this.f103911b = false;
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
            if (this.f103911b) {
                b();
            }
        }
    }

    private a(Application application) {
        application.registerActivityLifecycleCallbacks(this);
        o(application);
        a(l(application));
    }

    private C0742a l(Context context) {
        if (this.f103905b == null) {
            this.f103905b = new WeakHashMap<>();
        }
        C0742a aVar = this.f103905b.get(context);
        if (aVar != null) {
            return aVar;
        }
        C0742a aVar2 = new C0742a(context);
        this.f103905b.put(context, aVar2);
        return aVar2;
    }

    /* access modifiers changed from: private */
    public s m(Context context) {
        return context instanceof Activity ? s.G1((Activity) context, (androidx.appcompat.app.d) null) : s.H1(context, (Window) null, (androidx.appcompat.app.d) null);
    }

    public static a n(Application application) {
        if (f103904h == null) {
            synchronized (a.class) {
                if (f103904h == null) {
                    f103904h = new a(application);
                }
            }
        }
        return f103904h;
    }

    private void o(Context context) {
        m(context).E();
    }

    /* access modifiers changed from: private */
    public void u(Activity activity) {
        v(activity);
        TypedArray obtainStyledAttributes = activity.obtainStyledAttributes(new int[]{16844000, 16843759});
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        if (resourceId > 0) {
            boolean d10 = e.d(activity, resourceId);
            u5 B0 = ViewCompat.B0(activity.getWindow().getDecorView());
            if (B0 != null) {
                B0.i(d10);
            }
        }
        if (resourceId2 > 0) {
            boolean d11 = e.d(activity, resourceId2);
            Window window = activity.getWindow();
            if (d11) {
                window.clearFlags(67108864);
                t3.c(window, false);
                window.addFlags(Integer.MIN_VALUE);
                window.setStatusBarColor(0);
                return;
            }
            t3.c(window, true);
        }
    }

    private void v(Activity activity) {
        TypedArray obtainStyledAttributes = activity.obtainStyledAttributes(new int[]{16843857});
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        if (resourceId > 0) {
            activity.getWindow().setStatusBarColor(e.e(activity, resourceId));
        }
    }

    /* access modifiers changed from: private */
    public void w(Activity activity) {
        Drawable a10;
        if (r()) {
            int k10 = i.k(activity);
            if (skin.support.widget.d.b(k10) != 0 && (a10 = k.a(activity, k10)) != null) {
                activity.getWindow().setBackgroundDrawable(a10);
            }
        }
    }

    public void k(Collection<String> collection) {
        this.f103909f.addAll(collection);
    }

    public void onActivityCreated(@NonNull Activity activity, Bundle bundle) {
        if (p(activity)) {
            o(activity);
            w(activity);
            u(activity);
            if (activity instanceof h) {
                ((h) activity).applySkin();
            }
        }
    }

    public void onActivityDestroyed(@NonNull Activity activity) {
        if (p(activity)) {
            c(l(activity));
            this.f103905b.remove(activity);
        }
    }

    public void onActivityPaused(@NonNull Activity activity) {
    }

    public void onActivityPostDestroyed(@NonNull Activity activity) {
        super.onActivityPostDestroyed(activity);
        if (p(activity)) {
            s.I1(activity);
        }
    }

    public void onActivityResumed(@NonNull Activity activity) {
        this.f103906c = new WeakReference<>(activity);
        if (p(activity)) {
            C0742a l10 = l(activity);
            a(l10);
            l10.c();
        }
    }

    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }

    public void onActivityStarted(@NonNull Activity activity) {
    }

    public void onActivityStopped(@NonNull Activity activity) {
    }

    public boolean p(Context context) {
        if (context.getClass().getAnnotation(NonSkinnable.class) != null) {
            return false;
        }
        String name = context.getClass().getName();
        for (String startsWith : this.f103909f) {
            if (name.startsWith(startsWith)) {
                return false;
            }
        }
        return q() || context.getClass().getAnnotation(Skinnable.class) != null || (context instanceof h);
    }

    public boolean q() {
        return this.f103907d;
    }

    public boolean r() {
        return this.f103908e;
    }

    public void s(boolean z10) {
        this.f103907d = z10;
    }

    public void t(boolean z10) {
        this.f103908e = z10;
    }
}
