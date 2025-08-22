package androidx.core.graphics;

import android.content.Context;
import android.graphics.Typeface;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.h;
import androidx.core.content.res.FontResourcesParserCompat;
import java.lang.reflect.Field;

@RestrictTo({RestrictTo.Scope.LIBRARY})
final class k3 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f8930a = "WeightTypeface";

    /* renamed from: b  reason: collision with root package name */
    private static final String f8931b = "native_instance";

    /* renamed from: c  reason: collision with root package name */
    private static final Field f8932c;
    @GuardedBy("sWeightCacheLock")

    /* renamed from: d  reason: collision with root package name */
    private static final h<SparseArray<Typeface>> f8933d = new h<>(3);

    /* renamed from: e  reason: collision with root package name */
    private static final Object f8934e = new Object();

    static {
        Field field;
        try {
            field = Typeface.class.getDeclaredField(f8931b);
            field.setAccessible(true);
        } catch (Exception e10) {
            Log.e(f8930a, e10.getClass().getName(), e10);
            field = null;
        }
        f8932c = field;
    }

    private k3() {
    }

    @Nullable
    static Typeface a(@NonNull i3 i3Var, @NonNull Context context, @NonNull Typeface typeface, int i10, boolean z10) {
        if (!d()) {
            return null;
        }
        boolean z11 = (i10 << 1) | z10;
        synchronized (f8934e) {
            long c10 = c(typeface);
            h<SparseArray<Typeface>> hVar = f8933d;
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
            Typeface b10 = b(i3Var, context, typeface, i10, z10);
            if (b10 == null) {
                b10 = e(typeface, i10, z10);
            }
            i11.put(z11 ? 1 : 0, b10);
            return b10;
        }
    }

    @Nullable
    private static Typeface b(@NonNull i3 i3Var, @NonNull Context context, @NonNull Typeface typeface, int i10, boolean z10) {
        FontResourcesParserCompat.c m10 = i3Var.m(typeface);
        if (m10 == null) {
            return null;
        }
        return i3Var.c(context, m10, context.getResources(), i10, z10);
    }

    private static long c(@NonNull Typeface typeface) {
        try {
            return ((Number) f8932c.get(typeface)).longValue();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static boolean d() {
        return f8932c != null;
    }

    private static Typeface e(Typeface typeface, int i10, boolean z10) {
        int i11 = 1;
        boolean z11 = i10 >= 600;
        if (!z11 && !z10) {
            i11 = 0;
        } else if (!z11) {
            i11 = 2;
        } else if (z10) {
            i11 = 3;
        }
        return Typeface.create(typeface, i11);
    }
}
