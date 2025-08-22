package androidx.camera.camera2.internal;

import androidx.camera.core.x3;
import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class e4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g4 f3168a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f3169b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ x3 f3170c;

    public /* synthetic */ e4(g4 g4Var, CallbackToFutureAdapter.a aVar, x3 x3Var) {
        this.f3168a = g4Var;
        this.f3169b = aVar;
        this.f3170c = x3Var;
    }

    public final void run() {
        this.f3168a.n(this.f3169b, this.f3170c);
    }
}
