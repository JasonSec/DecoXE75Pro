package androidx.camera.core.processing;

import androidx.camera.core.SurfaceRequest;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f4772a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceRequest f4773b;

    public /* synthetic */ f(k kVar, SurfaceRequest surfaceRequest) {
        this.f4772a = kVar;
        this.f4773b = surfaceRequest;
    }

    public final void run() {
        this.f4772a.o(this.f4773b);
    }
}
