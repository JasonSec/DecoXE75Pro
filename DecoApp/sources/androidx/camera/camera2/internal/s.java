package androidx.camera.camera2.internal;

import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class s implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x f3379a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f3380b;

    public /* synthetic */ s(x xVar, CallbackToFutureAdapter.a aVar) {
        this.f3379a = xVar;
        this.f3380b = aVar;
    }

    public final void run() {
        this.f3379a.g0(this.f3380b);
    }
}
