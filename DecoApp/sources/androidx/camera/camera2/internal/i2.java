package androidx.camera.camera2.internal;

import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class i2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l2 f3232a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f3233b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3234c;

    public /* synthetic */ i2(l2 l2Var, CallbackToFutureAdapter.a aVar, int i10) {
        this.f3232a = l2Var;
        this.f3233b = aVar;
        this.f3234c = i10;
    }

    public final void run() {
        this.f3232a.h(this.f3233b, this.f3234c);
    }
}
