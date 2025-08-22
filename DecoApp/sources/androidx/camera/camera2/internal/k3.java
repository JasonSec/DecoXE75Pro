package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.d;
import java.util.List;
import java.util.concurrent.Executor;

@RequiresApi(21)
public interface k3 {

    public static abstract class a {
        /* access modifiers changed from: package-private */
        public void A(@NonNull k3 k3Var) {
        }

        /* access modifiers changed from: package-private */
        @RequiresApi(api = 23)
        public void B(@NonNull k3 k3Var, @NonNull Surface surface) {
        }

        /* access modifiers changed from: package-private */
        public void u(@NonNull k3 k3Var) {
        }

        /* access modifiers changed from: package-private */
        @RequiresApi(api = 26)
        public void v(@NonNull k3 k3Var) {
        }

        public void w(@NonNull k3 k3Var) {
        }

        public void x(@NonNull k3 k3Var) {
        }

        /* access modifiers changed from: package-private */
        public void y(@NonNull k3 k3Var) {
        }

        /* access modifiers changed from: package-private */
        public void z(@NonNull k3 k3Var) {
        }
    }

    void b() throws CameraAccessException;

    void c() throws CameraAccessException;

    void close();

    int d(@NonNull List<CaptureRequest> list, @NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int e(@NonNull List<CaptureRequest> list, @NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int f(@NonNull CaptureRequest captureRequest, @NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int g(@NonNull CaptureRequest captureRequest, @NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    @NonNull
    a h();

    void i();

    int j(@NonNull CaptureRequest captureRequest, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    @NonNull
    CameraDevice k();

    int l(@NonNull CaptureRequest captureRequest, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    @Nullable
    Surface p();

    int q(@NonNull List<CaptureRequest> list, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int r(@NonNull List<CaptureRequest> list, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    @NonNull
    d s();

    @NonNull
    e3.a<Void> t();
}
