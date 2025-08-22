package androidx.camera.core;

import androidx.camera.core.ImageCapture;
import java.util.concurrent.Executor;

public final /* synthetic */ class z0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageCapture f4961a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f4962b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ImageCapture.m f4963c;

    public /* synthetic */ z0(ImageCapture imageCapture, Executor executor, ImageCapture.m mVar) {
        this.f4961a = imageCapture;
        this.f4962b = executor;
        this.f4963c = mVar;
    }

    public final void run() {
        this.f4961a.G0(this.f4962b, this.f4963c);
    }
}
