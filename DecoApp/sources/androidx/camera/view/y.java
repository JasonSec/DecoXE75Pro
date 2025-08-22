package androidx.camera.view;

import androidx.camera.core.SurfaceRequest;

public final /* synthetic */ class y implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a0 f5372a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceRequest f5373b;

    public /* synthetic */ y(a0 a0Var, SurfaceRequest surfaceRequest) {
        this.f5372a = a0Var;
        this.f5373b = surfaceRequest;
    }

    public final void run() {
        this.f5372a.o(this.f5373b);
    }
}
