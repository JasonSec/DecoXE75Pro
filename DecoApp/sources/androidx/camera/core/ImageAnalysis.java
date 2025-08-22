package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Pair;
import android.util.Size;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.g1;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.m0;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.r1;
import androidx.camera.core.impl.utils.t;
import androidx.camera.core.impl.w1;
import androidx.camera.core.impl.z0;
import androidx.camera.core.internal.h;
import androidx.camera.core.internal.i;
import androidx.camera.core.internal.j;
import androidx.core.util.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;

@RequiresApi(21)
public final class ImageAnalysis extends UseCase {
    private static final Boolean A = null;
    private static final boolean B = false;
    public static final int C = 0;

    /* renamed from: q  reason: collision with root package name */
    public static final int f3652q = 0;

    /* renamed from: r  reason: collision with root package name */
    public static final int f3653r = 1;

    /* renamed from: s  reason: collision with root package name */
    public static final int f3654s = 1;

    /* renamed from: t  reason: collision with root package name */
    public static final int f3655t = 2;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: u  reason: collision with root package name */
    public static final c f3656u = new c();

    /* renamed from: v  reason: collision with root package name */
    private static final String f3657v = "ImageAnalysis";

    /* renamed from: w  reason: collision with root package name */
    private static final int f3658w = 4;

    /* renamed from: x  reason: collision with root package name */
    private static final int f3659x = 0;

    /* renamed from: y  reason: collision with root package name */
    private static final int f3660y = 6;

    /* renamed from: z  reason: collision with root package name */
    private static final int f3661z = 1;

    /* renamed from: m  reason: collision with root package name */
    final p0 f3662m;

    /* renamed from: n  reason: collision with root package name */
    private final Object f3663n = new Object();
    @GuardedBy("mAnalysisLock")

    /* renamed from: o  reason: collision with root package name */
    private a f3664o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private DeferrableSurface f3665p;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface BackpressureStrategy {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OutputImageFormat {
    }

    public interface a {
        @Nullable
        Size a() {
            return null;
        }

        int b() {
            return 0;
        }

        void c(@Nullable Matrix matrix) {
        }

        void d(@NonNull q1 q1Var);
    }

    public static final class b implements ImageOutputConfig.a<b>, i.a<b>, o2.a<ImageAnalysis, z0, b> {

        /* renamed from: a  reason: collision with root package name */
        private final r1 f3666a;

        public b() {
            this(r1.k0());
        }

        private b(r1 r1Var) {
            this.f3666a = r1Var;
            Class cls = (Class) r1Var.i(h.B, null);
            Class<ImageAnalysis> cls2 = ImageAnalysis.class;
            if (cls == null || cls.equals(cls2)) {
                m(cls2);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + kl.a.f87086c + cls);
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        static b v(@NonNull Config config) {
            return new b(r1.l0(config));
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public static b w(@NonNull z0 z0Var) {
            return new b(r1.l0(z0Var));
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        /* renamed from: A */
        public b b(@NonNull CameraSelector cameraSelector) {
            e().t(o2.f4326w, cameraSelector);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: B */
        public b f(@NonNull j0.b bVar) {
            e().t(o2.f4324u, bVar);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: C */
        public b s(@NonNull j0 j0Var) {
            e().t(o2.f4322s, j0Var);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: D */
        public b j(@NonNull Size size) {
            e().t(ImageOutputConfig.f4155o, size);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: E */
        public b k(@NonNull SessionConfig sessionConfig) {
            e().t(o2.f4321r, sessionConfig);
            return this;
        }

        @NonNull
        public b F(int i10) {
            e().t(z0.G, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public b G(@NonNull s1 s1Var) {
            e().t(z0.H, s1Var);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: H */
        public b l(@NonNull Size size) {
            e().t(ImageOutputConfig.f4156p, size);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public b I(boolean z10) {
            e().t(z0.J, Boolean.valueOf(z10));
            return this;
        }

        @NonNull
        public b J(int i10) {
            e().t(z0.I, Integer.valueOf(i10));
            return this;
        }

        @RequiresApi(23)
        @NonNull
        public b K(boolean z10) {
            e().t(z0.K, Boolean.valueOf(z10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: L */
        public b q(@NonNull SessionConfig.d dVar) {
            e().t(o2.f4323t, dVar);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: M */
        public b r(@NonNull List<Pair<Integer, Size[]>> list) {
            e().t(ImageOutputConfig.f4157q, list);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: N */
        public b t(int i10) {
            e().t(o2.f4325v, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        /* renamed from: O */
        public b o(int i10) {
            e().t(ImageOutputConfig.f4151k, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: P */
        public b m(@NonNull Class<ImageAnalysis> cls) {
            e().t(h.B, cls);
            if (e().i(h.A, null) == null) {
                i(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        @NonNull
        /* renamed from: Q */
        public b i(@NonNull String str) {
            e().t(h.A, str);
            return this;
        }

        @NonNull
        /* renamed from: R */
        public b n(@NonNull Size size) {
            e().t(ImageOutputConfig.f4154n, size);
            return this;
        }

        @NonNull
        /* renamed from: S */
        public b g(int i10) {
            e().t(ImageOutputConfig.f4152l, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: T */
        public b d(@NonNull UseCase.b bVar) {
            e().t(j.D, bVar);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: U */
        public b a(boolean z10) {
            e().t(o2.f4328y, Boolean.valueOf(z10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public q1 e() {
            return this.f3666a;
        }

        @NonNull
        /* renamed from: u */
        public ImageAnalysis c() {
            if (e().i(ImageOutputConfig.f4151k, null) == null || e().i(ImageOutputConfig.f4154n, null) == null) {
                return new ImageAnalysis(p());
            }
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: x */
        public z0 p() {
            return new z0(w1.i0(this.f3666a));
        }

        @NonNull
        /* renamed from: y */
        public b h(@NonNull Executor executor) {
            e().t(i.C, executor);
            return this;
        }

        @NonNull
        public b z(int i10) {
            e().t(z0.F, Integer.valueOf(i10));
            return this;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final class c implements m0<z0> {

        /* renamed from: a  reason: collision with root package name */
        private static final Size f3667a;

        /* renamed from: b  reason: collision with root package name */
        private static final int f3668b = 1;

        /* renamed from: c  reason: collision with root package name */
        private static final int f3669c = 0;

        /* renamed from: d  reason: collision with root package name */
        private static final z0 f3670d;

        static {
            Size size = new Size(640, org.apache.commons.net.nntp.h.G);
            f3667a = size;
            f3670d = new b().j(size).t(1).o(0).p();
        }

        @NonNull
        /* renamed from: a */
        public z0 b() {
            return f3670d;
        }
    }

    ImageAnalysis(@NonNull z0 z0Var) {
        super(z0Var);
        if (((z0) g()).h0(0) == 1) {
            this.f3662m = new q0();
        } else {
            this.f3662m = new r0(z0Var.a0(androidx.camera.core.impl.utils.executor.a.b()));
        }
        this.f3662m.t(Y());
        this.f3662m.u(b0());
    }

    private boolean a0(@NonNull CameraInternal cameraInternal) {
        return b0() && k(cameraInternal) % 180 != 0;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void c0(x2 x2Var, x2 x2Var2) {
        x2Var.m();
        if (x2Var2 != null) {
            x2Var2.m();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0(String str, z0 z0Var, Size size, SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        S();
        this.f3662m.g();
        if (s(str)) {
            M(T(str, z0Var, size).o());
            w();
        }
    }

    private void h0() {
        CameraInternal d10 = d();
        if (d10 != null) {
            this.f3662m.w(k(d10));
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void A() {
        this.f3662m.f();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void D() {
        S();
        this.f3662m.j();
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [androidx.camera.core.impl.o2$a<?, ?, ?>, androidx.camera.core.impl.o2$a, androidx.camera.core.h0] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.camera.core.impl.o2<?> E(@androidx.annotation.NonNull androidx.camera.core.impl.b0 r3, @androidx.annotation.NonNull androidx.camera.core.impl.o2.a<?, ?, ?> r4) {
        /*
            r2 = this;
            java.lang.Boolean r0 = r2.X()
            androidx.camera.core.impl.a2 r3 = r3.k()
            java.lang.Class<androidx.camera.core.internal.compat.quirk.d> r1 = androidx.camera.core.internal.compat.quirk.d.class
            boolean r3 = r3.a(r1)
            androidx.camera.core.p0 r1 = r2.f3662m
            if (r0 != 0) goto L_0x0013
            goto L_0x0017
        L_0x0013:
            boolean r3 = r0.booleanValue()
        L_0x0017:
            r1.s(r3)
            java.lang.Object r3 = r2.f3663n
            monitor-enter(r3)
            androidx.camera.core.ImageAnalysis$a r0 = r2.f3664o     // Catch:{ all -> 0x0042 }
            if (r0 == 0) goto L_0x0026
            android.util.Size r0 = r0.a()     // Catch:{ all -> 0x0042 }
            goto L_0x0027
        L_0x0026:
            r0 = 0
        L_0x0027:
            monitor-exit(r3)     // Catch:{ all -> 0x0042 }
            if (r0 == 0) goto L_0x003d
            androidx.camera.core.impl.o2 r3 = r4.p()
            androidx.camera.core.impl.Config$a<android.util.Size> r1 = androidx.camera.core.impl.ImageOutputConfig.f4154n
            boolean r3 = r3.d(r1)
            if (r3 != 0) goto L_0x003d
            androidx.camera.core.impl.q1 r3 = r4.e()
            r3.t(r1, r0)
        L_0x003d:
            androidx.camera.core.impl.o2 r3 = r4.p()
            return r3
        L_0x0042:
            r4 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0042 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.ImageAnalysis.E(androidx.camera.core.impl.b0, androidx.camera.core.impl.o2$a):androidx.camera.core.impl.o2");
    }

    /* access modifiers changed from: protected */
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Size H(@NonNull Size size) {
        M(T(f(), (z0) g(), size).o());
        return size;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void J(@NonNull Matrix matrix) {
        super.J(matrix);
        this.f3662m.x(matrix);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void L(@NonNull Rect rect) {
        super.L(rect);
        this.f3662m.y(rect);
    }

    public void R() {
        synchronized (this.f3663n) {
            this.f3662m.r((Executor) null, (a) null);
            if (this.f3664o != null) {
                v();
            }
            this.f3664o = null;
        }
    }

    /* access modifiers changed from: package-private */
    public void S() {
        t.b();
        DeferrableSurface deferrableSurface = this.f3665p;
        if (deferrableSurface != null) {
            deferrableSurface.c();
            this.f3665p = null;
        }
    }

    /* access modifiers changed from: package-private */
    public SessionConfig.b T(@NonNull String str, @NonNull z0 z0Var, @NonNull Size size) {
        t.b();
        Executor executor = (Executor) r.l(z0Var.a0(androidx.camera.core.impl.utils.executor.a.b()));
        boolean z10 = true;
        int W = V() == 1 ? W() : 4;
        x2 x2Var = z0Var.k0() != null ? new x2(z0Var.k0().a(size.getWidth(), size.getHeight(), i(), W, 0)) : new x2(t1.a(size.getWidth(), size.getHeight(), i(), W));
        boolean a02 = d() != null ? a0(d()) : false;
        int height = a02 ? size.getHeight() : size.getWidth();
        int width = a02 ? size.getWidth() : size.getHeight();
        int i10 = Y() == 2 ? 1 : 35;
        boolean z11 = i() == 35 && Y() == 2;
        if (i() != 35 || ((d() == null || k(d()) == 0) && !Boolean.TRUE.equals(X()))) {
            z10 = false;
        }
        x2 x2Var2 = (z11 || z10) ? new x2(t1.a(height, width, i10, x2Var.f())) : null;
        if (x2Var2 != null) {
            this.f3662m.v(x2Var2);
        }
        h0();
        x2Var.g(this.f3662m, executor);
        SessionConfig.b q10 = SessionConfig.b.q(z0Var);
        DeferrableSurface deferrableSurface = this.f3665p;
        if (deferrableSurface != null) {
            deferrableSurface.c();
        }
        g1 g1Var = new g1(x2Var.c(), size, i());
        this.f3665p = g1Var;
        g1Var.i().addListener(new k0(x2Var, x2Var2), androidx.camera.core.impl.utils.executor.a.e());
        q10.m(this.f3665p);
        q10.g(new l0(this, str, z0Var, size));
        return q10;
    }

    @ExperimentalUseCaseApi
    @Nullable
    public Executor U() {
        return ((z0) g()).a0((Executor) null);
    }

    public int V() {
        return ((z0) g()).h0(0);
    }

    public int W() {
        return ((z0) g()).j0(6);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Boolean X() {
        return ((z0) g()).l0(A);
    }

    public int Y() {
        return ((z0) g()).m0(1);
    }

    public int Z() {
        return p();
    }

    public boolean b0() {
        return ((z0) g()).n0(Boolean.FALSE).booleanValue();
    }

    public void f0(@NonNull Executor executor, @NonNull a aVar) {
        synchronized (this.f3663n) {
            this.f3662m.r(executor, new m0(aVar));
            if (this.f3664o == null) {
                u();
            }
            this.f3664o = aVar;
        }
    }

    public void g0(int i10) {
        if (K(i10)) {
            h0();
        }
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public o2<?> h(boolean z10, @NonNull UseCaseConfigFactory useCaseConfigFactory) {
        Config a10 = useCaseConfigFactory.a(UseCaseConfigFactory.CaptureType.IMAGE_ANALYSIS, 1);
        if (z10) {
            a10 = Config.W(a10, f3656u.b());
        }
        if (a10 == null) {
            return null;
        }
        return q(a10).p();
    }

    @Nullable
    public u2 l() {
        return super.l();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public o2.a<?, ?, ?> q(@NonNull Config config) {
        return b.v(config);
    }

    @NonNull
    public String toString() {
        return "ImageAnalysis:" + j();
    }
}
