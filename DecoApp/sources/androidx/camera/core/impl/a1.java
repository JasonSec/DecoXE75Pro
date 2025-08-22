package androidx.camera.core.impl;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.impl.Config;
import androidx.camera.core.internal.g;
import androidx.camera.core.s1;
import java.util.concurrent.Executor;

@RequiresApi(21)
public final class a1 implements o2<ImageCapture>, ImageOutputConfig, g {
    public static final Config.a<Integer> F;
    public static final Config.a<Integer> G;
    public static final Config.a<i0> H = Config.a.a("camerax.core.imageCapture.captureBundle", i0.class);
    public static final Config.a<k0> I = Config.a.a("camerax.core.imageCapture.captureProcessor", k0.class);
    public static final Config.a<Integer> J;
    public static final Config.a<Integer> K;
    public static final Config.a<s1> L = Config.a.a("camerax.core.imageCapture.imageReaderProxyProvider", s1.class);
    public static final Config.a<Boolean> M = Config.a.a("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE);
    public static final Config.a<Integer> N;
    public static final Config.a<Integer> O;
    private final w1 E;

    static {
        Class cls = Integer.TYPE;
        F = Config.a.a("camerax.core.imageCapture.captureMode", cls);
        G = Config.a.a("camerax.core.imageCapture.flashMode", cls);
        Class<Integer> cls2 = Integer.class;
        J = Config.a.a("camerax.core.imageCapture.bufferFormat", cls2);
        K = Config.a.a("camerax.core.imageCapture.maxCaptureStages", cls2);
        N = Config.a.a("camerax.core.imageCapture.flashType", cls);
        O = Config.a.a("camerax.core.imageCapture.jpegCompressionQuality", cls);
    }

    public a1(@NonNull w1 w1Var) {
        this.E = w1Var;
    }

    @Nullable
    public Executor N(@Nullable Executor executor) {
        return (Executor) i(g.f4577z, executor);
    }

    @NonNull
    public Executor U() {
        return (Executor) c(g.f4577z);
    }

    @NonNull
    public Config b() {
        return this.E;
    }

    @NonNull
    public Integer g0() {
        return (Integer) c(J);
    }

    @Nullable
    public Integer h0(@Nullable Integer num) {
        return (Integer) i(J, num);
    }

    @NonNull
    public i0 i0() {
        return (i0) c(H);
    }

    @Nullable
    public i0 j0(@Nullable i0 i0Var) {
        return (i0) i(H, i0Var);
    }

    public int k0() {
        return ((Integer) c(F)).intValue();
    }

    @NonNull
    public k0 l0() {
        return (k0) c(I);
    }

    @Nullable
    public k0 m0(@Nullable k0 k0Var) {
        return (k0) i(I, k0Var);
    }

    public int n0() {
        return ((Integer) c(G)).intValue();
    }

    public int o() {
        return ((Integer) c(d1.f4204h)).intValue();
    }

    public int o0(int i10) {
        return ((Integer) i(G, Integer.valueOf(i10))).intValue();
    }

    public int p0() {
        return ((Integer) c(N)).intValue();
    }

    public int q0(int i10) {
        return ((Integer) i(N, Integer.valueOf(i10))).intValue();
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public s1 r0() {
        return (s1) i(L, null);
    }

    @IntRange(from = 1, to = 100)
    public int s0() {
        return ((Integer) c(O)).intValue();
    }

    @IntRange(from = 1, to = 100)
    public int t0(@IntRange(from = 1, to = 100) int i10) {
        return ((Integer) i(O, Integer.valueOf(i10))).intValue();
    }

    public int u0() {
        return ((Integer) c(K)).intValue();
    }

    public int v0(int i10) {
        return ((Integer) i(K, Integer.valueOf(i10))).intValue();
    }

    public boolean w0() {
        return d(F);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean x0() {
        return ((Boolean) i(M, Boolean.FALSE)).booleanValue();
    }
}
