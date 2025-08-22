package androidx.camera.core;

import e3.a;

public final /* synthetic */ class w0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f4931a;

    public /* synthetic */ w0(a aVar) {
        this.f4931a = aVar;
    }

    public final void run() {
        this.f4931a.cancel(true);
    }
}
