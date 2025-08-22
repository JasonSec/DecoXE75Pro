package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.z1;
import androidx.camera.core.y1;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import tl.y;

@RequiresApi(21)
public class n implements z1 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f3077a = "ExcludedSupportedSizesQuirk";

    @NonNull
    private List<Size> b(@NonNull String str, int i10) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && (i10 == 34 || i10 == 35)) {
            arrayList.add(new Size(720, 720));
            arrayList.add(new Size(400, 400));
        }
        return arrayList;
    }

    @NonNull
    private List<Size> c(@NonNull String str, int i10) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i10 == 256) {
            arrayList.add(new Size(4160, 3120));
            arrayList.add(new Size(4000, 3000));
        }
        return arrayList;
    }

    @NonNull
    private List<Size> d(@NonNull String str, int i10) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i10 == 256) {
            arrayList.add(new Size(4160, 3120));
            arrayList.add(new Size(4000, 3000));
        }
        return arrayList;
    }

    @NonNull
    private List<Size> e(@NonNull String str, int i10) {
        Size size;
        ArrayList arrayList = new ArrayList();
        if (!str.equals("0")) {
            if (str.equals(TerminalMeta.ANDROID) && (i10 == 34 || i10 == 35)) {
                arrayList.add(new Size(2576, 1932));
                arrayList.add(new Size(2560, 1440));
                arrayList.add(new Size(1920, 1920));
                arrayList.add(new Size(2048, y.f98327cd));
                arrayList.add(new Size(2048, 1152));
                size = new Size(1920, 1080);
            }
            return arrayList;
        } else if (i10 != 34) {
            if (i10 == 35) {
                arrayList.add(new Size(2048, y.f98327cd));
                arrayList.add(new Size(2048, 1152));
                size = new Size(1920, 1080);
            }
            return arrayList;
        } else {
            arrayList.add(new Size(4128, 3096));
            arrayList.add(new Size(4128, 2322));
            arrayList.add(new Size(3088, 3088));
            arrayList.add(new Size(3264, 2448));
            arrayList.add(new Size(3264, 1836));
            arrayList.add(new Size(2048, y.f98327cd));
            arrayList.add(new Size(2048, 1152));
            size = new Size(1920, 1080);
        }
        arrayList.add(size);
        return arrayList;
    }

    @NonNull
    private List<Size> f(@NonNull String str, int i10) {
        Size size;
        ArrayList arrayList = new ArrayList();
        if (!str.equals("0")) {
            if (str.equals(TerminalMeta.ANDROID) && (i10 == 34 || i10 == 35)) {
                arrayList.add(new Size(3264, 2448));
                arrayList.add(new Size(3264, 1836));
                arrayList.add(new Size(2448, 2448));
                arrayList.add(new Size(1920, 1920));
                arrayList.add(new Size(2048, y.f98327cd));
                arrayList.add(new Size(2048, 1152));
                size = new Size(1920, 1080);
            }
            return arrayList;
        } else if (i10 != 34) {
            if (i10 == 35) {
                arrayList.add(new Size(4128, 2322));
                arrayList.add(new Size(3088, 3088));
                arrayList.add(new Size(3264, 2448));
                arrayList.add(new Size(3264, 1836));
                arrayList.add(new Size(2048, y.f98327cd));
                arrayList.add(new Size(2048, 1152));
                size = new Size(1920, 1080);
            }
            return arrayList;
        } else {
            arrayList.add(new Size(4128, 3096));
            arrayList.add(new Size(4128, 2322));
            arrayList.add(new Size(3088, 3088));
            arrayList.add(new Size(3264, 2448));
            arrayList.add(new Size(3264, 1836));
            arrayList.add(new Size(2048, y.f98327cd));
            arrayList.add(new Size(2048, 1152));
            size = new Size(1920, 1080);
        }
        arrayList.add(size);
        return arrayList;
    }

    private static boolean g() {
        return "HUAWEI".equalsIgnoreCase(Build.BRAND) && "HWANE".equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean h() {
        return "OnePlus".equalsIgnoreCase(Build.BRAND) && "OnePlus6".equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean i() {
        return "OnePlus".equalsIgnoreCase(Build.BRAND) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean j() {
        String str = Build.BRAND;
        Locale locale = Locale.US;
        return "SAMSUNG".equalsIgnoreCase(str.toUpperCase(locale)) && "J7XELTE".equalsIgnoreCase(Build.DEVICE.toUpperCase(locale)) && Build.VERSION.SDK_INT >= 27;
    }

    private static boolean k() {
        String str = Build.BRAND;
        Locale locale = Locale.US;
        return "SAMSUNG".equalsIgnoreCase(str.toUpperCase(locale)) && "ON7XELTE".equalsIgnoreCase(Build.DEVICE.toUpperCase(locale)) && Build.VERSION.SDK_INT >= 27;
    }

    static boolean l() {
        return h() || i() || g() || k() || j();
    }

    @NonNull
    public List<Size> a(@NonNull String str, int i10) {
        if (h()) {
            return c(str, i10);
        }
        if (i()) {
            return d(str, i10);
        }
        if (g()) {
            return b(str, i10);
        }
        if (k()) {
            return f(str, i10);
        }
        if (j()) {
            return e(str, i10);
        }
        y1.p(f3077a, "Cannot retrieve list of supported sizes to exclude on this device.");
        return Collections.emptyList();
    }
}
