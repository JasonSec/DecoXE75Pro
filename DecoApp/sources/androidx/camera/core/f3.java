package androidx.camera.core;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.atomic.AtomicReference;

public final /* synthetic */ class f3 implements CallbackToFutureAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f3966a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3967b;

    public /* synthetic */ f3(AtomicReference atomicReference, String str) {
        this.f3966a = atomicReference;
        this.f3967b = str;
    }

    public final Object a(CallbackToFutureAdapter.a aVar) {
        return this.f3966a.set(aVar);
    }
}
