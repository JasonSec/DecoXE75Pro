package androidx.camera.view;

import android.graphics.SurfaceTexture;
import androidx.camera.view.PreviewView;

public final /* synthetic */ class h0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PreviewView.d f5260a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f5261b;

    public /* synthetic */ h0(PreviewView.d dVar, SurfaceTexture surfaceTexture) {
        this.f5260a = dVar;
        this.f5261b = surfaceTexture;
    }

    public final void run() {
        this.f5260a.a(this.f5261b.getTimestamp());
    }
}
