package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.AnyThread;
import androidx.annotation.CallSuper;
import androidx.annotation.DoNotInline;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.app.a;
import androidx.appcompat.app.n;
import androidx.appcompat.view.b;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.o1;
import androidx.collection.c;
import androidx.core.os.BuildCompat;
import androidx.core.os.m;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Objects;
import ob.a;

public abstract class AppCompatDelegate {

    /* renamed from: a  reason: collision with root package name */
    static final boolean f270a = false;

    /* renamed from: b  reason: collision with root package name */
    static final String f271b = "AppCompatDelegate";

    /* renamed from: c  reason: collision with root package name */
    static n.a f272c = new n.a(new n.b());

    /* renamed from: d  reason: collision with root package name */
    public static final int f273d = -1;
    @Deprecated

    /* renamed from: e  reason: collision with root package name */
    public static final int f274e = 0;
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    public static final int f275f = 0;

    /* renamed from: g  reason: collision with root package name */
    public static final int f276g = 1;

    /* renamed from: h  reason: collision with root package name */
    public static final int f277h = 2;

    /* renamed from: i  reason: collision with root package name */
    public static final int f278i = 3;

    /* renamed from: j  reason: collision with root package name */
    public static final int f279j = -100;

    /* renamed from: k  reason: collision with root package name */
    private static int f280k = -100;

    /* renamed from: l  reason: collision with root package name */
    private static m f281l = null;

    /* renamed from: m  reason: collision with root package name */
    private static m f282m = null;

    /* renamed from: n  reason: collision with root package name */
    private static Boolean f283n = null;

    /* renamed from: o  reason: collision with root package name */
    private static boolean f284o = false;

    /* renamed from: p  reason: collision with root package name */
    private static final c<WeakReference<AppCompatDelegate>> f285p = new c<>();

    /* renamed from: q  reason: collision with root package name */
    private static final Object f286q = new Object();

    /* renamed from: r  reason: collision with root package name */
    private static final Object f287r = new Object();

    /* renamed from: s  reason: collision with root package name */
    public static final int f288s = 108;

    /* renamed from: t  reason: collision with root package name */
    public static final int f289t = 109;

    /* renamed from: u  reason: collision with root package name */
    public static final int f290u = 10;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface NightMode {
    }

    @RequiresApi(24)
    static class a {
        private a() {
        }

        @DoNotInline
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    @RequiresApi(33)
    static class b {
        private b() {
        }

        @DoNotInline
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        @DoNotInline
        static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    AppCompatDelegate() {
    }

    @Nullable
    static m A() {
        return f281l;
    }

    @Nullable
    static m B() {
        return f282m;
    }

    static boolean G(Context context) {
        if (f283n == null) {
            try {
                Bundle bundle = AppLocalesMetadataHolderService.a(context).metaData;
                if (bundle != null) {
                    f283n = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d(f271b, "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f283n = Boolean.FALSE;
            }
        }
        return f283n.booleanValue();
    }

    public static boolean H() {
        return o1.b();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void K(Context context) {
        n.c(context);
        f284o = true;
    }

    static void T(@NonNull AppCompatDelegate appCompatDelegate) {
        synchronized (f286q) {
            U(appCompatDelegate);
        }
    }

    private static void U(@NonNull AppCompatDelegate appCompatDelegate) {
        synchronized (f286q) {
            Iterator<WeakReference<AppCompatDelegate>> it2 = f285p.iterator();
            while (it2.hasNext()) {
                AppCompatDelegate appCompatDelegate2 = (AppCompatDelegate) it2.next().get();
                if (appCompatDelegate2 == appCompatDelegate || appCompatDelegate2 == null) {
                    it2.remove();
                }
            }
        }
    }

    @VisibleForTesting
    static void W() {
        f281l = null;
        f282m = null;
    }

    @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
    public static void X(@NonNull m mVar) {
        Objects.requireNonNull(mVar);
        if (BuildCompat.k()) {
            Object y10 = y();
            if (y10 != null) {
                b.b(y10, a.a(mVar.m()));
            }
        } else if (!mVar.equals(f281l)) {
            synchronized (f286q) {
                f281l = mVar;
                j();
            }
        }
    }

    public static void Y(boolean z10) {
        o1.c(z10);
    }

    public static void c0(int i10) {
        if (i10 != -1 && i10 != 0 && i10 != 1 && i10 != 2 && i10 != 3) {
            Log.d(f271b, "setDefaultNightMode() called with an unknown mode");
        } else if (f280k != i10) {
            f280k = i10;
            i();
        }
    }

    static void e(@NonNull AppCompatDelegate appCompatDelegate) {
        synchronized (f286q) {
            U(appCompatDelegate);
            f285p.add(new WeakReference(appCompatDelegate));
        }
    }

    @VisibleForTesting
    static void e0(boolean z10) {
        f283n = Boolean.valueOf(z10);
    }

    private static void i() {
        synchronized (f286q) {
            Iterator<WeakReference<AppCompatDelegate>> it2 = f285p.iterator();
            while (it2.hasNext()) {
                AppCompatDelegate appCompatDelegate = (AppCompatDelegate) it2.next().get();
                if (appCompatDelegate != null) {
                    appCompatDelegate.h();
                }
            }
        }
    }

    private static void j() {
        Iterator<WeakReference<AppCompatDelegate>> it2 = f285p.iterator();
        while (it2.hasNext()) {
            AppCompatDelegate appCompatDelegate = (AppCompatDelegate) it2.next().get();
            if (appCompatDelegate != null) {
                appCompatDelegate.g();
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    @androidx.annotation.OptIn(markerClass = {androidx.core.os.BuildCompat.PrereleaseSdkCheck.class})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void l0(android.content.Context r3) {
        /*
            boolean r0 = G(r3)
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            boolean r0 = androidx.core.os.BuildCompat.k()
            if (r0 == 0) goto L_0x001c
            boolean r0 = f284o
            if (r0 != 0) goto L_0x0054
            androidx.appcompat.app.n$a r0 = f272c
            androidx.appcompat.app.f r1 = new androidx.appcompat.app.f
            r1.<init>(r3)
            r0.execute(r1)
            goto L_0x0054
        L_0x001c:
            java.lang.Object r0 = f287r
            monitor-enter(r0)
            androidx.core.os.m r1 = f281l     // Catch:{ all -> 0x0055 }
            if (r1 != 0) goto L_0x0040
            androidx.core.os.m r1 = f282m     // Catch:{ all -> 0x0055 }
            if (r1 != 0) goto L_0x0031
            java.lang.String r3 = androidx.appcompat.app.n.b(r3)     // Catch:{ all -> 0x0055 }
            androidx.core.os.m r3 = androidx.core.os.m.c(r3)     // Catch:{ all -> 0x0055 }
            f282m = r3     // Catch:{ all -> 0x0055 }
        L_0x0031:
            androidx.core.os.m r3 = f282m     // Catch:{ all -> 0x0055 }
            boolean r3 = r3.j()     // Catch:{ all -> 0x0055 }
            if (r3 == 0) goto L_0x003b
            monitor-exit(r0)     // Catch:{ all -> 0x0055 }
            return
        L_0x003b:
            androidx.core.os.m r3 = f282m     // Catch:{ all -> 0x0055 }
            f281l = r3     // Catch:{ all -> 0x0055 }
            goto L_0x0053
        L_0x0040:
            androidx.core.os.m r2 = f282m     // Catch:{ all -> 0x0055 }
            boolean r1 = r1.equals(r2)     // Catch:{ all -> 0x0055 }
            if (r1 != 0) goto L_0x0053
            androidx.core.os.m r1 = f281l     // Catch:{ all -> 0x0055 }
            f282m = r1     // Catch:{ all -> 0x0055 }
            java.lang.String r1 = r1.m()     // Catch:{ all -> 0x0055 }
            androidx.appcompat.app.n.a(r3, r1)     // Catch:{ all -> 0x0055 }
        L_0x0053:
            monitor-exit(r0)     // Catch:{ all -> 0x0055 }
        L_0x0054:
            return
        L_0x0055:
            r3 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0055 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegate.l0(android.content.Context):void");
    }

    @NonNull
    public static AppCompatDelegate n(@NonNull Activity activity, @Nullable d dVar) {
        return new AppCompatDelegateImpl(activity, dVar);
    }

    @NonNull
    public static AppCompatDelegate o(@NonNull Dialog dialog, @Nullable d dVar) {
        return new AppCompatDelegateImpl(dialog, dVar);
    }

    @NonNull
    public static AppCompatDelegate p(@NonNull Context context, @NonNull Activity activity, @Nullable d dVar) {
        return new AppCompatDelegateImpl(context, activity, dVar);
    }

    @NonNull
    public static AppCompatDelegate q(@NonNull Context context, @NonNull Window window, @Nullable d dVar) {
        return new AppCompatDelegateImpl(context, window, dVar);
    }

    @NonNull
    @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
    @AnyThread
    public static m t() {
        if (BuildCompat.k()) {
            Object y10 = y();
            if (y10 != null) {
                return m.o(b.a(y10));
            }
        } else {
            m mVar = f281l;
            if (mVar != null) {
                return mVar;
            }
        }
        return m.g();
    }

    public static int v() {
        return f280k;
    }

    @RequiresApi(33)
    static Object y() {
        Context u10;
        Iterator<WeakReference<AppCompatDelegate>> it2 = f285p.iterator();
        while (it2.hasNext()) {
            AppCompatDelegate appCompatDelegate = (AppCompatDelegate) it2.next().get();
            if (appCompatDelegate != null && (u10 = appCompatDelegate.u()) != null) {
                return u10.getSystemService(a.e.f49632f);
            }
        }
        return null;
    }

    @Nullable
    public abstract ActionBar C();

    public abstract boolean D(int i10);

    public abstract void E();

    public abstract void F();

    public abstract boolean I();

    public abstract void L(Configuration configuration);

    public abstract void M(Bundle bundle);

    public abstract void N();

    public abstract void O(Bundle bundle);

    public abstract void P();

    public abstract void Q(Bundle bundle);

    public abstract void R();

    public abstract void S();

    public abstract boolean V(int i10);

    public abstract void Z(@LayoutRes int i10);

    public abstract void a0(View view);

    public abstract void b0(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void d0(boolean z10);

    public abstract void f(View view, ViewGroup.LayoutParams layoutParams);

    @RequiresApi(17)
    public abstract void f0(int i10);

    /* access modifiers changed from: package-private */
    public boolean g() {
        return false;
    }

    @RequiresApi(33)
    @CallSuper
    public void g0(@Nullable OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public abstract boolean h();

    public abstract void h0(@Nullable Toolbar toolbar);

    public void i0(@StyleRes int i10) {
    }

    public abstract void j0(@Nullable CharSequence charSequence);

    /* access modifiers changed from: package-private */
    public void k(Context context) {
        f272c.execute(new e(context));
    }

    @Nullable
    public abstract androidx.appcompat.view.b k0(@NonNull b.a aVar);

    @Deprecated
    public void l(Context context) {
    }

    @CallSuper
    @NonNull
    public Context m(@NonNull Context context) {
        l(context);
        return context;
    }

    public abstract View r(@Nullable View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet);

    @Nullable
    public abstract <T extends View> T s(@IdRes int i10);

    @Nullable
    public Context u() {
        return null;
    }

    @Nullable
    public abstract a.b w();

    public int x() {
        return -100;
    }

    public abstract MenuInflater z();
}
