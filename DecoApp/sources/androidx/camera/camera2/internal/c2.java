package androidx.camera.camera2.internal;

import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class c2 implements CallbackToFutureAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CaptureSession f2949a;

    public /* synthetic */ c2(CaptureSession captureSession) {
        this.f2949a = captureSession;
    }

    public final Object a(CallbackToFutureAdapter.a aVar) {
        return this.f2949a.v(aVar);
    }
}
