package androidx.camera.core.impl;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

public final /* synthetic */ class u0 implements CallbackToFutureAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f4344a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ScheduledExecutorService f4345b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Executor f4346c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f4347d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f4348e;

    public /* synthetic */ u0(List list, ScheduledExecutorService scheduledExecutorService, Executor executor, long j10, boolean z10) {
        this.f4344a = list;
        this.f4345b = scheduledExecutorService;
        this.f4346c = executor;
        this.f4347d = j10;
        this.f4348e = z10;
    }

    public final Object a(CallbackToFutureAdapter.a aVar) {
        return v0.j(this.f4344a, this.f4345b, this.f4346c, this.f4347d, this.f4348e, aVar);
    }
}
