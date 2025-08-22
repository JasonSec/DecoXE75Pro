package androidx.camera.camera2.internal;

import androidx.camera.core.FocusMeteringAction;
import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class o2 implements CallbackToFutureAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x2 f3327a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FocusMeteringAction f3328b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f3329c;

    public /* synthetic */ o2(x2 x2Var, FocusMeteringAction focusMeteringAction, long j10) {
        this.f3327a = x2Var;
        this.f3328b = focusMeteringAction;
        this.f3329c = j10;
    }

    public final Object a(CallbackToFutureAdapter.a aVar) {
        return this.f3327a.N(this.f3328b, this.f3329c, aVar);
    }
}
