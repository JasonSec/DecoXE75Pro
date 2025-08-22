package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.core.app.p;
import androidx.core.content.FileProvider;
import java.io.File;

public class j {

    /* renamed from: a  reason: collision with root package name */
    public static final String f2698a = "android.support.customtabs.extra.LAUNCH_AS_TRUSTED_WEB_ACTIVITY";
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: b  reason: collision with root package name */
    public static final String f2699b = "android.support.customtabs.action.ACTION_MANAGE_TRUSTED_WEB_ACTIVITY_DATA";

    private j() {
    }

    public static boolean a(@NonNull Context context, @NonNull String str, @NonNull String str2) {
        IntentFilter intentFilter;
        ResolveInfo resolveService = context.getPackageManager().resolveService(new Intent().setAction(CustomTabsService.f2612c).setPackage(str), 64);
        if (resolveService == null || (intentFilter = resolveService.filter) == null) {
            return false;
        }
        return intentFilter.hasCategory(str2);
    }

    @Deprecated
    public static void b(@NonNull Context context, @NonNull CustomTabsIntent customTabsIntent, @NonNull Uri uri) {
        if (p.a(customTabsIntent.f2601a.getExtras(), CustomTabsIntent.f2576d) != null) {
            customTabsIntent.f2601a.putExtra(f2698a, true);
            customTabsIntent.g(context, uri);
            return;
        }
        throw new IllegalArgumentException("Given CustomTabsIntent should be associated with a valid CustomTabsSession");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static void c(@NonNull Context context, @NonNull f fVar, @NonNull Uri uri) {
        Intent intent = new Intent(f2699b);
        intent.setPackage(fVar.e().getPackageName());
        intent.setData(uri);
        Bundle bundle = new Bundle();
        p.b(bundle, CustomTabsIntent.f2576d, fVar.d());
        intent.putExtras(bundle);
        PendingIntent f10 = fVar.f();
        if (f10 != null) {
            intent.putExtra(CustomTabsIntent.f2578e, f10);
        }
        context.startActivity(intent);
    }

    @WorkerThread
    public static boolean d(@NonNull Context context, @NonNull File file, @NonNull String str, @NonNull String str2, @NonNull f fVar) {
        Uri f10 = FileProvider.f(context, str, file);
        context.grantUriPermission(str2, f10, 1);
        return fVar.i(f10, 1, (Bundle) null);
    }
}
