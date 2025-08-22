package androidx.camera.core;

import androidx.camera.core.i2;

public final /* synthetic */ class f2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i2.d f3964a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceRequest f3965b;

    public /* synthetic */ f2(i2.d dVar, SurfaceRequest surfaceRequest) {
        this.f3964a = dVar;
        this.f3965b = surfaceRequest;
    }

    public final void run() {
        this.f3964a.a(this.f3965b);
    }
}
