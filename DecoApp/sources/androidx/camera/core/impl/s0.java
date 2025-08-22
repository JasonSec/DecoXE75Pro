package androidx.camera.core.impl;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import e3.a;
import java.util.concurrent.Executor;

public final /* synthetic */ class s0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Executor f4337a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f4338b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f4339c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f4340d;

    public /* synthetic */ s0(Executor executor, a aVar, CallbackToFutureAdapter.a aVar2, long j10) {
        this.f4337a = executor;
        this.f4338b = aVar;
        this.f4339c = aVar2;
        this.f4340d = j10;
    }

    public final void run() {
        this.f4337a.execute(new r0(this.f4338b, this.f4339c, this.f4340d));
    }
}
