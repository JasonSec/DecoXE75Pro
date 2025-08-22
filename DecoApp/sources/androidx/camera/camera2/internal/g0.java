package androidx.camera.camera2.internal;

import androidx.camera.core.impl.DeferrableSurface;

public final /* synthetic */ class g0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Camera2CameraImpl f3187a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CaptureSession f3188b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DeferrableSurface f3189c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Runnable f3190d;

    public /* synthetic */ g0(Camera2CameraImpl camera2CameraImpl, CaptureSession captureSession, DeferrableSurface deferrableSurface, Runnable runnable) {
        this.f3187a = camera2CameraImpl;
        this.f3188b = captureSession;
        this.f3189c = deferrableSurface;
        this.f3190d = runnable;
    }

    public final void run() {
        this.f3187a.b0(this.f3188b, this.f3189c, this.f3190d);
    }
}
