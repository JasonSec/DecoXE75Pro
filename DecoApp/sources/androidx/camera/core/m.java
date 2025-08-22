package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.CameraConfig;
import androidx.camera.core.impl.CameraInternal;
import java.util.LinkedHashSet;

@RequiresApi(21)
public interface m {
    @NonNull
    CameraControl b();

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    CameraConfig c();

    @NonNull
    CameraInfo d();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    void e(@Nullable CameraConfig cameraConfig);

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    LinkedHashSet<CameraInternal> g();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    boolean o(@NonNull UseCase... useCaseArr) {
        return true;
    }
}
