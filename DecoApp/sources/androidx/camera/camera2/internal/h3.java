package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.ProcessingCaptureSession;
import androidx.camera.core.impl.j0;

public final /* synthetic */ class h3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProcessingCaptureSession.b f3220a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ j0 f3221b;

    public /* synthetic */ h3(ProcessingCaptureSession.b bVar, j0 j0Var) {
        this.f3220a = bVar;
        this.f3221b = j0Var;
    }

    public final void run() {
        this.f3220a.i(this.f3221b);
    }
}
