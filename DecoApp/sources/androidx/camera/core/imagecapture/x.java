package androidx.camera.core.imagecapture;

import androidx.camera.core.ImageCaptureException;

public final /* synthetic */ class x implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c0 f4120a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageCaptureException f4121b;

    public /* synthetic */ x(c0 c0Var, ImageCaptureException imageCaptureException) {
        this.f4120a = c0Var;
        this.f4121b = imageCaptureException;
    }

    public final void run() {
        this.f4120a.m(this.f4121b);
    }
}
