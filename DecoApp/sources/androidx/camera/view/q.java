package androidx.camera.view;

import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.view.PreviewView;

public final /* synthetic */ class q implements SurfaceRequest.f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PreviewView.a f5316a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraInternal f5317b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SurfaceRequest f5318c;

    public /* synthetic */ q(PreviewView.a aVar, CameraInternal cameraInternal, SurfaceRequest surfaceRequest) {
        this.f5316a = aVar;
        this.f5317b = cameraInternal;
        this.f5318c = surfaceRequest;
    }

    public final void a(SurfaceRequest.e eVar) {
        this.f5316a.f(this.f5317b, this.f5318c, eVar);
    }
}
