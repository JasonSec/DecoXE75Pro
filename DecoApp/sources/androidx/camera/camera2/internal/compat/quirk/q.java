package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.z1;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

@RequiresApi(21)
public class q implements z1 {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<Pair<String, String>> f3084a = new HashSet(Arrays.asList(new Pair[]{new Pair("sprd", "lemp")}));

    static boolean a() {
        Set<Pair<String, String>> set = f3084a;
        String str = Build.MANUFACTURER;
        Locale locale = Locale.US;
        return set.contains(new Pair(str.toLowerCase(locale), Build.MODEL.toLowerCase(locale)));
    }
}
