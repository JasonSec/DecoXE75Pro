package androidx.camera.core;

import java.util.concurrent.ExecutorService;

public final /* synthetic */ class i1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExecutorService f3987a;

    public /* synthetic */ i1(ExecutorService executorService) {
        this.f3987a = executorService;
    }

    public final void run() {
        this.f3987a.shutdown();
    }
}
