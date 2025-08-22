package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCharacteristics;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.Set;

@RequiresApi(28)
class z extends a0 {
    z(@NonNull CameraCharacteristics cameraCharacteristics) {
        super(cameraCharacteristics);
    }

    @NonNull
    public Set<String> c() {
        return this.f2953a.getPhysicalCameraIds();
    }
}
