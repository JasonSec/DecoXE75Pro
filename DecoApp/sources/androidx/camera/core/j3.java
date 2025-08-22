package androidx.camera.core;

import androidx.camera.core.SurfaceRequest;

public final /* synthetic */ class j3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SurfaceRequest.f f4612a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceRequest.e f4613b;

    public /* synthetic */ j3(SurfaceRequest.f fVar, SurfaceRequest.e eVar) {
        this.f4612a = fVar;
        this.f4613b = eVar;
    }

    public final void run() {
        this.f4612a.a(this.f4613b);
    }
}
