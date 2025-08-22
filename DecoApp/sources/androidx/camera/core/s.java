package androidx.camera.core;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.Executor;

public final /* synthetic */ class s implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CameraX f4887a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f4888b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f4889c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f4890d;

    public /* synthetic */ s(CameraX cameraX, Executor executor, long j10, CallbackToFutureAdapter.a aVar) {
        this.f4887a = cameraX;
        this.f4888b = executor;
        this.f4889c = j10;
        this.f4890d = aVar;
    }

    public final void run() {
        this.f4887a.q(this.f4888b, this.f4889c, this.f4890d);
    }
}
