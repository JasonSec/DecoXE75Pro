package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.z1;
import java.util.Arrays;
import java.util.List;

@RequiresApi(21)
public class y implements z1 {

    /* renamed from: a  reason: collision with root package name */
    private static final List<String> f3093a = Arrays.asList(new String[]{"NEXUS 4"});

    static boolean b() {
        "GOOGLE".equalsIgnoreCase(Build.BRAND);
        return false;
    }

    public int a() {
        return 2;
    }
}
