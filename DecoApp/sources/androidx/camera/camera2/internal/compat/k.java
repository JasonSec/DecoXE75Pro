package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.d;

public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d.b f3000a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f3001b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CaptureRequest f3002c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ CaptureFailure f3003d;

    public /* synthetic */ k(d.b bVar, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        this.f3000a = bVar;
        this.f3001b = cameraCaptureSession;
        this.f3002c = captureRequest;
        this.f3003d = captureFailure;
    }

    public final void run() {
        this.f3000a.j(this.f3001b, this.f3002c, this.f3003d);
    }
}
