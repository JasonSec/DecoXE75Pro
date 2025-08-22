package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.x;

public final /* synthetic */ class t2 implements x.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x2 f3402a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f3403b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f3404c;

    public /* synthetic */ t2(x2 x2Var, boolean z10, long j10) {
        this.f3402a = x2Var;
        this.f3403b = z10;
        this.f3404c = j10;
    }

    public final boolean a(TotalCaptureResult totalCaptureResult) {
        return this.f3402a.H(this.f3403b, this.f3404c, totalCaptureResult);
    }
}
