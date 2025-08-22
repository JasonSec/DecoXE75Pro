package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.support.customtabs.a;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.browser.customtabs.f;
import java.util.ArrayList;
import java.util.List;

public class c {

    /* renamed from: d  reason: collision with root package name */
    private static final String f2647d = "CustomTabsClient";

    /* renamed from: a  reason: collision with root package name */
    private final android.support.customtabs.b f2648a;

    /* renamed from: b  reason: collision with root package name */
    private final ComponentName f2649b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f2650c;

    class a extends e {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f2651b;

        a(Context context) {
            this.f2651b = context;
        }

        public final void b(@NonNull ComponentName componentName, @NonNull c cVar) {
            cVar.n(0);
            this.f2651b.unbindService(this);
        }

        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    class b extends a.b {

        /* renamed from: h  reason: collision with root package name */
        private Handler f2652h = new Handler(Looper.getMainLooper());

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ b f2653i;

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f2655a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Bundle f2656b;

            a(int i10, Bundle bundle) {
                this.f2655a = i10;
                this.f2656b = bundle;
            }

            public void run() {
                b.this.f2653i.e(this.f2655a, this.f2656b);
            }
        }

        /* renamed from: androidx.browser.customtabs.c$b$b  reason: collision with other inner class name */
        class C0027b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f2658a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Bundle f2659b;

            C0027b(String str, Bundle bundle) {
                this.f2658a = str;
                this.f2659b = bundle;
            }

            public void run() {
                b.this.f2653i.a(this.f2658a, this.f2659b);
            }
        }

        /* renamed from: androidx.browser.customtabs.c$b$c  reason: collision with other inner class name */
        class C0028c implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Bundle f2661a;

            C0028c(Bundle bundle) {
                this.f2661a = bundle;
            }

            public void run() {
                b.this.f2653i.d(this.f2661a);
            }
        }

        class d implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f2663a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Bundle f2664b;

            d(String str, Bundle bundle) {
                this.f2663a = str;
                this.f2664b = bundle;
            }

            public void run() {
                b.this.f2653i.f(this.f2663a, this.f2664b);
            }
        }

        class e implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f2666a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Uri f2667b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ boolean f2668c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ Bundle f2669d;

            e(int i10, Uri uri, boolean z10, Bundle bundle) {
                this.f2666a = i10;
                this.f2667b = uri;
                this.f2668c = z10;
                this.f2669d = bundle;
            }

            public void run() {
                b.this.f2653i.g(this.f2666a, this.f2667b, this.f2668c, this.f2669d);
            }
        }

        class f implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f2671a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f2672b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Bundle f2673c;

            f(int i10, int i11, Bundle bundle) {
                this.f2671a = i10;
                this.f2672b = i11;
                this.f2673c = bundle;
            }

            public void run() {
                b.this.f2653i.c(this.f2671a, this.f2672b, this.f2673c);
            }
        }

        b(b bVar) {
            this.f2653i = bVar;
        }

        public void a0(int i10, int i11, @Nullable Bundle bundle) throws RemoteException {
            if (this.f2653i != null) {
                this.f2652h.post(new f(i10, i11, bundle));
            }
        }

        public void b(String str, Bundle bundle) throws RemoteException {
            if (this.f2653i != null) {
                this.f2652h.post(new d(str, bundle));
            }
        }

        public void g0(int i10, Bundle bundle) {
            if (this.f2653i != null) {
                this.f2652h.post(new a(i10, bundle));
            }
        }

        public void k0(Bundle bundle) throws RemoteException {
            if (this.f2653i != null) {
                this.f2652h.post(new C0028c(bundle));
            }
        }

        public Bundle m(@NonNull String str, @Nullable Bundle bundle) throws RemoteException {
            b bVar = this.f2653i;
            if (bVar == null) {
                return null;
            }
            return bVar.b(str, bundle);
        }

        public void m0(int i10, Uri uri, boolean z10, @Nullable Bundle bundle) throws RemoteException {
            if (this.f2653i != null) {
                this.f2652h.post(new e(i10, uri, z10, bundle));
            }
        }

        public void w(String str, Bundle bundle) throws RemoteException {
            if (this.f2653i != null) {
                this.f2652h.post(new C0027b(str, bundle));
            }
        }
    }

    c(android.support.customtabs.b bVar, ComponentName componentName, Context context) {
        this.f2648a = bVar;
        this.f2649b = componentName;
        this.f2650c = context;
    }

    public static boolean b(@NonNull Context context, @Nullable String str, @NonNull e eVar) {
        eVar.c(context.getApplicationContext());
        Intent intent = new Intent(CustomTabsService.f2612c);
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, eVar, 33);
    }

    public static boolean c(@NonNull Context context, @Nullable String str, @NonNull e eVar) {
        eVar.c(context.getApplicationContext());
        Intent intent = new Intent(CustomTabsService.f2612c);
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, eVar, 1);
    }

    public static boolean d(@NonNull Context context, @NonNull String str) {
        if (str == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            return b(applicationContext, str, new a(applicationContext));
        } catch (SecurityException unused) {
            return false;
        }
    }

    private a.b e(@Nullable b bVar) {
        return new b(bVar);
    }

    private static PendingIntent f(Context context, int i10) {
        return PendingIntent.getActivity(context, i10, new Intent(), 67108864);
    }

    @Nullable
    public static String h(@NonNull Context context, @Nullable List<String> list) {
        return i(context, list, false);
    }

    @Nullable
    public static String i(@NonNull Context context, @Nullable List<String> list, boolean z10) {
        ResolveInfo resolveActivity;
        PackageManager packageManager = context.getPackageManager();
        ArrayList arrayList = list == null ? new ArrayList() : list;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        if (!z10 && (resolveActivity = packageManager.resolveActivity(intent, 0)) != null) {
            String str = resolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        Intent intent2 = new Intent(CustomTabsService.f2612c);
        for (String next : arrayList) {
            intent2.setPackage(next);
            if (packageManager.resolveService(intent2, 0) != null) {
                return next;
            }
        }
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        Log.w(f2647d, "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static f.b j(@NonNull Context context, @Nullable b bVar, int i10) {
        return new f.b(bVar, f(context, i10));
    }

    @Nullable
    private f m(@Nullable b bVar, @Nullable PendingIntent pendingIntent) {
        boolean z10;
        a.b e10 = e(bVar);
        if (pendingIntent != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putParcelable(CustomTabsIntent.f2578e, pendingIntent);
                z10 = this.f2648a.v(e10, bundle);
            } catch (RemoteException unused) {
                return null;
            }
        } else {
            z10 = this.f2648a.e0(e10);
        }
        if (!z10) {
            return null;
        }
        return new f(this.f2648a, e10, this.f2649b, pendingIntent);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public f a(@NonNull f.b bVar) {
        return m(bVar.a(), bVar.b());
    }

    @Nullable
    public Bundle g(@NonNull String str, @Nullable Bundle bundle) {
        try {
            return this.f2648a.n(str, bundle);
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Nullable
    public f k(@Nullable b bVar) {
        return m(bVar, (PendingIntent) null);
    }

    @Nullable
    public f l(@Nullable b bVar, int i10) {
        return m(bVar, f(this.f2650c, i10));
    }

    public boolean n(long j10) {
        try {
            return this.f2648a.Y(j10);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
