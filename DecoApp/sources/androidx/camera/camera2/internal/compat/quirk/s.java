package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.core.impl.z1;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@RequiresApi(21)
public class s implements z1 {

    /* renamed from: a  reason: collision with root package name */
    private static final List<String> f3086a = Arrays.asList(new String[]{"sm-j700f", "sm-j710f"});

    static boolean a(@NonNull b0 b0Var) {
        return f3086a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) b0Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
