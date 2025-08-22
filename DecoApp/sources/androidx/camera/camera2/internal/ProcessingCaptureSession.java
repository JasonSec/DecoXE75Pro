package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.camera2.interop.m;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.i2;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.d2;
import androidx.camera.core.impl.e2;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.utils.futures.f;
import androidx.camera.core.impl.v0;
import androidx.camera.core.impl.x1;
import androidx.camera.core.y1;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

@RequiresApi(21)
@OptIn(markerClass = {ExperimentalCamera2Interop.class})
final class ProcessingCaptureSession implements d2 {

    /* renamed from: q  reason: collision with root package name */
    private static final String f2889q = "ProcessingCaptureSession";

    /* renamed from: r  reason: collision with root package name */
    private static final long f2890r = 5000;

    /* renamed from: s  reason: collision with root package name */
    private static List<DeferrableSurface> f2891s = new ArrayList();

    /* renamed from: t  reason: collision with root package name */
    private static int f2892t = 0;

    /* renamed from: a  reason: collision with root package name */
    private final d2 f2893a;

    /* renamed from: b  reason: collision with root package name */
    private final t0 f2894b;

    /* renamed from: c  reason: collision with root package name */
    final Executor f2895c;

    /* renamed from: d  reason: collision with root package name */
    private final ScheduledExecutorService f2896d;

    /* renamed from: e  reason: collision with root package name */
    private final CaptureSession f2897e = new CaptureSession();

    /* renamed from: f  reason: collision with root package name */
    private List<DeferrableSurface> f2898f = new ArrayList();
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private SessionConfig f2899g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private n1 f2900h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private SessionConfig f2901i;

    /* renamed from: j  reason: collision with root package name */
    private ProcessorState f2902j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private volatile j0 f2903k = null;

    /* renamed from: l  reason: collision with root package name */
    volatile boolean f2904l = false;

    /* renamed from: m  reason: collision with root package name */
    private final d f2905m;

    /* renamed from: n  reason: collision with root package name */
    private m f2906n = new m.a().c();

    /* renamed from: o  reason: collision with root package name */
    private m f2907o = new m.a().c();

    /* renamed from: p  reason: collision with root package name */
    private int f2908p = 0;

    private enum ProcessorState {
        UNINITIALIZED,
        SESSION_INITIALIZED,
        ON_CAPTURE_SESSION_STARTED,
        ON_CAPTURE_SESSION_ENDED,
        CLOSED
    }

    class a implements androidx.camera.core.impl.utils.futures.c<Void> {
        a() {
        }

        public void a(@NonNull Throwable th2) {
            y1.d(ProcessingCaptureSession.f2889q, "open session failed ", th2);
            ProcessingCaptureSession.this.close();
        }

        /* renamed from: b */
        public void onSuccess(@Nullable Void voidR) {
        }
    }

    class b implements d2.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j0 f2910a;

        b(j0 j0Var) {
            this.f2910a = j0Var;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void i(j0 j0Var) {
            for (o c10 : j0Var.b()) {
                c10.c(new CameraCaptureFailure(CameraCaptureFailure.Reason.ERROR));
            }
            ProcessingCaptureSession.this.f2904l = false;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void j(j0 j0Var) {
            for (o b10 : j0Var.b()) {
                b10.b(new q.a());
            }
            ProcessingCaptureSession.this.f2904l = false;
        }

        public void a(int i10) {
        }

        public void b(int i10) {
            ProcessingCaptureSession.this.f2895c.execute(new g3(this, this.f2910a));
        }

        public void c(int i10) {
            ProcessingCaptureSession.this.f2895c.execute(new h3(this, this.f2910a));
        }

        public void d(int i10, long j10) {
        }

        public void e(int i10) {
        }

        public void f(long j10, int i10, @NonNull Map<CaptureResult.Key, Object> map) {
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2912a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.camera.camera2.internal.ProcessingCaptureSession$ProcessorState[] r0 = androidx.camera.camera2.internal.ProcessingCaptureSession.ProcessorState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f2912a = r0
                androidx.camera.camera2.internal.ProcessingCaptureSession$ProcessorState r1 = androidx.camera.camera2.internal.ProcessingCaptureSession.ProcessorState.UNINITIALIZED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f2912a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.camera2.internal.ProcessingCaptureSession$ProcessorState r1 = androidx.camera.camera2.internal.ProcessingCaptureSession.ProcessorState.SESSION_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f2912a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.camera.camera2.internal.ProcessingCaptureSession$ProcessorState r1 = androidx.camera.camera2.internal.ProcessingCaptureSession.ProcessorState.ON_CAPTURE_SESSION_STARTED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f2912a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.camera.camera2.internal.ProcessingCaptureSession$ProcessorState r1 = androidx.camera.camera2.internal.ProcessingCaptureSession.ProcessorState.ON_CAPTURE_SESSION_ENDED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f2912a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.camera.camera2.internal.ProcessingCaptureSession$ProcessorState r1 = androidx.camera.camera2.internal.ProcessingCaptureSession.ProcessorState.CLOSED     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.ProcessingCaptureSession.c.<clinit>():void");
        }
    }

    private static class d implements d2.a {
        d() {
        }

        public void a(int i10) {
        }

        public void b(int i10) {
        }

        public void c(int i10) {
        }

        public void d(int i10, long j10) {
        }

        public void e(int i10) {
        }

        public void f(long j10, int i10, @NonNull Map<CaptureResult.Key, Object> map) {
        }
    }

    ProcessingCaptureSession(@NonNull d2 d2Var, @NonNull t0 t0Var, @NonNull Executor executor, @NonNull ScheduledExecutorService scheduledExecutorService) {
        this.f2893a = d2Var;
        this.f2894b = t0Var;
        this.f2895c = executor;
        this.f2896d = scheduledExecutorService;
        this.f2902j = ProcessorState.UNINITIALIZED;
        this.f2905m = new d();
        int i10 = f2892t;
        f2892t = i10 + 1;
        this.f2908p = i10;
        y1.a(f2889q, "New ProcessingCaptureSession (id=" + this.f2908p + ")");
    }

    private static void l(@NonNull List<j0> list) {
        for (j0 b10 : list) {
            for (o a10 : b10.b()) {
                a10.a();
            }
        }
    }

    private static List<e2> m(List<DeferrableSurface> list) {
        ArrayList arrayList = new ArrayList();
        for (DeferrableSurface next : list) {
            r.b(next instanceof e2, "Surface must be SessionProcessorSurface");
            arrayList.add((e2) next);
        }
        return arrayList;
    }

    private boolean n(@NonNull List<j0> list) {
        if (list.isEmpty()) {
            return false;
        }
        for (j0 g10 : list) {
            if (g10.g() != 2) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o() {
        v0.e(this.f2898f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e3.a q(SessionConfig sessionConfig, CameraDevice cameraDevice, w3 w3Var, List list) throws Exception {
        y1.a(f2889q, "-- getSurfaces done, start init (id=" + this.f2908p + ")");
        if (this.f2902j == ProcessorState.CLOSED) {
            return f.f(new IllegalStateException("SessionProcessorCaptureSession is closed."));
        }
        x1 x1Var = null;
        if (list.contains((Object) null)) {
            return f.f(new DeferrableSurface.SurfaceClosedException("Surface closed", sessionConfig.k().get(list.indexOf((Object) null))));
        }
        try {
            v0.f(this.f2898f);
            x1 x1Var2 = null;
            x1 x1Var3 = null;
            for (int i10 = 0; i10 < sessionConfig.k().size(); i10++) {
                DeferrableSurface deferrableSurface = sessionConfig.k().get(i10);
                if (Objects.equals(deferrableSurface.e(), i2.class)) {
                    x1Var = x1.a(deferrableSurface.h().get(), new Size(deferrableSurface.f().getWidth(), deferrableSurface.f().getHeight()), deferrableSurface.g());
                } else if (Objects.equals(deferrableSurface.e(), ImageCapture.class)) {
                    x1Var2 = x1.a(deferrableSurface.h().get(), new Size(deferrableSurface.f().getWidth(), deferrableSurface.f().getHeight()), deferrableSurface.g());
                } else if (Objects.equals(deferrableSurface.e(), ImageAnalysis.class)) {
                    x1Var3 = x1.a(deferrableSurface.h().get(), new Size(deferrableSurface.f().getWidth(), deferrableSurface.f().getHeight()), deferrableSurface.g());
                }
            }
            this.f2902j = ProcessorState.SESSION_INITIALIZED;
            y1.p(f2889q, "== initSession (id=" + this.f2908p + ")");
            SessionConfig c10 = this.f2893a.c(this.f2894b, x1Var, x1Var2, x1Var3);
            this.f2901i = c10;
            c10.k().get(0).i().addListener(new c3(this), androidx.camera.core.impl.utils.executor.a.a());
            for (DeferrableSurface next : this.f2901i.k()) {
                f2891s.add(next);
                next.i().addListener(new d3(next), this.f2895c);
            }
            SessionConfig.f fVar = new SessionConfig.f();
            fVar.a(sessionConfig);
            fVar.d();
            fVar.a(this.f2901i);
            r.b(fVar.f(), "Cannot transform the SessionConfig");
            e3.a<Void> i11 = this.f2897e.i(fVar.c(), (CameraDevice) r.l(cameraDevice), w3Var);
            f.b(i11, new a(), this.f2895c);
            return i11;
        } catch (DeferrableSurface.SurfaceClosedException e10) {
            return f.f(e10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void r(Void voidR) {
        s(this.f2897e);
        return null;
    }

    private void t(@NonNull m mVar, @NonNull m mVar2) {
        b.a aVar = new b.a();
        aVar.g(mVar);
        aVar.g(mVar2);
        this.f2893a.h(aVar.c());
    }

    @Nullable
    public SessionConfig c() {
        return this.f2899g;
    }

    public void close() {
        y1.a(f2889q, "close (id=" + this.f2908p + ") state=" + this.f2902j);
        int i10 = c.f2912a[this.f2902j.ordinal()];
        if (i10 != 2) {
            if (i10 == 3) {
                this.f2893a.e();
                n1 n1Var = this.f2900h;
                if (n1Var != null) {
                    n1Var.g();
                }
                this.f2902j = ProcessorState.ON_CAPTURE_SESSION_ENDED;
            } else if (i10 != 4) {
                if (i10 == 5) {
                    return;
                }
                this.f2902j = ProcessorState.CLOSED;
                this.f2897e.close();
            }
        }
        this.f2893a.f();
        this.f2902j = ProcessorState.CLOSED;
        this.f2897e.close();
    }

    public void d(@NonNull List<j0> list) {
        if (!list.isEmpty()) {
            if (list.size() > 1 || !n(list)) {
                l(list);
            } else if (this.f2903k != null || this.f2904l) {
                l(list);
            } else {
                j0 j0Var = list.get(0);
                y1.a(f2889q, "issueCaptureRequests (id=" + this.f2908p + ") + state =" + this.f2902j);
                int i10 = c.f2912a[this.f2902j.ordinal()];
                if (i10 == 1 || i10 == 2) {
                    this.f2903k = j0Var;
                } else if (i10 == 3) {
                    this.f2904l = true;
                    m.a i11 = m.a.i(j0Var.d());
                    Config d10 = j0Var.d();
                    Config.a<Integer> aVar = j0.f4264i;
                    if (d10.d(aVar)) {
                        i11.l(CaptureRequest.JPEG_ORIENTATION, (Integer) j0Var.d().c(aVar));
                    }
                    Config d11 = j0Var.d();
                    Config.a<Integer> aVar2 = j0.f4265j;
                    if (d11.d(aVar2)) {
                        i11.l(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) j0Var.d().c(aVar2)).byteValue()));
                    }
                    m g10 = i11.c();
                    this.f2907o = g10;
                    t(this.f2906n, g10);
                    this.f2893a.i(new b(j0Var));
                } else if (i10 == 4 || i10 == 5) {
                    y1.a(f2889q, "Run issueCaptureRequests in wrong state, state = " + this.f2902j);
                    l(list);
                }
            }
        }
    }

    public void e() {
        y1.a(f2889q, "cancelIssuedCaptureRequests (id=" + this.f2908p + ")");
        if (this.f2903k != null) {
            for (o a10 : this.f2903k.b()) {
                a10.a();
            }
            this.f2903k = null;
        }
    }

    @NonNull
    public e3.a<Void> f(boolean z10) {
        r.o(this.f2902j == ProcessorState.CLOSED, "release() can only be called in CLOSED state");
        y1.a(f2889q, "release (id=" + this.f2908p + ")");
        return this.f2897e.f(z10);
    }

    @NonNull
    public List<j0> g() {
        if (this.f2903k == null) {
            return Collections.emptyList();
        }
        return Arrays.asList(new j0[]{this.f2903k});
    }

    public void h(@Nullable SessionConfig sessionConfig) {
        y1.a(f2889q, "setSessionConfig (id=" + this.f2908p + ")");
        this.f2899g = sessionConfig;
        if (sessionConfig != null) {
            n1 n1Var = this.f2900h;
            if (n1Var != null) {
                n1Var.k(sessionConfig);
            }
            if (this.f2902j == ProcessorState.ON_CAPTURE_SESSION_STARTED) {
                m g10 = m.a.i(sessionConfig.d()).c();
                this.f2906n = g10;
                t(g10, this.f2907o);
                this.f2893a.g(this.f2905m);
            }
        }
    }

    @NonNull
    public e3.a<Void> i(@NonNull SessionConfig sessionConfig, @NonNull CameraDevice cameraDevice, @NonNull w3 w3Var) {
        boolean z10 = this.f2902j == ProcessorState.UNINITIALIZED;
        r.b(z10, "Invalid state state:" + this.f2902j);
        r.b(sessionConfig.k().isEmpty() ^ true, "SessionConfig contains no surfaces");
        y1.a(f2889q, "open (id=" + this.f2908p + ")");
        List<DeferrableSurface> k10 = sessionConfig.k();
        this.f2898f = k10;
        return androidx.camera.core.impl.utils.futures.d.b(v0.k(k10, false, 5000, this.f2895c, this.f2896d)).f(new e3(this, sessionConfig, cameraDevice, w3Var), this.f2895c).e(new f3(this), this.f2895c);
    }

    /* access modifiers changed from: package-private */
    public void s(@NonNull CaptureSession captureSession) {
        boolean z10 = this.f2902j == ProcessorState.SESSION_INITIALIZED;
        r.b(z10, "Invalid state state:" + this.f2902j);
        n1 n1Var = new n1(captureSession, m(this.f2901i.k()));
        this.f2900h = n1Var;
        this.f2893a.a(n1Var);
        this.f2902j = ProcessorState.ON_CAPTURE_SESSION_STARTED;
        SessionConfig sessionConfig = this.f2899g;
        if (sessionConfig != null) {
            h(sessionConfig);
        }
        if (this.f2903k != null) {
            List asList = Arrays.asList(new j0[]{this.f2903k});
            this.f2903k = null;
            d(asList);
        }
    }
}
