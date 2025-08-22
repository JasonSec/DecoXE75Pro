package androidx.browser.trusted;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.support.customtabs.trusted.b;
import androidx.annotation.BinderThread;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.RestrictTo;
import androidx.browser.trusted.y;
import androidx.core.app.q3;
import java.util.Locale;

public abstract class TrustedWebActivityService extends Service {
    @SuppressLint({"ActionValue", "ServiceName"})

    /* renamed from: d  reason: collision with root package name */
    public static final String f2709d = "android.support.customtabs.trusted.TRUSTED_WEB_ACTIVITY_SERVICE";

    /* renamed from: e  reason: collision with root package name */
    public static final String f2710e = "android.support.customtabs.trusted.SMALL_ICON";

    /* renamed from: f  reason: collision with root package name */
    public static final String f2711f = "android.support.customtabs.trusted.SMALL_ICON_BITMAP";

    /* renamed from: g  reason: collision with root package name */
    public static final String f2712g = "androidx.browser.trusted.SUCCESS";

    /* renamed from: h  reason: collision with root package name */
    public static final int f2713h = -1;

    /* renamed from: a  reason: collision with root package name */
    private NotificationManager f2714a;

    /* renamed from: b  reason: collision with root package name */
    int f2715b = -1;

    /* renamed from: c  reason: collision with root package name */
    private final b.C0007b f2716c = new a();

    class a extends b.C0007b {
        a() {
        }

        private void e() {
            TrustedWebActivityService trustedWebActivityService = TrustedWebActivityService.this;
            if (trustedWebActivityService.f2715b == -1) {
                String[] packagesForUid = trustedWebActivityService.getPackageManager().getPackagesForUid(Binder.getCallingUid());
                int i10 = 0;
                if (packagesForUid == null) {
                    packagesForUid = new String[0];
                }
                p a10 = TrustedWebActivityService.this.c().a();
                PackageManager packageManager = TrustedWebActivityService.this.getPackageManager();
                if (a10 != null) {
                    int length = packagesForUid.length;
                    while (true) {
                        if (i10 >= length) {
                            break;
                        } else if (a10.c(packagesForUid[i10], packageManager)) {
                            TrustedWebActivityService.this.f2715b = Binder.getCallingUid();
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            if (TrustedWebActivityService.this.f2715b != Binder.getCallingUid()) {
                throw new SecurityException("Caller is not verified as Trusted Web Activity provider.");
            }
        }

        @RequiresPermission("android.permission.POST_NOTIFICATIONS")
        public Bundle E(Bundle bundle) {
            e();
            y.e a10 = y.e.a(bundle);
            return new y.f(TrustedWebActivityService.this.j(a10.f2806a, a10.f2807b, a10.f2808c, a10.f2809d)).b();
        }

        public Bundle T() {
            e();
            return new y.b(TrustedWebActivityService.this.g()).b();
        }

        public int b0() {
            e();
            return TrustedWebActivityService.this.i();
        }

        public Bundle c0(Bundle bundle) {
            e();
            return new y.f(TrustedWebActivityService.this.d(y.d.a(bundle).f2805a)).b();
        }

        public void f0(Bundle bundle) {
            e();
            y.c a10 = y.c.a(bundle);
            TrustedWebActivityService.this.e(a10.f2803a, a10.f2804b);
        }

        public Bundle o(String str, Bundle bundle, IBinder iBinder) {
            e();
            return TrustedWebActivityService.this.f(str, bundle, u.a(iBinder));
        }

        public Bundle t() {
            e();
            return TrustedWebActivityService.this.h();
        }
    }

    private static String a(String str) {
        return str.toLowerCase(Locale.ROOT).replace(' ', '_') + "_channel_id";
    }

    private void b() {
        if (this.f2714a == null) {
            throw new IllegalStateException("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
        }
    }

    @BinderThread
    @NonNull
    public abstract s c();

    @BinderThread
    public boolean d(@NonNull String str) {
        b();
        if (!q3.p(this).a()) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        return i.b(this.f2714a, a(str));
    }

    @BinderThread
    public void e(@NonNull String str, int i10) {
        b();
        this.f2714a.cancel(str, i10);
    }

    @BinderThread
    @Nullable
    public Bundle f(@NonNull String str, @NonNull Bundle bundle, @Nullable u uVar) {
        return null;
    }

    @BinderThread
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Parcelable[] g() {
        b();
        return d.a(this.f2714a);
    }

    @BinderThread
    @NonNull
    public Bundle h() {
        int i10 = i();
        Bundle bundle = new Bundle();
        if (i10 == -1) {
            return bundle;
        }
        bundle.putParcelable(f2711f, BitmapFactory.decodeResource(getResources(), i10));
        return bundle;
    }

    @BinderThread
    public int i() {
        try {
            Bundle bundle = getPackageManager().getServiceInfo(new ComponentName(this, getClass()), 128).metaData;
            if (bundle == null) {
                return -1;
            }
            return bundle.getInt(f2710e, -1);
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    @RequiresPermission("android.permission.POST_NOTIFICATIONS")
    @BinderThread
    public boolean j(@NonNull String str, int i10, @NonNull Notification notification, @NonNull String str2) {
        b();
        if (!q3.p(this).a()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            String a10 = a(str2);
            notification = i.a(this, this.f2714a, notification, a10, str2);
            if (!i.b(this.f2714a, a10)) {
                return false;
            }
        }
        this.f2714a.notify(str, i10, notification);
        return true;
    }

    @MainThread
    @Nullable
    public final IBinder onBind(@Nullable Intent intent) {
        return this.f2716c;
    }

    @CallSuper
    @MainThread
    public void onCreate() {
        super.onCreate();
        this.f2714a = (NotificationManager) getSystemService("notification");
    }

    @MainThread
    public final boolean onUnbind(@Nullable Intent intent) {
        this.f2715b = -1;
        return super.onUnbind(intent);
    }
}
