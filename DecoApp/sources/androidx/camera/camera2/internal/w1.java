package androidx.camera.camera2.internal;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;

@RequiresApi(21)
public final class w1 {
    private w1() {
    }

    @NonNull
    public static CameraUnavailableException a(@NonNull CameraAccessExceptionCompat cameraAccessExceptionCompat) {
        int reason = cameraAccessExceptionCompat.getReason();
        int i10 = 1;
        if (reason != 1) {
            i10 = 2;
            if (reason != 2) {
                i10 = 3;
                if (reason != 3) {
                    i10 = 4;
                    if (reason != 4) {
                        i10 = 5;
                        if (reason != 5) {
                            i10 = reason != 10001 ? 0 : 6;
                        }
                    }
                }
            }
        }
        return new CameraUnavailableException(i10, (Throwable) cameraAccessExceptionCompat);
    }
}
