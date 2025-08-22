package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCharacteristics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.b0;
import java.util.Collections;
import java.util.Set;

@RequiresApi(21)
class a0 implements b0.a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    protected final CameraCharacteristics f2953a;

    a0(@NonNull CameraCharacteristics cameraCharacteristics) {
        this.f2953a = cameraCharacteristics;
    }

    @NonNull
    public CameraCharacteristics a() {
        return this.f2953a;
    }

    @Nullable
    public <T> T b(@NonNull CameraCharacteristics.Key<T> key) {
        return this.f2953a.get(key);
    }

    @NonNull
    public Set<String> c() {
        return Collections.emptySet();
    }
}
