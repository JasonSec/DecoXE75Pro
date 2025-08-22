package androidx.camera.core;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.atomic.AtomicReference;

public final /* synthetic */ class d3 implements CallbackToFutureAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f3931a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3932b;

    public /* synthetic */ d3(AtomicReference atomicReference, String str) {
        this.f3931a = atomicReference;
        this.f3932b = str;
    }

    public final Object a(CallbackToFutureAdapter.a aVar) {
        return this.f3931a.set(aVar);
    }
}
