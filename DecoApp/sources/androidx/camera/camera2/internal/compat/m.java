package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import androidx.camera.camera2.internal.compat.d;

public final /* synthetic */ class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d.c f3009a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f3010b;

    public /* synthetic */ m(d.c cVar, CameraCaptureSession cameraCaptureSession) {
        this.f3009a = cVar;
        this.f3010b = cameraCaptureSession;
    }

    public final void run() {
        this.f3009a.j(this.f3010b);
    }
}
