package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.k0;

public class i0 implements x {
    @VisibleForTesting

    /* renamed from: i  reason: collision with root package name */
    static final long f11988i = 700;

    /* renamed from: j  reason: collision with root package name */
    private static final i0 f11989j = new i0();

    /* renamed from: a  reason: collision with root package name */
    private int f11990a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f11991b = 0;

    /* renamed from: c  reason: collision with root package name */
    private boolean f11992c = true;

    /* renamed from: d  reason: collision with root package name */
    private boolean f11993d = true;

    /* renamed from: e  reason: collision with root package name */
    private Handler f11994e;

    /* renamed from: f  reason: collision with root package name */
    private final z f11995f = new z(this);

    /* renamed from: g  reason: collision with root package name */
    private Runnable f11996g = new a();

    /* renamed from: h  reason: collision with root package name */
    k0.a f11997h = new b();

    class a implements Runnable {
        a() {
        }

        public void run() {
            i0.this.f();
            i0.this.g();
        }
    }

    class b implements k0.a {
        b() {
        }

        public void a() {
        }

        public void onResume() {
            i0.this.b();
        }

        public void onStart() {
            i0.this.c();
        }
    }

    class c extends l {

        class a extends l {
            a() {
            }

            public void onActivityPostResumed(@NonNull Activity activity) {
                i0.this.b();
            }

            public void onActivityPostStarted(@NonNull Activity activity) {
                i0.this.c();
            }
        }

        c() {
        }

        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (Build.VERSION.SDK_INT < 29) {
                k0.f(activity).h(i0.this.f11997h);
            }
        }

        public void onActivityPaused(Activity activity) {
            i0.this.a();
        }

        @RequiresApi(29)
        public void onActivityPreCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
            activity.registerActivityLifecycleCallbacks(new a());
        }

        public void onActivityStopped(Activity activity) {
            i0.this.d();
        }
    }

    private i0() {
    }

    @NonNull
    public static x h() {
        return f11989j;
    }

    static void i(Context context) {
        f11989j.e(context);
    }

    /* access modifiers changed from: package-private */
    public void a() {
        int i10 = this.f11991b - 1;
        this.f11991b = i10;
        if (i10 == 0) {
            this.f11994e.postDelayed(this.f11996g, f11988i);
        }
    }

    /* access modifiers changed from: package-private */
    public void b() {
        int i10 = this.f11991b + 1;
        this.f11991b = i10;
        if (i10 != 1) {
            return;
        }
        if (this.f11992c) {
            this.f11995f.j(Lifecycle.Event.ON_RESUME);
            this.f11992c = false;
            return;
        }
        this.f11994e.removeCallbacks(this.f11996g);
    }

    /* access modifiers changed from: package-private */
    public void c() {
        int i10 = this.f11990a + 1;
        this.f11990a = i10;
        if (i10 == 1 && this.f11993d) {
            this.f11995f.j(Lifecycle.Event.ON_START);
            this.f11993d = false;
        }
    }

    /* access modifiers changed from: package-private */
    public void d() {
        this.f11990a--;
        g();
    }

    /* access modifiers changed from: package-private */
    public void e(Context context) {
        this.f11994e = new Handler();
        this.f11995f.j(Lifecycle.Event.ON_CREATE);
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new c());
    }

    /* access modifiers changed from: package-private */
    public void f() {
        if (this.f11991b == 0) {
            this.f11992c = true;
            this.f11995f.j(Lifecycle.Event.ON_PAUSE);
        }
    }

    /* access modifiers changed from: package-private */
    public void g() {
        if (this.f11990a == 0 && this.f11992c) {
            this.f11995f.j(Lifecycle.Event.ON_STOP);
            this.f11993d = true;
        }
    }

    @NonNull
    public Lifecycle getLifecycle() {
        return this.f11995f;
    }
}
