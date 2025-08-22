package androidx.camera.core;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.atomic.AtomicReference;

public final /* synthetic */ class e3 implements CallbackToFutureAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f3954a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3955b;

    public /* synthetic */ e3(AtomicReference atomicReference, String str) {
        this.f3954a = atomicReference;
        this.f3955b = str;
    }

    public final Object a(CallbackToFutureAdapter.a aVar) {
        return this.f3954a.set(aVar);
    }
}
