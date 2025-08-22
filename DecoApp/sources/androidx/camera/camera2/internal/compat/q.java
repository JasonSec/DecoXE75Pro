package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import androidx.camera.camera2.internal.compat.d;

public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d.c f3067a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f3068b;

    public /* synthetic */ q(d.c cVar, CameraCaptureSession cameraCaptureSession) {
        this.f3067a = cVar;
        this.f3068b = cameraCaptureSession;
    }

    public final void run() {
        this.f3067a.m(this.f3068b);
    }
}
