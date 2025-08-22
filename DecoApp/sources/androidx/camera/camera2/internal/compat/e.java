package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import androidx.camera.camera2.internal.compat.d;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d.b f2968a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f2969b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2970c;

    public /* synthetic */ e(d.b bVar, CameraCaptureSession cameraCaptureSession, int i10) {
        this.f2968a = bVar;
        this.f2969b = cameraCaptureSession;
        this.f2970c = i10;
    }

    public final void run() {
        this.f2968a.l(this.f2969b, this.f2970c);
    }
}
