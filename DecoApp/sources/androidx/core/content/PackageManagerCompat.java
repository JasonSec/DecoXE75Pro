package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.concurrent.futures.b;
import androidx.core.os.i0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Executors;

public final class PackageManagerCompat {
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: a  reason: collision with root package name */
    public static final String f8647a = "PackageManagerCompat";
    @SuppressLint({"ActionValue"})

    /* renamed from: b  reason: collision with root package name */
    public static final String f8648b = "android.intent.action.AUTO_REVOKE_PERMISSIONS";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface UnusedAppRestrictionsStatus {
    }

    @RequiresApi(30)
    private static class a {
        private a() {
        }

        static boolean a(@NonNull Context context) {
            return !context.getPackageManager().isAutoRevokeWhitelisted();
        }
    }

    private PackageManagerCompat() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static boolean a(@NonNull PackageManager packageManager) {
        int i10 = Build.VERSION.SDK_INT;
        boolean z10 = i10 >= 30;
        boolean z11 = i10 < 30;
        boolean z12 = b(packageManager) != null;
        if (!z10) {
            return z11 && z12;
        }
        return true;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static String b(@NonNull PackageManager packageManager) {
        String str = null;
        for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(new Intent(f8648b).setData(Uri.fromParts("package", "com.example", (String) null)), 0)) {
            String str2 = resolveInfo.activityInfo.packageName;
            if (packageManager.checkPermission("android.permission.PACKAGE_VERIFICATION_AGENT", str2) == 0) {
                if (str != null) {
                    return str;
                }
                str = str2;
            }
        }
        return str;
    }

    @NonNull
    public static e3.a<Integer> c(@NonNull Context context) {
        int i10;
        b a10 = b.a();
        if (!i0.a(context)) {
            a10.set(0);
            Log.e(f8647a, "User is in locked direct boot mode");
            return a10;
        } else if (!a(context.getPackageManager())) {
            a10.set(1);
            return a10;
        } else {
            int i11 = context.getApplicationInfo().targetSdkVersion;
            if (i11 < 30) {
                a10.set(0);
                Log.e(f8647a, "Target SDK version below API 30");
                return a10;
            }
            int i12 = Build.VERSION.SDK_INT;
            int i13 = 4;
            if (i12 >= 31) {
                if (a.a(context)) {
                    if (i11 >= 31) {
                        i13 = 5;
                    }
                    i10 = Integer.valueOf(i13);
                } else {
                    i10 = 2;
                }
                a10.set(i10);
                return a10;
            } else if (i12 == 30) {
                if (!a.a(context)) {
                    i13 = 2;
                }
                a10.set(Integer.valueOf(i13));
                return a10;
            } else {
                r0 r0Var = new r0(context);
                a10.addListener(new m0(r0Var), Executors.newSingleThreadExecutor());
                r0Var.a(a10);
                return a10;
            }
        }
    }
}
