package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.a;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.app.p;

public class g {

    /* renamed from: d  reason: collision with root package name */
    private static final String f2687d = "CustomTabsSessionToken";
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    final android.support.customtabs.a f2688a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final PendingIntent f2689b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final b f2690c;

    class a extends b {
        a() {
        }

        public void a(@NonNull String str, @Nullable Bundle bundle) {
            try {
                g.this.f2688a.w(str, bundle);
            } catch (RemoteException unused) {
                Log.e(g.f2687d, "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @NonNull
        public Bundle b(@NonNull String str, @Nullable Bundle bundle) {
            try {
                return g.this.f2688a.m(str, bundle);
            } catch (RemoteException unused) {
                Log.e(g.f2687d, "RemoteException during ICustomTabsCallback transaction");
                return null;
            }
        }

        public void c(int i10, int i11, @NonNull Bundle bundle) {
            try {
                g.this.f2688a.a0(i10, i11, bundle);
            } catch (RemoteException unused) {
                Log.e(g.f2687d, "RemoteException during ICustomTabsCallback transaction");
            }
        }

        public void d(@Nullable Bundle bundle) {
            try {
                g.this.f2688a.k0(bundle);
            } catch (RemoteException unused) {
                Log.e(g.f2687d, "RemoteException during ICustomTabsCallback transaction");
            }
        }

        public void e(int i10, @Nullable Bundle bundle) {
            try {
                g.this.f2688a.g0(i10, bundle);
            } catch (RemoteException unused) {
                Log.e(g.f2687d, "RemoteException during ICustomTabsCallback transaction");
            }
        }

        public void f(@NonNull String str, @Nullable Bundle bundle) {
            try {
                g.this.f2688a.b(str, bundle);
            } catch (RemoteException unused) {
                Log.e(g.f2687d, "RemoteException during ICustomTabsCallback transaction");
            }
        }

        public void g(int i10, @NonNull Uri uri, boolean z10, @Nullable Bundle bundle) {
            try {
                g.this.f2688a.m0(i10, uri, z10, bundle);
            } catch (RemoteException unused) {
                Log.e(g.f2687d, "RemoteException during ICustomTabsCallback transaction");
            }
        }
    }

    static class b extends a.b {
        b() {
        }

        public void a0(int i10, int i11, Bundle bundle) {
        }

        public IBinder asBinder() {
            return this;
        }

        public void b(String str, Bundle bundle) {
        }

        public void g0(int i10, Bundle bundle) {
        }

        public void k0(Bundle bundle) {
        }

        public Bundle m(String str, Bundle bundle) {
            return null;
        }

        public void m0(int i10, Uri uri, boolean z10, Bundle bundle) {
        }

        public void w(String str, Bundle bundle) {
        }
    }

    g(@Nullable android.support.customtabs.a aVar, @Nullable PendingIntent pendingIntent) {
        if (aVar == null && pendingIntent == null) {
            throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
        }
        this.f2688a = aVar;
        this.f2689b = pendingIntent;
        this.f2690c = aVar == null ? null : new a();
    }

    @NonNull
    public static g a() {
        return new g(new b(), (PendingIntent) null);
    }

    private IBinder d() {
        android.support.customtabs.a aVar = this.f2688a;
        if (aVar != null) {
            return aVar.asBinder();
        }
        throw new IllegalStateException("CustomTabSessionToken must have valid binder or pending session");
    }

    @Nullable
    public static g f(@NonNull Intent intent) {
        Bundle extras = intent.getExtras();
        android.support.customtabs.a aVar = null;
        if (extras == null) {
            return null;
        }
        IBinder a10 = p.a(extras, CustomTabsIntent.f2576d);
        PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra(CustomTabsIntent.f2578e);
        if (a10 == null && pendingIntent == null) {
            return null;
        }
        if (a10 != null) {
            aVar = a.b.a(a10);
        }
        return new g(aVar, pendingIntent);
    }

    @Nullable
    public b b() {
        return this.f2690c;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public IBinder c() {
        android.support.customtabs.a aVar = this.f2688a;
        if (aVar == null) {
            return null;
        }
        return aVar.asBinder();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public PendingIntent e() {
        return this.f2689b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        PendingIntent e10 = gVar.e();
        PendingIntent pendingIntent = this.f2689b;
        boolean z10 = true;
        boolean z11 = pendingIntent == null;
        if (e10 != null) {
            z10 = false;
        }
        if (z11 != z10) {
            return false;
        }
        return pendingIntent != null ? pendingIntent.equals(e10) : d().equals(gVar.d());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean g() {
        return this.f2688a != null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean h() {
        return this.f2689b != null;
    }

    public int hashCode() {
        PendingIntent pendingIntent = this.f2689b;
        return pendingIntent != null ? pendingIntent.hashCode() : d().hashCode();
    }

    public boolean i(@NonNull f fVar) {
        return fVar.d().equals(this.f2688a);
    }
}
