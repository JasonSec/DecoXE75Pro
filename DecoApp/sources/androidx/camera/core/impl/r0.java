package androidx.camera.core.impl;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import e3.a;

public final /* synthetic */ class r0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f4334a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f4335b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f4336c;

    public /* synthetic */ r0(a aVar, CallbackToFutureAdapter.a aVar2, long j10) {
        this.f4334a = aVar;
        this.f4335b = aVar2;
        this.f4336c = j10;
    }

    public final void run() {
        v0.g(this.f4334a, this.f4335b, this.f4336c);
    }
}
