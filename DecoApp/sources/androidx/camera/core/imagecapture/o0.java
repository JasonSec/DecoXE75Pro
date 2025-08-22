package androidx.camera.core.imagecapture;

import androidx.camera.core.ImageCapture;

public final /* synthetic */ class o0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r0 f4098a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageCapture.p f4099b;

    public /* synthetic */ o0(r0 r0Var, ImageCapture.p pVar) {
        this.f4098a = r0Var;
        this.f4099b = pVar;
    }

    public final void run() {
        this.f4098a.o(this.f4099b);
    }
}
