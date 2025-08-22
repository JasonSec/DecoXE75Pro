package androidx.core.location;

import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.r;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    public static final String f9064a = "mockLocation";

    /* renamed from: b  reason: collision with root package name */
    public static final String f9065b = "verticalAccuracy";

    /* renamed from: c  reason: collision with root package name */
    public static final String f9066c = "speedAccuracy";

    /* renamed from: d  reason: collision with root package name */
    public static final String f9067d = "bearingAccuracy";

    /* renamed from: e  reason: collision with root package name */
    public static final String f9068e = "androidx.core.location.extra.MSL_ALTITUDE";

    /* renamed from: f  reason: collision with root package name */
    public static final String f9069f = "androidx.core.location.extra.MSL_ALTITUDE_ACCURACY";
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private static Method f9070g;

    @RequiresApi(17)
    private static class a {
        private a() {
        }

        @DoNotInline
        static long a(Location location) {
            return location.getElapsedRealtimeNanos();
        }
    }

    @RequiresApi(18)
    private static class b {
        private b() {
        }

        @DoNotInline
        static boolean a(Location location) {
            return location.isFromMockProvider();
        }
    }

    @RequiresApi(26)
    private static class c {
        private c() {
        }

        @DoNotInline
        static float a(Location location) {
            return location.getBearingAccuracyDegrees();
        }

        @DoNotInline
        static float b(Location location) {
            return location.getSpeedAccuracyMetersPerSecond();
        }

        @DoNotInline
        static float c(Location location) {
            return location.getVerticalAccuracyMeters();
        }

        @DoNotInline
        static boolean d(Location location) {
            return location.hasBearingAccuracy();
        }

        @DoNotInline
        static boolean e(Location location) {
            return location.hasSpeedAccuracy();
        }

        @DoNotInline
        static boolean f(Location location) {
            return location.hasVerticalAccuracy();
        }

        @DoNotInline
        static void g(Location location, float f10) {
            location.setBearingAccuracyDegrees(f10);
        }

        @DoNotInline
        static void h(Location location, float f10) {
            location.setSpeedAccuracyMetersPerSecond(f10);
        }

        @DoNotInline
        static void i(Location location, float f10) {
            location.setVerticalAccuracyMeters(f10);
        }
    }

    private g() {
    }

    private static boolean a(@NonNull Location location, String str) {
        Bundle extras = location.getExtras();
        return extras != null && extras.containsKey(str);
    }

    public static float b(@NonNull Location location) {
        if (Build.VERSION.SDK_INT >= 26) {
            return c.a(location);
        }
        Bundle extras = location.getExtras();
        if (extras == null) {
            return 0.0f;
        }
        return extras.getFloat(f9067d, 0.0f);
    }

    public static long c(@NonNull Location location) {
        return TimeUnit.NANOSECONDS.toMillis(a.a(location));
    }

    public static long d(@NonNull Location location) {
        return a.a(location);
    }

    @FloatRange(from = 0.0d)
    public static float e(@NonNull Location location) {
        r.o(m(location), "The Mean Sea Level altitude accuracy of the location is not set.");
        return g(location).getFloat(f9069f);
    }

    public static double f(@NonNull Location location) {
        r.o(l(location), "The Mean Sea Level altitude of the location is not set.");
        return g(location).getDouble(f9068e);
    }

    private static Bundle g(@NonNull Location location) {
        Bundle extras = location.getExtras();
        if (extras != null) {
            return extras;
        }
        location.setExtras(new Bundle());
        return location.getExtras();
    }

    private static Method h() throws NoSuchMethodException {
        if (f9070g == null) {
            Method declaredMethod = Location.class.getDeclaredMethod("setIsFromMockProvider", new Class[]{Boolean.TYPE});
            f9070g = declaredMethod;
            declaredMethod.setAccessible(true);
        }
        return f9070g;
    }

    public static float i(@NonNull Location location) {
        if (Build.VERSION.SDK_INT >= 26) {
            return c.b(location);
        }
        Bundle extras = location.getExtras();
        if (extras == null) {
            return 0.0f;
        }
        return extras.getFloat(f9066c, 0.0f);
    }

    public static float j(@NonNull Location location) {
        if (Build.VERSION.SDK_INT >= 26) {
            return c.c(location);
        }
        Bundle extras = location.getExtras();
        if (extras == null) {
            return 0.0f;
        }
        return extras.getFloat(f9065b, 0.0f);
    }

    public static boolean k(@NonNull Location location) {
        return Build.VERSION.SDK_INT >= 26 ? c.d(location) : a(location, f9067d);
    }

    public static boolean l(@NonNull Location location) {
        return a(location, f9068e);
    }

    public static boolean m(@NonNull Location location) {
        return a(location, f9069f);
    }

    public static boolean n(@NonNull Location location) {
        return Build.VERSION.SDK_INT >= 26 ? c.e(location) : a(location, f9066c);
    }

    public static boolean o(@NonNull Location location) {
        return Build.VERSION.SDK_INT >= 26 ? c.f(location) : a(location, f9065b);
    }

    public static boolean p(@NonNull Location location) {
        return b.a(location);
    }

    private static void q(@NonNull Location location, String str) {
        Bundle extras = location.getExtras();
        if (extras != null) {
            extras.remove(str);
            if (extras.isEmpty()) {
                location.setExtras((Bundle) null);
            }
        }
    }

    public static void r(@NonNull Location location) {
        q(location, f9068e);
    }

    public static void s(@NonNull Location location) {
        q(location, f9069f);
    }

    public static void t(@NonNull Location location, float f10) {
        if (Build.VERSION.SDK_INT >= 26) {
            c.g(location, f10);
        } else {
            g(location).putFloat(f9067d, f10);
        }
    }

    public static void u(@NonNull Location location, boolean z10) {
        try {
            h().invoke(location, new Object[]{Boolean.valueOf(z10)});
        } catch (NoSuchMethodException e10) {
            NoSuchMethodError noSuchMethodError = new NoSuchMethodError();
            noSuchMethodError.initCause(e10);
            throw noSuchMethodError;
        } catch (IllegalAccessException e11) {
            IllegalAccessError illegalAccessError = new IllegalAccessError();
            illegalAccessError.initCause(e11);
            throw illegalAccessError;
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    public static void v(@NonNull Location location, @FloatRange(from = 0.0d) float f10) {
        g(location).putFloat(f9069f, f10);
    }

    public static void w(@NonNull Location location, double d10) {
        g(location).putDouble(f9068e, d10);
    }

    public static void x(@NonNull Location location, float f10) {
        if (Build.VERSION.SDK_INT >= 26) {
            c.h(location, f10);
        } else {
            g(location).putFloat(f9066c, f10);
        }
    }

    public static void y(@NonNull Location location, float f10) {
        if (Build.VERSION.SDK_INT >= 26) {
            c.i(location, f10);
        } else {
            g(location).putFloat(f9065b, f10);
        }
    }
}
