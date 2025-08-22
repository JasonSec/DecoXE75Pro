package androidx.camera.core.processing;

import androidx.camera.core.SurfaceOutput;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f4751a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceOutput f4752b;

    public /* synthetic */ e(k kVar, SurfaceOutput surfaceOutput) {
        this.f4751a = kVar;
        this.f4752b = surfaceOutput;
    }

    public final void run() {
        this.f4751a.q(this.f4752b);
    }
}
