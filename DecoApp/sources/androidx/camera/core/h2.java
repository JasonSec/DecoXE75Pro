package androidx.camera.core;

import android.os.HandlerThread;

public final /* synthetic */ class h2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HandlerThread f3980a;

    public /* synthetic */ h2(HandlerThread handlerThread) {
        this.f3980a = handlerThread;
    }

    public final void run() {
        this.f3980a.quitSafely();
    }
}
