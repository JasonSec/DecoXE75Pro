package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.futures.f;
import e3.a;

@RequiresApi(21)
public final class g1 extends DeferrableSurface {

    /* renamed from: n  reason: collision with root package name */
    private final Surface f4232n;

    public g1(@NonNull Surface surface) {
        this.f4232n = surface;
    }

    public g1(@NonNull Surface surface, @NonNull Size size, int i10) {
        super(size, i10);
        this.f4232n = surface;
    }

    @NonNull
    public a<Surface> o() {
        return f.h(this.f4232n);
    }
}
