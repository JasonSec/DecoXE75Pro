package androidx.camera.core.internal;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.camera.core.SurfaceRequest;

public final /* synthetic */ class d implements androidx.core.util.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Surface f4575a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f4576b;

    public /* synthetic */ d(Surface surface, SurfaceTexture surfaceTexture) {
        this.f4575a = surface;
        this.f4576b = surfaceTexture;
    }

    public final void accept(Object obj) {
        CameraUseCaseAdapter.I(this.f4575a, this.f4576b, (SurfaceRequest.Result) obj);
    }
}
