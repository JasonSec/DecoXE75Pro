package androidx.camera.core.impl;

import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class k1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o1 f4287a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f4288b;

    public /* synthetic */ k1(o1 o1Var, CallbackToFutureAdapter.a aVar) {
        this.f4287a = o1Var;
        this.f4288b = aVar;
    }

    public final void run() {
        this.f4287a.j(this.f4288b);
    }
}
