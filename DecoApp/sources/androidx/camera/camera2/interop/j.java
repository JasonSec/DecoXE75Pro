package androidx.camera.camera2.interop;

import android.hardware.camera2.CameraCharacteristics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.camera2.internal.t0;
import androidx.camera.core.CameraInfo;
import androidx.core.util.r;
import java.util.Map;

@RequiresApi(21)
@ExperimentalCamera2Interop
public final class j {

    /* renamed from: b  reason: collision with root package name */
    private static final String f3582b = "Camera2CameraInfo";

    /* renamed from: a  reason: collision with root package name */
    private final t0 f3583a;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public j(@NonNull t0 t0Var) {
        this.f3583a = t0Var;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static CameraCharacteristics a(@NonNull CameraInfo cameraInfo) {
        r.o(cameraInfo instanceof t0, "CameraInfo does not contain any Camera2 information.");
        return ((t0) cameraInfo).w().d();
    }

    @NonNull
    public static j b(@NonNull CameraInfo cameraInfo) {
        r.b(cameraInfo instanceof t0, "CameraInfo doesn't contain Camera2 implementation.");
        return ((t0) cameraInfo).v();
    }

    @Nullable
    public <T> T c(@NonNull CameraCharacteristics.Key<T> key) {
        return this.f3583a.w().a(key);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Map<String, CameraCharacteristics> d() {
        return this.f3583a.x();
    }

    @NonNull
    public String e() {
        return this.f3583a.b();
    }
}
