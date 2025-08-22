package androidx.camera.core;

import androidx.camera.core.m2;

public final /* synthetic */ class o2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m2.f f4705a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Exception f4706b;

    public /* synthetic */ o2(m2.f fVar, Exception exc) {
        this.f4705a = fVar;
        this.f4706b = exc;
    }

    public final void run() {
        this.f4705a.a(this.f4706b.getMessage(), this.f4706b.getCause());
    }
}
