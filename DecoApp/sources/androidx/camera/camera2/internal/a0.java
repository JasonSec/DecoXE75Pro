package androidx.camera.camera2.internal;

public final /* synthetic */ class a0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Camera2CameraImpl f2913a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f2914b;

    public /* synthetic */ a0(Camera2CameraImpl camera2CameraImpl, String str) {
        this.f2913a = camera2CameraImpl;
        this.f2914b = str;
    }

    public final void run() {
        this.f2913a.h0(this.f2914b);
    }
}
