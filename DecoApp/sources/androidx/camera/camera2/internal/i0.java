package androidx.camera.camera2.internal;

public final /* synthetic */ class i0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Camera2CameraImpl f3229a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f3230b;

    public /* synthetic */ i0(Camera2CameraImpl camera2CameraImpl, boolean z10) {
        this.f3229a = camera2CameraImpl;
        this.f3230b = z10;
    }

    public final void run() {
        this.f3229a.n0(this.f3230b);
    }
}
