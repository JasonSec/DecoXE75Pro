package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import androidx.camera.camera2.internal.compat.d;

public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d.c f3020a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f3021b;

    public /* synthetic */ p(d.c cVar, CameraCaptureSession cameraCaptureSession) {
        this.f3020a = cVar;
        this.f3021b = cameraCaptureSession;
    }

    public final void run() {
        this.f3020a.k(this.f3021b);
    }
}
