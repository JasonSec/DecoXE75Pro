package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.x;

public final /* synthetic */ class w2 implements x.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x2 f3430a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f3431b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f3432c;

    public /* synthetic */ w2(x2 x2Var, int i10, long j10) {
        this.f3430a = x2Var;
        this.f3431b = i10;
        this.f3432c = j10;
    }

    public final boolean a(TotalCaptureResult totalCaptureResult) {
        return this.f3430a.G(this.f3431b, this.f3432c, totalCaptureResult);
    }
}
