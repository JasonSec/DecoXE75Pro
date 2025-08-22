package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.j2;
import androidx.camera.core.impl.o;
import androidx.core.util.r;

@RequiresApi(21)
final class x1 extends CameraCaptureSession.CaptureCallback {

    /* renamed from: a  reason: collision with root package name */
    private final o f3470a;

    x1(o oVar) {
        if (oVar != null) {
            this.f3470a = oVar;
            return;
        }
        throw new NullPointerException("cameraCaptureCallback is null");
    }

    public void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        j2 j2Var;
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        Object tag = captureRequest.getTag();
        if (tag != null) {
            r.b(tag instanceof j2, "The tagBundle object from the CaptureResult is not a TagBundle object.");
            j2Var = (j2) tag;
        } else {
            j2Var = j2.b();
        }
        this.f3470a.b(new i(j2Var, totalCaptureResult));
    }

    public void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        this.f3470a.c(new CameraCaptureFailure(CameraCaptureFailure.Reason.ERROR));
    }
}
