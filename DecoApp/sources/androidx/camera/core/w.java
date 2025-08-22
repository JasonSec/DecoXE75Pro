package androidx.camera.core;

import android.os.Handler;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.r1;
import androidx.camera.core.impl.v;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.w1;
import androidx.camera.core.internal.h;
import java.util.UUID;
import java.util.concurrent.Executor;

@RequiresApi(21)
public final class w implements h<CameraX> {
    static final Config.a<w.a> F = Config.a.a("camerax.core.appConfig.cameraFactoryProvider", w.a.class);
    static final Config.a<v.a> G = Config.a.a("camerax.core.appConfig.deviceSurfaceManagerProvider", v.a.class);
    static final Config.a<UseCaseConfigFactory.b> H = Config.a.a("camerax.core.appConfig.useCaseConfigFactoryProvider", UseCaseConfigFactory.b.class);
    static final Config.a<Executor> I = Config.a.a("camerax.core.appConfig.cameraExecutor", Executor.class);
    static final Config.a<Handler> J = Config.a.a("camerax.core.appConfig.schedulerHandler", Handler.class);
    static final Config.a<Integer> K = Config.a.a("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE);
    static final Config.a<CameraSelector> L = Config.a.a("camerax.core.appConfig.availableCamerasLimiter", CameraSelector.class);
    private final w1 E;

    public static final class a implements h.a<CameraX, a> {

        /* renamed from: a  reason: collision with root package name */
        private final r1 f4930a;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public a() {
            this(r1.k0());
        }

        private a(r1 r1Var) {
            this.f4930a = r1Var;
            Class cls = (Class) r1Var.i(h.B, null);
            Class<CameraX> cls2 = CameraX.class;
            if (cls == null || cls.equals(cls2)) {
                m(cls2);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + kl.a.f87086c + cls);
        }

        @NonNull
        public static a d(@NonNull w wVar) {
            return new a(r1.l0(wVar));
        }

        @NonNull
        private q1 e() {
            return this.f4930a;
        }

        @NonNull
        public w c() {
            return new w(w1.i0(this.f4930a));
        }

        @NonNull
        public a g(@NonNull CameraSelector cameraSelector) {
            e().t(w.L, cameraSelector);
            return this;
        }

        @NonNull
        public a h(@NonNull Executor executor) {
            e().t(w.I, executor);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public a j(@NonNull w.a aVar) {
            e().t(w.F, aVar);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public a l(@NonNull v.a aVar) {
            e().t(w.G, aVar);
            return this;
        }

        @NonNull
        public a n(@IntRange(from = 3, to = 6) int i10) {
            e().t(w.K, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public a o(@NonNull Handler handler) {
            e().t(w.J, handler);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: r */
        public a m(@NonNull Class<CameraX> cls) {
            e().t(h.B, cls);
            if (e().i(h.A, null) == null) {
                i(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: u */
        public a i(@NonNull String str) {
            e().t(h.A, str);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public a v(@NonNull UseCaseConfigFactory.b bVar) {
            e().t(w.H, bVar);
            return this;
        }
    }

    public interface b {
        @NonNull
        w getCameraXConfig();
    }

    w(w1 w1Var) {
        this.E = w1Var;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Config b() {
        return this.E;
    }

    @Nullable
    public CameraSelector g0(@Nullable CameraSelector cameraSelector) {
        return (CameraSelector) this.E.i(L, cameraSelector);
    }

    @Nullable
    public Executor h0(@Nullable Executor executor) {
        return (Executor) this.E.i(I, executor);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public w.a i0(@Nullable w.a aVar) {
        return (w.a) this.E.i(F, aVar);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public v.a j0(@Nullable v.a aVar) {
        return (v.a) this.E.i(G, aVar);
    }

    public int k0() {
        return ((Integer) this.E.i(K, 3)).intValue();
    }

    @Nullable
    public Handler l0(@Nullable Handler handler) {
        return (Handler) this.E.i(J, handler);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public UseCaseConfigFactory.b m0(@Nullable UseCaseConfigFactory.b bVar) {
        return (UseCaseConfigFactory.b) this.E.i(H, bVar);
    }
}
