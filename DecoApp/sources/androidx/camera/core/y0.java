package androidx.camera.core;

import androidx.camera.core.ImageCapture;

public final /* synthetic */ class y0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageCapture.m f4951a;

    public /* synthetic */ y0(ImageCapture.m mVar) {
        this.f4951a = mVar;
    }

    public final void run() {
        this.f4951a.b(new ImageCaptureException(0, "Request is canceled", (Throwable) null));
    }
}
