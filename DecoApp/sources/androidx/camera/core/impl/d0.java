package androidx.camera.core.impl;

public final /* synthetic */ class d0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e0 f4202a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraInternal f4203b;

    public /* synthetic */ d0(e0 e0Var, CameraInternal cameraInternal) {
        this.f4202a = e0Var;
        this.f4203b = cameraInternal;
    }

    public final void run() {
        this.f4202a.i(this.f4203b);
    }
}
