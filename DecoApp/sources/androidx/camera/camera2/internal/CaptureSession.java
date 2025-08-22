package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.workaround.p;
import androidx.camera.camera2.internal.compat.workaround.r;
import androidx.camera.camera2.internal.k3;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.r1;
import androidx.camera.core.impl.utils.futures.f;
import androidx.camera.core.impl.w1;
import androidx.camera.core.y1;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;

@RequiresApi(21)
final class CaptureSession implements d2 {

    /* renamed from: q  reason: collision with root package name */
    private static final String f2866q = "CaptureSession";

    /* renamed from: r  reason: collision with root package name */
    private static final long f2867r = 5000;

    /* renamed from: a  reason: collision with root package name */
    final Object f2868a;
    @GuardedBy("mSessionLock")

    /* renamed from: b  reason: collision with root package name */
    private final List<j0> f2869b;

    /* renamed from: c  reason: collision with root package name */
    private final CameraCaptureSession.CaptureCallback f2870c;
    @GuardedBy("mSessionLock")

    /* renamed from: d  reason: collision with root package name */
    private final e f2871d;
    @GuardedBy("mSessionLock")
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    w3 f2872e;
    @GuardedBy("mSessionLock")
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    k3 f2873f;
    @GuardedBy("mSessionLock")
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    SessionConfig f2874g;
    @GuardedBy("mSessionLock")
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    Config f2875h;
    @GuardedBy("mSessionLock")
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    androidx.camera.camera2.impl.d f2876i;
    @GuardedBy("mSessionLock")

    /* renamed from: j  reason: collision with root package name */
    private final Map<DeferrableSurface, Surface> f2877j;
    @GuardedBy("mSessionLock")

    /* renamed from: k  reason: collision with root package name */
    List<DeferrableSurface> f2878k;
    @GuardedBy("mSessionLock")

    /* renamed from: l  reason: collision with root package name */
    State f2879l;
    @GuardedBy("mSessionLock")

    /* renamed from: m  reason: collision with root package name */
    e3.a<Void> f2880m;
    @GuardedBy("mSessionLock")

    /* renamed from: n  reason: collision with root package name */
    CallbackToFutureAdapter.a<Void> f2881n;

    /* renamed from: o  reason: collision with root package name */
    final p f2882o;

    /* renamed from: p  reason: collision with root package name */
    final r f2883p;

    enum State {
        UNINITIALIZED,
        INITIALIZED,
        GET_SURFACE,
        OPENING,
        OPENED,
        CLOSED,
        RELEASING,
        RELEASED
    }

    class a extends CameraCaptureSession.CaptureCallback {
        a() {
        }

        public void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        }
    }

    class b implements androidx.camera.core.impl.utils.futures.c<Void> {
        b() {
        }

        public void a(@NonNull Throwable th2) {
            synchronized (CaptureSession.this.f2868a) {
                CaptureSession.this.f2872e.e();
                int i10 = d.f2887a[CaptureSession.this.f2879l.ordinal()];
                if (i10 == 4 || i10 == 6 || i10 == 7) {
                    if (!(th2 instanceof CancellationException)) {
                        y1.q(CaptureSession.f2866q, "Opening session with fail " + CaptureSession.this.f2879l, th2);
                        CaptureSession.this.m();
                    }
                }
            }
        }

        /* renamed from: b */
        public void onSuccess(@Nullable Void voidR) {
        }
    }

    class c extends CameraCaptureSession.CaptureCallback {
        c() {
        }

        public void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
            synchronized (CaptureSession.this.f2868a) {
                SessionConfig sessionConfig = CaptureSession.this.f2874g;
                if (sessionConfig != null) {
                    j0 h10 = sessionConfig.h();
                    y1.a(CaptureSession.f2866q, "Submit FLASH_MODE_OFF request");
                    CaptureSession captureSession = CaptureSession.this;
                    captureSession.d(Collections.singletonList(captureSession.f2883p.a(h10)));
                }
            }
        }
    }

    static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2887a;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.camera.camera2.internal.CaptureSession$State[] r0 = androidx.camera.camera2.internal.CaptureSession.State.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f2887a = r0
                androidx.camera.camera2.internal.CaptureSession$State r1 = androidx.camera.camera2.internal.CaptureSession.State.UNINITIALIZED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f2887a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.camera2.internal.CaptureSession$State r1 = androidx.camera.camera2.internal.CaptureSession.State.INITIALIZED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f2887a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.camera.camera2.internal.CaptureSession$State r1 = androidx.camera.camera2.internal.CaptureSession.State.GET_SURFACE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f2887a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.camera.camera2.internal.CaptureSession$State r1 = androidx.camera.camera2.internal.CaptureSession.State.OPENING     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f2887a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.camera.camera2.internal.CaptureSession$State r1 = androidx.camera.camera2.internal.CaptureSession.State.OPENED     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f2887a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.camera.camera2.internal.CaptureSession$State r1 = androidx.camera.camera2.internal.CaptureSession.State.CLOSED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f2887a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.camera.camera2.internal.CaptureSession$State r1 = androidx.camera.camera2.internal.CaptureSession.State.RELEASING     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f2887a     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.camera.camera2.internal.CaptureSession$State r1 = androidx.camera.camera2.internal.CaptureSession.State.RELEASED     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.CaptureSession.d.<clinit>():void");
        }
    }

    final class e extends k3.a {
        e() {
        }

        public void A(@NonNull k3 k3Var) {
            synchronized (CaptureSession.this.f2868a) {
                if (CaptureSession.this.f2879l != State.UNINITIALIZED) {
                    y1.a(CaptureSession.f2866q, "onSessionFinished()");
                    CaptureSession.this.m();
                } else {
                    throw new IllegalStateException("onSessionFinished() should not be possible in state: " + CaptureSession.this.f2879l);
                }
            }
        }

        public void x(@NonNull k3 k3Var) {
            synchronized (CaptureSession.this.f2868a) {
                switch (d.f2887a[CaptureSession.this.f2879l.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 5:
                        throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + CaptureSession.this.f2879l);
                    case 4:
                    case 6:
                    case 7:
                        CaptureSession.this.m();
                        break;
                    case 8:
                        y1.a(CaptureSession.f2866q, "ConfigureFailed callback after change to RELEASED state");
                        break;
                }
                y1.c(CaptureSession.f2866q, "CameraCaptureSession.onConfigureFailed() " + CaptureSession.this.f2879l);
            }
        }

        public void y(@NonNull k3 k3Var) {
            synchronized (CaptureSession.this.f2868a) {
                switch (d.f2887a[CaptureSession.this.f2879l.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 5:
                    case 8:
                        throw new IllegalStateException("onConfigured() should not be possible in state: " + CaptureSession.this.f2879l);
                    case 4:
                        CaptureSession captureSession = CaptureSession.this;
                        captureSession.f2879l = State.OPENED;
                        captureSession.f2873f = k3Var;
                        if (captureSession.f2874g != null) {
                            List<j0> d10 = captureSession.f2876i.d().d();
                            if (!d10.isEmpty()) {
                                CaptureSession captureSession2 = CaptureSession.this;
                                captureSession2.q(captureSession2.y(d10));
                            }
                        }
                        y1.a(CaptureSession.f2866q, "Attempting to send capture request onConfigured");
                        CaptureSession captureSession3 = CaptureSession.this;
                        captureSession3.s(captureSession3.f2874g);
                        CaptureSession.this.r();
                        break;
                    case 6:
                        CaptureSession.this.f2873f = k3Var;
                        break;
                    case 7:
                        k3Var.close();
                        break;
                }
                y1.a(CaptureSession.f2866q, "CameraCaptureSession.onConfigured() mState=" + CaptureSession.this.f2879l);
            }
        }

        public void z(@NonNull k3 k3Var) {
            synchronized (CaptureSession.this.f2868a) {
                if (d.f2887a[CaptureSession.this.f2879l.ordinal()] != 1) {
                    y1.a(CaptureSession.f2866q, "CameraCaptureSession.onReady() " + CaptureSession.this.f2879l);
                } else {
                    throw new IllegalStateException("onReady() should not be possible in state: " + CaptureSession.this.f2879l);
                }
            }
        }
    }

    CaptureSession() {
        this.f2868a = new Object();
        this.f2869b = new ArrayList();
        this.f2870c = new a();
        this.f2875h = w1.h0();
        this.f2876i = androidx.camera.camera2.impl.d.e();
        this.f2877j = new HashMap();
        this.f2878k = Collections.emptyList();
        this.f2879l = State.UNINITIALIZED;
        this.f2882o = new p();
        this.f2883p = new r();
        this.f2879l = State.INITIALIZED;
        this.f2871d = new e();
    }

    @GuardedBy("mSessionLock")
    private CameraCaptureSession.CaptureCallback l(List<o> list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        for (o a10 : list) {
            arrayList.add(z1.a(a10));
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return u0.a(arrayList);
    }

    @NonNull
    private androidx.camera.camera2.internal.compat.params.c n(@NonNull SessionConfig.e eVar, @NonNull Map<DeferrableSurface, Surface> map, @Nullable String str) {
        Surface surface = map.get(eVar.d());
        androidx.core.util.r.m(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        androidx.camera.camera2.internal.compat.params.c cVar = new androidx.camera.camera2.internal.compat.params.c(eVar.e(), surface);
        if (str == null) {
            str = eVar.b();
        }
        cVar.j(str);
        if (!eVar.c().isEmpty()) {
            cVar.b();
            for (DeferrableSurface deferrableSurface : eVar.c()) {
                Surface surface2 = map.get(deferrableSurface);
                androidx.core.util.r.m(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                cVar.a(surface2);
            }
        }
        return cVar;
    }

    @NonNull
    private List<androidx.camera.camera2.internal.compat.params.c> p(@NonNull List<androidx.camera.camera2.internal.compat.params.c> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (androidx.camera.camera2.internal.compat.params.c next : list) {
            if (!arrayList.contains(next.f())) {
                arrayList.add(next.f());
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(CameraCaptureSession cameraCaptureSession, int i10, boolean z10) {
        synchronized (this.f2868a) {
            if (this.f2879l == State.OPENED) {
                s(this.f2874g);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object v(CallbackToFutureAdapter.a aVar) throws Exception {
        String str;
        synchronized (this.f2868a) {
            androidx.core.util.r.o(this.f2881n == null, "Release completer expected to be null");
            this.f2881n = aVar;
            str = "Release[session=" + this + "]";
        }
        return str;
    }

    @NonNull
    private static Config w(List<j0> list) {
        r1 k02 = r1.k0();
        for (j0 d10 : list) {
            Config d11 = d10.d();
            for (Config.a next : d11.g()) {
                Object i10 = d11.i(next, null);
                if (k02.d(next)) {
                    Object i11 = k02.i(next, null);
                    if (!Objects.equals(i11, i10)) {
                        y1.a(f2866q, "Detect conflicting option " + next.c() + " : " + i10 + " != " + i11);
                    }
                } else {
                    k02.t(next, i10);
                }
            }
        }
        return k02;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0132, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0138, code lost:
        return androidx.camera.core.impl.utils.futures.f.f(r11);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    @androidx.annotation.NonNull
    @androidx.annotation.OptIn(markerClass = {androidx.camera.camera2.interop.ExperimentalCamera2Interop.class})
    /* renamed from: x */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e3.a<java.lang.Void> u(@androidx.annotation.NonNull java.util.List<android.view.Surface> r11, @androidx.annotation.NonNull androidx.camera.core.impl.SessionConfig r12, @androidx.annotation.NonNull android.hardware.camera2.CameraDevice r13) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.f2868a
            monitor-enter(r0)
            int[] r1 = androidx.camera.camera2.internal.CaptureSession.d.f2887a     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.CaptureSession$State r2 = r10.f2879l     // Catch:{ all -> 0x0157 }
            int r2 = r2.ordinal()     // Catch:{ all -> 0x0157 }
            r1 = r1[r2]     // Catch:{ all -> 0x0157 }
            r2 = 1
            if (r1 == r2) goto L_0x0139
            r3 = 2
            if (r1 == r3) goto L_0x0139
            r4 = 3
            r5 = 5
            if (r1 == r4) goto L_0x0037
            if (r1 == r5) goto L_0x0139
            java.util.concurrent.CancellationException r11 = new java.util.concurrent.CancellationException     // Catch:{ all -> 0x0157 }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ all -> 0x0157 }
            r12.<init>()     // Catch:{ all -> 0x0157 }
            java.lang.String r13 = "openCaptureSession() not execute in state: "
            r12.append(r13)     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.CaptureSession$State r13 = r10.f2879l     // Catch:{ all -> 0x0157 }
            r12.append(r13)     // Catch:{ all -> 0x0157 }
            java.lang.String r12 = r12.toString()     // Catch:{ all -> 0x0157 }
            r11.<init>(r12)     // Catch:{ all -> 0x0157 }
            e3.a r11 = androidx.camera.core.impl.utils.futures.f.f(r11)     // Catch:{ all -> 0x0157 }
            monitor-exit(r0)     // Catch:{ all -> 0x0157 }
            return r11
        L_0x0037:
            java.util.Map<androidx.camera.core.impl.DeferrableSurface, android.view.Surface> r1 = r10.f2877j     // Catch:{ all -> 0x0157 }
            r1.clear()     // Catch:{ all -> 0x0157 }
            r1 = 0
            r4 = r1
        L_0x003e:
            int r6 = r11.size()     // Catch:{ all -> 0x0157 }
            if (r4 >= r6) goto L_0x005a
            java.util.Map<androidx.camera.core.impl.DeferrableSurface, android.view.Surface> r6 = r10.f2877j     // Catch:{ all -> 0x0157 }
            java.util.List<androidx.camera.core.impl.DeferrableSurface> r7 = r10.f2878k     // Catch:{ all -> 0x0157 }
            java.lang.Object r7 = r7.get(r4)     // Catch:{ all -> 0x0157 }
            androidx.camera.core.impl.DeferrableSurface r7 = (androidx.camera.core.impl.DeferrableSurface) r7     // Catch:{ all -> 0x0157 }
            java.lang.Object r8 = r11.get(r4)     // Catch:{ all -> 0x0157 }
            android.view.Surface r8 = (android.view.Surface) r8     // Catch:{ all -> 0x0157 }
            r6.put(r7, r8)     // Catch:{ all -> 0x0157 }
            int r4 = r4 + 1
            goto L_0x003e
        L_0x005a:
            androidx.camera.camera2.internal.CaptureSession$State r11 = androidx.camera.camera2.internal.CaptureSession.State.OPENING     // Catch:{ all -> 0x0157 }
            r10.f2879l = r11     // Catch:{ all -> 0x0157 }
            java.lang.String r11 = "CaptureSession"
            java.lang.String r4 = "Opening capture session."
            androidx.camera.core.y1.a(r11, r4)     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.k3$a[] r11 = new androidx.camera.camera2.internal.k3.a[r3]     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.CaptureSession$e r3 = r10.f2871d     // Catch:{ all -> 0x0157 }
            r11[r1] = r3     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.x3$a r3 = new androidx.camera.camera2.internal.x3$a     // Catch:{ all -> 0x0157 }
            java.util.List r4 = r12.i()     // Catch:{ all -> 0x0157 }
            r3.<init>((java.util.List<android.hardware.camera2.CameraCaptureSession.StateCallback>) r4)     // Catch:{ all -> 0x0157 }
            r11[r2] = r3     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.k3$a r11 = androidx.camera.camera2.internal.x3.C(r11)     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.impl.b r2 = new androidx.camera.camera2.impl.b     // Catch:{ all -> 0x0157 }
            androidx.camera.core.impl.Config r3 = r12.d()     // Catch:{ all -> 0x0157 }
            r2.<init>(r3)     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.impl.d r3 = androidx.camera.camera2.impl.d.e()     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.impl.d r3 = r2.j0(r3)     // Catch:{ all -> 0x0157 }
            r10.f2876i = r3     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.impl.d$a r3 = r3.d()     // Catch:{ all -> 0x0157 }
            java.util.List r3 = r3.e()     // Catch:{ all -> 0x0157 }
            androidx.camera.core.impl.j0 r4 = r12.h()     // Catch:{ all -> 0x0157 }
            androidx.camera.core.impl.j0$a r4 = androidx.camera.core.impl.j0.a.k(r4)     // Catch:{ all -> 0x0157 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x0157 }
        L_0x00a1:
            boolean r6 = r3.hasNext()     // Catch:{ all -> 0x0157 }
            if (r6 == 0) goto L_0x00b5
            java.lang.Object r6 = r3.next()     // Catch:{ all -> 0x0157 }
            androidx.camera.core.impl.j0 r6 = (androidx.camera.core.impl.j0) r6     // Catch:{ all -> 0x0157 }
            androidx.camera.core.impl.Config r6 = r6.d()     // Catch:{ all -> 0x0157 }
            r4.e(r6)     // Catch:{ all -> 0x0157 }
            goto L_0x00a1
        L_0x00b5:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x0157 }
            r3.<init>()     // Catch:{ all -> 0x0157 }
            r6 = 0
            java.lang.String r2 = r2.o0(r6)     // Catch:{ all -> 0x0157 }
            java.util.List r6 = r12.f()     // Catch:{ all -> 0x0157 }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ all -> 0x0157 }
        L_0x00c7:
            boolean r7 = r6.hasNext()     // Catch:{ all -> 0x0157 }
            if (r7 == 0) goto L_0x00fa
            java.lang.Object r7 = r6.next()     // Catch:{ all -> 0x0157 }
            androidx.camera.core.impl.SessionConfig$e r7 = (androidx.camera.core.impl.SessionConfig.e) r7     // Catch:{ all -> 0x0157 }
            java.util.Map<androidx.camera.core.impl.DeferrableSurface, android.view.Surface> r8 = r10.f2877j     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.compat.params.c r7 = r10.n(r7, r8, r2)     // Catch:{ all -> 0x0157 }
            androidx.camera.core.impl.Config r8 = r12.d()     // Catch:{ all -> 0x0157 }
            androidx.camera.core.impl.Config$a<java.lang.Long> r9 = androidx.camera.camera2.impl.b.H     // Catch:{ all -> 0x0157 }
            boolean r8 = r8.d(r9)     // Catch:{ all -> 0x0157 }
            if (r8 == 0) goto L_0x00f6
            androidx.camera.core.impl.Config r8 = r12.d()     // Catch:{ all -> 0x0157 }
            java.lang.Object r8 = r8.c(r9)     // Catch:{ all -> 0x0157 }
            java.lang.Long r8 = (java.lang.Long) r8     // Catch:{ all -> 0x0157 }
            long r8 = r8.longValue()     // Catch:{ all -> 0x0157 }
            r7.k(r8)     // Catch:{ all -> 0x0157 }
        L_0x00f6:
            r3.add(r7)     // Catch:{ all -> 0x0157 }
            goto L_0x00c7
        L_0x00fa:
            java.util.List r2 = r10.p(r3)     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.w3 r3 = r10.f2872e     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat r11 = r3.a(r1, r2, r11)     // Catch:{ all -> 0x0157 }
            int r1 = r12.l()     // Catch:{ all -> 0x0157 }
            if (r1 != r5) goto L_0x011b
            android.hardware.camera2.params.InputConfiguration r1 = r12.e()     // Catch:{ all -> 0x0157 }
            if (r1 == 0) goto L_0x011b
            android.hardware.camera2.params.InputConfiguration r12 = r12.e()     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.compat.params.a r12 = androidx.camera.camera2.internal.compat.params.a.f(r12)     // Catch:{ all -> 0x0157 }
            r11.g(r12)     // Catch:{ all -> 0x0157 }
        L_0x011b:
            androidx.camera.core.impl.j0 r12 = r4.h()     // Catch:{ CameraAccessException -> 0x0132 }
            android.hardware.camera2.CaptureRequest r12 = androidx.camera.camera2.internal.l1.c(r12, r13)     // Catch:{ CameraAccessException -> 0x0132 }
            if (r12 == 0) goto L_0x0128
            r11.h(r12)     // Catch:{ CameraAccessException -> 0x0132 }
        L_0x0128:
            androidx.camera.camera2.internal.w3 r12 = r10.f2872e     // Catch:{ all -> 0x0157 }
            java.util.List<androidx.camera.core.impl.DeferrableSurface> r1 = r10.f2878k     // Catch:{ all -> 0x0157 }
            e3.a r11 = r12.c(r13, r11, r1)     // Catch:{ all -> 0x0157 }
            monitor-exit(r0)     // Catch:{ all -> 0x0157 }
            return r11
        L_0x0132:
            r11 = move-exception
            e3.a r11 = androidx.camera.core.impl.utils.futures.f.f(r11)     // Catch:{ all -> 0x0157 }
            monitor-exit(r0)     // Catch:{ all -> 0x0157 }
            return r11
        L_0x0139:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0157 }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ all -> 0x0157 }
            r12.<init>()     // Catch:{ all -> 0x0157 }
            java.lang.String r13 = "openCaptureSession() should not be possible in state: "
            r12.append(r13)     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.CaptureSession$State r13 = r10.f2879l     // Catch:{ all -> 0x0157 }
            r12.append(r13)     // Catch:{ all -> 0x0157 }
            java.lang.String r12 = r12.toString()     // Catch:{ all -> 0x0157 }
            r11.<init>(r12)     // Catch:{ all -> 0x0157 }
            e3.a r11 = androidx.camera.core.impl.utils.futures.f.f(r11)     // Catch:{ all -> 0x0157 }
            monitor-exit(r0)     // Catch:{ all -> 0x0157 }
            return r11
        L_0x0157:
            r11 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0157 }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.CaptureSession.u(java.util.List, androidx.camera.core.impl.SessionConfig, android.hardware.camera2.CameraDevice):e3.a");
    }

    @Nullable
    public SessionConfig c() {
        SessionConfig sessionConfig;
        synchronized (this.f2868a) {
            sessionConfig = this.f2874g;
        }
        return sessionConfig;
    }

    public void close() {
        synchronized (this.f2868a) {
            int i10 = d.f2887a[this.f2879l.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 == 5) {
                                if (this.f2874g != null) {
                                    List<j0> c10 = this.f2876i.d().c();
                                    if (!c10.isEmpty()) {
                                        try {
                                            d(y(c10));
                                        } catch (IllegalStateException e10) {
                                            y1.d(f2866q, "Unable to issue the request before close the capture session", e10);
                                        }
                                    }
                                }
                            }
                        }
                        w3 w3Var = this.f2872e;
                        androidx.core.util.r.m(w3Var, "The Opener shouldn't null in state:" + this.f2879l);
                        this.f2872e.e();
                        this.f2879l = State.CLOSED;
                        this.f2874g = null;
                    } else {
                        w3 w3Var2 = this.f2872e;
                        androidx.core.util.r.m(w3Var2, "The Opener shouldn't null in state:" + this.f2879l);
                        this.f2872e.e();
                    }
                }
                this.f2879l = State.RELEASED;
            } else {
                throw new IllegalStateException("close() should not be possible in state: " + this.f2879l);
            }
        }
    }

    public void d(@NonNull List<j0> list) {
        synchronized (this.f2868a) {
            switch (d.f2887a[this.f2879l.ordinal()]) {
                case 1:
                    throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + this.f2879l);
                case 2:
                case 3:
                case 4:
                    this.f2869b.addAll(list);
                    break;
                case 5:
                    this.f2869b.addAll(list);
                    r();
                    break;
                case 6:
                case 7:
                case 8:
                    throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
            }
        }
    }

    public void e() {
        ArrayList<j0> arrayList;
        synchronized (this.f2868a) {
            if (!this.f2869b.isEmpty()) {
                arrayList = new ArrayList<>(this.f2869b);
                this.f2869b.clear();
            } else {
                arrayList = null;
            }
        }
        if (arrayList != null) {
            for (j0 b10 : arrayList) {
                for (o a10 : b10.b()) {
                    a10.a();
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0029, code lost:
        r3.f2876i.d().b();
        r3.f2879l = androidx.camera.camera2.internal.CaptureSession.State.RELEASING;
        r4 = r3.f2872e;
        androidx.core.util.r.m(r4, "The Opener shouldn't null in state:" + r3.f2879l);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0054, code lost:
        if (r3.f2872e.e() == false) goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0056, code lost:
        m();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005c, code lost:
        if (r3.f2880m != null) goto L_0x0069;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005e, code lost:
        r3.f2880m = androidx.concurrent.futures.CallbackToFutureAdapter.a(new androidx.camera.camera2.internal.c2(r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0069, code lost:
        r4 = r3.f2880m;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006c, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x008a, code lost:
        r3.f2879l = androidx.camera.camera2.internal.CaptureSession.State.RELEASED;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00ae, code lost:
        return androidx.camera.core.impl.utils.futures.f.h(null);
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e3.a<java.lang.Void> f(boolean r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f2868a
            monitor-enter(r0)
            int[] r1 = androidx.camera.camera2.internal.CaptureSession.d.f2887a     // Catch:{ all -> 0x00af }
            androidx.camera.camera2.internal.CaptureSession$State r2 = r3.f2879l     // Catch:{ all -> 0x00af }
            int r2 = r2.ordinal()     // Catch:{ all -> 0x00af }
            r1 = r1[r2]     // Catch:{ all -> 0x00af }
            switch(r1) {
                case 1: goto L_0x008f;
                case 2: goto L_0x008a;
                case 3: goto L_0x006d;
                case 4: goto L_0x0029;
                case 5: goto L_0x0012;
                case 6: goto L_0x0012;
                case 7: goto L_0x005a;
                default: goto L_0x0010;
            }     // Catch:{ all -> 0x00af }
        L_0x0010:
            goto L_0x00a8
        L_0x0012:
            androidx.camera.camera2.internal.k3 r1 = r3.f2873f     // Catch:{ all -> 0x00af }
            if (r1 == 0) goto L_0x0029
            if (r4 == 0) goto L_0x0024
            r1.c()     // Catch:{ CameraAccessException -> 0x001c }
            goto L_0x0024
        L_0x001c:
            r4 = move-exception
            java.lang.String r1 = "CaptureSession"
            java.lang.String r2 = "Unable to abort captures."
            androidx.camera.core.y1.d(r1, r2, r4)     // Catch:{ all -> 0x00af }
        L_0x0024:
            androidx.camera.camera2.internal.k3 r4 = r3.f2873f     // Catch:{ all -> 0x00af }
            r4.close()     // Catch:{ all -> 0x00af }
        L_0x0029:
            androidx.camera.camera2.impl.d r4 = r3.f2876i     // Catch:{ all -> 0x00af }
            androidx.camera.camera2.impl.d$a r4 = r4.d()     // Catch:{ all -> 0x00af }
            r4.b()     // Catch:{ all -> 0x00af }
            androidx.camera.camera2.internal.CaptureSession$State r4 = androidx.camera.camera2.internal.CaptureSession.State.RELEASING     // Catch:{ all -> 0x00af }
            r3.f2879l = r4     // Catch:{ all -> 0x00af }
            androidx.camera.camera2.internal.w3 r4 = r3.f2872e     // Catch:{ all -> 0x00af }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00af }
            r1.<init>()     // Catch:{ all -> 0x00af }
            java.lang.String r2 = "The Opener shouldn't null in state:"
            r1.append(r2)     // Catch:{ all -> 0x00af }
            androidx.camera.camera2.internal.CaptureSession$State r2 = r3.f2879l     // Catch:{ all -> 0x00af }
            r1.append(r2)     // Catch:{ all -> 0x00af }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00af }
            androidx.core.util.r.m(r4, r1)     // Catch:{ all -> 0x00af }
            androidx.camera.camera2.internal.w3 r4 = r3.f2872e     // Catch:{ all -> 0x00af }
            boolean r4 = r4.e()     // Catch:{ all -> 0x00af }
            if (r4 == 0) goto L_0x005a
            r3.m()     // Catch:{ all -> 0x00af }
            goto L_0x00a8
        L_0x005a:
            e3.a<java.lang.Void> r4 = r3.f2880m     // Catch:{ all -> 0x00af }
            if (r4 != 0) goto L_0x0069
            androidx.camera.camera2.internal.c2 r4 = new androidx.camera.camera2.internal.c2     // Catch:{ all -> 0x00af }
            r4.<init>(r3)     // Catch:{ all -> 0x00af }
            e3.a r4 = androidx.concurrent.futures.CallbackToFutureAdapter.a(r4)     // Catch:{ all -> 0x00af }
            r3.f2880m = r4     // Catch:{ all -> 0x00af }
        L_0x0069:
            e3.a<java.lang.Void> r4 = r3.f2880m     // Catch:{ all -> 0x00af }
            monitor-exit(r0)     // Catch:{ all -> 0x00af }
            return r4
        L_0x006d:
            androidx.camera.camera2.internal.w3 r4 = r3.f2872e     // Catch:{ all -> 0x00af }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00af }
            r1.<init>()     // Catch:{ all -> 0x00af }
            java.lang.String r2 = "The Opener shouldn't null in state:"
            r1.append(r2)     // Catch:{ all -> 0x00af }
            androidx.camera.camera2.internal.CaptureSession$State r2 = r3.f2879l     // Catch:{ all -> 0x00af }
            r1.append(r2)     // Catch:{ all -> 0x00af }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00af }
            androidx.core.util.r.m(r4, r1)     // Catch:{ all -> 0x00af }
            androidx.camera.camera2.internal.w3 r4 = r3.f2872e     // Catch:{ all -> 0x00af }
            r4.e()     // Catch:{ all -> 0x00af }
        L_0x008a:
            androidx.camera.camera2.internal.CaptureSession$State r4 = androidx.camera.camera2.internal.CaptureSession.State.RELEASED     // Catch:{ all -> 0x00af }
            r3.f2879l = r4     // Catch:{ all -> 0x00af }
            goto L_0x00a8
        L_0x008f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00af }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00af }
            r1.<init>()     // Catch:{ all -> 0x00af }
            java.lang.String r2 = "release() should not be possible in state: "
            r1.append(r2)     // Catch:{ all -> 0x00af }
            androidx.camera.camera2.internal.CaptureSession$State r2 = r3.f2879l     // Catch:{ all -> 0x00af }
            r1.append(r2)     // Catch:{ all -> 0x00af }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00af }
            r4.<init>(r1)     // Catch:{ all -> 0x00af }
            throw r4     // Catch:{ all -> 0x00af }
        L_0x00a8:
            monitor-exit(r0)     // Catch:{ all -> 0x00af }
            r4 = 0
            e3.a r4 = androidx.camera.core.impl.utils.futures.f.h(r4)
            return r4
        L_0x00af:
            r4 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00af }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.CaptureSession.f(boolean):e3.a");
    }

    @NonNull
    public List<j0> g() {
        List<j0> unmodifiableList;
        synchronized (this.f2868a) {
            unmodifiableList = Collections.unmodifiableList(this.f2869b);
        }
        return unmodifiableList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0062, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void h(@androidx.annotation.Nullable androidx.camera.core.impl.SessionConfig r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f2868a
            monitor-enter(r0)
            int[] r1 = androidx.camera.camera2.internal.CaptureSession.d.f2887a     // Catch:{ all -> 0x0063 }
            androidx.camera.camera2.internal.CaptureSession$State r2 = r3.f2879l     // Catch:{ all -> 0x0063 }
            int r2 = r2.ordinal()     // Catch:{ all -> 0x0063 }
            r1 = r1[r2]     // Catch:{ all -> 0x0063 }
            switch(r1) {
                case 1: goto L_0x0048;
                case 2: goto L_0x0045;
                case 3: goto L_0x0045;
                case 4: goto L_0x0045;
                case 5: goto L_0x0019;
                case 6: goto L_0x0011;
                case 7: goto L_0x0011;
                case 8: goto L_0x0011;
                default: goto L_0x0010;
            }     // Catch:{ all -> 0x0063 }
        L_0x0010:
            goto L_0x0061
        L_0x0011:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0063 }
            java.lang.String r1 = "Session configuration cannot be set on a closed/released session."
            r4.<init>(r1)     // Catch:{ all -> 0x0063 }
            throw r4     // Catch:{ all -> 0x0063 }
        L_0x0019:
            r3.f2874g = r4     // Catch:{ all -> 0x0063 }
            if (r4 != 0) goto L_0x001f
            monitor-exit(r0)     // Catch:{ all -> 0x0063 }
            return
        L_0x001f:
            java.util.Map<androidx.camera.core.impl.DeferrableSurface, android.view.Surface> r1 = r3.f2877j     // Catch:{ all -> 0x0063 }
            java.util.Set r1 = r1.keySet()     // Catch:{ all -> 0x0063 }
            java.util.List r4 = r4.k()     // Catch:{ all -> 0x0063 }
            boolean r4 = r1.containsAll(r4)     // Catch:{ all -> 0x0063 }
            if (r4 != 0) goto L_0x0038
            java.lang.String r4 = "CaptureSession"
            java.lang.String r1 = "Does not have the proper configured lists"
            androidx.camera.core.y1.c(r4, r1)     // Catch:{ all -> 0x0063 }
            monitor-exit(r0)     // Catch:{ all -> 0x0063 }
            return
        L_0x0038:
            java.lang.String r4 = "CaptureSession"
            java.lang.String r1 = "Attempting to submit CaptureRequest after setting"
            androidx.camera.core.y1.a(r4, r1)     // Catch:{ all -> 0x0063 }
            androidx.camera.core.impl.SessionConfig r4 = r3.f2874g     // Catch:{ all -> 0x0063 }
            r3.s(r4)     // Catch:{ all -> 0x0063 }
            goto L_0x0061
        L_0x0045:
            r3.f2874g = r4     // Catch:{ all -> 0x0063 }
            goto L_0x0061
        L_0x0048:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0063 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0063 }
            r1.<init>()     // Catch:{ all -> 0x0063 }
            java.lang.String r2 = "setSessionConfig() should not be possible in state: "
            r1.append(r2)     // Catch:{ all -> 0x0063 }
            androidx.camera.camera2.internal.CaptureSession$State r2 = r3.f2879l     // Catch:{ all -> 0x0063 }
            r1.append(r2)     // Catch:{ all -> 0x0063 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0063 }
            r4.<init>(r1)     // Catch:{ all -> 0x0063 }
            throw r4     // Catch:{ all -> 0x0063 }
        L_0x0061:
            monitor-exit(r0)     // Catch:{ all -> 0x0063 }
            return
        L_0x0063:
            r4 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0063 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.CaptureSession.h(androidx.camera.core.impl.SessionConfig):void");
    }

    @NonNull
    public e3.a<Void> i(@NonNull SessionConfig sessionConfig, @NonNull CameraDevice cameraDevice, @NonNull w3 w3Var) {
        synchronized (this.f2868a) {
            if (d.f2887a[this.f2879l.ordinal()] != 2) {
                y1.c(f2866q, "Open not allowed in state: " + this.f2879l);
                e3.a<Void> f10 = f.f(new IllegalStateException("open() should not allow the state: " + this.f2879l));
                return f10;
            }
            this.f2879l = State.GET_SURFACE;
            ArrayList arrayList = new ArrayList(sessionConfig.k());
            this.f2878k = arrayList;
            this.f2872e = w3Var;
            androidx.camera.core.impl.utils.futures.d<T> f11 = androidx.camera.core.impl.utils.futures.d.b(w3Var.d(arrayList, 5000)).f(new b2(this, sessionConfig, cameraDevice), this.f2872e.b());
            f.b(f11, new b(), this.f2872e.b());
            e3.a<Void> j10 = f.j(f11);
            return j10;
        }
    }

    /* access modifiers changed from: package-private */
    public void k() {
        synchronized (this.f2868a) {
            if (this.f2879l != State.OPENED) {
                y1.c(f2866q, "Unable to abort captures. Incorrect state:" + this.f2879l);
                return;
            }
            try {
                this.f2873f.c();
            } catch (CameraAccessException e10) {
                y1.d(f2866q, "Unable to abort captures.", e10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    @GuardedBy("mSessionLock")
    public void m() {
        State state = this.f2879l;
        State state2 = State.RELEASED;
        if (state == state2) {
            y1.a(f2866q, "Skipping finishClose due to being state RELEASED.");
            return;
        }
        this.f2879l = state2;
        this.f2873f = null;
        CallbackToFutureAdapter.a<Void> aVar = this.f2881n;
        if (aVar != null) {
            aVar.c(null);
            this.f2881n = null;
        }
    }

    /* access modifiers changed from: package-private */
    public State o() {
        State state;
        synchronized (this.f2868a) {
            state = this.f2879l;
        }
        return state;
    }

    /* access modifiers changed from: package-private */
    public int q(List<j0> list) {
        boolean z10;
        synchronized (this.f2868a) {
            if (list.isEmpty()) {
                return -1;
            }
            try {
                q1 q1Var = new q1();
                ArrayList arrayList = new ArrayList();
                y1.a(f2866q, "Issuing capture request.");
                boolean z11 = false;
                for (j0 next : list) {
                    if (next.e().isEmpty()) {
                        y1.a(f2866q, "Skipping issuing empty capture request.");
                    } else {
                        Iterator<DeferrableSurface> it2 = next.e().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z10 = true;
                                break;
                            }
                            DeferrableSurface next2 = it2.next();
                            if (!this.f2877j.containsKey(next2)) {
                                y1.a(f2866q, "Skipping capture request with invalid surface: " + next2);
                                z10 = false;
                                break;
                            }
                        }
                        if (z10) {
                            if (next.g() == 2) {
                                z11 = true;
                            }
                            j0.a k10 = j0.a.k(next);
                            if (next.g() == 5 && next.c() != null) {
                                k10.s(next.c());
                            }
                            SessionConfig sessionConfig = this.f2874g;
                            if (sessionConfig != null) {
                                k10.e(sessionConfig.h().d());
                            }
                            k10.e(this.f2875h);
                            k10.e(next.d());
                            CaptureRequest b10 = l1.b(k10.h(), this.f2873f.k(), this.f2877j);
                            if (b10 == null) {
                                y1.a(f2866q, "Skipping issuing request without surface.");
                                return -1;
                            }
                            ArrayList arrayList2 = new ArrayList();
                            for (o b11 : next.b()) {
                                z1.b(b11, arrayList2);
                            }
                            q1Var.a(b10, arrayList2);
                            arrayList.add(b10);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    if (this.f2882o.a(arrayList, z11)) {
                        this.f2873f.b();
                        q1Var.c(new a2(this));
                    }
                    if (this.f2883p.b(arrayList, z11)) {
                        q1Var.a((CaptureRequest) arrayList.get(arrayList.size() - 1), Collections.singletonList(new c()));
                    }
                    int r10 = this.f2873f.r(arrayList, q1Var);
                    return r10;
                }
                y1.a(f2866q, "Skipping issuing burst request due to no valid request elements");
            } catch (CameraAccessException e10) {
                y1.c(f2866q, "Unable to access camera: " + e10.getMessage());
                Thread.dumpStack();
            }
        }
        return -1;
    }

    /* access modifiers changed from: package-private */
    @GuardedBy("mSessionLock")
    public void r() {
        if (!this.f2869b.isEmpty()) {
            try {
                q(this.f2869b);
            } finally {
                this.f2869b.clear();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public int s(@Nullable SessionConfig sessionConfig) {
        synchronized (this.f2868a) {
            if (sessionConfig == null) {
                y1.a(f2866q, "Skipping issueRepeatingCaptureRequests for no configuration case.");
                return -1;
            }
            j0 h10 = sessionConfig.h();
            if (h10.e().isEmpty()) {
                y1.a(f2866q, "Skipping issueRepeatingCaptureRequests for no surface.");
                try {
                    this.f2873f.b();
                } catch (CameraAccessException e10) {
                    y1.c(f2866q, "Unable to access camera: " + e10.getMessage());
                    Thread.dumpStack();
                }
            } else {
                try {
                    y1.a(f2866q, "Issuing request for session.");
                    j0.a k10 = j0.a.k(h10);
                    Config w10 = w(this.f2876i.d().f());
                    this.f2875h = w10;
                    k10.e(w10);
                    CaptureRequest b10 = l1.b(k10.h(), this.f2873f.k(), this.f2877j);
                    if (b10 == null) {
                        y1.a(f2866q, "Skipping issuing empty request for session.");
                        return -1;
                    }
                    int l10 = this.f2873f.l(b10, l(h10.b(), this.f2870c));
                    return l10;
                } catch (CameraAccessException e11) {
                    y1.c(f2866q, "Unable to access camera: " + e11.getMessage());
                    Thread.dumpStack();
                    return -1;
                }
            }
        }
        return -1;
    }

    /* access modifiers changed from: package-private */
    @GuardedBy("mSessionLock")
    public List<j0> y(List<j0> list) {
        ArrayList arrayList = new ArrayList();
        for (j0 k10 : list) {
            j0.a k11 = j0.a.k(k10);
            k11.u(1);
            for (DeferrableSurface f10 : this.f2874g.h().e()) {
                k11.f(f10);
            }
            arrayList.add(k11.h());
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    public void z() {
        synchronized (this.f2868a) {
            if (this.f2879l != State.OPENED) {
                y1.c(f2866q, "Unable to stop repeating. Incorrect state:" + this.f2879l);
                return;
            }
            try {
                this.f2873f.b();
            } catch (CameraAccessException e10) {
                y1.d(f2866q, "Unable to stop repeating.", e10);
            }
        }
    }
}
