package androidx.camera.core.processing;

import androidx.camera.core.SurfaceRequest;

public final /* synthetic */ class j0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l0 f4796a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceRequest f4797b;

    public /* synthetic */ j0(l0 l0Var, SurfaceRequest surfaceRequest) {
        this.f4796a = l0Var;
        this.f4797b = surfaceRequest;
    }

    public final void run() {
        this.f4796a.g(this.f4797b);
    }
}
