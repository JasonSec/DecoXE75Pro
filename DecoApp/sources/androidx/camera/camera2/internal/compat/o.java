package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import androidx.camera.camera2.internal.compat.d;

public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d.c f3016a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f3017b;

    public /* synthetic */ o(d.c cVar, CameraCaptureSession cameraCaptureSession) {
        this.f3016a = cVar;
        this.f3017b = cameraCaptureSession;
    }

    public final void run() {
        this.f3016a.h(this.f3017b);
    }
}
