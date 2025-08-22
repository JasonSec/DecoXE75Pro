package androidx.camera.camera2.internal;

import java.util.List;

public final /* synthetic */ class c0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Camera2CameraImpl f2946a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f2947b;

    public /* synthetic */ c0(Camera2CameraImpl camera2CameraImpl, List list) {
        this.f2946a = camera2CameraImpl;
        this.f2947b = list;
    }

    public final void run() {
        this.f2946a.c0(this.f2947b);
    }
}
