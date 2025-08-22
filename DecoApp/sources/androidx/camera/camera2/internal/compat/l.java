package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import androidx.camera.camera2.internal.compat.d;

public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d.c f3004a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f3005b;

    public /* synthetic */ l(d.c cVar, CameraCaptureSession cameraCaptureSession) {
        this.f3004a = cVar;
        this.f3005b = cameraCaptureSession;
    }

    public final void run() {
        this.f3004a.l(this.f3005b);
    }
}
