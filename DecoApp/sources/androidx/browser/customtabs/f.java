package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.b;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.browser.customtabs.g;
import java.util.List;

public final class f {

    /* renamed from: f  reason: collision with root package name */
    private static final String f2679f = "CustomTabsSession";

    /* renamed from: a  reason: collision with root package name */
    private final Object f2680a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final android.support.customtabs.b f2681b;

    /* renamed from: c  reason: collision with root package name */
    private final android.support.customtabs.a f2682c;

    /* renamed from: d  reason: collision with root package name */
    private final ComponentName f2683d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final PendingIntent f2684e;

    static class a extends b.C0003b {
        a() {
        }

        public boolean G(android.support.customtabs.a aVar, Bundle bundle) throws RemoteException {
            return false;
        }

        public boolean S(android.support.customtabs.a aVar, Uri uri, Bundle bundle, List<Bundle> list) throws RemoteException {
            return false;
        }

        public boolean Y(long j10) throws RemoteException {
            return false;
        }

        public int d0(android.support.customtabs.a aVar, String str, Bundle bundle) throws RemoteException {
            return 0;
        }

        public boolean e0(android.support.customtabs.a aVar) throws RemoteException {
            return false;
        }

        public boolean f(android.support.customtabs.a aVar, int i10, Uri uri, Bundle bundle) throws RemoteException {
            return false;
        }

        public boolean h0(android.support.customtabs.a aVar, Uri uri) throws RemoteException {
            return false;
        }

        public boolean k(android.support.customtabs.a aVar, Uri uri, int i10, Bundle bundle) throws RemoteException {
            return false;
        }

        public Bundle n(String str, Bundle bundle) throws RemoteException {
            return null;
        }

        public boolean u(android.support.customtabs.a aVar, Uri uri, Bundle bundle) throws RemoteException {
            return false;
        }

        public boolean v(android.support.customtabs.a aVar, Bundle bundle) throws RemoteException {
            return false;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static class b {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final b f2685a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final PendingIntent f2686b;

        b(@Nullable b bVar, @Nullable PendingIntent pendingIntent) {
            this.f2685a = bVar;
            this.f2686b = pendingIntent;
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public b a() {
            return this.f2685a;
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public PendingIntent b() {
            return this.f2686b;
        }
    }

    f(android.support.customtabs.b bVar, android.support.customtabs.a aVar, ComponentName componentName, @Nullable PendingIntent pendingIntent) {
        this.f2681b = bVar;
        this.f2682c = aVar;
        this.f2683d = componentName;
        this.f2684e = pendingIntent;
    }

    private void a(Bundle bundle) {
        PendingIntent pendingIntent = this.f2684e;
        if (pendingIntent != null) {
            bundle.putParcelable(CustomTabsIntent.f2578e, pendingIntent);
        }
    }

    private Bundle b(@Nullable Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        a(bundle2);
        return bundle2;
    }

    @VisibleForTesting
    @NonNull
    public static f c(@NonNull ComponentName componentName) {
        return new f(new a(), new g.b(), componentName, (PendingIntent) null);
    }

    /* access modifiers changed from: package-private */
    public IBinder d() {
        return this.f2682c.asBinder();
    }

    /* access modifiers changed from: package-private */
    public ComponentName e() {
        return this.f2683d;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public PendingIntent f() {
        return this.f2684e;
    }

    public boolean g(@Nullable Uri uri, @Nullable Bundle bundle, @Nullable List<Bundle> list) {
        try {
            return this.f2681b.S(this.f2682c, uri, b(bundle), list);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public int h(@NonNull String str, @Nullable Bundle bundle) {
        int d02;
        Bundle b10 = b(bundle);
        synchronized (this.f2680a) {
            try {
                d02 = this.f2681b.d0(this.f2682c, str, b10);
            } catch (RemoteException unused) {
                return -2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return d02;
    }

    public boolean i(@NonNull Uri uri, int i10, @Nullable Bundle bundle) {
        try {
            return this.f2681b.k(this.f2682c, uri, i10, b(bundle));
        } catch (RemoteException unused) {
            return false;
        }
    }

    public boolean j(@NonNull Uri uri) {
        try {
            return this.f2684e != null ? this.f2681b.u(this.f2682c, uri, b((Bundle) null)) : this.f2681b.h0(this.f2682c, uri);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public boolean k(@NonNull Bitmap bitmap, @NonNull String str) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(CustomTabsIntent.f2594t, bitmap);
        bundle.putString(CustomTabsIntent.f2595u, str);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(CustomTabsIntent.f2591q, bundle);
        a(bundle);
        try {
            return this.f2681b.G(this.f2682c, bundle2);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public boolean l(@Nullable RemoteViews remoteViews, @Nullable int[] iArr, @Nullable PendingIntent pendingIntent) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(CustomTabsIntent.G, remoteViews);
        bundle.putIntArray(CustomTabsIntent.H, iArr);
        bundle.putParcelable(CustomTabsIntent.I, pendingIntent);
        a(bundle);
        try {
            return this.f2681b.G(this.f2682c, bundle);
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Deprecated
    public boolean m(int i10, @NonNull Bitmap bitmap, @NonNull String str) {
        Bundle bundle = new Bundle();
        bundle.putInt(CustomTabsIntent.f2572a0, i10);
        bundle.putParcelable(CustomTabsIntent.f2594t, bitmap);
        bundle.putString(CustomTabsIntent.f2595u, str);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(CustomTabsIntent.f2591q, bundle);
        a(bundle2);
        try {
            return this.f2681b.G(this.f2682c, bundle2);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public boolean n(int i10, @NonNull Uri uri, @Nullable Bundle bundle) {
        if (i10 >= 1 && i10 <= 2) {
            try {
                return this.f2681b.f(this.f2682c, i10, uri, b(bundle));
            } catch (RemoteException unused) {
            }
        }
        return false;
    }
}
