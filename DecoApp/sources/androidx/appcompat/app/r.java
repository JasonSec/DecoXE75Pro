package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.util.Map;

class r {

    /* renamed from: a  reason: collision with root package name */
    private static final String f428a = "ResourcesFlusher";

    /* renamed from: b  reason: collision with root package name */
    private static Field f429b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f430c;

    /* renamed from: d  reason: collision with root package name */
    private static Class<?> f431d;

    /* renamed from: e  reason: collision with root package name */
    private static boolean f432e;

    /* renamed from: f  reason: collision with root package name */
    private static Field f433f;

    /* renamed from: g  reason: collision with root package name */
    private static boolean f434g;

    /* renamed from: h  reason: collision with root package name */
    private static Field f435h;

    /* renamed from: i  reason: collision with root package name */
    private static boolean f436i;

    @RequiresApi(16)
    static class a {
        private a() {
        }

        @DoNotInline
        static void a(LongSparseArray longSparseArray) {
            longSparseArray.clear();
        }
    }

    private r() {
    }

    static void a(@NonNull Resources resources) {
        if (Build.VERSION.SDK_INT < 28) {
            d(resources);
        }
    }

    @RequiresApi(21)
    private static void b(@NonNull Resources resources) {
        Map map;
        if (!f430c) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f429b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                Log.e(f428a, "Could not retrieve Resources#mDrawableCache field", e10);
            }
            f430c = true;
        }
        Field field = f429b;
        if (field != null) {
            try {
                map = (Map) field.get(resources);
            } catch (IllegalAccessException e11) {
                Log.e(f428a, "Could not retrieve value from Resources#mDrawableCache", e11);
                map = null;
            }
            if (map != null) {
                map.clear();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x002f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0030  */
    @androidx.annotation.RequiresApi(23)
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void c(@androidx.annotation.NonNull android.content.res.Resources r4) {
        /*
            boolean r0 = f430c
            java.lang.String r1 = "ResourcesFlusher"
            if (r0 != 0) goto L_0x001d
            r0 = 1
            java.lang.Class<android.content.res.Resources> r2 = android.content.res.Resources.class
            java.lang.String r3 = "mDrawableCache"
            java.lang.reflect.Field r2 = r2.getDeclaredField(r3)     // Catch:{ NoSuchFieldException -> 0x0015 }
            f429b = r2     // Catch:{ NoSuchFieldException -> 0x0015 }
            r2.setAccessible(r0)     // Catch:{ NoSuchFieldException -> 0x0015 }
            goto L_0x001b
        L_0x0015:
            r2 = move-exception
            java.lang.String r3 = "Could not retrieve Resources#mDrawableCache field"
            android.util.Log.e(r1, r3, r2)
        L_0x001b:
            f430c = r0
        L_0x001d:
            java.lang.reflect.Field r0 = f429b
            if (r0 == 0) goto L_0x002c
            java.lang.Object r4 = r0.get(r4)     // Catch:{ IllegalAccessException -> 0x0026 }
            goto L_0x002d
        L_0x0026:
            r4 = move-exception
            java.lang.String r0 = "Could not retrieve value from Resources#mDrawableCache"
            android.util.Log.e(r1, r0, r4)
        L_0x002c:
            r4 = 0
        L_0x002d:
            if (r4 != 0) goto L_0x0030
            return
        L_0x0030:
            e(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.r.c(android.content.res.Resources):void");
    }

    @RequiresApi(24)
    private static void d(@NonNull Resources resources) {
        Object obj;
        if (!f436i) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                f435h = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                Log.e(f428a, "Could not retrieve Resources#mResourcesImpl field", e10);
            }
            f436i = true;
        }
        Field field = f435h;
        if (field != null) {
            Object obj2 = null;
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e11) {
                Log.e(f428a, "Could not retrieve value from Resources#mResourcesImpl", e11);
                obj = null;
            }
            if (obj != null) {
                if (!f430c) {
                    try {
                        Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                        f429b = declaredField2;
                        declaredField2.setAccessible(true);
                    } catch (NoSuchFieldException e12) {
                        Log.e(f428a, "Could not retrieve ResourcesImpl#mDrawableCache field", e12);
                    }
                    f430c = true;
                }
                Field field2 = f429b;
                if (field2 != null) {
                    try {
                        obj2 = field2.get(obj);
                    } catch (IllegalAccessException e13) {
                        Log.e(f428a, "Could not retrieve value from ResourcesImpl#mDrawableCache", e13);
                    }
                }
                if (obj2 != null) {
                    e(obj2);
                }
            }
        }
    }

    @RequiresApi(16)
    private static void e(@NonNull Object obj) {
        LongSparseArray longSparseArray;
        if (!f432e) {
            try {
                f431d = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e10) {
                Log.e(f428a, "Could not find ThemedResourceCache class", e10);
            }
            f432e = true;
        }
        Class<?> cls = f431d;
        if (cls != null) {
            if (!f434g) {
                try {
                    Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                    f433f = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException e11) {
                    Log.e(f428a, "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e11);
                }
                f434g = true;
            }
            Field field = f433f;
            if (field != null) {
                try {
                    longSparseArray = (LongSparseArray) field.get(obj);
                } catch (IllegalAccessException e12) {
                    Log.e(f428a, "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e12);
                    longSparseArray = null;
                }
                if (longSparseArray != null) {
                    a.a(longSparseArray);
                }
            }
        }
    }
}
