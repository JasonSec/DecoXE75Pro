package androidx.camera.core;

import androidx.camera.core.SurfaceRequest;

public final /* synthetic */ class k3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SurfaceRequest.f f4621a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceRequest.e f4622b;

    public /* synthetic */ k3(SurfaceRequest.f fVar, SurfaceRequest.e eVar) {
        this.f4621a = fVar;
        this.f4622b = eVar;
    }

    public final void run() {
        this.f4621a.a(this.f4622b);
    }
}
