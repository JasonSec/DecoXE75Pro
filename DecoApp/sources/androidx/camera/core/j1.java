package androidx.camera.core;

import androidx.camera.core.ImageCapture;

public final /* synthetic */ class j1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageCapture.j f4608a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f4609b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f4610c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Throwable f4611d;

    public /* synthetic */ j1(ImageCapture.j jVar, int i10, String str, Throwable th2) {
        this.f4608a = jVar;
        this.f4609b = i10;
        this.f4610c = str;
        this.f4611d = th2;
    }

    public final void run() {
        this.f4608a.e(this.f4609b, this.f4610c, this.f4611d);
    }
}
