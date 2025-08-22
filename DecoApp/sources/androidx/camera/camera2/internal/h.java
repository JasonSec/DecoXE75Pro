package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureFailure;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.CameraCaptureFailure;

@RequiresApi(21)
public final class h extends CameraCaptureFailure {

    /* renamed from: b  reason: collision with root package name */
    private final CaptureFailure f3209b;

    public h(@NonNull CameraCaptureFailure.Reason reason, @NonNull CaptureFailure captureFailure) {
        super(reason);
        this.f3209b = captureFailure;
    }

    @NonNull
    public CaptureFailure b() {
        return this.f3209b;
    }
}
