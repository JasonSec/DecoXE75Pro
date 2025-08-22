package androidx.camera.core;

import android.content.Context;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.Executor;

public final /* synthetic */ class u implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CameraX f4912a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f4913b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Executor f4914c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f4915d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f4916e;

    public /* synthetic */ u(CameraX cameraX, Context context, Executor executor, CallbackToFutureAdapter.a aVar, long j10) {
        this.f4912a = cameraX;
        this.f4913b = context;
        this.f4914c = executor;
        this.f4915d = aVar;
        this.f4916e = j10;
    }

    public final void run() {
        this.f4912a.r(this.f4913b, this.f4914c, this.f4915d, this.f4916e);
    }
}
