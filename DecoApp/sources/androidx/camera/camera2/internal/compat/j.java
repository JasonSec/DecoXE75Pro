package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.d;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d.b f2995a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f2996b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CaptureRequest f2997c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f2998d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f2999e;

    public /* synthetic */ j(d.b bVar, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
        this.f2995a = bVar;
        this.f2996b = cameraCaptureSession;
        this.f2997c = captureRequest;
        this.f2998d = j10;
        this.f2999e = j11;
    }

    public final void run() {
        this.f2995a.n(this.f2996b, this.f2997c, this.f2998d, this.f2999e);
    }
}
