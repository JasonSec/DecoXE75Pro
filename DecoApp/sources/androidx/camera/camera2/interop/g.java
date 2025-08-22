package androidx.camera.camera2.interop;

import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f3569a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f3570b;

    public /* synthetic */ g(i iVar, CallbackToFutureAdapter.a aVar) {
        this.f3569a = iVar;
        this.f3570b = aVar;
    }

    public final void run() {
        this.f3569a.s(this.f3570b);
    }
}
