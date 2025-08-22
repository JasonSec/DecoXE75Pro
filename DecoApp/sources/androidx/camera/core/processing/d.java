package androidx.camera.core.processing;

import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f4746a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a0 f4747b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f4748c;

    public /* synthetic */ d(k kVar, a0 a0Var, CallbackToFutureAdapter.a aVar) {
        this.f4746a = kVar;
        this.f4747b = a0Var;
        this.f4748c = aVar;
    }

    public final void run() {
        this.f4746a.l(this.f4747b, this.f4748c);
    }
}
