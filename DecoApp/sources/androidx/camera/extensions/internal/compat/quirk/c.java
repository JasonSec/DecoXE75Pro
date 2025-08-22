package androidx.camera.extensions.internal.compat.quirk;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.z1;
import androidx.camera.extensions.internal.i;
import androidx.camera.extensions.internal.o;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;

@RequiresApi(21)
public class c implements z1 {

    /* renamed from: a  reason: collision with root package name */
    private boolean f5017a = a();

    private static boolean a() {
        if (i.b().compareTo(o.f5069c) < 0) {
            return false;
        }
        return i.d();
    }

    private static boolean b() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "smith".equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean c() {
        return "google".equalsIgnoreCase(Build.BRAND) && "redfin".equalsIgnoreCase(Build.DEVICE);
    }

    static boolean d() {
        return c() || b() || a();
    }

    public boolean e(@NonNull String str, int i10) {
        if (c() && !this.f5017a) {
            return true;
        }
        if (b()) {
            return ("0".equals(str) || TerminalMeta.ANDROID.equals(str)) && 1 == i10;
        }
        return false;
    }
}
