package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.view.Display;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.r;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    private static final int f9942a = 3840;

    /* renamed from: b  reason: collision with root package name */
    private static final int f9943b = 2160;

    @RequiresApi(17)
    static class a {
        private a() {
        }

        static void a(Display display, Point point) {
            display.getRealSize(point);
        }
    }

    @RequiresApi(23)
    static class b {
        private b() {
        }

        @NonNull
        static c a(@NonNull Context context, @NonNull Display display) {
            Display.Mode mode = display.getMode();
            Point a10 = p.a(context, display);
            return (a10 == null || d(mode, a10)) ? new c(mode, true) : new c(mode, a10);
        }

        @SuppressLint({"ArrayReturn"})
        @NonNull
        public static c[] b(@NonNull Context context, @NonNull Display display) {
            Display.Mode[] supportedModes = display.getSupportedModes();
            c[] cVarArr = new c[supportedModes.length];
            Display.Mode mode = display.getMode();
            Point a10 = p.a(context, display);
            if (a10 == null || d(mode, a10)) {
                for (int i10 = 0; i10 < supportedModes.length; i10++) {
                    cVarArr[i10] = new c(supportedModes[i10], e(supportedModes[i10], mode));
                }
            } else {
                for (int i11 = 0; i11 < supportedModes.length; i11++) {
                    cVarArr[i11] = e(supportedModes[i11], mode) ? new c(supportedModes[i11], a10) : new c(supportedModes[i11], false);
                }
            }
            return cVarArr;
        }

        static boolean c(@NonNull Display display) {
            Display.Mode mode = display.getMode();
            for (Display.Mode mode2 : display.getSupportedModes()) {
                if (mode.getPhysicalHeight() < mode2.getPhysicalHeight() || mode.getPhysicalWidth() < mode2.getPhysicalWidth()) {
                    return false;
                }
            }
            return true;
        }

        static boolean d(Display.Mode mode, Point point) {
            return (mode.getPhysicalWidth() == point.x && mode.getPhysicalHeight() == point.y) || (mode.getPhysicalWidth() == point.y && mode.getPhysicalHeight() == point.x);
        }

        static boolean e(Display.Mode mode, Display.Mode mode2) {
            return mode.getPhysicalWidth() == mode2.getPhysicalWidth() && mode.getPhysicalHeight() == mode2.getPhysicalHeight();
        }
    }

    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final Display.Mode f9944a;

        /* renamed from: b  reason: collision with root package name */
        private final Point f9945b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f9946c;

        @RequiresApi(23)
        static class a {
            private a() {
            }

            @DoNotInline
            static int a(Display.Mode mode) {
                return mode.getPhysicalHeight();
            }

            @DoNotInline
            static int b(Display.Mode mode) {
                return mode.getPhysicalWidth();
            }
        }

        c(@NonNull Point point) {
            r.m(point, "physicalSize == null");
            this.f9945b = point;
            this.f9944a = null;
            this.f9946c = true;
        }

        @RequiresApi(23)
        c(@NonNull Display.Mode mode, @NonNull Point point) {
            r.m(mode, "mode == null, can't wrap a null reference");
            r.m(point, "physicalSize == null");
            this.f9945b = point;
            this.f9944a = mode;
            this.f9946c = true;
        }

        @RequiresApi(23)
        c(@NonNull Display.Mode mode, boolean z10) {
            r.m(mode, "mode == null, can't wrap a null reference");
            this.f9945b = new Point(a.b(mode), a.a(mode));
            this.f9944a = mode;
            this.f9946c = z10;
        }

        public int a() {
            return this.f9945b.y;
        }

        public int b() {
            return this.f9945b.x;
        }

        @Deprecated
        public boolean c() {
            return this.f9946c;
        }

        @RequiresApi(23)
        @Nullable
        public Display.Mode d() {
            return this.f9944a;
        }
    }

    private p() {
    }

    static Point a(@NonNull Context context, @NonNull Display display) {
        Point j10 = j(Build.VERSION.SDK_INT < 28 ? "sys.display-size" : "vendor.display-size", display);
        if (j10 != null) {
            return j10;
        }
        if (!g(context) || !f(display)) {
            return null;
        }
        return new Point(f9942a, f9943b);
    }

    @NonNull
    private static Point b(@NonNull Context context, @NonNull Display display) {
        Point a10 = a(context, display);
        if (a10 != null) {
            return a10;
        }
        Point point = new Point();
        a.a(display, point);
        return point;
    }

    @NonNull
    public static c c(@NonNull Context context, @NonNull Display display) {
        return b.a(context, display);
    }

    @SuppressLint({"ArrayReturn"})
    @NonNull
    public static c[] d(@NonNull Context context, @NonNull Display display) {
        return b.b(context, display);
    }

    @Nullable
    private static String e(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", new Class[]{String.class}).invoke(cls, new Object[]{str});
        } catch (Exception unused) {
            return null;
        }
    }

    static boolean f(@NonNull Display display) {
        return b.c(display);
    }

    private static boolean g(@NonNull Context context) {
        return h(context) && "Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd");
    }

    private static boolean h(@NonNull Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    private static Point i(@NonNull String str) throws NumberFormatException {
        String[] split = str.trim().split("x", -1);
        if (split.length == 2) {
            int parseInt = Integer.parseInt(split[0]);
            int parseInt2 = Integer.parseInt(split[1]);
            if (parseInt > 0 && parseInt2 > 0) {
                return new Point(parseInt, parseInt2);
            }
        }
        throw new NumberFormatException();
    }

    @Nullable
    private static Point j(@NonNull String str, @NonNull Display display) {
        if (display.getDisplayId() != 0) {
            return null;
        }
        String e10 = e(str);
        if (!TextUtils.isEmpty(e10) && e10 != null) {
            try {
                return i(e10);
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }
}
