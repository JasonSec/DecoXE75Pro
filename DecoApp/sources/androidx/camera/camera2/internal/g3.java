package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.ProcessingCaptureSession;
import androidx.camera.core.impl.j0;

public final /* synthetic */ class g3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProcessingCaptureSession.b f3197a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ j0 f3198b;

    public /* synthetic */ g3(ProcessingCaptureSession.b bVar, j0 j0Var) {
        this.f3197a = bVar;
        this.f3198b = j0Var;
    }

    public final void run() {
        this.f3197a.j(this.f3198b);
    }
}
