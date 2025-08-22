package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.y0;
import androidx.camera.core.impl.utils.futures.a;
import java.util.List;

public final /* synthetic */ class d1 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y0.c f3149a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f3150b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3151c;

    public /* synthetic */ d1(y0.c cVar, List list, int i10) {
        this.f3149a = cVar;
        this.f3150b = list;
        this.f3151c = i10;
    }

    public final e3.a apply(Object obj) {
        return this.f3149a.m(this.f3150b, this.f3151c, (TotalCaptureResult) obj);
    }
}
