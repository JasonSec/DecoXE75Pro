package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.core.internal.compat.quirk.e;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

@RequiresApi(21)
public final class x implements e {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<String> f3092a = new HashSet(Arrays.asList(new String[]{"heroqltevzw", "heroqltetmo", "k61v1_basic_ref"}));

    static boolean a(@NonNull b0 b0Var) {
        return f3092a.contains(Build.DEVICE.toLowerCase(Locale.US));
    }
}
