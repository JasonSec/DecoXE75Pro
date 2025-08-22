package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraDevice;
import androidx.camera.camera2.internal.compat.c0;

public final /* synthetic */ class g0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c0.b f2984a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraDevice f2985b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2986c;

    public /* synthetic */ g0(c0.b bVar, CameraDevice cameraDevice, int i10) {
        this.f2984a = bVar;
        this.f2985b = cameraDevice;
        this.f2986c = i10;
    }

    public final void run() {
        this.f2984a.g(this.f2985b, this.f2986c);
    }
}
