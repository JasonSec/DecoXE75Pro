package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.o;

@RequiresApi(21)
final class y1 extends o {

    /* renamed from: a  reason: collision with root package name */
    private final CameraCaptureSession.CaptureCallback f3543a;

    private y1(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback != null) {
            this.f3543a = captureCallback;
            return;
        }
        throw new NullPointerException("captureCallback is null");
    }

    static y1 d(CameraCaptureSession.CaptureCallback captureCallback) {
        return new y1(captureCallback);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public CameraCaptureSession.CaptureCallback e() {
        return this.f3543a;
    }
}
