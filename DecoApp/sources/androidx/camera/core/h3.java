package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.SurfaceRequest;
import androidx.core.util.d;

public final /* synthetic */ class h3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f3981a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Surface f3982b;

    public /* synthetic */ h3(d dVar, Surface surface) {
        this.f3981a = dVar;
        this.f3982b = surface;
    }

    public final void run() {
        this.f3981a.accept(SurfaceRequest.Result.c(3, this.f3982b));
    }
}
