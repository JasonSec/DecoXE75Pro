package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.z1;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@RequiresApi(21)
public class e0 implements z1 {

    /* renamed from: a  reason: collision with root package name */
    public static final List<String> f3073a = Arrays.asList(new String[]{"mi a1", "mi a2", "mi a2 lite", "redmi 4x", "redmi 5a", "redmi 6 pro"});

    static boolean a() {
        return f3073a.contains(Build.MODEL.toLowerCase(Locale.US));
    }
}
