package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.x;
import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class k2 implements x.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3262a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f3263b;

    public /* synthetic */ k2(int i10, CallbackToFutureAdapter.a aVar) {
        this.f3262a = i10;
        this.f3263b = aVar;
    }

    public final boolean a(TotalCaptureResult totalCaptureResult) {
        return l2.g(this.f3262a, this.f3263b, totalCaptureResult);
    }
}
