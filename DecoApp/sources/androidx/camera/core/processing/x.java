package androidx.camera.core.processing;

import androidx.camera.core.impl.DeferrableSurface;

public final /* synthetic */ class x implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DeferrableSurface f4849a;

    public /* synthetic */ x(DeferrableSurface deferrableSurface) {
        this.f4849a = deferrableSurface;
    }

    public final void run() {
        z.I(this.f4849a);
    }
}
