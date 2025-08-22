package androidx.camera.core.impl;

import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.UseCase;
import androidx.camera.core.h0;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.j0;
import androidx.camera.core.internal.h;
import androidx.camera.core.internal.j;

@RequiresApi(21)
public interface o2<T extends UseCase> extends h<T>, j, d1 {

    /* renamed from: r  reason: collision with root package name */
    public static final Config.a<SessionConfig> f4321r = Config.a.a("camerax.core.useCase.defaultSessionConfig", SessionConfig.class);

    /* renamed from: s  reason: collision with root package name */
    public static final Config.a<j0> f4322s = Config.a.a("camerax.core.useCase.defaultCaptureConfig", j0.class);

    /* renamed from: t  reason: collision with root package name */
    public static final Config.a<SessionConfig.d> f4323t = Config.a.a("camerax.core.useCase.sessionConfigUnpacker", SessionConfig.d.class);

    /* renamed from: u  reason: collision with root package name */
    public static final Config.a<j0.b> f4324u = Config.a.a("camerax.core.useCase.captureConfigUnpacker", j0.b.class);

    /* renamed from: v  reason: collision with root package name */
    public static final Config.a<Integer> f4325v = Config.a.a("camerax.core.useCase.surfaceOccupancyPriority", Integer.TYPE);

    /* renamed from: w  reason: collision with root package name */
    public static final Config.a<CameraSelector> f4326w;

    /* renamed from: x  reason: collision with root package name */
    public static final Config.a<Range<Integer>> f4327x;

    /* renamed from: y  reason: collision with root package name */
    public static final Config.a<Boolean> f4328y = Config.a.a("camerax.core.useCase.zslDisabled", Boolean.TYPE);

    public interface a<T extends UseCase, C extends o2<T>, B> extends h.a<T, B>, h0<T>, j.a<B> {
        @NonNull
        B a(boolean z10);

        @NonNull
        B b(@NonNull CameraSelector cameraSelector);

        @NonNull
        B f(@NonNull j0.b bVar);

        @NonNull
        B k(@NonNull SessionConfig sessionConfig);

        @NonNull
        C p();

        @NonNull
        B q(@NonNull SessionConfig.d dVar);

        @NonNull
        B s(@NonNull j0 j0Var);

        @NonNull
        B t(int i10);
    }

    static {
        Class<CameraSelector> cls = CameraSelector.class;
        f4326w = Config.a.a("camerax.core.useCase.cameraSelector", cls);
        f4327x = Config.a.a("camerax.core.useCase.targetFrameRate", cls);
    }

    int F(int i10) {
        return ((Integer) i(f4325v, Integer.valueOf(i10))).intValue();
    }

    @NonNull
    j0.b K() {
        return (j0.b) c(f4324u);
    }

    @NonNull
    Range<Integer> L() {
        return (Range) c(f4327x);
    }

    @NonNull
    SessionConfig O() {
        return (SessionConfig) c(f4321r);
    }

    boolean P(boolean z10) {
        return ((Boolean) i(f4328y, Boolean.valueOf(z10))).booleanValue();
    }

    int Q() {
        return ((Integer) c(f4325v)).intValue();
    }

    @NonNull
    SessionConfig.d R() {
        return (SessionConfig.d) c(f4323t);
    }

    @Nullable
    Range<Integer> V(@Nullable Range<Integer> range) {
        return (Range) i(f4327x, range);
    }

    @NonNull
    j0 X() {
        return (j0) c(f4322s);
    }

    @NonNull
    CameraSelector a() {
        return (CameraSelector) c(f4326w);
    }

    @Nullable
    CameraSelector b0(@Nullable CameraSelector cameraSelector) {
        return (CameraSelector) i(f4326w, cameraSelector);
    }

    @Nullable
    SessionConfig.d d0(@Nullable SessionConfig.d dVar) {
        return (SessionConfig.d) i(f4323t, dVar);
    }

    @Nullable
    SessionConfig p(@Nullable SessionConfig sessionConfig) {
        return (SessionConfig) i(f4321r, sessionConfig);
    }

    @Nullable
    j0.b r(@Nullable j0.b bVar) {
        return (j0.b) i(f4324u, bVar);
    }

    @Nullable
    j0 u(@Nullable j0 j0Var) {
        return (j0) i(f4322s, j0Var);
    }
}
