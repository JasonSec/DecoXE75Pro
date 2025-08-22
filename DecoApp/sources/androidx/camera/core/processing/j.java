package androidx.camera.core.processing;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.camera.core.SurfaceRequest;
import androidx.core.util.d;

public final /* synthetic */ class j implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f4793a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f4794b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Surface f4795c;

    public /* synthetic */ j(k kVar, SurfaceTexture surfaceTexture, Surface surface) {
        this.f4793a = kVar;
        this.f4794b = surfaceTexture;
        this.f4795c = surface;
    }

    public final void accept(Object obj) {
        this.f4793a.n(this.f4794b, this.f4795c, (SurfaceRequest.Result) obj);
    }
}
