package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.b;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.l;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.NoSuchElementException;

public abstract class CustomTabsService extends Service {

    /* renamed from: c  reason: collision with root package name */
    public static final String f2612c = "android.support.customtabs.action.CustomTabsService";

    /* renamed from: d  reason: collision with root package name */
    public static final String f2613d = "androidx.browser.customtabs.category.NavBarColorCustomization";

    /* renamed from: e  reason: collision with root package name */
    public static final String f2614e = "androidx.browser.customtabs.category.ColorSchemeCustomization";

    /* renamed from: f  reason: collision with root package name */
    public static final String f2615f = "androidx.browser.trusted.category.TrustedWebActivities";

    /* renamed from: g  reason: collision with root package name */
    public static final String f2616g = "androidx.browser.trusted.category.WebShareTargetV2";

    /* renamed from: h  reason: collision with root package name */
    public static final String f2617h = "androidx.browser.trusted.category.ImmersiveMode";

    /* renamed from: i  reason: collision with root package name */
    public static final String f2618i = "android.support.customtabs.otherurls.URL";

    /* renamed from: j  reason: collision with root package name */
    public static final String f2619j = "androidx.browser.customtabs.SUCCESS";

    /* renamed from: k  reason: collision with root package name */
    public static final int f2620k = 0;

    /* renamed from: l  reason: collision with root package name */
    public static final int f2621l = -1;

    /* renamed from: m  reason: collision with root package name */
    public static final int f2622m = -2;

    /* renamed from: n  reason: collision with root package name */
    public static final int f2623n = -3;

    /* renamed from: o  reason: collision with root package name */
    public static final int f2624o = 1;

    /* renamed from: p  reason: collision with root package name */
    public static final int f2625p = 2;

    /* renamed from: q  reason: collision with root package name */
    public static final int f2626q = 1;

    /* renamed from: a  reason: collision with root package name */
    final l<IBinder, IBinder.DeathRecipient> f2627a = new l<>();

    /* renamed from: b  reason: collision with root package name */
    private b.C0003b f2628b = new a();

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface FilePurpose {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Relation {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Result {
    }

    class a extends b.C0003b {
        a() {
        }

        @Nullable
        private PendingIntent g(@Nullable Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(CustomTabsIntent.f2578e);
            bundle.remove(CustomTabsIntent.f2578e);
            return pendingIntent;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void h(g gVar) {
            CustomTabsService.this.a(gVar);
        }

        private boolean j(@NonNull android.support.customtabs.a aVar, @Nullable PendingIntent pendingIntent) {
            g gVar = new g(aVar, pendingIntent);
            try {
                d dVar = new d(this, gVar);
                synchronized (CustomTabsService.this.f2627a) {
                    aVar.asBinder().linkToDeath(dVar, 0);
                    CustomTabsService.this.f2627a.put(aVar.asBinder(), dVar);
                }
                return CustomTabsService.this.d(gVar);
            } catch (RemoteException unused) {
                return false;
            }
        }

        public boolean G(@NonNull android.support.customtabs.a aVar, @Nullable Bundle bundle) {
            return CustomTabsService.this.h(new g(aVar, g(bundle)), bundle);
        }

        public boolean S(@Nullable android.support.customtabs.a aVar, @Nullable Uri uri, @Nullable Bundle bundle, @Nullable List<Bundle> list) {
            return CustomTabsService.this.c(new g(aVar, g(bundle)), uri, bundle, list);
        }

        public boolean Y(long j10) {
            return CustomTabsService.this.j(j10);
        }

        public int d0(@NonNull android.support.customtabs.a aVar, @NonNull String str, @Nullable Bundle bundle) {
            return CustomTabsService.this.e(new g(aVar, g(bundle)), str, bundle);
        }

        public boolean e0(@NonNull android.support.customtabs.a aVar) {
            return j(aVar, (PendingIntent) null);
        }

        public boolean f(@NonNull android.support.customtabs.a aVar, int i10, @NonNull Uri uri, @Nullable Bundle bundle) {
            return CustomTabsService.this.i(new g(aVar, g(bundle)), i10, uri, bundle);
        }

        public boolean h0(@NonNull android.support.customtabs.a aVar, @NonNull Uri uri) {
            return CustomTabsService.this.g(new g(aVar, (PendingIntent) null), uri);
        }

        public boolean k(@NonNull android.support.customtabs.a aVar, @NonNull Uri uri, int i10, @Nullable Bundle bundle) {
            return CustomTabsService.this.f(new g(aVar, g(bundle)), uri, i10, bundle);
        }

        public Bundle n(@NonNull String str, @Nullable Bundle bundle) {
            return CustomTabsService.this.b(str, bundle);
        }

        public boolean u(@NonNull android.support.customtabs.a aVar, @NonNull Uri uri, @NonNull Bundle bundle) {
            return CustomTabsService.this.g(new g(aVar, g(bundle)), uri);
        }

        public boolean v(@NonNull android.support.customtabs.a aVar, @Nullable Bundle bundle) {
            return j(aVar, g(bundle));
        }
    }

    /* access modifiers changed from: protected */
    public boolean a(@NonNull g gVar) {
        try {
            synchronized (this.f2627a) {
                IBinder c10 = gVar.c();
                if (c10 == null) {
                    return false;
                }
                c10.unlinkToDeath(this.f2627a.get(c10), 0);
                this.f2627a.remove(c10);
                return true;
            }
        } catch (NoSuchElementException unused) {
            return false;
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public abstract Bundle b(@NonNull String str, @Nullable Bundle bundle);

    /* access modifiers changed from: protected */
    public abstract boolean c(@NonNull g gVar, @Nullable Uri uri, @Nullable Bundle bundle, @Nullable List<Bundle> list);

    /* access modifiers changed from: protected */
    public abstract boolean d(@NonNull g gVar);

    /* access modifiers changed from: protected */
    public abstract int e(@NonNull g gVar, @NonNull String str, @Nullable Bundle bundle);

    /* access modifiers changed from: protected */
    public abstract boolean f(@NonNull g gVar, @NonNull Uri uri, int i10, @Nullable Bundle bundle);

    /* access modifiers changed from: protected */
    public abstract boolean g(@NonNull g gVar, @NonNull Uri uri);

    /* access modifiers changed from: protected */
    public abstract boolean h(@NonNull g gVar, @Nullable Bundle bundle);

    /* access modifiers changed from: protected */
    public abstract boolean i(@NonNull g gVar, int i10, @NonNull Uri uri, @Nullable Bundle bundle);

    /* access modifiers changed from: protected */
    public abstract boolean j(long j10);

    @NonNull
    public IBinder onBind(@Nullable Intent intent) {
        return this.f2628b;
    }
}
