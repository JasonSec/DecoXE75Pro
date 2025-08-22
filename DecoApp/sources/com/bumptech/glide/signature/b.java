package com.bumptech.glide.signature;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.c;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f19803a = "AppVersionSignature";

    /* renamed from: b  reason: collision with root package name */
    private static final ConcurrentMap<String, c> f19804b = new ConcurrentHashMap();

    private b() {
    }

    @Nullable
    private static PackageInfo a(@NonNull Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e(f19803a, "Cannot resolve info for" + context.getPackageName(), e10);
            return null;
        }
    }

    @NonNull
    private static String b(@Nullable PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    @NonNull
    public static c c(@NonNull Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap<String, c> concurrentMap = f19804b;
        c cVar = concurrentMap.get(packageName);
        if (cVar != null) {
            return cVar;
        }
        c d10 = d(context);
        c putIfAbsent = concurrentMap.putIfAbsent(packageName, d10);
        return putIfAbsent == null ? d10 : putIfAbsent;
    }

    @NonNull
    private static c d(@NonNull Context context) {
        return new e(b(a(context)));
    }

    @VisibleForTesting
    static void e() {
        f19804b.clear();
    }
}
