package androidx.camera.core.imagecapture;

import androidx.camera.core.ImageCapture;

public final /* synthetic */ class a0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c0 f4008a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageCapture.p f4009b;

    public /* synthetic */ a0(c0 c0Var, ImageCapture.p pVar) {
        this.f4008a = c0Var;
        this.f4009b = pVar;
    }

    public final void run() {
        this.f4008a.j(this.f4009b);
    }
}
