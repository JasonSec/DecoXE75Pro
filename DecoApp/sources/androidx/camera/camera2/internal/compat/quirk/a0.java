package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.z1;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@RequiresApi(21)
public class a0 implements z1 {

    /* renamed from: a  reason: collision with root package name */
    private static final List<String> f3070a = Arrays.asList(new String[]{"sunfish", "bramble", "redfin", "barbet"});

    static boolean a() {
        return "Google".equals(Build.MANUFACTURER) && f3070a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()));
    }
}
