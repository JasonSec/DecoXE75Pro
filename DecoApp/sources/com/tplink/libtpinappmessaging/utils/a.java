package com.tplink.libtpinappmessaging.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.Stack;

public class a {

    /* renamed from: c  reason: collision with root package name */
    private static a f55633c;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Stack<Activity> f55634a = new Stack<>();

    /* renamed from: b  reason: collision with root package name */
    private Application.ActivityLifecycleCallbacks f55635b = new C0446a();

    /* renamed from: com.tplink.libtpinappmessaging.utils.a$a  reason: collision with other inner class name */
    class C0446a implements Application.ActivityLifecycleCallbacks {
        C0446a() {
        }

        public void onActivityCreated(Activity activity, Bundle bundle) {
            a.this.f55634a.push(activity);
        }

        public void onActivityDestroyed(Activity activity) {
            a.this.f55634a.remove(activity);
        }

        public void onActivityPaused(Activity activity) {
        }

        public void onActivityResumed(Activity activity) {
        }

        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        public void onActivityStarted(Activity activity) {
        }

        public void onActivityStopped(Activity activity) {
        }
    }

    private a() {
    }

    public static a b() {
        if (f55633c == null) {
            synchronized (a.class) {
                if (f55633c == null) {
                    f55633c = new a();
                }
            }
        }
        return f55633c;
    }

    public WeakReference<Activity> c() {
        return this.f55634a.size() != 0 ? new WeakReference<>(this.f55634a.peek()) : new WeakReference<>((Object) null);
    }

    public void d(Application application) {
        if (application != null) {
            application.registerActivityLifecycleCallbacks(this.f55635b);
        }
    }

    public void e(Application application) {
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this.f55635b);
        }
    }
}
