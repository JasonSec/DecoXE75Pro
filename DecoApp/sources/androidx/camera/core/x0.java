package androidx.camera.core;

import androidx.camera.core.ImageCapture;

public final /* synthetic */ class x0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageCapture f4941a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageCapture.m f4942b;

    public /* synthetic */ x0(ImageCapture imageCapture, ImageCapture.m mVar) {
        this.f4941a = imageCapture;
        this.f4942b = mVar;
    }

    public final void run() {
        this.f4941a.D0(this.f4942b);
    }
}
