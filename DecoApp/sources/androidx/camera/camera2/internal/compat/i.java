package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.compat.d;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d.b f2991a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f2992b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CaptureRequest f2993c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TotalCaptureResult f2994d;

    public /* synthetic */ i(d.b bVar, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        this.f2991a = bVar;
        this.f2992b = cameraCaptureSession;
        this.f2993c = captureRequest;
        this.f2994d = totalCaptureResult;
    }

    public final void run() {
        this.f2991a.i(this.f2992b, this.f2993c, this.f2994d);
    }
}
