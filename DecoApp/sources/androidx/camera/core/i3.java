package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.SurfaceRequest;
import androidx.core.util.d;

public final /* synthetic */ class i3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f4004a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Surface f4005b;

    public /* synthetic */ i3(d dVar, Surface surface) {
        this.f4004a = dVar;
        this.f4005b = surface;
    }

    public final void run() {
        this.f4004a.accept(SurfaceRequest.Result.c(4, this.f4005b));
    }
}
