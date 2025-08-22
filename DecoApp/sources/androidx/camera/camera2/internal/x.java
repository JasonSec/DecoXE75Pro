package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.ArrayMap;
import android.util.Rational;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.camera2.interop.i;
import androidx.camera.camera2.interop.m;
import androidx.camera.core.CameraControl;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.i0;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.utils.futures.d;
import androidx.camera.core.impl.utils.futures.f;
import androidx.camera.core.y1;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicLong;

@RequiresApi(21)
@OptIn(markerClass = {ExperimentalCamera2Interop.class})
public class x implements CameraControlInternal {
    static final String A = "CameraControlSessionUpdateId";

    /* renamed from: y  reason: collision with root package name */
    private static final String f3441y = "Camera2CameraControlImp";

    /* renamed from: z  reason: collision with root package name */
    private static final int f3442z = 1;
    @VisibleForTesting

    /* renamed from: b  reason: collision with root package name */
    final b f3443b;

    /* renamed from: c  reason: collision with root package name */
    final Executor f3444c;

    /* renamed from: d  reason: collision with root package name */
    private final Object f3445d;

    /* renamed from: e  reason: collision with root package name */
    private final b0 f3446e;

    /* renamed from: f  reason: collision with root package name */
    private final CameraControlInternal.b f3447f;

    /* renamed from: g  reason: collision with root package name */
    private final SessionConfig.b f3448g;

    /* renamed from: h  reason: collision with root package name */
    private final x2 f3449h;

    /* renamed from: i  reason: collision with root package name */
    private final g4 f3450i;

    /* renamed from: j  reason: collision with root package name */
    private final b4 f3451j;

    /* renamed from: k  reason: collision with root package name */
    private final l2 f3452k;
    @VisibleForTesting

    /* renamed from: l  reason: collision with root package name */
    i4 f3453l;

    /* renamed from: m  reason: collision with root package name */
    private final i f3454m;

    /* renamed from: n  reason: collision with root package name */
    private final y0 f3455n;
    @GuardedBy("mLock")

    /* renamed from: o  reason: collision with root package name */
    private int f3456o;

    /* renamed from: p  reason: collision with root package name */
    private volatile boolean f3457p;

    /* renamed from: q  reason: collision with root package name */
    private volatile int f3458q;

    /* renamed from: r  reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.workaround.a f3459r;

    /* renamed from: s  reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.workaround.b f3460s;

    /* renamed from: t  reason: collision with root package name */
    private final AtomicLong f3461t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    private volatile e3.a<Void> f3462u;

    /* renamed from: v  reason: collision with root package name */
    private int f3463v;

    /* renamed from: w  reason: collision with root package name */
    private long f3464w;

    /* renamed from: x  reason: collision with root package name */
    private final a f3465x;

    @RequiresApi(21)
    static final class a extends o {

        /* renamed from: a  reason: collision with root package name */
        Set<o> f3466a = new HashSet();

        /* renamed from: b  reason: collision with root package name */
        Map<o, Executor> f3467b = new ArrayMap();

        a() {
        }

        public void a() {
            for (o next : this.f3466a) {
                try {
                    this.f3467b.get(next).execute(new v(next));
                } catch (RejectedExecutionException e10) {
                    y1.d(x.f3441y, "Executor rejected to invoke onCaptureCancelled.", e10);
                }
            }
        }

        public void b(@NonNull q qVar) {
            for (o next : this.f3466a) {
                try {
                    this.f3467b.get(next).execute(new w(next, qVar));
                } catch (RejectedExecutionException e10) {
                    y1.d(x.f3441y, "Executor rejected to invoke onCaptureCompleted.", e10);
                }
            }
        }

        public void c(@NonNull CameraCaptureFailure cameraCaptureFailure) {
            for (o next : this.f3466a) {
                try {
                    this.f3467b.get(next).execute(new u(next, cameraCaptureFailure));
                } catch (RejectedExecutionException e10) {
                    y1.d(x.f3441y, "Executor rejected to invoke onCaptureFailed.", e10);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void g(@NonNull Executor executor, @NonNull o oVar) {
            this.f3466a.add(oVar);
            this.f3467b.put(oVar, executor);
        }

        /* access modifiers changed from: package-private */
        public void k(@NonNull o oVar) {
            this.f3466a.remove(oVar);
            this.f3467b.remove(oVar);
        }
    }

    static final class b extends CameraCaptureSession.CaptureCallback {

        /* renamed from: a  reason: collision with root package name */
        final Set<c> f3468a = new HashSet();

        /* renamed from: b  reason: collision with root package name */
        private final Executor f3469b;

        b(@NonNull Executor executor) {
            this.f3469b = executor;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void c(TotalCaptureResult totalCaptureResult) {
            HashSet hashSet = new HashSet();
            for (c next : this.f3468a) {
                if (next.a(totalCaptureResult)) {
                    hashSet.add(next);
                }
            }
            if (!hashSet.isEmpty()) {
                this.f3468a.removeAll(hashSet);
            }
        }

        /* access modifiers changed from: package-private */
        public void b(@NonNull c cVar) {
            this.f3468a.add(cVar);
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull c cVar) {
            this.f3468a.remove(cVar);
        }

        public void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
            this.f3469b.execute(new y(this, totalCaptureResult));
        }
    }

    public interface c {
        boolean a(@NonNull TotalCaptureResult totalCaptureResult);
    }

    @VisibleForTesting
    x(@NonNull b0 b0Var, @NonNull ScheduledExecutorService scheduledExecutorService, @NonNull Executor executor, @NonNull CameraControlInternal.b bVar) {
        this(b0Var, scheduledExecutorService, executor, bVar, new a2(new ArrayList()));
    }

    x(@NonNull b0 b0Var, @NonNull ScheduledExecutorService scheduledExecutorService, @NonNull Executor executor, @NonNull CameraControlInternal.b bVar, @NonNull a2 a2Var) {
        this.f3445d = new Object();
        SessionConfig.b bVar2 = new SessionConfig.b();
        this.f3448g = bVar2;
        this.f3456o = 0;
        this.f3457p = false;
        this.f3458q = 2;
        this.f3461t = new AtomicLong(0);
        this.f3462u = f.h(null);
        this.f3463v = 1;
        this.f3464w = 0;
        a aVar = new a();
        this.f3465x = aVar;
        this.f3446e = b0Var;
        this.f3447f = bVar;
        this.f3444c = executor;
        b bVar3 = new b(executor);
        this.f3443b = bVar3;
        bVar2.w(this.f3463v);
        bVar2.k(y1.d(bVar3));
        bVar2.k(aVar);
        this.f3452k = new l2(this, b0Var, executor);
        this.f3449h = new x2(this, scheduledExecutorService, executor, a2Var);
        this.f3450i = new g4(this, b0Var, executor);
        this.f3451j = new b4(this, b0Var, executor);
        this.f3453l = new m4(b0Var);
        this.f3459r = new androidx.camera.camera2.internal.compat.workaround.a(a2Var);
        this.f3460s = new androidx.camera.camera2.internal.compat.workaround.b(a2Var);
        this.f3454m = new i(this, executor);
        this.f3455n = new y0(this, b0Var, a2Var, executor);
        executor.execute(new t(this));
    }

    private int Q(int i10) {
        int[] iArr = (int[]) this.f3446e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        return X(i10, iArr) ? i10 : X(1, iArr) ? 1 : 0;
    }

    private boolean W() {
        return S() > 0;
    }

    private boolean X(int i10, int[] iArr) {
        for (int i11 : iArr) {
            if (i10 == i11) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0014, code lost:
        r4 = (java.lang.Long) ((androidx.camera.core.impl.j2) r4).d(A);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static boolean Y(@androidx.annotation.NonNull android.hardware.camera2.TotalCaptureResult r4, long r5) {
        /*
            android.hardware.camera2.CaptureRequest r0 = r4.getRequest()
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            android.hardware.camera2.CaptureRequest r4 = r4.getRequest()
            java.lang.Object r4 = r4.getTag()
            boolean r0 = r4 instanceof androidx.camera.core.impl.j2
            if (r0 == 0) goto L_0x002b
            androidx.camera.core.impl.j2 r4 = (androidx.camera.core.impl.j2) r4
            java.lang.String r0 = "CameraControlSessionUpdateId"
            java.lang.Object r4 = r4.d(r0)
            java.lang.Long r4 = (java.lang.Long) r4
            if (r4 != 0) goto L_0x0021
            return r1
        L_0x0021:
            long r2 = r4.longValue()
            int r4 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r4 < 0) goto L_0x002b
            r4 = 1
            return r4
        L_0x002b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.x.Y(android.hardware.camera2.TotalCaptureResult, long):boolean");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a0() {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b0(Executor executor, o oVar) {
        this.f3465x.g(executor, oVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void c0() {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0() {
        B(this.f3454m.o());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0(o oVar) {
        this.f3465x.k(oVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e3.a f0(List list, int i10, int i11, int i12, Void voidR) throws Exception {
        return this.f3455n.e(list, i10, i11, i12);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0(CallbackToFutureAdapter.a aVar) {
        f.k(u0(t0()), aVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object h0(CallbackToFutureAdapter.a aVar) throws Exception {
        this.f3444c.execute(new s(this, aVar));
        return "updateSessionConfigAsync";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean i0(long j10, CallbackToFutureAdapter.a aVar, TotalCaptureResult totalCaptureResult) {
        if (!Y(totalCaptureResult, j10)) {
            return false;
        }
        aVar.c(null);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object j0(long j10, CallbackToFutureAdapter.a aVar) throws Exception {
        B(new q(j10, aVar));
        return "waitForSessionUpdateId:" + j10;
    }

    @NonNull
    private e3.a<Void> u0(long j10) {
        return CallbackToFutureAdapter.a(new p(this, j10));
    }

    /* access modifiers changed from: package-private */
    public void B(@NonNull c cVar) {
        this.f3443b.b(cVar);
    }

    /* access modifiers changed from: package-private */
    public void C(@NonNull Executor executor, @NonNull o oVar) {
        this.f3444c.execute(new o(this, executor, oVar));
    }

    /* access modifiers changed from: package-private */
    public void D() {
        synchronized (this.f3445d) {
            int i10 = this.f3456o;
            if (i10 != 0) {
                this.f3456o = i10 - 1;
            } else {
                throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void E(boolean z10) {
        this.f3457p = z10;
        if (!z10) {
            j0.a aVar = new j0.a();
            aVar.u(this.f3463v);
            aVar.v(true);
            b.a aVar2 = new b.a();
            aVar2.h(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(O(1)));
            aVar2.h(CaptureRequest.FLASH_MODE, 0);
            aVar.e(aVar2.c());
            q0(Collections.singletonList(aVar.h()));
        }
        t0();
    }

    @NonNull
    public i F() {
        return this.f3454m;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Rect G() {
        return this.f3450i.g();
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public long H() {
        return this.f3464w;
    }

    @NonNull
    public l2 I() {
        return this.f3452k;
    }

    @NonNull
    public x2 J() {
        return this.f3449h;
    }

    /* access modifiers changed from: package-private */
    public int K() {
        Integer num = (Integer) this.f3446e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* access modifiers changed from: package-private */
    public int L() {
        Integer num = (Integer) this.f3446e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* access modifiers changed from: package-private */
    public int M() {
        Integer num = (Integer) this.f3446e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0070 A[LOOP:0: B:10:0x006a->B:12:0x0070, LOOP_END] */
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.camera.core.impl.Config N() {
        /*
            r7 = this;
            androidx.camera.camera2.impl.b$a r0 = new androidx.camera.camera2.impl.b$a
            r0.<init>()
            android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.CONTROL_MODE
            r2 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r0.h(r1, r3)
            androidx.camera.camera2.internal.x2 r1 = r7.f3449h
            r1.k(r0)
            androidx.camera.camera2.internal.compat.workaround.a r1 = r7.f3459r
            r1.a(r0)
            androidx.camera.camera2.internal.g4 r1 = r7.f3450i
            r1.e(r0)
            boolean r1 = r7.f3457p
            r3 = 2
            if (r1 == 0) goto L_0x002d
            android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.FLASH_MODE
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.h(r1, r3)
            goto L_0x0033
        L_0x002d:
            int r1 = r7.f3458q
            if (r1 == 0) goto L_0x0037
            if (r1 == r2) goto L_0x0035
        L_0x0033:
            r1 = r2
            goto L_0x003d
        L_0x0035:
            r1 = 3
            goto L_0x003d
        L_0x0037:
            androidx.camera.camera2.internal.compat.workaround.b r1 = r7.f3460s
            int r1 = r1.a(r3)
        L_0x003d:
            android.hardware.camera2.CaptureRequest$Key r3 = android.hardware.camera2.CaptureRequest.CONTROL_AE_MODE
            int r1 = r7.O(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.h(r3, r1)
            android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.CONTROL_AWB_MODE
            int r2 = r7.Q(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.h(r1, r2)
            androidx.camera.camera2.internal.l2 r1 = r7.f3452k
            r1.k(r0)
            androidx.camera.camera2.interop.i r1 = r7.f3454m
            androidx.camera.camera2.impl.b r1 = r1.n()
            java.util.Set r2 = r1.g()
            java.util.Iterator r2 = r2.iterator()
        L_0x006a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0084
            java.lang.Object r3 = r2.next()
            androidx.camera.core.impl.Config$a r3 = (androidx.camera.core.impl.Config.a) r3
            androidx.camera.core.impl.q1 r4 = r0.e()
            androidx.camera.core.impl.Config$OptionPriority r5 = androidx.camera.core.impl.Config.OptionPriority.ALWAYS_OVERRIDE
            java.lang.Object r6 = r1.c(r3)
            r4.q(r3, r5, r6)
            goto L_0x006a
        L_0x0084:
            androidx.camera.camera2.impl.b r0 = r0.c()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.x.N():androidx.camera.core.impl.Config");
    }

    /* access modifiers changed from: package-private */
    public int O(int i10) {
        int[] iArr = (int[]) this.f3446e.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        return X(i10, iArr) ? i10 : X(1, iArr) ? 1 : 0;
    }

    /* access modifiers changed from: package-private */
    public int P(int i10) {
        int[] iArr = (int[]) this.f3446e.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (X(i10, iArr)) {
            return i10;
        }
        if (X(4, iArr)) {
            return 4;
        }
        return X(1, iArr) ? 1 : 0;
    }

    @NonNull
    public b4 R() {
        return this.f3451j;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public int S() {
        int i10;
        synchronized (this.f3445d) {
            i10 = this.f3456o;
        }
        return i10;
    }

    @NonNull
    public g4 T() {
        return this.f3450i;
    }

    @NonNull
    public i4 U() {
        return this.f3453l;
    }

    /* access modifiers changed from: package-private */
    public void V() {
        synchronized (this.f3445d) {
            this.f3456o++;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean Z() {
        return this.f3457p;
    }

    public void a(boolean z10) {
        this.f3453l.a(z10);
    }

    public void b(@NonNull SessionConfig.b bVar) {
        this.f3453l.b(bVar);
    }

    @NonNull
    public SessionConfig c() {
        this.f3448g.w(this.f3463v);
        this.f3448g.u(N());
        Object l02 = this.f3454m.n().l0((Object) null);
        if (l02 != null && (l02 instanceof Integer)) {
            this.f3448g.n(i.f3573i, l02);
        }
        this.f3448g.n(A, Long.valueOf(this.f3464w));
        return this.f3448g.o();
    }

    @NonNull
    public e3.a<Void> d(float f10) {
        return !W() ? f.f(new CameraControl.OperationCanceledException("Camera is not active.")) : f.j(this.f3450i.q(f10));
    }

    @NonNull
    public e3.a<List<Void>> e(@NonNull List<j0> list, int i10, int i11) {
        if (!W()) {
            y1.p(f3441y, "Camera is not active.");
            return f.f(new CameraControl.OperationCanceledException("Camera is not active."));
        }
        return d.b(f.j(this.f3462u)).f(new r(this, list, i10, p(), i11), this.f3444c);
    }

    @NonNull
    public e3.a<Void> f() {
        return !W() ? f.f(new CameraControl.OperationCanceledException("Camera is not active.")) : f.j(this.f3449h.m());
    }

    @NonNull
    public e3.a<Void> g(float f10) {
        return !W() ? f.f(new CameraControl.OperationCanceledException("Camera is not active.")) : f.j(this.f3450i.r(f10));
    }

    @NonNull
    public Rect h() {
        return (Rect) r.l((Rect) this.f3446e.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    public void i(int i10) {
        if (!W()) {
            y1.p(f3441y, "Camera is not active.");
            return;
        }
        this.f3458q = i10;
        i4 i4Var = this.f3453l;
        boolean z10 = true;
        if (!(this.f3458q == 1 || this.f3458q == 0)) {
            z10 = false;
        }
        i4Var.d(z10);
        this.f3462u = s0();
    }

    @NonNull
    public e3.a<Void> j(boolean z10) {
        return !W() ? f.f(new CameraControl.OperationCanceledException("Camera is not active.")) : f.j(this.f3451j.d(z10));
    }

    @NonNull
    public Config k() {
        return this.f3454m.n();
    }

    /* access modifiers changed from: package-private */
    public void k0(@NonNull c cVar) {
        this.f3443b.d(cVar);
    }

    @NonNull
    public e3.a<i0> l(@NonNull FocusMeteringAction focusMeteringAction) {
        return !W() ? f.f(new CameraControl.OperationCanceledException("Camera is not active.")) : f.j(this.f3449h.T(focusMeteringAction));
    }

    /* access modifiers changed from: package-private */
    public void l0(@NonNull o oVar) {
        this.f3444c.execute(new j(this, oVar));
    }

    public void m(@NonNull Config config) {
        this.f3454m.i(m.a.i(config).c()).addListener(new k(), androidx.camera.core.impl.utils.executor.a.a());
    }

    /* access modifiers changed from: package-private */
    public void m0() {
        p0(1);
    }

    public boolean n() {
        return this.f3453l.c();
    }

    /* access modifiers changed from: package-private */
    public void n0(boolean z10) {
        this.f3449h.P(z10);
        this.f3450i.p(z10);
        this.f3451j.j(z10);
        this.f3452k.j(z10);
        this.f3454m.y(z10);
    }

    @NonNull
    public e3.a<Integer> o(int i10) {
        return !W() ? f.f(new CameraControl.OperationCanceledException("Camera is not active.")) : this.f3452k.l(i10);
    }

    public void o0(@Nullable Rational rational) {
        this.f3449h.Q(rational);
    }

    public int p() {
        return this.f3458q;
    }

    /* access modifiers changed from: package-private */
    public void p0(int i10) {
        this.f3463v = i10;
        this.f3449h.R(i10);
        this.f3455n.d(this.f3463v);
    }

    public void q() {
        this.f3454m.k().addListener(new n(), androidx.camera.core.impl.utils.executor.a.a());
    }

    /* access modifiers changed from: package-private */
    public void q0(List<j0> list) {
        this.f3447f.b(list);
    }

    public void r0() {
        this.f3444c.execute(new l(this));
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public e3.a<Void> s0() {
        return f.j(CallbackToFutureAdapter.a(new m(this)));
    }

    /* access modifiers changed from: package-private */
    public long t0() {
        this.f3464w = this.f3461t.getAndIncrement();
        this.f3447f.a();
        return this.f3464w;
    }
}
