package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.z1;
import java.util.Arrays;
import java.util.List;

@RequiresApi(21)
public class u implements z1 {

    /* renamed from: a  reason: collision with root package name */
    public static final List<String> f3089a = Arrays.asList(new String[]{"Pixel 2", "Pixel 2 XL", "Pixel 3", "Pixel 3 XL"});

    static boolean a() {
        return f3089a.contains(Build.MODEL) && "Google".equals(Build.MANUFACTURER) && Build.VERSION.SDK_INT >= 26;
    }
}
