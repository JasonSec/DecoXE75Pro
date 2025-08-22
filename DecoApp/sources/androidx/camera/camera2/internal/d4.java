package androidx.camera.camera2.internal;

import androidx.camera.core.x3;
import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class d4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g4 f3153a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f3154b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ x3 f3155c;

    public /* synthetic */ d4(g4 g4Var, CallbackToFutureAdapter.a aVar, x3 x3Var) {
        this.f3153a = g4Var;
        this.f3154b = aVar;
        this.f3155c = x3Var;
    }

    public final void run() {
        this.f3153a.l(this.f3154b, this.f3155c);
    }
}
