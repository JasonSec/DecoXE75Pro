package androidx.camera.camera2.internal;

import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.o;

public final /* synthetic */ class u implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f3406a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureFailure f3407b;

    public /* synthetic */ u(o oVar, CameraCaptureFailure cameraCaptureFailure) {
        this.f3406a = oVar;
        this.f3407b = cameraCaptureFailure;
    }

    public final void run() {
        this.f3406a.c(this.f3407b);
    }
}
