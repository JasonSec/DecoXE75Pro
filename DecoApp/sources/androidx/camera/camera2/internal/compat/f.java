package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.d;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d.b f2973a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f2974b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CaptureRequest f2975c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Surface f2976d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f2977e;

    public /* synthetic */ f(d.b bVar, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j10) {
        this.f2973a = bVar;
        this.f2974b = cameraCaptureSession;
        this.f2975c = captureRequest;
        this.f2976d = surface;
        this.f2977e = j10;
    }

    public final void run() {
        this.f2973a.h(this.f2974b, this.f2975c, this.f2976d, this.f2977e);
    }
}
