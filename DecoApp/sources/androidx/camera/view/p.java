package androidx.camera.view;

import androidx.camera.core.SurfaceRequest;
import androidx.camera.view.PreviewView;

public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PreviewView.a f5314a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceRequest f5315b;

    public /* synthetic */ p(PreviewView.a aVar, SurfaceRequest surfaceRequest) {
        this.f5314a = aVar;
        this.f5315b = surfaceRequest;
    }

    public final void run() {
        this.f5314a.e(this.f5315b);
    }
}
