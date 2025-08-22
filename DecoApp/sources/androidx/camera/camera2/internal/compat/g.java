package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import androidx.camera.camera2.internal.compat.d;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d.b f2980a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f2981b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2982c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f2983d;

    public /* synthetic */ g(d.b bVar, CameraCaptureSession cameraCaptureSession, int i10, long j10) {
        this.f2980a = bVar;
        this.f2981b = cameraCaptureSession;
        this.f2982c = i10;
        this.f2983d = j10;
    }

    public final void run() {
        this.f2980a.m(this.f2981b, this.f2982c, this.f2983d);
    }
}
