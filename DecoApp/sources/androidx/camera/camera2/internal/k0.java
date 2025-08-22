package androidx.camera.camera2.internal;

import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class k0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Camera2CameraImpl f3259a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f3260b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f3261c;

    public /* synthetic */ k0(Camera2CameraImpl camera2CameraImpl, CallbackToFutureAdapter.a aVar, String str) {
        this.f3259a = camera2CameraImpl;
        this.f3260b = aVar;
        this.f3261c = str;
    }

    public final void run() {
        this.f3259a.f0(this.f3260b, this.f3261c);
    }
}
