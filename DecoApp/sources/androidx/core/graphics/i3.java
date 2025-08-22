package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
class i3 {

    /* renamed from: b  reason: collision with root package name */
    private static final String f8919b = "TypefaceCompatBaseImpl";

    /* renamed from: c  reason: collision with root package name */
    private static final int f8920c = 0;
    @SuppressLint({"BanConcurrentHashMap"})

    /* renamed from: a  reason: collision with root package name */
    private ConcurrentHashMap<Long, FontResourcesParserCompat.c> f8921a = new ConcurrentHashMap<>();

    class a implements d<FontsContractCompat.c> {
        a() {
        }

        /* renamed from: c */
        public int b(FontsContractCompat.c cVar) {
            return cVar.e();
        }

        /* renamed from: d */
        public boolean a(FontsContractCompat.c cVar) {
            return cVar.f();
        }
    }

    class b implements d<FontResourcesParserCompat.d> {
        b() {
        }

        /* renamed from: c */
        public int b(FontResourcesParserCompat.d dVar) {
            return dVar.e();
        }

        /* renamed from: d */
        public boolean a(FontResourcesParserCompat.d dVar) {
            return dVar.f();
        }
    }

    class c implements d<FontResourcesParserCompat.d> {
        c() {
        }

        /* renamed from: c */
        public int b(FontResourcesParserCompat.d dVar) {
            return dVar.e();
        }

        /* renamed from: d */
        public boolean a(FontResourcesParserCompat.d dVar) {
            return dVar.f();
        }
    }

    private interface d<T> {
        boolean a(T t10);

        int b(T t10);
    }

    i3() {
    }

    private void a(Typeface typeface, FontResourcesParserCompat.c cVar) {
        long n10 = n(typeface);
        if (n10 != 0) {
            this.f8921a.put(Long.valueOf(n10), cVar);
        }
    }

    private FontResourcesParserCompat.d h(FontResourcesParserCompat.c cVar, int i10) {
        return (FontResourcesParserCompat.d) j(cVar.a(), i10, new b());
    }

    private FontResourcesParserCompat.d i(FontResourcesParserCompat.c cVar, int i10, boolean z10) {
        return (FontResourcesParserCompat.d) k(cVar.a(), i10, z10, new c());
    }

    private static <T> T j(T[] tArr, int i10, d<T> dVar) {
        return k(tArr, (i10 & 1) == 0 ? 400 : v.h.f6274j, (i10 & 2) != 0, dVar);
    }

    private static <T> T k(T[] tArr, int i10, boolean z10, d<T> dVar) {
        T t10 = null;
        int i11 = Integer.MAX_VALUE;
        for (T t11 : tArr) {
            int abs = (Math.abs(dVar.b(t11) - i10) * 2) + (dVar.a(t11) == z10 ? 0 : 1);
            if (t10 == null || i11 > abs) {
                t10 = t11;
                i11 = abs;
            }
        }
        return t10;
    }

    private static long n(@Nullable Typeface typeface) {
        if (typeface == null) {
            return 0;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (NoSuchFieldException e10) {
            Log.e(f8919b, "Could not retrieve font from family.", e10);
            return 0;
        } catch (IllegalAccessException e11) {
            Log.e(f8919b, "Could not retrieve font from family.", e11);
            return 0;
        }
    }

    @Nullable
    public Typeface b(Context context, FontResourcesParserCompat.c cVar, Resources resources, int i10) {
        FontResourcesParserCompat.d h10 = h(cVar, i10);
        if (h10 == null) {
            return null;
        }
        Typeface h11 = k2.h(context, resources, h10.b(), h10.a(), 0, i10);
        a(h11, cVar);
        return h11;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Typeface c(Context context, FontResourcesParserCompat.c cVar, Resources resources, int i10, boolean z10) {
        FontResourcesParserCompat.d i11 = i(cVar, i10, z10);
        if (i11 == null) {
            return null;
        }
        Typeface h10 = k2.h(context, resources, i11.b(), i11.a(), 0, 0);
        a(h10, cVar);
        return h10;
    }

    @Nullable
    public Typeface d(Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.c[] cVarArr, int i10) {
        InputStream inputStream;
        InputStream inputStream2 = null;
        if (cVarArr.length < 1) {
            return null;
        }
        try {
            inputStream = context.getContentResolver().openInputStream(l(cVarArr, i10).d());
            try {
                Typeface e10 = e(context, inputStream);
                j3.a(inputStream);
                return e10;
            } catch (IOException unused) {
                j3.a(inputStream);
                return null;
            } catch (Throwable th2) {
                th = th2;
                inputStream2 = inputStream;
                j3.a(inputStream2);
                throw th;
            }
        } catch (IOException unused2) {
            inputStream = null;
            j3.a(inputStream);
            return null;
        } catch (Throwable th3) {
            th = th3;
            j3.a(inputStream2);
            throw th;
        }
    }

    /* access modifiers changed from: protected */
    public Typeface e(Context context, InputStream inputStream) {
        File e10 = j3.e(context);
        if (e10 == null) {
            return null;
        }
        try {
            if (!j3.d(e10, inputStream)) {
                return null;
            }
            Typeface createFromFile = Typeface.createFromFile(e10.getPath());
            e10.delete();
            return createFromFile;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            e10.delete();
        }
    }

    @Nullable
    public Typeface f(Context context, Resources resources, int i10, String str, int i11) {
        File e10 = j3.e(context);
        if (e10 == null) {
            return null;
        }
        try {
            if (!j3.c(e10, resources, i10)) {
                return null;
            }
            Typeface createFromFile = Typeface.createFromFile(e10.getPath());
            e10.delete();
            return createFromFile;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            e10.delete();
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Typeface g(@NonNull Context context, @NonNull Typeface typeface, int i10, boolean z10) {
        Typeface typeface2;
        try {
            typeface2 = k3.a(this, context, typeface, i10, z10);
        } catch (RuntimeException unused) {
            typeface2 = null;
        }
        return typeface2 == null ? typeface : typeface2;
    }

    /* access modifiers changed from: protected */
    public FontsContractCompat.c l(FontsContractCompat.c[] cVarArr, int i10) {
        return (FontsContractCompat.c) j(cVarArr, i10, new a());
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public FontResourcesParserCompat.c m(Typeface typeface) {
        long n10 = n(typeface);
        if (n10 == 0) {
            return null;
        }
        return this.f8921a.get(Long.valueOf(n10));
    }
}
