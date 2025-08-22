package androidx.camera.core.processing;

import androidx.camera.core.SurfaceOutput;

public final /* synthetic */ class k0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l0 f4807a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceOutput f4808b;

    public /* synthetic */ k0(l0 l0Var, SurfaceOutput surfaceOutput) {
        this.f4807a = l0Var;
        this.f4808b = surfaceOutput;
    }

    public final void run() {
        this.f4807a.h(this.f4808b);
    }
}
