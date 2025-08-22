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
public class t implements f0 {

    /* renamed from: a  reason: collision with root package name */
    private static final List<String> f3087a = Arrays.asList(new String[]{"itel w6004"});

    /* renamed from: b  reason: collision with root package name */
    private static final List<String> f3088b = Arrays.asList(new String[]{"sm-j700f", "sm-j710f"});

    static boolean a(@NonNull b0 b0Var) {
        List<String> list = f3088b;
        String str = Build.MODEL;
        Locale locale = Locale.US;
        return (list.contains(str.toLowerCase(locale)) && ((Integer) b0Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) || f3087a.contains(str.toLowerCase(locale));
    }
}
