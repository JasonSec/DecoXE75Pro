package androidx.camera.view;

import androidx.camera.core.SurfaceRequest;

public final /* synthetic */ class g0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i0 f5258a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceRequest f5259b;

    public /* synthetic */ g0(i0 i0Var, SurfaceRequest surfaceRequest) {
        this.f5258a = i0Var;
        this.f5259b = surfaceRequest;
    }

    public final void run() {
        this.f5258a.p(this.f5259b);
    }
}
