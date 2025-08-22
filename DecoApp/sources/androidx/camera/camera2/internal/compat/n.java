package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import androidx.camera.camera2.internal.compat.d;

public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d.c f3012a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f3013b;

    public /* synthetic */ n(d.c cVar, CameraCaptureSession cameraCaptureSession) {
        this.f3012a = cVar;
        this.f3013b = cameraCaptureSession;
    }

    public final void run() {
        this.f3012a.i(this.f3013b);
    }
}
