package androidx.camera.camera2.internal;

import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class y3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b4 f3544a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f3545b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f3546c;

    public /* synthetic */ y3(b4 b4Var, CallbackToFutureAdapter.a aVar, boolean z10) {
        this.f3544a = b4Var;
        this.f3545b = aVar;
        this.f3546c = z10;
    }

    public final void run() {
        this.f3544a.g(this.f3545b, this.f3546c);
    }
}
