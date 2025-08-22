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
public class w implements f0 {

    /* renamed from: a  reason: collision with root package name */
    public static final List<String> f3091a = Arrays.asList(new String[]{"sm-a260f", "sm-j530f", "sm-j600g", "sm-j701f", "sm-g610f", "sm-j710mn"});

    static boolean a(@NonNull b0 b0Var) {
        return f3091a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) b0Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 1;
    }
}
