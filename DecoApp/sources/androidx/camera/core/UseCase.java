package androidx.camera.core;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.CallSuper;
import androidx.annotation.GuardedBy;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.b0;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.r1;
import androidx.camera.core.internal.h;
import androidx.camera.core.internal.utils.d;
import androidx.core.util.r;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@RequiresApi(21)
public abstract class UseCase {

    /* renamed from: a  reason: collision with root package name */
    private final Set<c> f3802a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private final Object f3803b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private State f3804c = State.INACTIVE;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private o2<?> f3805d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private o2<?> f3806e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private o2<?> f3807f;

    /* renamed from: g  reason: collision with root package name */
    private Size f3808g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private o2<?> f3809h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private Rect f3810i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    private Matrix f3811j = new Matrix();
    @GuardedBy("mCameraLock")

    /* renamed from: k  reason: collision with root package name */
    private CameraInternal f3812k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    private SessionConfig f3813l = SessionConfig.a();

    enum State {
        ACTIVE,
        INACTIVE
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3814a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                androidx.camera.core.UseCase$State[] r0 = androidx.camera.core.UseCase.State.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f3814a = r0
                androidx.camera.core.UseCase$State r1 = androidx.camera.core.UseCase.State.INACTIVE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f3814a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.core.UseCase$State r1 = androidx.camera.core.UseCase.State.ACTIVE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.UseCase.a.<clinit>():void");
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public interface b {
        void a(@NonNull CameraInfo cameraInfo);

        void b();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public interface c {
        void a(@NonNull UseCase useCase);

        void h(@NonNull UseCase useCase);

        void n(@NonNull UseCase useCase);

        void p(@NonNull UseCase useCase);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected UseCase(@NonNull o2<?> o2Var) {
        this.f3806e = o2Var;
        this.f3807f = o2Var;
    }

    private void I(@NonNull c cVar) {
        this.f3802a.remove(cVar);
    }

    private void a(@NonNull c cVar) {
        this.f3802a.add(cVar);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void A() {
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void B() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void C(@NonNull CameraInternal cameraInternal) {
        D();
        b c02 = this.f3807f.c0((b) null);
        if (c02 != null) {
            c02.b();
        }
        synchronized (this.f3803b) {
            r.a(cameraInternal == this.f3812k);
            I(this.f3812k);
            this.f3812k = null;
        }
        this.f3808g = null;
        this.f3810i = null;
        this.f3807f = this.f3806e;
        this.f3805d = null;
        this.f3809h = null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void D() {
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [androidx.camera.core.impl.o2$a<?, ?, ?>, androidx.camera.core.impl.o2$a] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.camera.core.impl.o2<?> E(@androidx.annotation.NonNull androidx.camera.core.impl.b0 r1, @androidx.annotation.NonNull androidx.camera.core.impl.o2.a<?, ?, ?> r2) {
        /*
            r0 = this;
            androidx.camera.core.impl.o2 r1 = r2.p()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.UseCase.E(androidx.camera.core.impl.b0, androidx.camera.core.impl.o2$a):androidx.camera.core.impl.o2");
    }

    @CallSuper
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void F() {
        B();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void G() {
    }

    /* access modifiers changed from: protected */
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public abstract Size H(@NonNull Size size);

    @CallSuper
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void J(@NonNull Matrix matrix) {
        this.f3811j = new Matrix(matrix);
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean K(int i10) {
        int I = ((ImageOutputConfig) g()).I(-1);
        if (I != -1 && I == i10) {
            return false;
        }
        o2.a q10 = q(this.f3806e);
        d.a(q10, i10);
        this.f3806e = q10.p();
        CameraInternal d10 = d();
        this.f3807f = d10 == null ? this.f3806e : t(d10.m(), this.f3805d, this.f3809h);
        return true;
    }

    @CallSuper
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void L(@NonNull Rect rect) {
        this.f3810i = rect;
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void M(@NonNull SessionConfig sessionConfig) {
        this.f3813l = sessionConfig;
        for (DeferrableSurface next : sessionConfig.k()) {
            if (next.e() == null) {
                next.p(getClass());
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void N(@NonNull Size size) {
        this.f3808g = H(size);
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int b() {
        return ((ImageOutputConfig) this.f3807f).v(-1);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Size c() {
        return this.f3808g;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public CameraInternal d() {
        CameraInternal cameraInternal;
        synchronized (this.f3803b) {
            cameraInternal = this.f3812k;
        }
        return cameraInternal;
    }

    /* access modifiers changed from: protected */
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public CameraControlInternal e() {
        synchronized (this.f3803b) {
            CameraInternal cameraInternal = this.f3812k;
            if (cameraInternal == null) {
                CameraControlInternal cameraControlInternal = CameraControlInternal.f4134a;
                return cameraControlInternal;
            }
            CameraControlInternal i10 = cameraInternal.i();
            return i10;
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public String f() {
        CameraInternal d10 = d();
        return ((CameraInternal) r.m(d10, "No camera attached to use case: " + this)).m().b();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public o2<?> g() {
        return this.f3807f;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public abstract o2<?> h(boolean z10, @NonNull UseCaseConfigFactory useCaseConfigFactory);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int i() {
        return this.f3807f.o();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public String j() {
        o2<?> o2Var = this.f3807f;
        String w10 = o2Var.w("<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(w10);
        return w10;
    }

    /* access modifiers changed from: protected */
    @IntRange(from = 0, to = 359)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int k(@NonNull CameraInternal cameraInternal) {
        return cameraInternal.m().s(p());
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public u2 l() {
        return m();
    }

    /* access modifiers changed from: protected */
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public u2 m() {
        CameraInternal d10 = d();
        Size c10 = c();
        if (d10 == null || c10 == null) {
            return null;
        }
        Rect r10 = r();
        if (r10 == null) {
            r10 = new Rect(0, 0, c10.getWidth(), c10.getHeight());
        }
        return u2.a(c10, r10, k(d10));
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Matrix n() {
        return this.f3811j;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public SessionConfig o() {
        return this.f3813l;
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"WrongConstant"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int p() {
        return ((ImageOutputConfig) this.f3807f).I(0);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public abstract o2.a<?, ?, ?> q(@NonNull Config config);

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Rect r() {
        return this.f3810i;
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean s(@NonNull String str) {
        if (d() == null) {
            return false;
        }
        return Objects.equals(str, f());
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public o2<?> t(@NonNull b0 b0Var, @Nullable o2<?> o2Var, @Nullable o2<?> o2Var2) {
        r1 r1Var;
        if (o2Var2 != null) {
            r1Var = r1.l0(o2Var2);
            r1Var.C(h.A);
        } else {
            r1Var = r1.k0();
        }
        for (Config.a next : this.f3806e.g()) {
            r1Var.q(next, this.f3806e.j(next), this.f3806e.c(next));
        }
        if (o2Var != null) {
            for (Config.a next2 : o2Var.g()) {
                if (!next2.c().equals(h.A.c())) {
                    r1Var.q(next2, o2Var.j(next2), o2Var.c(next2));
                }
            }
        }
        if (r1Var.d(ImageOutputConfig.f4154n)) {
            Config.a<Integer> aVar = ImageOutputConfig.f4151k;
            if (r1Var.d(aVar)) {
                r1Var.C(aVar);
            }
        }
        return E(b0Var, q(r1Var));
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void u() {
        this.f3804c = State.ACTIVE;
        x();
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void v() {
        this.f3804c = State.INACTIVE;
        x();
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void w() {
        for (c n10 : this.f3802a) {
            n10.n(this);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void x() {
        int i10 = a.f3814a[this.f3804c.ordinal()];
        if (i10 == 1) {
            for (c p10 : this.f3802a) {
                p10.p(this);
            }
        } else if (i10 == 2) {
            for (c a10 : this.f3802a) {
                a10.a(this);
            }
        }
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void y() {
        for (c h10 : this.f3802a) {
            h10.h(this);
        }
    }

    @SuppressLint({"WrongConstant"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void z(@NonNull CameraInternal cameraInternal, @Nullable o2<?> o2Var, @Nullable o2<?> o2Var2) {
        synchronized (this.f3803b) {
            this.f3812k = cameraInternal;
            a(cameraInternal);
        }
        this.f3805d = o2Var;
        this.f3809h = o2Var2;
        o2<?> t10 = t(cameraInternal.m(), this.f3805d, this.f3809h);
        this.f3807f = t10;
        b c02 = t10.c0((b) null);
        if (c02 != null) {
            c02.a(cameraInternal.m());
        }
        A();
    }
}
