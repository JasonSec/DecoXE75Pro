package androidx.camera.camera2.internal;

import androidx.camera.core.impl.DeferrableSurface;

public final /* synthetic */ class d3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DeferrableSurface f3152a;

    public /* synthetic */ d3(DeferrableSurface deferrableSurface) {
        this.f3152a = deferrableSurface;
    }

    public final void run() {
        ProcessingCaptureSession.f2891s.remove(this.f3152a);
    }
}
