package androidx.core.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class p {

    @RequiresApi(18)
    static class a {
        private a() {
        }

        @DoNotInline
        static IBinder a(Bundle bundle, String str) {
            return bundle.getBinder(str);
        }

        @DoNotInline
        static void b(Bundle bundle, String str, IBinder iBinder) {
            bundle.putBinder(str, iBinder);
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    static class b {

        /* renamed from: a  reason: collision with root package name */
        private static final String f8526a = "BundleCompatBaseImpl";

        /* renamed from: b  reason: collision with root package name */
        private static Method f8527b;

        /* renamed from: c  reason: collision with root package name */
        private static boolean f8528c;

        /* renamed from: d  reason: collision with root package name */
        private static Method f8529d;

        /* renamed from: e  reason: collision with root package name */
        private static boolean f8530e;

        private b() {
        }

        public static IBinder a(Bundle bundle, String str) {
            if (!f8528c) {
                try {
                    Method method = Bundle.class.getMethod("getIBinder", new Class[]{String.class});
                    f8527b = method;
                    method.setAccessible(true);
                } catch (NoSuchMethodException e10) {
                    Log.i(f8526a, "Failed to retrieve getIBinder method", e10);
                }
                f8528c = true;
            }
            Method method2 = f8527b;
            if (method2 != null) {
                try {
                    return (IBinder) method2.invoke(bundle, new Object[]{str});
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e11) {
                    Log.i(f8526a, "Failed to invoke getIBinder via reflection", e11);
                    f8527b = null;
                }
            }
            return null;
        }

        public static void b(Bundle bundle, String str, IBinder iBinder) {
            if (!f8530e) {
                try {
                    Method method = Bundle.class.getMethod("putIBinder", new Class[]{String.class, IBinder.class});
                    f8529d = method;
                    method.setAccessible(true);
                } catch (NoSuchMethodException e10) {
                    Log.i(f8526a, "Failed to retrieve putIBinder method", e10);
                }
                f8530e = true;
            }
            Method method2 = f8529d;
            if (method2 != null) {
                try {
                    method2.invoke(bundle, new Object[]{str, iBinder});
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e11) {
                    Log.i(f8526a, "Failed to invoke putIBinder via reflection", e11);
                    f8529d = null;
                }
            }
        }
    }

    private p() {
    }

    @Nullable
    public static IBinder a(@NonNull Bundle bundle, @Nullable String str) {
        return a.a(bundle, str);
    }

    public static void b(@NonNull Bundle bundle, @Nullable String str, @Nullable IBinder iBinder) {
        a.b(bundle, str, iBinder);
    }
}
