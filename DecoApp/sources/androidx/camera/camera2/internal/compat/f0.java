package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraDevice;
import androidx.camera.camera2.internal.compat.c0;

public final /* synthetic */ class f0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c0.b f2978a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraDevice f2979b;

    public /* synthetic */ f0(c0.b bVar, CameraDevice cameraDevice) {
        this.f2978a = bVar;
        this.f2979b = cameraDevice;
    }

    public final void run() {
        this.f2978a.h(this.f2979b);
    }
}
