package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.z1;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@RequiresApi(21)
public class k implements z1 {

    /* renamed from: a  reason: collision with root package name */
    static final List<String> f3075a = Arrays.asList(new String[]{"SM-A3000", "SM-A3009", "SM-A300F", "SM-A300FU", "SM-A300G", "SM-A300H", "SM-A300M", "SM-A300X", "SM-A300XU", "SM-A300XZ", "SM-A300Y", "SM-A300YZ", "SM-J510FN", "5059X"});

    static boolean a() {
        return f3075a.contains(Build.MODEL.toUpperCase(Locale.US));
    }
}
