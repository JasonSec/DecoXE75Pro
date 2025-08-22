package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraDevice;
import androidx.camera.camera2.internal.compat.c0;

public final /* synthetic */ class e0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c0.b f2971a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraDevice f2972b;

    public /* synthetic */ e0(c0.b bVar, CameraDevice cameraDevice) {
        this.f2971a = bVar;
        this.f2972b = cameraDevice;
    }

    public final void run() {
        this.f2971a.f(this.f2972b);
    }
}
