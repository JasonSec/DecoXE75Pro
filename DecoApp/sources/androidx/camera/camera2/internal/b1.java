package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.y0;
import androidx.camera.core.impl.utils.futures.a;

public final /* synthetic */ class b1 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y0.c f2918a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2919b;

    public /* synthetic */ b1(y0.c cVar, int i10) {
        this.f2918a = cVar;
        this.f2919b = i10;
    }

    public final e3.a apply(Object obj) {
        return this.f2918a.j(this.f2919b, (TotalCaptureResult) obj);
    }
}
