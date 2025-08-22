package androidx.camera.view;

import androidx.camera.core.CameraSelector;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CameraController f5232a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraSelector f5233b;

    public /* synthetic */ a(CameraController cameraController, CameraSelector cameraSelector) {
        this.f5232a = cameraController;
        this.f5233b = cameraSelector;
    }

    public final void run() {
        this.f5232a.P(this.f5233b);
    }
}
