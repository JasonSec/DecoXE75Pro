package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.i2;
import androidx.camera.core.impl.Config;
import androidx.camera.core.internal.i;

@RequiresApi(21)
public final class y1 implements o2<i2>, ImageOutputConfig, i {
    public static final Config.a<c1> F = Config.a.a("camerax.core.preview.imageInfoProcessor", c1.class);
    public static final Config.a<k0> G = Config.a.a("camerax.core.preview.captureProcessor", k0.class);
    public static final Config.a<Boolean> H = Config.a.a("camerax.core.preview.isRgba8888SurfaceRequired", Boolean.class);
    private final w1 E;

    public y1(@NonNull w1 w1Var) {
        this.E = w1Var;
    }

    @NonNull
    public Config b() {
        return this.E;
    }

    @NonNull
    public k0 g0() {
        return (k0) c(G);
    }

    @Nullable
    public k0 h0(@Nullable k0 k0Var) {
        return (k0) i(G, k0Var);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public c1 i0() {
        return (c1) c(F);
    }

    @Nullable
    public c1 j0(@Nullable c1 c1Var) {
        return (c1) i(F, c1Var);
    }

    public boolean k0(boolean z10) {
        return ((Boolean) i(H, Boolean.valueOf(z10))).booleanValue();
    }

    public int o() {
        return ((Integer) c(d1.f4204h)).intValue();
    }
}
