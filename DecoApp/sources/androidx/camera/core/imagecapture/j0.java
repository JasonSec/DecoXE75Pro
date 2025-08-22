package androidx.camera.core.imagecapture;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.q1;

interface j0 {
    @MainThread
    void a(@NonNull ImageCapture.p pVar);

    @MainThread
    void b(@NonNull ImageCaptureException imageCaptureException);

    @MainThread
    void c(@NonNull q1 q1Var);

    boolean d();

    @MainThread
    void e(@NonNull ImageCaptureException imageCaptureException);

    @MainThread
    void f();
}
