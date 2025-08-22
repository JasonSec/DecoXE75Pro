package androidx.camera.core;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.atomic.AtomicReference;

public final /* synthetic */ class n3 implements CallbackToFutureAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f4687a;

    public /* synthetic */ n3(AtomicReference atomicReference) {
        this.f4687a = atomicReference;
    }

    public final Object a(CallbackToFutureAdapter.a aVar) {
        return this.f4687a.set(aVar);
    }
}
