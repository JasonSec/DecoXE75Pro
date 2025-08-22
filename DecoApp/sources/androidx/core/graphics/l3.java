package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.collection.h;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@RequiresApi(21)
@SuppressLint({"SoonBlockedPrivateApi"})
@RestrictTo({RestrictTo.Scope.LIBRARY})
final class l3 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f8944a = "WeightTypeface";

    /* renamed from: b  reason: collision with root package name */
    private static final String f8945b = "native_instance";

    /* renamed from: c  reason: collision with root package name */
    private static final String f8946c = "nativeCreateFromTypeface";

    /* renamed from: d  reason: collision with root package name */
    private static final String f8947d = "nativeCreateWeightAlias";

    /* renamed from: e  reason: collision with root package name */
    private static final Field f8948e;

    /* renamed from: f  reason: collision with root package name */
    private static final Method f8949f;

    /* renamed from: g  reason: collision with root package name */
    private static final Method f8950g;

    /* renamed from: h  reason: collision with root package name */
    private static final Constructor<Typeface> f8951h;
    @GuardedBy("sWeightCacheLock")

    /* renamed from: i  reason: collision with root package name */
    private static final h<SparseArray<Typeface>> f8952i = new h<>(3);

    /* renamed from: j  reason: collision with root package name */
    private static final Object f8953j = new Object();

    static {
        Method method;
        Method method2;
        Field field;
        Constructor<Typeface> constructor;
        Class<Typeface> cls = Typeface.class;
        try {
            field = cls.getDeclaredField(f8945b);
            Class cls2 = Long.TYPE;
            Class cls3 = Integer.TYPE;
            method2 = cls.getDeclaredMethod(f8946c, new Class[]{cls2, cls3});
            method2.setAccessible(true);
            method = cls.getDeclaredMethod(f8947d, new Class[]{cls2, cls3});
            method.setAccessible(true);
            constructor = cls.getDeclaredConstructor(new Class[]{cls2});
            constructor.setAccessible(true);
        } catch (NoSuchFieldException | NoSuchMethodException e10) {
            Log.e(f8944a, e10.getClass().getName(), e10);
            field = null;
            constructor = null;
            method2 = null;
            method = null;
        }
        f8948e = field;
        f8949f = method2;
        f8950g = method;
        f8951h = constructor;
    }

    private l3() {
    }

    @Nullable
    private static Typeface a(long j10) {
        try {
            return f8951h.newInstance(new Object[]{Long.valueOf(j10)});
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Nullable
    static Typeface b(@NonNull Typeface typeface, int i10, boolean z10) {
        if (!d()) {
            return null;
        }
        boolean z11 = (i10 << 1) | z10;
        synchronized (f8953j) {
            long c10 = c(typeface);
            h<SparseArray<Typeface>> hVar = f8952i;
            SparseArray i11 = hVar.i(c10);
            if (i11 == null) {
                i11 = new SparseArray(4);
                hVar.p(c10, i11);
            } else {
                Typeface typeface2 = (Typeface) i11.get(z11);
                if (typeface2 != null) {
                    return typeface2;
                }
            }
            Typeface a10 = a(z10 == typeface.isItalic() ? f(c10, i10) : e(c10, i10, z10));
            i11.put(z11 ? 1 : 0, a10);
            return a10;
        }
    }

    private static long c(@NonNull Typeface typeface) {
        try {
            return f8948e.getLong(typeface);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static boolean d() {
        return f8948e != null;
    }

    @SuppressLint({"BanUncheckedReflection"})
    private static long e(long j10, int i10, boolean z10) {
        try {
            return ((Long) f8950g.invoke((Object) null, new Object[]{Long.valueOf(((Long) f8949f.invoke((Object) null, new Object[]{Long.valueOf(j10), Integer.valueOf(z10 ? 2 : 0)})).longValue()), Integer.valueOf(i10)})).longValue();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    private static long f(long j10, int i10) {
        try {
            return ((Long) f8950g.invoke((Object) null, new Object[]{Long.valueOf(j10), Integer.valueOf(i10)})).longValue();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }
}
