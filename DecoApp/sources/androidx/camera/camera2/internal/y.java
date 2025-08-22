package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.x;

public final /* synthetic */ class y implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x.b f3500a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TotalCaptureResult f3501b;

    public /* synthetic */ y(x.b bVar, TotalCaptureResult totalCaptureResult) {
        this.f3500a = bVar;
        this.f3501b = totalCaptureResult;
    }

    public final void run() {
        this.f3500a.c(this.f3501b);
    }
}
