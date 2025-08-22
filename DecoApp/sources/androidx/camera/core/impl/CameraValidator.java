package androidx.camera.core.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.y1;

@RequiresApi(21)
public final class CameraValidator {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4135a = "CameraValidator";

    public static class CameraIdListIncorrectException extends Exception {
        public CameraIdListIncorrectException(@Nullable String str, @Nullable Throwable th2) {
            super(str, th2);
        }
    }

    private CameraValidator() {
    }

    public static void a(@NonNull Context context, @NonNull e0 e0Var, @Nullable CameraSelector cameraSelector) throws CameraIdListIncorrectException {
        Integer num;
        if (cameraSelector != null) {
            try {
                num = cameraSelector.d();
                if (num == null) {
                    y1.p(f4135a, "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e10) {
                y1.d(f4135a, "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e10);
                return;
            }
        } else {
            num = null;
        }
        y1.a(f4135a, "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + num);
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (cameraSelector == null || num.intValue() == 1)) {
                CameraSelector.f3608e.e(e0Var.f());
            }
            if (!packageManager.hasSystemFeature("android.hardware.camera.front")) {
                return;
            }
            if (cameraSelector == null || num.intValue() == 0) {
                CameraSelector.f3607d.e(e0Var.f());
            }
        } catch (IllegalArgumentException e11) {
            y1.c(f4135a, "Camera LensFacing verification failed, existing cameras: " + e0Var.f());
            throw new CameraIdListIncorrectException("Expected camera missing from device.", e11);
        }
    }
}
