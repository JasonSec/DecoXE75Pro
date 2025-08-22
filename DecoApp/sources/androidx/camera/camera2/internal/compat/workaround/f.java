package androidx.camera.camera2.internal.compat.workaround;

import android.hardware.camera2.CameraCharacteristics;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.camera2.internal.compat.quirk.l;
import androidx.camera.camera2.internal.compat.quirk.q;
import androidx.camera.core.y1;
import java.nio.BufferUnderflowException;

@RequiresApi(21)
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private static final String f3112a = "FlashAvailability";

    private f() {
    }

    private static boolean a(@NonNull b0 b0Var) {
        Boolean bool = (Boolean) b0Var.a(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        if (bool == null) {
            y1.p(f3112a, "Characteristics did not contain key FLASH_INFO_AVAILABLE. Flash is not available.");
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private static boolean b(@NonNull b0 b0Var) {
        try {
            return a(b0Var);
        } catch (BufferUnderflowException unused) {
            return false;
        }
    }

    public static boolean c(@NonNull b0 b0Var) {
        Class cls = q.class;
        if (l.a(cls) == null) {
            return a(b0Var);
        }
        y1.a(f3112a, "Device has quirk " + cls.getSimpleName() + ". Checking for flash availability safely...");
        return b(b0Var);
    }
}
