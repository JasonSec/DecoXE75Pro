package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.VideoCapture;
import androidx.camera.core.impl.Config;
import androidx.camera.core.internal.i;

@RequiresApi(21)
public final class p2 implements o2<VideoCapture>, ImageOutputConfig, i {
    public static final Config.a<Integer> F;
    public static final Config.a<Integer> G;
    public static final Config.a<Integer> H;
    public static final Config.a<Integer> I;
    public static final Config.a<Integer> J;
    public static final Config.a<Integer> K;
    public static final Config.a<Integer> L;
    private final w1 E;

    static {
        Class cls = Integer.TYPE;
        F = Config.a.a("camerax.core.videoCapture.recordingFrameRate", cls);
        G = Config.a.a("camerax.core.videoCapture.bitRate", cls);
        H = Config.a.a("camerax.core.videoCapture.intraFrameInterval", cls);
        I = Config.a.a("camerax.core.videoCapture.audioBitRate", cls);
        J = Config.a.a("camerax.core.videoCapture.audioSampleRate", cls);
        K = Config.a.a("camerax.core.videoCapture.audioChannelCount", cls);
        L = Config.a.a("camerax.core.videoCapture.audioMinBufferSize", cls);
    }

    public p2(@NonNull w1 w1Var) {
        this.E = w1Var;
    }

    @NonNull
    public Config b() {
        return this.E;
    }

    public int g0() {
        return ((Integer) c(I)).intValue();
    }

    public int h0(int i10) {
        return ((Integer) i(I, Integer.valueOf(i10))).intValue();
    }

    public int i0() {
        return ((Integer) c(K)).intValue();
    }

    public int j0(int i10) {
        return ((Integer) i(K, Integer.valueOf(i10))).intValue();
    }

    public int k0() {
        return ((Integer) c(L)).intValue();
    }

    public int l0(int i10) {
        return ((Integer) i(L, Integer.valueOf(i10))).intValue();
    }

    public int m0() {
        return ((Integer) c(J)).intValue();
    }

    public int n0(int i10) {
        return ((Integer) i(J, Integer.valueOf(i10))).intValue();
    }

    public int o() {
        return 34;
    }

    public int o0() {
        return ((Integer) c(G)).intValue();
    }

    public int p0(int i10) {
        return ((Integer) i(G, Integer.valueOf(i10))).intValue();
    }

    public int q0() {
        return ((Integer) c(H)).intValue();
    }

    public int r0(int i10) {
        return ((Integer) i(H, Integer.valueOf(i10))).intValue();
    }

    public int s0() {
        return ((Integer) c(F)).intValue();
    }

    public int t0(int i10) {
        return ((Integer) i(F, Integer.valueOf(i10))).intValue();
    }
}
