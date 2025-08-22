package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.DoNotInline;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.c0;
import androidx.camera.camera2.internal.compat.d;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.camera2.internal.k3;
import androidx.camera.camera2.internal.w3;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.utils.futures.f;
import androidx.camera.core.impl.v0;
import androidx.camera.core.y1;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

@RequiresApi(21)
class q3 extends k3.a implements k3, w3.b {

    /* renamed from: o  reason: collision with root package name */
    private static final String f3352o = "SyncCaptureSessionBase";

    /* renamed from: a  reason: collision with root package name */
    final Object f3353a = new Object();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    final f2 f3354b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    final Handler f3355c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    final Executor f3356d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final ScheduledExecutorService f3357e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    k3.a f3358f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    d f3359g;
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    e3.a<Void> f3360h;
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    CallbackToFutureAdapter.a<Void> f3361i;
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private e3.a<List<Surface>> f3362j;
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private List<DeferrableSurface> f3363k = null;
    @GuardedBy("mLock")

    /* renamed from: l  reason: collision with root package name */
    private boolean f3364l = false;
    @GuardedBy("mLock")

    /* renamed from: m  reason: collision with root package name */
    private boolean f3365m = false;
    @GuardedBy("mLock")

    /* renamed from: n  reason: collision with root package name */
    private boolean f3366n = false;

    class a implements androidx.camera.core.impl.utils.futures.c<Void> {
        a() {
        }

        public void a(@NonNull Throwable th2) {
            q3.this.i();
            q3 q3Var = q3.this;
            q3Var.f3354b.j(q3Var);
        }

        /* renamed from: b */
        public void onSuccess(@Nullable Void voidR) {
        }
    }

    class b extends CameraCaptureSession.StateCallback {
        b() {
        }

        public void onActive(@NonNull CameraCaptureSession cameraCaptureSession) {
            q3.this.H(cameraCaptureSession);
            q3 q3Var = q3.this;
            q3Var.u(q3Var);
        }

        @RequiresApi(api = 26)
        public void onCaptureQueueEmpty(@NonNull CameraCaptureSession cameraCaptureSession) {
            q3.this.H(cameraCaptureSession);
            q3 q3Var = q3.this;
            q3Var.v(q3Var);
        }

        public void onClosed(@NonNull CameraCaptureSession cameraCaptureSession) {
            q3.this.H(cameraCaptureSession);
            q3 q3Var = q3.this;
            q3Var.w(q3Var);
        }

        public void onConfigureFailed(@NonNull CameraCaptureSession cameraCaptureSession) {
            CallbackToFutureAdapter.a<Void> aVar;
            try {
                q3.this.H(cameraCaptureSession);
                q3 q3Var = q3.this;
                q3Var.x(q3Var);
                synchronized (q3.this.f3353a) {
                    r.m(q3.this.f3361i, "OpenCaptureSession completer should not null");
                    q3 q3Var2 = q3.this;
                    aVar = q3Var2.f3361i;
                    q3Var2.f3361i = null;
                }
                aVar.f(new IllegalStateException("onConfigureFailed"));
            } catch (Throwable th2) {
                synchronized (q3.this.f3353a) {
                    r.m(q3.this.f3361i, "OpenCaptureSession completer should not null");
                    q3 q3Var3 = q3.this;
                    CallbackToFutureAdapter.a<Void> aVar2 = q3Var3.f3361i;
                    q3Var3.f3361i = null;
                    aVar2.f(new IllegalStateException("onConfigureFailed"));
                    throw th2;
                }
            }
        }

        public void onConfigured(@NonNull CameraCaptureSession cameraCaptureSession) {
            CallbackToFutureAdapter.a<Void> aVar;
            try {
                q3.this.H(cameraCaptureSession);
                q3 q3Var = q3.this;
                q3Var.y(q3Var);
                synchronized (q3.this.f3353a) {
                    r.m(q3.this.f3361i, "OpenCaptureSession completer should not null");
                    q3 q3Var2 = q3.this;
                    aVar = q3Var2.f3361i;
                    q3Var2.f3361i = null;
                }
                aVar.c(null);
            } catch (Throwable th2) {
                synchronized (q3.this.f3353a) {
                    r.m(q3.this.f3361i, "OpenCaptureSession completer should not null");
                    q3 q3Var3 = q3.this;
                    CallbackToFutureAdapter.a<Void> aVar2 = q3Var3.f3361i;
                    q3Var3.f3361i = null;
                    aVar2.c(null);
                    throw th2;
                }
            }
        }

        public void onReady(@NonNull CameraCaptureSession cameraCaptureSession) {
            q3.this.H(cameraCaptureSession);
            q3 q3Var = q3.this;
            q3Var.z(q3Var);
        }

        @RequiresApi(api = 23)
        public void onSurfacePrepared(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull Surface surface) {
            q3.this.H(cameraCaptureSession);
            q3 q3Var = q3.this;
            q3Var.B(q3Var, surface);
        }
    }

    @RequiresApi(23)
    private static class c {
        private c() {
        }

        @DoNotInline
        static Surface a(CameraCaptureSession cameraCaptureSession) {
            return cameraCaptureSession.getInputSurface();
        }
    }

    q3(@NonNull f2 f2Var, @NonNull Executor executor, @NonNull ScheduledExecutorService scheduledExecutorService, @NonNull Handler handler) {
        this.f3354b = f2Var;
        this.f3355c = handler;
        this.f3356d = executor;
        this.f3357e = scheduledExecutorService;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K() {
        A(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(k3 k3Var) {
        this.f3354b.h(this);
        A(k3Var);
        Objects.requireNonNull(this.f3358f);
        this.f3358f.w(k3Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(k3 k3Var) {
        Objects.requireNonNull(this.f3358f);
        this.f3358f.A(k3Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object N(List list, c0 c0Var, SessionConfigurationCompat sessionConfigurationCompat, CallbackToFutureAdapter.a aVar) throws Exception {
        String str;
        synchronized (this.f3353a) {
            I(list);
            r.o(this.f3361i == null, "The openCaptureSessionCompleter can only set once!");
            this.f3361i = aVar;
            c0Var.a(sessionConfigurationCompat);
            str = "openCaptureSession[session=" + this + "]";
        }
        return str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e3.a O(List list, List list2) throws Exception {
        y1.a(f3352o, "[" + this + "] getSurface...done");
        return list2.contains((Object) null) ? f.f(new DeferrableSurface.SurfaceClosedException("Surface closed", (DeferrableSurface) list.get(list2.indexOf((Object) null)))) : list2.isEmpty() ? f.f(new IllegalArgumentException("Unable to open capture session without surfaces")) : f.h(list2);
    }

    /* access modifiers changed from: package-private */
    public void A(@NonNull k3 k3Var) {
        e3.a<Void> aVar;
        synchronized (this.f3353a) {
            if (!this.f3366n) {
                this.f3366n = true;
                r.m(this.f3360h, "Need to call openCaptureSession before using this API.");
                aVar = this.f3360h;
            } else {
                aVar = null;
            }
        }
        if (aVar != null) {
            aVar.addListener(new l3(this, k3Var), androidx.camera.core.impl.utils.executor.a.a());
        }
    }

    @RequiresApi(api = 23)
    public void B(@NonNull k3 k3Var, @NonNull Surface surface) {
        Objects.requireNonNull(this.f3358f);
        this.f3358f.B(k3Var, surface);
    }

    /* access modifiers changed from: package-private */
    public void H(@NonNull CameraCaptureSession cameraCaptureSession) {
        if (this.f3359g == null) {
            this.f3359g = d.g(cameraCaptureSession, this.f3355c);
        }
    }

    /* access modifiers changed from: package-private */
    public void I(@NonNull List<DeferrableSurface> list) throws DeferrableSurface.SurfaceClosedException {
        synchronized (this.f3353a) {
            P();
            v0.f(list);
            this.f3363k = list;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean J() {
        boolean z10;
        synchronized (this.f3353a) {
            z10 = this.f3360h != null;
        }
        return z10;
    }

    /* access modifiers changed from: package-private */
    public void P() {
        synchronized (this.f3353a) {
            List<DeferrableSurface> list = this.f3363k;
            if (list != null) {
                v0.e(list);
                this.f3363k = null;
            }
        }
    }

    @NonNull
    public Executor a() {
        return this.f3356d;
    }

    public void b() throws CameraAccessException {
        r.m(this.f3359g, "Need to call openCaptureSession before using this API.");
        this.f3359g.e().stopRepeating();
    }

    public void c() throws CameraAccessException {
        r.m(this.f3359g, "Need to call openCaptureSession before using this API.");
        this.f3359g.e().abortCaptures();
    }

    public void close() {
        r.m(this.f3359g, "Need to call openCaptureSession before using this API.");
        this.f3354b.i(this);
        this.f3359g.e().close();
        a().execute(new p3(this));
    }

    public int d(@NonNull List<CaptureRequest> list, @NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        r.m(this.f3359g, "Need to call openCaptureSession before using this API.");
        return this.f3359g.a(list, executor, captureCallback);
    }

    public int e(@NonNull List<CaptureRequest> list, @NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        r.m(this.f3359g, "Need to call openCaptureSession before using this API.");
        return this.f3359g.c(list, executor, captureCallback);
    }

    public int f(@NonNull CaptureRequest captureRequest, @NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        r.m(this.f3359g, "Need to call openCaptureSession before using this API.");
        return this.f3359g.d(captureRequest, executor, captureCallback);
    }

    public int g(@NonNull CaptureRequest captureRequest, @NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        r.m(this.f3359g, "Need to call openCaptureSession before using this API.");
        return this.f3359g.b(captureRequest, executor, captureCallback);
    }

    @NonNull
    public k3.a h() {
        return this;
    }

    public void i() {
        P();
    }

    public int j(@NonNull CaptureRequest captureRequest, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        r.m(this.f3359g, "Need to call openCaptureSession before using this API.");
        return this.f3359g.b(captureRequest, a(), captureCallback);
    }

    @NonNull
    public CameraDevice k() {
        r.l(this.f3359g);
        return this.f3359g.e().getDevice();
    }

    public int l(@NonNull CaptureRequest captureRequest, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        r.m(this.f3359g, "Need to call openCaptureSession before using this API.");
        return this.f3359g.d(captureRequest, a(), captureCallback);
    }

    @NonNull
    public e3.a<Void> m(@NonNull CameraDevice cameraDevice, @NonNull SessionConfigurationCompat sessionConfigurationCompat, @NonNull List<DeferrableSurface> list) {
        synchronized (this.f3353a) {
            if (this.f3365m) {
                e3.a<Void> f10 = f.f(new CancellationException("Opener is disabled"));
                return f10;
            }
            this.f3354b.l(this);
            e3.a<Void> a10 = CallbackToFutureAdapter.a(new n3(this, list, c0.d(cameraDevice, this.f3355c), sessionConfigurationCompat));
            this.f3360h = a10;
            f.b(a10, new a(), androidx.camera.core.impl.utils.executor.a.a());
            e3.a<Void> j10 = f.j(this.f3360h);
            return j10;
        }
    }

    @NonNull
    public SessionConfigurationCompat n(int i10, @NonNull List<androidx.camera.camera2.internal.compat.params.c> list, @NonNull k3.a aVar) {
        this.f3358f = aVar;
        return new SessionConfigurationCompat(i10, list, a(), new b());
    }

    @NonNull
    public e3.a<List<Surface>> o(@NonNull List<DeferrableSurface> list, long j10) {
        synchronized (this.f3353a) {
            if (this.f3365m) {
                e3.a<List<Surface>> f10 = f.f(new CancellationException("Opener is disabled"));
                return f10;
            }
            androidx.camera.core.impl.utils.futures.d<T> f11 = androidx.camera.core.impl.utils.futures.d.b(v0.k(list, false, j10, a(), this.f3357e)).f(new m3(this, list), a());
            this.f3362j = f11;
            e3.a<List<Surface>> j11 = f.j(f11);
            return j11;
        }
    }

    @Nullable
    public Surface p() {
        r.l(this.f3359g);
        return c.a(this.f3359g.e());
    }

    public int q(@NonNull List<CaptureRequest> list, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        r.m(this.f3359g, "Need to call openCaptureSession before using this API.");
        return this.f3359g.c(list, a(), captureCallback);
    }

    public int r(@NonNull List<CaptureRequest> list, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        r.m(this.f3359g, "Need to call openCaptureSession before using this API.");
        return this.f3359g.a(list, a(), captureCallback);
    }

    @NonNull
    public d s() {
        r.l(this.f3359g);
        return this.f3359g;
    }

    public boolean stop() {
        boolean z10;
        e3.a<List<Surface>> aVar = null;
        try {
            synchronized (this.f3353a) {
                if (!this.f3365m) {
                    e3.a<List<Surface>> aVar2 = this.f3362j;
                    if (aVar2 != null) {
                        aVar = aVar2;
                    }
                    this.f3365m = true;
                }
                z10 = !J();
            }
            if (aVar != null) {
                aVar.cancel(true);
            }
            return z10;
        } catch (Throwable th2) {
            if (aVar != null) {
                aVar.cancel(true);
            }
            throw th2;
        }
    }

    @NonNull
    public e3.a<Void> t() {
        return f.h(null);
    }

    public void u(@NonNull k3 k3Var) {
        Objects.requireNonNull(this.f3358f);
        this.f3358f.u(k3Var);
    }

    @RequiresApi(api = 26)
    public void v(@NonNull k3 k3Var) {
        Objects.requireNonNull(this.f3358f);
        this.f3358f.v(k3Var);
    }

    public void w(@NonNull k3 k3Var) {
        e3.a<Void> aVar;
        synchronized (this.f3353a) {
            if (!this.f3364l) {
                this.f3364l = true;
                r.m(this.f3360h, "Need to call openCaptureSession before using this API.");
                aVar = this.f3360h;
            } else {
                aVar = null;
            }
        }
        i();
        if (aVar != null) {
            aVar.addListener(new o3(this, k3Var), androidx.camera.core.impl.utils.executor.a.a());
        }
    }

    public void x(@NonNull k3 k3Var) {
        Objects.requireNonNull(this.f3358f);
        i();
        this.f3354b.j(this);
        this.f3358f.x(k3Var);
    }

    public void y(@NonNull k3 k3Var) {
        Objects.requireNonNull(this.f3358f);
        this.f3354b.k(this);
        this.f3358f.y(k3Var);
    }

    public void z(@NonNull k3 k3Var) {
        Objects.requireNonNull(this.f3358f);
        this.f3358f.z(k3Var);
    }
}
