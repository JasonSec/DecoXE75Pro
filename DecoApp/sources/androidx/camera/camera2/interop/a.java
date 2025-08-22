package androidx.camera.camera2.interop;

import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f3561a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f3562b;

    public /* synthetic */ a(i iVar, CallbackToFutureAdapter.a aVar) {
        this.f3561a = iVar;
        this.f3562b = aVar;
    }

    public final void run() {
        this.f3561a.q(this.f3562b);
    }
}
