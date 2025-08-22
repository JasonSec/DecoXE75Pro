package androidx.camera.core;

import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.f1;
import androidx.camera.core.impl.f2;
import androidx.camera.core.impl.k0;
import androidx.camera.core.impl.l0;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.utils.futures.c;
import androidx.camera.core.impl.utils.futures.d;
import androidx.camera.core.impl.utils.futures.f;
import java.util.concurrent.ScheduledExecutorService;

@RequiresApi(21)
final class s2 extends DeferrableSurface {
    private static final int A = 2;

    /* renamed from: z  reason: collision with root package name */
    private static final String f4892z = "ProcessingSurfaceTextur";

    /* renamed from: n  reason: collision with root package name */
    final Object f4893n = new Object();

    /* renamed from: o  reason: collision with root package name */
    private final f1.a f4894o;
    @GuardedBy("mLock")

    /* renamed from: p  reason: collision with root package name */
    boolean f4895p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    private final Size f4896q;

    /* renamed from: r  reason: collision with root package name */
    private final b2 f4897r;

    /* renamed from: s  reason: collision with root package name */
    private final Surface f4898s;

    /* renamed from: t  reason: collision with root package name */
    private final Handler f4899t;

    /* renamed from: u  reason: collision with root package name */
    final l0 f4900u;
    @GuardedBy("mLock")
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    final k0 f4901v;

    /* renamed from: w  reason: collision with root package name */
    private final o f4902w;

    /* renamed from: x  reason: collision with root package name */
    private final DeferrableSurface f4903x;

    /* renamed from: y  reason: collision with root package name */
    private String f4904y;

    class a implements c<Surface> {
        a() {
        }

        public void a(@NonNull Throwable th2) {
            y1.d(s2.f4892z, "Failed to extract Listenable<Surface>.", th2);
        }

        /* renamed from: b */
        public void onSuccess(@Nullable Surface surface) {
            synchronized (s2.this.f4893n) {
                s2.this.f4901v.a(surface, 1);
            }
        }
    }

    s2(int i10, int i11, int i12, @Nullable Handler handler, @NonNull l0 l0Var, @NonNull k0 k0Var, @NonNull DeferrableSurface deferrableSurface, @NonNull String str) {
        super(new Size(i10, i11), i12);
        q2 q2Var = new q2(this);
        this.f4894o = q2Var;
        this.f4895p = false;
        Size size = new Size(i10, i11);
        this.f4896q = size;
        if (handler != null) {
            this.f4899t = handler;
        } else {
            Looper myLooper = Looper.myLooper();
            if (myLooper != null) {
                this.f4899t = new Handler(myLooper);
            } else {
                throw new IllegalStateException("Creating a ProcessingSurface requires a non-null Handler, or be created  on a thread with a Looper.");
            }
        }
        ScheduledExecutorService g10 = androidx.camera.core.impl.utils.executor.a.g(this.f4899t);
        b2 b2Var = new b2(i10, i11, i12, 2);
        this.f4897r = b2Var;
        b2Var.g(q2Var, g10);
        this.f4898s = b2Var.c();
        this.f4902w = b2Var.n();
        this.f4901v = k0Var;
        k0Var.c(size);
        this.f4900u = l0Var;
        this.f4903x = deferrableSurface;
        this.f4904y = str;
        f.b(deferrableSurface.h(), new a(), androidx.camera.core.impl.utils.executor.a.a());
        i().addListener(new r2(this), androidx.camera.core.impl.utils.executor.a.a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(f1 f1Var) {
        synchronized (this.f4893n) {
            u(f1Var);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Surface w(Surface surface) {
        return this.f4898s;
    }

    /* access modifiers changed from: private */
    public void x() {
        synchronized (this.f4893n) {
            if (!this.f4895p) {
                this.f4897r.e();
                this.f4897r.close();
                this.f4898s.release();
                this.f4903x.c();
                this.f4895p = true;
            }
        }
    }

    @NonNull
    public e3.a<Surface> o() {
        return d.b(this.f4903x.h()).e(new p2(this), androidx.camera.core.impl.utils.executor.a.a());
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public o t() {
        o oVar;
        synchronized (this.f4893n) {
            if (!this.f4895p) {
                oVar = this.f4902w;
            } else {
                throw new IllegalStateException("ProcessingSurface already released!");
            }
        }
        return oVar;
    }

    /* access modifiers changed from: package-private */
    @GuardedBy("mLock")
    public void u(f1 f1Var) {
        q1 q1Var;
        if (!this.f4895p) {
            try {
                q1Var = f1Var.h();
            } catch (IllegalStateException e10) {
                y1.d(f4892z, "Failed to acquire next image.", e10);
                q1Var = null;
            }
            if (q1Var != null) {
                m1 e32 = q1Var.e3();
                if (e32 == null) {
                    q1Var.close();
                    return;
                }
                Integer num = (Integer) e32.b().d(this.f4904y);
                if (num == null) {
                    q1Var.close();
                } else if (this.f4900u.getId() != num.intValue()) {
                    y1.p(f4892z, "ImageProxyBundle does not contain this id: " + num);
                    q1Var.close();
                } else {
                    f2 f2Var = new f2(q1Var, this.f4904y);
                    try {
                        k();
                        this.f4901v.e(f2Var);
                        f2Var.c();
                        d();
                    } catch (DeferrableSurface.SurfaceClosedException unused) {
                        y1.a(f4892z, "The ProcessingSurface has been closed. Don't process the incoming image.");
                        f2Var.c();
                    }
                }
            }
        }
    }
}
