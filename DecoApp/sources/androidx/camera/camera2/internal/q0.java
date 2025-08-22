package androidx.camera.camera2.internal;

import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class q0 implements CallbackToFutureAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Camera2CameraImpl f3347a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3348b;

    public /* synthetic */ q0(Camera2CameraImpl camera2CameraImpl, String str) {
        this.f3347a = camera2CameraImpl;
        this.f3348b = str;
    }

    public final Object a(CallbackToFutureAdapter.a aVar) {
        return this.f3347a.e0(this.f3348b, aVar);
    }
}
