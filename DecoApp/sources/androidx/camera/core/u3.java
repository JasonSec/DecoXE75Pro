package androidx.camera.core;

import android.view.Surface;

public final /* synthetic */ class u3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Surface f4919a;

    public /* synthetic */ u3(Surface surface) {
        this.f4919a = surface;
    }

    public final void run() {
        this.f4919a.release();
    }
}
