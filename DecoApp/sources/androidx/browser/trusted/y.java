package androidx.browser.trusted;

import android.app.Notification;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.customtabs.trusted.a;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

public final class y {

    /* renamed from: c  reason: collision with root package name */
    private static final String f2793c = "android.support.customtabs.trusted.PLATFORM_TAG";

    /* renamed from: d  reason: collision with root package name */
    private static final String f2794d = "android.support.customtabs.trusted.PLATFORM_ID";

    /* renamed from: e  reason: collision with root package name */
    private static final String f2795e = "android.support.customtabs.trusted.NOTIFICATION";

    /* renamed from: f  reason: collision with root package name */
    private static final String f2796f = "android.support.customtabs.trusted.CHANNEL_NAME";

    /* renamed from: g  reason: collision with root package name */
    private static final String f2797g = "android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS";

    /* renamed from: h  reason: collision with root package name */
    private static final String f2798h = "android.support.customtabs.trusted.NOTIFICATION_SUCCESS";

    /* renamed from: a  reason: collision with root package name */
    private final android.support.customtabs.trusted.b f2799a;

    /* renamed from: b  reason: collision with root package name */
    private final ComponentName f2800b;

    class a extends a.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ t f2801b;

        a(t tVar) {
            this.f2801b = tVar;
        }

        public void i0(String str, Bundle bundle) throws RemoteException {
            this.f2801b.a(str, bundle);
        }
    }

    static class b {

        /* renamed from: a  reason: collision with root package name */
        public final Parcelable[] f2802a;

        b(Parcelable[] parcelableArr) {
            this.f2802a = parcelableArr;
        }

        public static b a(Bundle bundle) {
            y.c(bundle, y.f2797g);
            return new b(bundle.getParcelableArray(y.f2797g));
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putParcelableArray(y.f2797g, this.f2802a);
            return bundle;
        }
    }

    static class c {

        /* renamed from: a  reason: collision with root package name */
        public final String f2803a;

        /* renamed from: b  reason: collision with root package name */
        public final int f2804b;

        c(String str, int i10) {
            this.f2803a = str;
            this.f2804b = i10;
        }

        public static c a(Bundle bundle) {
            y.c(bundle, y.f2793c);
            y.c(bundle, y.f2794d);
            return new c(bundle.getString(y.f2793c), bundle.getInt(y.f2794d));
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putString(y.f2793c, this.f2803a);
            bundle.putInt(y.f2794d, this.f2804b);
            return bundle;
        }
    }

    static class d {

        /* renamed from: a  reason: collision with root package name */
        public final String f2805a;

        d(String str) {
            this.f2805a = str;
        }

        public static d a(Bundle bundle) {
            y.c(bundle, y.f2796f);
            return new d(bundle.getString(y.f2796f));
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putString(y.f2796f, this.f2805a);
            return bundle;
        }
    }

    static class e {

        /* renamed from: a  reason: collision with root package name */
        public final String f2806a;

        /* renamed from: b  reason: collision with root package name */
        public final int f2807b;

        /* renamed from: c  reason: collision with root package name */
        public final Notification f2808c;

        /* renamed from: d  reason: collision with root package name */
        public final String f2809d;

        e(String str, int i10, Notification notification, String str2) {
            this.f2806a = str;
            this.f2807b = i10;
            this.f2808c = notification;
            this.f2809d = str2;
        }

        public static e a(Bundle bundle) {
            y.c(bundle, y.f2793c);
            y.c(bundle, y.f2794d);
            y.c(bundle, y.f2795e);
            y.c(bundle, y.f2796f);
            return new e(bundle.getString(y.f2793c), bundle.getInt(y.f2794d), (Notification) bundle.getParcelable(y.f2795e), bundle.getString(y.f2796f));
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putString(y.f2793c, this.f2806a);
            bundle.putInt(y.f2794d, this.f2807b);
            bundle.putParcelable(y.f2795e, this.f2808c);
            bundle.putString(y.f2796f, this.f2809d);
            return bundle;
        }
    }

    static class f {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f2810a;

        f(boolean z10) {
            this.f2810a = z10;
        }

        public static f a(Bundle bundle) {
            y.c(bundle, y.f2798h);
            return new f(bundle.getBoolean(y.f2798h));
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putBoolean(y.f2798h, this.f2810a);
            return bundle;
        }
    }

    y(@NonNull android.support.customtabs.trusted.b bVar, @NonNull ComponentName componentName) {
        this.f2799a = bVar;
        this.f2800b = componentName;
    }

    static void c(Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            throw new IllegalArgumentException("Bundle must contain " + str);
        }
    }

    @Nullable
    private static android.support.customtabs.trusted.a j(@Nullable t tVar) {
        if (tVar == null) {
            return null;
        }
        return new a(tVar);
    }

    public boolean a(@NonNull String str) throws RemoteException {
        return f.a(this.f2799a.c0(new d(str).b())).f2810a;
    }

    public void b(@NonNull String str, int i10) throws RemoteException {
        this.f2799a.f0(new c(str, i10).b());
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @NonNull
    public Parcelable[] d() throws RemoteException {
        return b.a(this.f2799a.T()).f2802a;
    }

    @NonNull
    public ComponentName e() {
        return this.f2800b;
    }

    @Nullable
    public Bitmap f() throws RemoteException {
        return (Bitmap) this.f2799a.t().getParcelable(TrustedWebActivityService.f2711f);
    }

    public int g() throws RemoteException {
        return this.f2799a.b0();
    }

    public boolean h(@NonNull String str, int i10, @NonNull Notification notification, @NonNull String str2) throws RemoteException {
        return f.a(this.f2799a.E(new e(str, i10, notification, str2).b())).f2810a;
    }

    @Nullable
    public Bundle i(@NonNull String str, @NonNull Bundle bundle, @Nullable t tVar) throws RemoteException {
        android.support.customtabs.trusted.a j10 = j(tVar);
        return this.f2799a.o(str, bundle, j10 == null ? null : j10.asBinder());
    }
}
