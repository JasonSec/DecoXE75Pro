package androidx.camera.camera2.interop;

import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f3571a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f3572b;

    public /* synthetic */ h(i iVar, CallbackToFutureAdapter.a aVar) {
        this.f3571a = iVar;
        this.f3572b = aVar;
    }

    public final void run() {
        this.f3571a.w(this.f3572b);
    }
}
