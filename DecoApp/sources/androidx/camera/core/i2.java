package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Pair;
import android.util.Size;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.c1;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.k0;
import androidx.camera.core.impl.l0;
import androidx.camera.core.impl.m0;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.r1;
import androidx.camera.core.impl.utils.t;
import androidx.camera.core.impl.w1;
import androidx.camera.core.impl.y1;
import androidx.camera.core.internal.h;
import androidx.camera.core.internal.i;
import androidx.camera.core.internal.j;
import androidx.camera.core.processing.b0;
import androidx.camera.core.processing.f0;
import androidx.camera.core.processing.i0;
import androidx.camera.core.processing.z;
import androidx.core.util.r;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

@RequiresApi(21)
public final class i2 extends UseCase {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: t  reason: collision with root package name */
    public static final c f3988t = new c();

    /* renamed from: u  reason: collision with root package name */
    private static final String f3989u = "Preview";

    /* renamed from: v  reason: collision with root package name */
    private static final Executor f3990v = androidx.camera.core.impl.utils.executor.a.e();
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private d f3991m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    private Executor f3992n = f3990v;

    /* renamed from: o  reason: collision with root package name */
    private DeferrableSurface f3993o;
    @VisibleForTesting
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    SurfaceRequest f3994p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private Size f3995q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private f0 f3996r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private i0 f3997s;

    class a extends o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c1 f3998a;

        a(c1 c1Var) {
            this.f3998a = c1Var;
        }

        public void b(@NonNull q qVar) {
            super.b(qVar);
            if (this.f3998a.a(new androidx.camera.core.internal.c(qVar))) {
                i2.this.y();
            }
        }
    }

    public static final class b implements o2.a<i2, y1, b>, ImageOutputConfig.a<b>, i.a<b> {

        /* renamed from: a  reason: collision with root package name */
        private final r1 f4000a;

        public b() {
            this(r1.k0());
        }

        private b(r1 r1Var) {
            this.f4000a = r1Var;
            Class cls = (Class) r1Var.i(h.B, null);
            Class<i2> cls2 = i2.class;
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
        public static b w(@NonNull y1 y1Var) {
            return new b(r1.l0(y1Var));
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: A */
        public b f(@NonNull j0.b bVar) {
            e().t(o2.f4324u, bVar);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public b B(@NonNull k0 k0Var) {
            e().t(y1.G, k0Var);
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
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public b F(@NonNull c1 c1Var) {
            e().t(y1.F, c1Var);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public b G(boolean z10) {
            e().t(y1.H, Boolean.valueOf(z10));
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
        /* renamed from: I */
        public b q(@NonNull SessionConfig.d dVar) {
            e().t(o2.f4323t, dVar);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: J */
        public b r(@NonNull List<Pair<Integer, Size[]>> list) {
            e().t(ImageOutputConfig.f4157q, list);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: K */
        public b t(int i10) {
            e().t(o2.f4325v, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        /* renamed from: L */
        public b o(int i10) {
            e().t(ImageOutputConfig.f4151k, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: M */
        public b m(@NonNull Class<i2> cls) {
            e().t(h.B, cls);
            if (e().i(h.A, null) == null) {
                i(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        @NonNull
        /* renamed from: N */
        public b i(@NonNull String str) {
            e().t(h.A, str);
            return this;
        }

        @NonNull
        /* renamed from: O */
        public b n(@NonNull Size size) {
            e().t(ImageOutputConfig.f4154n, size);
            return this;
        }

        @NonNull
        /* renamed from: P */
        public b g(int i10) {
            e().t(ImageOutputConfig.f4152l, Integer.valueOf(i10));
            e().t(ImageOutputConfig.f4153m, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: Q */
        public b d(@NonNull UseCase.b bVar) {
            e().t(j.D, bVar);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: R */
        public b a(boolean z10) {
            e().t(o2.f4328y, Boolean.valueOf(z10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public q1 e() {
            return this.f4000a;
        }

        @NonNull
        /* renamed from: u */
        public i2 c() {
            if (e().i(ImageOutputConfig.f4151k, null) == null || e().i(ImageOutputConfig.f4154n, null) == null) {
                return new i2(p());
            }
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: x */
        public y1 p() {
            return new y1(w1.i0(this.f4000a));
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: y */
        public b h(@NonNull Executor executor) {
            e().t(i.C, executor);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: z */
        public b b(@NonNull CameraSelector cameraSelector) {
            e().t(o2.f4326w, cameraSelector);
            return this;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final class c implements m0<y1> {

        /* renamed from: a  reason: collision with root package name */
        private static final int f4001a = 2;

        /* renamed from: b  reason: collision with root package name */
        private static final int f4002b = 0;

        /* renamed from: c  reason: collision with root package name */
        private static final y1 f4003c = new b().t(2).o(0).p();

        @NonNull
        /* renamed from: a */
        public y1 b() {
            return f4003c;
        }
    }

    public interface d {
        void a(@NonNull SurfaceRequest surfaceRequest);
    }

    @MainThread
    i2(@NonNull y1 y1Var) {
        super(y1Var);
    }

    private void Q(@NonNull SessionConfig.b bVar, @NonNull String str, @NonNull y1 y1Var, @NonNull Size size) {
        if (this.f3991m != null) {
            bVar.m(this.f3993o);
        }
        bVar.g(new g2(this, str, y1Var, size));
    }

    private void R() {
        DeferrableSurface deferrableSurface = this.f3993o;
        if (deferrableSurface != null) {
            deferrableSurface.c();
            this.f3993o = null;
        }
        i0 i0Var = this.f3997s;
        if (i0Var != null) {
            i0Var.release();
            this.f3997s = null;
        }
        this.f3994p = null;
    }

    @MainThread
    @NonNull
    private SessionConfig.b T(@NonNull String str, @NonNull y1 y1Var, @NonNull Size size) {
        Size size2 = size;
        t.b();
        r.l(this.f3996r);
        CameraInternal d10 = d();
        r.l(d10);
        R();
        this.f3997s = new i0(d10, SurfaceOutput.GlTransformOptions.USE_SURFACE_TEXTURE_TRANSFORM, this.f3996r);
        Matrix matrix = new Matrix();
        Rect U = U(size2);
        Objects.requireNonNull(U);
        z zVar = new z(1, size, 34, matrix, true, U, k(d10), false);
        b0 a10 = b0.a(Collections.singletonList(zVar));
        this.f3993o = zVar;
        this.f3994p = this.f3997s.a(a10).b().get(0).v(d10);
        if (this.f3991m != null) {
            Z();
        }
        SessionConfig.b q10 = SessionConfig.b.q(y1Var);
        String str2 = str;
        y1 y1Var2 = y1Var;
        Q(q10, str, y1Var, size2);
        return q10;
    }

    @Nullable
    private Rect U(@Nullable Size size) {
        if (r() != null) {
            return r();
        }
        if (size != null) {
            return new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(String str, y1 y1Var, Size size, SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        if (s(str)) {
            M(S(str, y1Var, size).o());
            w();
        }
    }

    private void Z() {
        this.f3992n.execute(new f2((d) r.l(this.f3991m), (SurfaceRequest) r.l(this.f3994p)));
        a0();
    }

    private void a0() {
        CameraInternal d10 = d();
        d dVar = this.f3991m;
        Rect U = U(this.f3995q);
        SurfaceRequest surfaceRequest = this.f3994p;
        if (d10 != null && dVar != null && U != null && surfaceRequest != null) {
            surfaceRequest.z(SurfaceRequest.e.d(U, k(d10), b()));
        }
    }

    private void f0(@NonNull String str, @NonNull y1 y1Var, @NonNull Size size) {
        M(S(str, y1Var, size).o());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void D() {
        R();
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [androidx.camera.core.impl.o2$a<?, ?, ?>, androidx.camera.core.h0, androidx.camera.core.impl.o2$a] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.camera.core.impl.o2<?> E(@androidx.annotation.NonNull androidx.camera.core.impl.b0 r3, @androidx.annotation.NonNull androidx.camera.core.impl.o2.a<?, ?, ?> r4) {
        /*
            r2 = this;
            androidx.camera.core.impl.q1 r3 = r4.e()
            androidx.camera.core.impl.Config$a<androidx.camera.core.impl.k0> r0 = androidx.camera.core.impl.y1.G
            r1 = 0
            java.lang.Object r3 = r3.i(r0, r1)
            if (r3 == 0) goto L_0x0016
            androidx.camera.core.impl.q1 r3 = r4.e()
            androidx.camera.core.impl.Config$a<java.lang.Integer> r0 = androidx.camera.core.impl.d1.f4204h
            r1 = 35
            goto L_0x001e
        L_0x0016:
            androidx.camera.core.impl.q1 r3 = r4.e()
            androidx.camera.core.impl.Config$a<java.lang.Integer> r0 = androidx.camera.core.impl.d1.f4204h
            r1 = 34
        L_0x001e:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r3.t(r0, r1)
            androidx.camera.core.impl.o2 r3 = r4.p()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.i2.E(androidx.camera.core.impl.b0, androidx.camera.core.impl.o2$a):androidx.camera.core.impl.o2");
    }

    /* access modifiers changed from: protected */
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Size H(@NonNull Size size) {
        this.f3995q = size;
        f0(f(), (y1) g(), this.f3995q);
        return size;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void L(@NonNull Rect rect) {
        super.L(rect);
        a0();
    }

    /* access modifiers changed from: package-private */
    @MainThread
    public SessionConfig.b S(@NonNull String str, @NonNull y1 y1Var, @NonNull Size size) {
        y1 y1Var2 = y1Var;
        Size size2 = size;
        if (this.f3996r != null) {
            return T(str, y1Var, size);
        }
        t.b();
        SessionConfig.b q10 = SessionConfig.b.q(y1Var);
        k0 h02 = y1Var2.h0((k0) null);
        R();
        SurfaceRequest surfaceRequest = new SurfaceRequest(size2, d(), y1Var2.k0(false));
        this.f3994p = surfaceRequest;
        if (this.f3991m != null) {
            Z();
        }
        if (h02 != null) {
            l0.a aVar = new l0.a();
            HandlerThread handlerThread = new HandlerThread("CameraX-preview_processing");
            handlerThread.start();
            String num = Integer.toString(aVar.hashCode());
            s2 s2Var = r5;
            s2 s2Var2 = new s2(size.getWidth(), size.getHeight(), y1Var.o(), new Handler(handlerThread.getLooper()), aVar, h02, surfaceRequest.l(), num);
            q10.e(s2Var.t());
            s2Var.i().addListener(new h2(handlerThread), androidx.camera.core.impl.utils.executor.a.a());
            this.f3993o = s2Var;
            q10.n(num, Integer.valueOf(aVar.getId()));
        } else {
            c1 j02 = y1Var2.j0((c1) null);
            if (j02 != null) {
                q10.e(new a(j02));
            }
            this.f3993o = surfaceRequest.l();
        }
        Q(q10, str, y1Var2, size2);
        return q10;
    }

    @VisibleForTesting
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public f0 V() {
        return this.f3996r;
    }

    public int W() {
        return p();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void b0(@Nullable f0 f0Var) {
        this.f3996r = f0Var;
    }

    @UiThread
    public void c0(@Nullable d dVar) {
        d0(f3990v, dVar);
    }

    @UiThread
    public void d0(@NonNull Executor executor, @Nullable d dVar) {
        t.b();
        if (dVar == null) {
            this.f3991m = null;
            v();
            return;
        }
        this.f3991m = dVar;
        this.f3992n = executor;
        u();
        if (c() != null) {
            f0(f(), (y1) g(), c());
            w();
        }
    }

    public void e0(int i10) {
        if (K(i10)) {
            a0();
        }
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public o2<?> h(boolean z10, @NonNull UseCaseConfigFactory useCaseConfigFactory) {
        Config a10 = useCaseConfigFactory.a(UseCaseConfigFactory.CaptureType.PREVIEW, 1);
        if (z10) {
            a10 = Config.W(a10, f3988t.b());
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
        return "Preview:" + j();
    }
}
