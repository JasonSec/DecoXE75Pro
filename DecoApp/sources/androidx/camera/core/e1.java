package androidx.camera.core;

import androidx.camera.core.ImageCapture;
import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class e1 implements CallbackToFutureAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageCapture f3948a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageCapture.j f3949b;

    public /* synthetic */ e1(ImageCapture imageCapture, ImageCapture.j jVar) {
        this.f3948a = imageCapture;
        this.f3949b = jVar;
    }

    public final Object a(CallbackToFutureAdapter.a aVar) {
        return this.f3948a.K0(this.f3949b, aVar);
    }
}
