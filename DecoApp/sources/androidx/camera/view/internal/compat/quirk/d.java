package androidx.camera.view.internal.compat.quirk;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.z1;

@RequiresApi(21)
public class d implements z1 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5280a = "SAMSUNG";

    /* renamed from: b  reason: collision with root package name */
    private static final String f5281b = "F2Q";

    /* renamed from: c  reason: collision with root package name */
    private static final String f5282c = "Q2Q";

    /* renamed from: d  reason: collision with root package name */
    private static final String f5283d = "OPPO";

    /* renamed from: e  reason: collision with root package name */
    private static final String f5284e = "OP4E75L1";

    /* renamed from: f  reason: collision with root package name */
    private static final String f5285f = "LENOVO";

    /* renamed from: g  reason: collision with root package name */
    private static final String f5286g = "Q706F";

    private static boolean a() {
        return f5285f.equalsIgnoreCase(Build.MANUFACTURER) && f5286g.equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean b() {
        return "OPPO".equalsIgnoreCase(Build.MANUFACTURER) && f5284e.equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean c() {
        if (f5280a.equalsIgnoreCase(Build.MANUFACTURER)) {
            String str = Build.DEVICE;
            if (f5281b.equalsIgnoreCase(str) || f5282c.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    static boolean d() {
        return Build.VERSION.SDK_INT < 33 && (c() || b() || a());
    }
}
