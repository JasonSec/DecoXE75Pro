package androidx.camera.core.processing;

import java.util.concurrent.atomic.AtomicReference;

public final /* synthetic */ class d0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e0 f4749a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f4750b;

    public /* synthetic */ d0(e0 e0Var, AtomicReference atomicReference) {
        this.f4749a = e0Var;
        this.f4750b = atomicReference;
    }

    public final void run() {
        this.f4749a.l(this.f4750b);
    }
}
