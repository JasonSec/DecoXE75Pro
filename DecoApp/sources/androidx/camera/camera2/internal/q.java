package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.x;
import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class q implements x.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f3345a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f3346b;

    public /* synthetic */ q(long j10, CallbackToFutureAdapter.a aVar) {
        this.f3345a = j10;
        this.f3346b = aVar;
    }

    public final boolean a(TotalCaptureResult totalCaptureResult) {
        return x.i0(this.f3345a, this.f3346b, totalCaptureResult);
    }
}
