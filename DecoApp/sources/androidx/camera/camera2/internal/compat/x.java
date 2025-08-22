package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.d;
import androidx.core.util.r;
import java.util.List;
import java.util.concurrent.Executor;

@RequiresApi(21)
class x implements d.a {

    /* renamed from: a  reason: collision with root package name */
    final CameraCaptureSession f3140a;

    /* renamed from: b  reason: collision with root package name */
    final Object f3141b;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        final Handler f3142a;

        a(@NonNull Handler handler) {
            this.f3142a = handler;
        }
    }

    x(@NonNull CameraCaptureSession cameraCaptureSession, @Nullable Object obj) {
        this.f3140a = (CameraCaptureSession) r.l(cameraCaptureSession);
        this.f3141b = obj;
    }

    static d.a b(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull Handler handler) {
        return new x(cameraCaptureSession, new a(handler));
    }

    @NonNull
    public CameraCaptureSession a() {
        return this.f3140a;
    }

    public int d(@NonNull List<CaptureRequest> list, @NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f3140a.captureBurst(list, new d.b(executor, captureCallback), ((a) this.f3141b).f3142a);
    }

    public int e(@NonNull List<CaptureRequest> list, @NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f3140a.setRepeatingBurst(list, new d.b(executor, captureCallback), ((a) this.f3141b).f3142a);
    }

    public int f(@NonNull CaptureRequest captureRequest, @NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f3140a.setRepeatingRequest(captureRequest, new d.b(executor, captureCallback), ((a) this.f3141b).f3142a);
    }

    public int g(@NonNull CaptureRequest captureRequest, @NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f3140a.capture(captureRequest, new d.b(executor, captureCallback), ((a) this.f3141b).f3142a);
    }
}
