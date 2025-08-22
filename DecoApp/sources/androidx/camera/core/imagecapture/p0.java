package androidx.camera.core.imagecapture;

import androidx.camera.core.ImageCaptureException;

public final /* synthetic */ class p0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r0 f4100a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageCaptureException f4101b;

    public /* synthetic */ p0(r0 r0Var, ImageCaptureException imageCaptureException) {
        this.f4100a = r0Var;
        this.f4101b = imageCaptureException;
    }

    public final void run() {
        this.f4100a.n(this.f4101b);
    }
}
