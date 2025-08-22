package androidx.camera.core.impl;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.futures.f;
import e3.a;

@RequiresApi(21)
public final class e2 extends DeferrableSurface {

    /* renamed from: n  reason: collision with root package name */
    private final Surface f4214n;

    /* renamed from: o  reason: collision with root package name */
    private final int f4215o;

    public e2(@NonNull Surface surface, int i10) {
        this.f4214n = surface;
        this.f4215o = i10;
    }

    @NonNull
    public a<Surface> o() {
        return f.h(this.f4214n);
    }

    public int q() {
        return this.f4215o;
    }
}
