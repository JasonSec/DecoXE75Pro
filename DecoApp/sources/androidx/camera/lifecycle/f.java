package androidx.camera.lifecycle;

import androidx.camera.core.CameraX;
import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class f implements CallbackToFutureAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f5141a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraX f5142b;

    public /* synthetic */ f(g gVar, CameraX cameraX) {
        this.f5141a = gVar;
        this.f5142b = cameraX;
    }

    public final Object a(CallbackToFutureAdapter.a aVar) {
        return this.f5141a.t(this.f5142b, aVar);
    }
}
