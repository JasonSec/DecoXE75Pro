package com.tplink.libtpanalytics.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Stack;

public class a {

    /* renamed from: e  reason: collision with root package name */
    private static a f55254e;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public b f55255a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public c f55256b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public Stack<Activity> f55257c = new Stack<>();

    /* renamed from: d  reason: collision with root package name */
    private Application.ActivityLifecycleCallbacks f55258d = new C0441a();

    /* renamed from: com.tplink.libtpanalytics.utils.a$a  reason: collision with other inner class name */
    class C0441a implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a  reason: collision with root package name */
        private int f55259a = 0;

        C0441a() {
        }

        public void onActivityCreated(Activity activity, Bundle bundle) {
            e.w().A(activity);
            a.this.f55257c.push(activity);
            String simpleName = a.this.f55257c.size() > 1 ? ((Activity) a.this.f55257c.get(a.this.f55257c.size() - 2)).getClass().getSimpleName() : "";
            if (a.this.f55256b != null) {
                a.this.f55256b.a(simpleName);
            }
        }

        public void onActivityDestroyed(Activity activity) {
            e.w().C(activity);
            if (a.this.f55257c.isEmpty()) {
                return;
            }
            if (a.this.f55257c.indexOf(activity) == a.this.f55257c.size() - 1) {
                String simpleName = ((Activity) a.this.f55257c.peek()).getClass().getSimpleName();
                a.this.f55257c.remove(activity);
                if (a.this.f55256b != null) {
                    a.this.f55256b.a(simpleName);
                    return;
                }
                return;
            }
            a.this.f55257c.remove(activity);
        }

        public void onActivityPaused(Activity activity) {
        }

        public void onActivityResumed(Activity activity) {
        }

        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        public void onActivityStarted(Activity activity) {
            int i10 = this.f55259a + 1;
            this.f55259a = i10;
            if (i10 == 1 && a.this.f55255a != null) {
                a.this.f55255a.b();
            }
        }

        public void onActivityStopped(Activity activity) {
            int i10 = this.f55259a - 1;
            this.f55259a = i10;
            if (i10 == 0 && a.this.f55255a != null) {
                a.this.f55255a.a();
            }
        }
    }

    public interface b {
        void a();

        void b();
    }

    public interface c {
        void a(String str);
    }

    private a() {
    }

    public static a g() {
        if (f55254e == null) {
            synchronized (a.class) {
                if (f55254e == null) {
                    f55254e = new a();
                }
            }
        }
        return f55254e;
    }

    public void d() {
        this.f55255a = null;
        this.f55256b = null;
    }

    public void e(b bVar, c cVar) {
        this.f55255a = bVar;
        this.f55256b = cVar;
    }

    public Stack<Activity> f() {
        return this.f55257c;
    }

    public String h() {
        return this.f55257c.size() != 0 ? this.f55257c.peek().getClass().getSimpleName() : "";
    }

    public void i(Application application) {
        application.registerActivityLifecycleCallbacks(this.f55258d);
    }

    public void j(Application application) {
        this.f55255a = null;
        this.f55256b = null;
        application.unregisterActivityLifecycleCallbacks(this.f55258d);
    }
}
