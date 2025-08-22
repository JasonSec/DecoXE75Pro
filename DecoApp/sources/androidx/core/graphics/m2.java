package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.collection.l;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

@RequiresApi(24)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
class m2 extends i3 {

    /* renamed from: d  reason: collision with root package name */
    private static final String f8954d = "TypefaceCompatApi24Impl";

    /* renamed from: e  reason: collision with root package name */
    private static final String f8955e = "android.graphics.FontFamily";

    /* renamed from: f  reason: collision with root package name */
    private static final String f8956f = "addFontWeightStyle";

    /* renamed from: g  reason: collision with root package name */
    private static final String f8957g = "createFromFamiliesWithDefault";

    /* renamed from: h  reason: collision with root package name */
    private static final Class<?> f8958h;

    /* renamed from: i  reason: collision with root package name */
    private static final Constructor<?> f8959i;

    /* renamed from: j  reason: collision with root package name */
    private static final Method f8960j;

    /* renamed from: k  reason: collision with root package name */
    private static final Method f8961k;

    static {
        Method method;
        Constructor<?> constructor;
        Method method2;
        Class<?> cls;
        try {
            cls = Class.forName(f8955e);
            constructor = cls.getConstructor(new Class[0]);
            Class cls2 = Integer.TYPE;
            method = cls.getMethod(f8956f, new Class[]{ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE});
            method2 = Typeface.class.getMethod(f8957g, new Class[]{Array.newInstance(cls, 1).getClass()});
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e(f8954d, e10.getClass().getName(), e10);
            cls = null;
            method2 = null;
            constructor = null;
            method = null;
        }
        f8959i = constructor;
        f8958h = cls;
        f8960j = method;
        f8961k = method2;
    }

    m2() {
    }

    private static boolean o(Object obj, ByteBuffer byteBuffer, int i10, int i11, boolean z10) {
        try {
            return ((Boolean) f8960j.invoke(obj, new Object[]{byteBuffer, Integer.valueOf(i10), null, Integer.valueOf(i11), Boolean.valueOf(z10)})).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private static Typeface p(Object obj) {
        try {
            Object newInstance = Array.newInstance(f8958h, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f8961k.invoke((Object) null, new Object[]{newInstance});
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean q() {
        Method method = f8960j;
        if (method == null) {
            Log.w(f8954d, "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    private static Object r() {
        try {
            return f8959i.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Nullable
    public Typeface b(Context context, FontResourcesParserCompat.c cVar, Resources resources, int i10) {
        Object r10 = r();
        if (r10 == null) {
            return null;
        }
        for (FontResourcesParserCompat.d dVar : cVar.a()) {
            ByteBuffer b10 = j3.b(context, resources, dVar.b());
            if (b10 == null || !o(r10, b10, dVar.c(), dVar.e(), dVar.f())) {
                return null;
            }
        }
        return p(r10);
    }

    @Nullable
    public Typeface d(Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.c[] cVarArr, int i10) {
        Object r10 = r();
        if (r10 == null) {
            return null;
        }
        l lVar = new l();
        for (FontsContractCompat.c cVar : cVarArr) {
            Uri d10 = cVar.d();
            ByteBuffer byteBuffer = (ByteBuffer) lVar.get(d10);
            if (byteBuffer == null) {
                byteBuffer = j3.f(context, cancellationSignal, d10);
                lVar.put(d10, byteBuffer);
            }
            if (byteBuffer == null || !o(r10, byteBuffer, cVar.c(), cVar.e(), cVar.f())) {
                return null;
            }
        }
        Typeface p10 = p(r10);
        if (p10 == null) {
            return null;
        }
        return Typeface.create(p10, i10);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Typeface g(@NonNull Context context, @NonNull Typeface typeface, int i10, boolean z10) {
        Typeface typeface2;
        try {
            typeface2 = l3.b(typeface, i10, z10);
        } catch (RuntimeException unused) {
            typeface2 = null;
        }
        return typeface2 == null ? super.g(context, typeface, i10, z10) : typeface2;
    }
}
