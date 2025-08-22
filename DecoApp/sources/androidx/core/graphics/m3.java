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

@RequiresApi(26)
@SuppressLint({"SoonBlockedPrivateApi"})
@RestrictTo({RestrictTo.Scope.LIBRARY})
final class m3 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f8962a = "WeightTypeface";

    /* renamed from: b  reason: collision with root package name */
    private static final String f8963b = "native_instance";

    /* renamed from: c  reason: collision with root package name */
    private static final String f8964c = "nativeCreateFromTypefaceWithExactStyle";

    /* renamed from: d  reason: collision with root package name */
    private static final Field f8965d;

    /* renamed from: e  reason: collision with root package name */
    private static final Method f8966e;

    /* renamed from: f  reason: collision with root package name */
    private static final Constructor<Typeface> f8967f;
    @GuardedBy("sWeightCacheLock")

    /* renamed from: g  reason: collision with root package name */
    private static final h<SparseArray<Typeface>> f8968g = new h<>(3);

    /* renamed from: h  reason: collision with root package name */
    private static final Object f8969h = new Object();

    static {
        Method method;
        Field field;
        Constructor<Typeface> constructor;
        Class<Typeface> cls = Typeface.class;
        try {
            field = cls.getDeclaredField(f8963b);
            Class cls2 = Long.TYPE;
            method = cls.getDeclaredMethod(f8964c, new Class[]{cls2, Integer.TYPE, Boolean.TYPE});
            method.setAccessible(true);
            constructor = cls.getDeclaredConstructor(new Class[]{cls2});
            constructor.setAccessible(true);
        } catch (NoSuchFieldException | NoSuchMethodException e10) {
            Log.e(f8962a, e10.getClass().getName(), e10);
            field = null;
            constructor = null;
            method = null;
        }
        f8965d = field;
        f8966e = method;
        f8967f = constructor;
    }

    private m3() {
    }

    @Nullable
    private static Typeface a(long j10) {
        try {
            return f8967f.newInstance(new Object[]{Long.valueOf(j10)});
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
        synchronized (f8969h) {
            long c10 = c(typeface);
            h<SparseArray<Typeface>> hVar = f8968g;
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
            Typeface a10 = a(e(c10, i10, z10));
            i11.put(z11 ? 1 : 0, a10);
            return a10;
        }
    }

    private static long c(@NonNull Typeface typeface) {
        try {
            return f8965d.getLong(typeface);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static boolean d() {
        return f8965d != null;
    }

    @SuppressLint({"BanUncheckedReflection"})
    private static long e(long j10, int i10, boolean z10) {
        try {
            return ((Long) f8966e.invoke((Object) null, new Object[]{Long.valueOf(j10), Integer.valueOf(i10), Boolean.valueOf(z10)})).longValue();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }
}
