package androidx.camera.camera2.internal;

import java.util.concurrent.Executor;

public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x f3321a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f3322b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ androidx.camera.core.impl.o f3323c;

    public /* synthetic */ o(x xVar, Executor executor, androidx.camera.core.impl.o oVar) {
        this.f3321a = xVar;
        this.f3322b = executor;
        this.f3323c = oVar;
    }

    public final void run() {
        this.f3321a.b0(this.f3322b, this.f3323c);
    }
}
