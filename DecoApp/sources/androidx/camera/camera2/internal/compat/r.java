package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.d;

public final /* synthetic */ class r implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d.c f3094a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f3095b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Surface f3096c;

    public /* synthetic */ r(d.c cVar, CameraCaptureSession cameraCaptureSession, Surface surface) {
        this.f3094a = cVar;
        this.f3095b = cameraCaptureSession;
        this.f3096c = surface;
    }

    public final void run() {
        this.f3094a.n(this.f3095b, this.f3096c);
    }
}
