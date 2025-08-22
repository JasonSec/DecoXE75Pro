package com.bumptech.glide.module;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

@Deprecated
public final class e {

    /* renamed from: b  reason: collision with root package name */
    private static final String f19614b = "ManifestParser";

    /* renamed from: c  reason: collision with root package name */
    private static final String f19615c = "GlideModule";

    /* renamed from: a  reason: collision with root package name */
    private final Context f19616a;

    public e(Context context) {
        this.f19616a = context;
    }

    @Nullable
    private ApplicationInfo a() throws PackageManager.NameNotFoundException {
        return this.f19616a.getPackageManager().getApplicationInfo(this.f19616a.getPackageName(), 128);
    }

    private static c c(String str) {
        Object obj;
        try {
            Class<?> cls = Class.forName(str);
            try {
                obj = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
                d(cls, e10);
                obj = null;
            }
            if (obj instanceof c) {
                return (c) obj;
            }
            throw new RuntimeException("Expected instanceof GlideModule, but found: " + obj);
        } catch (ClassNotFoundException e11) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e11);
        }
    }

    private static void d(Class<?> cls, Exception exc) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, exc);
    }

    public List<c> b() {
        if (Log.isLoggable(f19614b, 3)) {
            Log.d(f19614b, "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo a10 = a();
            if (a10 != null) {
                if (a10.metaData != null) {
                    if (Log.isLoggable(f19614b, 2)) {
                        Log.v(f19614b, "Got app info metadata: " + a10.metaData);
                    }
                    for (String next : a10.metaData.keySet()) {
                        if (f19615c.equals(a10.metaData.get(next))) {
                            arrayList.add(c(next));
                            if (Log.isLoggable(f19614b, 3)) {
                                Log.d(f19614b, "Loaded Glide module: " + next);
                            }
                        }
                    }
                    if (Log.isLoggable(f19614b, 3)) {
                        Log.d(f19614b, "Finished loading Glide modules");
                    }
                    return arrayList;
                }
            }
            if (Log.isLoggable(f19614b, 3)) {
                Log.d(f19614b, "Got null app info metadata");
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e10) {
            throw new RuntimeException("Unable to find metadata to parse GlideModules", e10);
        }
    }
}
