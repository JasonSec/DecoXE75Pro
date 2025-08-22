package androidx.camera.core;

import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class l2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m2 f4631a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f4632b;

    public /* synthetic */ l2(m2 m2Var, CallbackToFutureAdapter.a aVar) {
        this.f4631a = m2Var;
        this.f4632b = aVar;
    }

    public final void run() {
        this.f4631a.q(this.f4632b);
    }
}
