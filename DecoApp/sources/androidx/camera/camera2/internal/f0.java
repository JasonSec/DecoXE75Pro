package androidx.camera.camera2.internal;

import android.graphics.SurfaceTexture;
import android.view.Surface;

public final /* synthetic */ class f0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Surface f3171a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f3172b;

    public /* synthetic */ f0(Surface surface, SurfaceTexture surfaceTexture) {
        this.f3171a = surface;
        this.f3172b = surfaceTexture;
    }

    public final void run() {
        Camera2CameraImpl.a0(this.f3171a, this.f3172b);
    }
}
