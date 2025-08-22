package androidx.camera.camera2.internal;

import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class r2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x2 f3376a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f3377b;

    public /* synthetic */ r2(x2 x2Var, CallbackToFutureAdapter.a aVar) {
        this.f3376a = x2Var;
        this.f3377b = aVar;
    }

    public final void run() {
        this.f3376a.E(this.f3377b);
    }
}
