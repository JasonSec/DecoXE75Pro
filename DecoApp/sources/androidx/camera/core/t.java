package androidx.camera.core;

import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class t implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CameraX f4908a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f4909b;

    public /* synthetic */ t(CameraX cameraX, CallbackToFutureAdapter.a aVar) {
        this.f4908a = cameraX;
        this.f4909b = aVar;
    }

    public final void run() {
        this.f4908a.t(this.f4909b);
    }
}
