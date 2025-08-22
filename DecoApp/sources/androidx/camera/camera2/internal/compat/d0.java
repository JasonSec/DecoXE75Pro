package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraDevice;
import androidx.camera.camera2.internal.compat.c0;

public final /* synthetic */ class d0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c0.b f2966a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraDevice f2967b;

    public /* synthetic */ d0(c0.b bVar, CameraDevice cameraDevice) {
        this.f2966a = bVar;
        this.f2967b = cameraDevice;
    }

    public final void run() {
        this.f2966a.e(this.f2967b);
    }
}
