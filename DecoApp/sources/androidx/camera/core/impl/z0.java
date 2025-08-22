package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.impl.Config;
import androidx.camera.core.internal.i;
import androidx.camera.core.s1;

@RequiresApi(21)
public final class z0 implements o2<ImageAnalysis>, ImageOutputConfig, i {
    public static final Config.a<Integer> F = Config.a.a("camerax.core.imageAnalysis.backpressureStrategy", ImageAnalysis.BackpressureStrategy.class);
    public static final Config.a<Integer> G = Config.a.a("camerax.core.imageAnalysis.imageQueueDepth", Integer.TYPE);
    public static final Config.a<s1> H = Config.a.a("camerax.core.imageAnalysis.imageReaderProxyProvider", s1.class);
    public static final Config.a<Integer> I = Config.a.a("camerax.core.imageAnalysis.outputImageFormat", ImageAnalysis.OutputImageFormat.class);
    public static final Config.a<Boolean> J;
    public static final Config.a<Boolean> K;
    private final w1 E;

    static {
        Class<Boolean> cls = Boolean.class;
        J = Config.a.a("camerax.core.imageAnalysis.onePixelShiftEnabled", cls);
        K = Config.a.a("camerax.core.imageAnalysis.outputImageRotationEnabled", cls);
    }

    public z0(@NonNull w1 w1Var) {
        this.E = w1Var;
    }

    @NonNull
    public Config b() {
        return this.E;
    }

    public int g0() {
        return ((Integer) c(F)).intValue();
    }

    public int h0(int i10) {
        return ((Integer) i(F, Integer.valueOf(i10))).intValue();
    }

    public int i0() {
        return ((Integer) c(G)).intValue();
    }

    public int j0(int i10) {
        return ((Integer) i(G, Integer.valueOf(i10))).intValue();
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public s1 k0() {
        return (s1) i(H, null);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Boolean l0(@Nullable Boolean bool) {
        return (Boolean) i(J, bool);
    }

    public int m0(int i10) {
        return ((Integer) i(I, Integer.valueOf(i10))).intValue();
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Boolean n0(@Nullable Boolean bool) {
        return (Boolean) i(K, bool);
    }

    public int o() {
        return 35;
    }
}
