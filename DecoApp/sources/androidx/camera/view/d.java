package androidx.camera.view;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CameraController f5248a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f5249b;

    public /* synthetic */ d(CameraController cameraController, int i10) {
        this.f5248a = cameraController;
        this.f5249b = i10;
    }

    public final void run() {
        this.f5248a.Q(this.f5249b);
    }
}
