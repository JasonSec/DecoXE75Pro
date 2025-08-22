package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@RequiresApi(21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
class l2 extends i3 {

    /* renamed from: d  reason: collision with root package name */
    private static final String f8935d = "TypefaceCompatApi21Impl";

    /* renamed from: e  reason: collision with root package name */
    private static final String f8936e = "android.graphics.FontFamily";

    /* renamed from: f  reason: collision with root package name */
    private static final String f8937f = "addFontWeightStyle";

    /* renamed from: g  reason: collision with root package name */
    private static final String f8938g = "createFromFamiliesWithDefault";

    /* renamed from: h  reason: collision with root package name */
    private static Class<?> f8939h = null;

    /* renamed from: i  reason: collision with root package name */
    private static Constructor<?> f8940i = null;

    /* renamed from: j  reason: collision with root package name */
    private static Method f8941j = null;

    /* renamed from: k  reason: collision with root package name */
    private static Method f8942k = null;

    /* renamed from: l  reason: collision with root package name */
    private static boolean f8943l = false;

    l2() {
    }

    private static boolean o(Object obj, String str, int i10, boolean z10) {
        r();
        try {
            return ((Boolean) f8941j.invoke(obj, new Object[]{str, Integer.valueOf(i10), Boolean.valueOf(z10)})).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static Typeface p(Object obj) {
        r();
        try {
            Object newInstance = Array.newInstance(f8939h, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f8942k.invoke((Object) null, new Object[]{newInstance});
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    private File q(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String readlink = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(readlink).st_mode)) {
                return new File(readlink);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }

    private static void r() {
        Method method;
        Constructor<?> constructor;
        Class<?> cls;
        Method method2;
        if (!f8943l) {
            f8943l = true;
            try {
                cls = Class.forName(f8936e);
                constructor = cls.getConstructor(new Class[0]);
                method = cls.getMethod(f8937f, new Class[]{String.class, Integer.TYPE, Boolean.TYPE});
                method2 = Typeface.class.getMethod(f8938g, new Class[]{Array.newInstance(cls, 1).getClass()});
            } catch (ClassNotFoundException | NoSuchMethodException e10) {
                Log.e(f8935d, e10.getClass().getName(), e10);
                cls = null;
                method2 = null;
                constructor = null;
                method = null;
            }
            f8940i = constructor;
            f8939h = cls;
            f8941j = method;
            f8942k = method2;
        }
    }

    private static Object s() {
        r();
        try {
            return f8940i.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    public Typeface b(Context context, FontResourcesParserCompat.c cVar, Resources resources, int i10) {
        Object s10 = s();
        FontResourcesParserCompat.d[] a10 = cVar.a();
        int length = a10.length;
        int i11 = 0;
        while (i11 < length) {
            FontResourcesParserCompat.d dVar = a10[i11];
            File e10 = j3.e(context);
            if (e10 == null) {
                return null;
            }
            try {
                if (!j3.c(e10, resources, dVar.b())) {
                    e10.delete();
                    return null;
                } else if (!o(s10, e10.getPath(), dVar.e(), dVar.f())) {
                    return null;
                } else {
                    i11++;
                }
            } catch (RuntimeException unused) {
                return null;
            } finally {
                e10.delete();
            }
        }
        return p(s10);
    }

    public Typeface d(Context context, CancellationSignal cancellationSignal, @NonNull FontsContractCompat.c[] cVarArr, int i10) {
        FileInputStream fileInputStream;
        if (cVarArr.length < 1) {
            return null;
        }
        FontsContractCompat.c l10 = l(cVarArr, i10);
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(l10.d(), "r", cancellationSignal);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            try {
                File q10 = q(openFileDescriptor);
                if (q10 != null) {
                    if (q10.canRead()) {
                        Typeface createFromFile = Typeface.createFromFile(q10);
                        openFileDescriptor.close();
                        return createFromFile;
                    }
                }
                fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
                Typeface e10 = super.e(context, fileInputStream);
                fileInputStream.close();
                openFileDescriptor.close();
                return e10;
            } catch (Throwable th2) {
                openFileDescriptor.close();
                throw th2;
            }
        } catch (IOException unused) {
            return null;
        } catch (Throwable th3) {
            th2.addSuppressed(th3);
        }
        throw th;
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
