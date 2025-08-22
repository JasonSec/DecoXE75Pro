package androidx.camera.core;

import androidx.camera.core.ImageCapture;

public final /* synthetic */ class k1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageCapture.j f4618a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ q1 f4619b;

    public /* synthetic */ k1(ImageCapture.j jVar, q1 q1Var) {
        this.f4618a = jVar;
        this.f4619b = q1Var;
    }

    public final void run() {
        this.f4618a.d(this.f4619b);
    }
}
