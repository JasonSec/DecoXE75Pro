package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.b0;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@RequiresApi(21)
public class r implements f0 {

    /* renamed from: a  reason: collision with root package name */
    private static final List<String> f3085a = Arrays.asList(new String[]{"PIXEL 3A", "PIXEL 3A XL"});

    static boolean a(@NonNull b0 b0Var) {
        return f3085a.contains(Build.MODEL.toUpperCase(Locale.US)) && ((Integer) b0Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 1;
    }
}
