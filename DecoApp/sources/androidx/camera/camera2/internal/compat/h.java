package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import androidx.camera.camera2.internal.compat.d;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d.b f2987a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f2988b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CaptureRequest f2989c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ CaptureResult f2990d;

    public /* synthetic */ h(d.b bVar, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        this.f2987a = bVar;
        this.f2988b = cameraCaptureSession;
        this.f2989c = captureRequest;
        this.f2990d = captureResult;
    }

    public final void run() {
        this.f2987a.k(this.f2988b, this.f2989c, this.f2990d);
    }
}
