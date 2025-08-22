package androidx.camera.camera2.internal;

import androidx.camera.core.FocusMeteringAction;
import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class p2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x2 f3340a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f3341b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FocusMeteringAction f3342c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f3343d;

    public /* synthetic */ p2(x2 x2Var, CallbackToFutureAdapter.a aVar, FocusMeteringAction focusMeteringAction, long j10) {
        this.f3340a = x2Var;
        this.f3341b = aVar;
        this.f3342c = focusMeteringAction;
        this.f3343d = j10;
    }

    public final void run() {
        this.f3340a.M(this.f3341b, this.f3342c, this.f3343d);
    }
}
