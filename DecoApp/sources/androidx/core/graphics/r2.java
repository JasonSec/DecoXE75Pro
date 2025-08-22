package androidx.core.graphics;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

@RequiresApi(26)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class r2 extends l2 {
    private static final int A = -1;

    /* renamed from: t  reason: collision with root package name */
    private static final String f8979t = "TypefaceCompatApi26Impl";

    /* renamed from: u  reason: collision with root package name */
    private static final String f8980u = "android.graphics.FontFamily";

    /* renamed from: v  reason: collision with root package name */
    private static final String f8981v = "addFontFromAssetManager";

    /* renamed from: w  reason: collision with root package name */
    private static final String f8982w = "addFontFromBuffer";

    /* renamed from: x  reason: collision with root package name */
    private static final String f8983x = "createFromFamiliesWithDefault";

    /* renamed from: y  reason: collision with root package name */
    private static final String f8984y = "freeze";

    /* renamed from: z  reason: collision with root package name */
    private static final String f8985z = "abortCreation";

    /* renamed from: m  reason: collision with root package name */
    protected final Class<?> f8986m;

    /* renamed from: n  reason: collision with root package name */
    protected final Constructor<?> f8987n;

    /* renamed from: o  reason: collision with root package name */
    protected final Method f8988o;

    /* renamed from: p  reason: collision with root package name */
    protected final Method f8989p;

    /* renamed from: q  reason: collision with root package name */
    protected final Method f8990q;

    /* renamed from: r  reason: collision with root package name */
    protected final Method f8991r;

    /* renamed from: s  reason: collision with root package name */
    protected final Method f8992s;

    public r2() {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Constructor<?> constructor;
        Class<?> cls;
        try {
            cls = C();
            constructor = D(cls);
            method5 = z(cls);
            method4 = A(cls);
            method3 = E(cls);
            method2 = y(cls);
            method = B(cls);
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e(f8979t, "Unable to collect necessary methods for class " + e10.getClass().getName(), e10);
            cls = null;
            constructor = null;
            method5 = null;
            method4 = null;
            method3 = null;
            method2 = null;
            method = null;
        }
        this.f8986m = cls;
        this.f8987n = constructor;
        this.f8988o = method5;
        this.f8989p = method4;
        this.f8990q = method3;
        this.f8991r = method2;
        this.f8992s = method;
    }

    @Nullable
    private Object s() {
        try {
            return this.f8987n.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    private void t(Object obj) {
        try {
            this.f8991r.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    private boolean u(Context context, Object obj, String str, int i10, int i11, int i12, @Nullable FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f8988o.invoke(obj, new Object[]{context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), fontVariationAxisArr})).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean v(Object obj, ByteBuffer byteBuffer, int i10, int i11, int i12) {
        try {
            return ((Boolean) this.f8989p.invoke(obj, new Object[]{byteBuffer, Integer.valueOf(i10), null, Integer.valueOf(i11), Integer.valueOf(i12)})).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean w(Object obj) {
        try {
            return ((Boolean) this.f8990q.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean x() {
        if (this.f8988o == null) {
            Log.w(f8979t, "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f8988o != null;
    }

    /* access modifiers changed from: protected */
    public Method A(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        return cls.getMethod(f8982w, new Class[]{ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2});
    }

    /* access modifiers changed from: protected */
    public Method B(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod(f8983x, new Class[]{Array.newInstance(cls, 1).getClass(), cls2, cls2});
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    /* access modifiers changed from: protected */
    public Class<?> C() throws ClassNotFoundException {
        return Class.forName(f8980u);
    }

    /* access modifiers changed from: protected */
    public Constructor<?> D(Class<?> cls) throws NoSuchMethodException {
        return cls.getConstructor(new Class[0]);
    }

    /* access modifiers changed from: protected */
    public Method E(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod(f8984y, new Class[0]);
    }

    @Nullable
    public Typeface b(Context context, FontResourcesParserCompat.c cVar, Resources resources, int i10) {
        if (!x()) {
            return super.b(context, cVar, resources, i10);
        }
        Object s10 = s();
        if (s10 == null) {
            return null;
        }
        for (FontResourcesParserCompat.d dVar : cVar.a()) {
            if (!u(context, s10, dVar.a(), dVar.c(), dVar.e(), dVar.f() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(dVar.d()))) {
                t(s10);
                return null;
            }
        }
        if (!w(s10)) {
            return null;
        }
        return p(s10);
    }

    @Nullable
    public Typeface d(Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.c[] cVarArr, int i10) {
        Typeface p10;
        ParcelFileDescriptor openFileDescriptor;
        if (cVarArr.length < 1) {
            return null;
        }
        if (!x()) {
            FontsContractCompat.c l10 = l(cVarArr, i10);
            try {
                openFileDescriptor = context.getContentResolver().openFileDescriptor(l10.d(), "r", cancellationSignal);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                Typeface a10 = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(l10.e()).setItalic(l10.f()).build();
                openFileDescriptor.close();
                return a10;
            } catch (IOException unused) {
                return null;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
        } else {
            Map<Uri, ByteBuffer> h10 = j3.h(context, cVarArr, cancellationSignal);
            Object s10 = s();
            if (s10 == null) {
                return null;
            }
            boolean z10 = false;
            for (FontsContractCompat.c cVar : cVarArr) {
                ByteBuffer byteBuffer = h10.get(cVar.d());
                if (byteBuffer != null) {
                    if (!v(s10, byteBuffer, cVar.c(), cVar.e(), cVar.f() ? 1 : 0)) {
                        t(s10);
                        return null;
                    }
                    z10 = true;
                }
            }
            if (!z10) {
                t(s10);
                return null;
            } else if (w(s10) && (p10 = p(s10)) != null) {
                return Typeface.create(p10, i10);
            } else {
                return null;
            }
        }
        throw th;
    }

    @Nullable
    public Typeface f(Context context, Resources resources, int i10, String str, int i11) {
        if (!x()) {
            return super.f(context, resources, i10, str, i11);
        }
        Object s10 = s();
        if (s10 == null) {
            return null;
        }
        if (!u(context, s10, str, 0, -1, -1, (FontVariationAxis[]) null)) {
            t(s10);
            return null;
        } else if (!w(s10)) {
            return null;
        } else {
            return p(s10);
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Typeface g(@NonNull Context context, @NonNull Typeface typeface, int i10, boolean z10) {
        Typeface typeface2;
        try {
            typeface2 = m3.b(typeface, i10, z10);
        } catch (RuntimeException unused) {
            typeface2 = null;
        }
        return typeface2 == null ? super.g(context, typeface, i10, z10) : typeface2;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public Typeface p(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f8986m, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f8992s.invoke((Object) null, new Object[]{newInstance, -1, -1});
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public Method y(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod(f8985z, new Class[0]);
    }

    /* access modifiers changed from: protected */
    public Method z(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        return cls.getMethod(f8981v, new Class[]{AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class});
    }
}
