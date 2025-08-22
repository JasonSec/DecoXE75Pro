package androidx.camera.view;

import android.view.Surface;
import androidx.camera.core.SurfaceRequest;
import e3.a;

public final /* synthetic */ class d0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i0 f5250a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Surface f5251b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f5252c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ SurfaceRequest f5253d;

    public /* synthetic */ d0(i0 i0Var, Surface surface, a aVar, SurfaceRequest surfaceRequest) {
        this.f5250a = i0Var;
        this.f5251b = surface;
        this.f5252c = aVar;
        this.f5253d = surfaceRequest;
    }

    public final void run() {
        this.f5250a.r(this.f5251b, this.f5252c, this.f5253d);
    }
}
