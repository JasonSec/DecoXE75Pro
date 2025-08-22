package androidx.camera.camera2.internal;

import java.util.List;

public final /* synthetic */ class e0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Camera2CameraImpl f3160a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f3161b;

    public /* synthetic */ e0(Camera2CameraImpl camera2CameraImpl, List list) {
        this.f3160a = camera2CameraImpl;
        this.f3161b = list;
    }

    public final void run() {
        this.f3160a.Z(this.f3161b);
    }
}
