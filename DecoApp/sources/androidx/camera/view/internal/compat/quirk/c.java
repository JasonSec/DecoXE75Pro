package androidx.camera.view.internal.compat.quirk;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.z1;

@RequiresApi(21)
public class c implements z1 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5278a = "XIAOMI";

    /* renamed from: b  reason: collision with root package name */
    private static final String f5279b = "M2101K7AG";

    static boolean a() {
        return f5278a.equalsIgnoreCase(Build.MANUFACTURER) && f5279b.equalsIgnoreCase(Build.MODEL);
    }
}
