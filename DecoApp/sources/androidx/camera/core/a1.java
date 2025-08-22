package androidx.camera.core;

import androidx.camera.core.ImageCapture;
import java.util.concurrent.Executor;

public final /* synthetic */ class a1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageCapture f3885a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageCapture.o f3886b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Executor f3887c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ImageCapture.n f3888d;

    public /* synthetic */ a1(ImageCapture imageCapture, ImageCapture.o oVar, Executor executor, ImageCapture.n nVar) {
        this.f3885a = imageCapture;
        this.f3886b = oVar;
        this.f3887c = executor;
        this.f3888d = nVar;
    }

    public final void run() {
        this.f3885a.H0(this.f3886b, this.f3887c, this.f3888d);
    }
}
