package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.camera2.internal.compat.workaround.m;
import androidx.camera.camera2.internal.compat.workaround.s;
import androidx.camera.camera2.internal.x;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.CameraCaptureMetaData;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.q;
import androidx.camera.core.y1;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

@RequiresApi(21)
class y0 {

    /* renamed from: g  reason: collision with root package name */
    private static final String f3502g = "Camera2CapturePipeline";

    /* renamed from: h  reason: collision with root package name */
    private static final Set<CameraCaptureMetaData.AfState> f3503h = Collections.unmodifiableSet(EnumSet.of(CameraCaptureMetaData.AfState.PASSIVE_FOCUSED, CameraCaptureMetaData.AfState.PASSIVE_NOT_FOCUSED, CameraCaptureMetaData.AfState.LOCKED_FOCUSED, CameraCaptureMetaData.AfState.LOCKED_NOT_FOCUSED));

    /* renamed from: i  reason: collision with root package name */
    private static final Set<CameraCaptureMetaData.AwbState> f3504i = Collections.unmodifiableSet(EnumSet.of(CameraCaptureMetaData.AwbState.CONVERGED, CameraCaptureMetaData.AwbState.UNKNOWN));

    /* renamed from: j  reason: collision with root package name */
    private static final Set<CameraCaptureMetaData.AeState> f3505j;

    /* renamed from: k  reason: collision with root package name */
    private static final Set<CameraCaptureMetaData.AeState> f3506k;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final x f3507a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final s f3508b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final a2 f3509c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final Executor f3510d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f3511e;

    /* renamed from: f  reason: collision with root package name */
    private int f3512f = 1;

    static class a implements d {

        /* renamed from: a  reason: collision with root package name */
        private final x f3513a;

        /* renamed from: b  reason: collision with root package name */
        private final m f3514b;

        /* renamed from: c  reason: collision with root package name */
        private final int f3515c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f3516d = false;

        a(@NonNull x xVar, int i10, @NonNull m mVar) {
            this.f3513a = xVar;
            this.f3515c = i10;
            this.f3514b = mVar;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ Object f(CallbackToFutureAdapter.a aVar) throws Exception {
            this.f3513a.J().W(aVar);
            this.f3514b.b();
            return "AePreCapture";
        }

        @NonNull
        public e3.a<Boolean> a(@Nullable TotalCaptureResult totalCaptureResult) {
            if (!y0.b(this.f3515c, totalCaptureResult)) {
                return androidx.camera.core.impl.utils.futures.f.h(Boolean.FALSE);
            }
            y1.a(y0.f3502g, "Trigger AE");
            this.f3516d = true;
            return androidx.camera.core.impl.utils.futures.d.b(CallbackToFutureAdapter.a(new w0(this))).e(new x0(), androidx.camera.core.impl.utils.executor.a.a());
        }

        public boolean b() {
            return this.f3515c == 0;
        }

        public void c() {
            if (this.f3516d) {
                y1.a(y0.f3502g, "cancel TriggerAePreCapture");
                this.f3513a.J().l(false, true);
                this.f3514b.a();
            }
        }
    }

    static class b implements d {

        /* renamed from: a  reason: collision with root package name */
        private final x f3517a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f3518b = false;

        b(@NonNull x xVar) {
            this.f3517a = xVar;
        }

        @NonNull
        public e3.a<Boolean> a(@Nullable TotalCaptureResult totalCaptureResult) {
            Integer num;
            e3.a<Boolean> h10 = androidx.camera.core.impl.utils.futures.f.h(Boolean.TRUE);
            if (totalCaptureResult == null || (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) == null) {
                return h10;
            }
            int intValue = num.intValue();
            if (intValue == 1 || intValue == 2) {
                y1.a(y0.f3502g, "TriggerAf? AF mode auto");
                Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num2 != null && num2.intValue() == 0) {
                    y1.a(y0.f3502g, "Trigger AF");
                    this.f3518b = true;
                    this.f3517a.J().X((CallbackToFutureAdapter.a<q>) null, false);
                }
            }
            return h10;
        }

        public boolean b() {
            return true;
        }

        public void c() {
            if (this.f3518b) {
                y1.a(y0.f3502g, "cancel TriggerAF");
                this.f3517a.J().l(true, false);
            }
        }
    }

    @VisibleForTesting
    static class c {

        /* renamed from: i  reason: collision with root package name */
        private static final long f3519i;

        /* renamed from: j  reason: collision with root package name */
        private static final long f3520j;

        /* renamed from: a  reason: collision with root package name */
        private final int f3521a;

        /* renamed from: b  reason: collision with root package name */
        private final Executor f3522b;

        /* renamed from: c  reason: collision with root package name */
        private final x f3523c;

        /* renamed from: d  reason: collision with root package name */
        private final m f3524d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f3525e;

        /* renamed from: f  reason: collision with root package name */
        private long f3526f = f3519i;

        /* renamed from: g  reason: collision with root package name */
        final List<d> f3527g = new ArrayList();

        /* renamed from: h  reason: collision with root package name */
        private final d f3528h = new a();

        class a implements d {
            a() {
            }

            @NonNull
            public e3.a<Boolean> a(@Nullable TotalCaptureResult totalCaptureResult) {
                ArrayList arrayList = new ArrayList();
                for (d a10 : c.this.f3527g) {
                    arrayList.add(a10.a(totalCaptureResult));
                }
                return androidx.camera.core.impl.utils.futures.f.o(androidx.camera.core.impl.utils.futures.f.c(arrayList), new f1(), androidx.camera.core.impl.utils.executor.a.a());
            }

            public boolean b() {
                for (d b10 : c.this.f3527g) {
                    if (b10.b()) {
                        return true;
                    }
                }
                return false;
            }

            public void c() {
                for (d c10 : c.this.f3527g) {
                    c10.c();
                }
            }
        }

        class b extends o {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CallbackToFutureAdapter.a f3530a;

            b(CallbackToFutureAdapter.a aVar) {
                this.f3530a = aVar;
            }

            public void a() {
                this.f3530a.f(new ImageCaptureException(3, "Capture request is cancelled because camera is closed", (Throwable) null));
            }

            public void b(@NonNull q qVar) {
                this.f3530a.c(null);
            }

            public void c(@NonNull CameraCaptureFailure cameraCaptureFailure) {
                this.f3530a.f(new ImageCaptureException(2, "Capture request failed with reason " + cameraCaptureFailure.a(), (Throwable) null));
            }
        }

        static {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            f3519i = timeUnit.toNanos(1);
            f3520j = timeUnit.toNanos(5);
        }

        c(int i10, @NonNull Executor executor, @NonNull x xVar, boolean z10, @NonNull m mVar) {
            this.f3521a = i10;
            this.f3522b = executor;
            this.f3523c = xVar;
            this.f3525e = z10;
            this.f3524d = mVar;
        }

        @OptIn(markerClass = {ExperimentalCamera2Interop.class})
        private void g(@NonNull j0.a aVar) {
            b.a aVar2 = new b.a();
            aVar2.h(CaptureRequest.CONTROL_AE_MODE, 3);
            aVar.e(aVar2.c());
        }

        private void h(@NonNull j0.a aVar, @NonNull j0 j0Var) {
            int i10 = (this.f3521a != 3 || this.f3525e) ? (j0Var.g() == -1 || j0Var.g() == 5) ? 2 : -1 : 4;
            if (i10 != -1) {
                aVar.u(i10);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ e3.a j(int i10, TotalCaptureResult totalCaptureResult) throws Exception {
            if (y0.b(i10, totalCaptureResult)) {
                o(f3520j);
            }
            return this.f3528h.a(totalCaptureResult);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ e3.a l(Boolean bool) throws Exception {
            return Boolean.TRUE.equals(bool) ? y0.f(this.f3526f, this.f3523c, new a1()) : androidx.camera.core.impl.utils.futures.f.h(null);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ e3.a m(List list, int i10, TotalCaptureResult totalCaptureResult) throws Exception {
            return p(list, i10);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ Object n(j0.a aVar, CallbackToFutureAdapter.a aVar2) throws Exception {
            aVar.c(new b(aVar2));
            return "submitStillCapture";
        }

        private void o(long j10) {
            this.f3526f = j10;
        }

        /* access modifiers changed from: package-private */
        public void f(@NonNull d dVar) {
            this.f3527g.add(dVar);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public e3.a<List<Void>> i(@NonNull List<j0> list, int i10) {
            e3.a h10 = androidx.camera.core.impl.utils.futures.f.h(null);
            if (!this.f3527g.isEmpty()) {
                h10 = androidx.camera.core.impl.utils.futures.d.b(this.f3528h.b() ? y0.f(0, this.f3523c, (e.a) null) : androidx.camera.core.impl.utils.futures.f.h(null)).f(new b1(this, i10), this.f3522b).f(new c1(this), this.f3522b);
            }
            androidx.camera.core.impl.utils.futures.d f10 = androidx.camera.core.impl.utils.futures.d.b(h10).f(new d1(this, list, i10), this.f3522b);
            d dVar = this.f3528h;
            Objects.requireNonNull(dVar);
            f10.addListener(new e1(dVar), this.f3522b);
            return f10;
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0066  */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x006a  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x0075  */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x0078 A[SYNTHETIC] */
        @androidx.annotation.NonNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public e3.a<java.util.List<java.lang.Void>> p(@androidx.annotation.NonNull java.util.List<androidx.camera.core.impl.j0> r7, int r8) {
            /*
                r6 = this;
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.Iterator r7 = r7.iterator()
            L_0x000e:
                boolean r2 = r7.hasNext()
                if (r2 == 0) goto L_0x008c
                java.lang.Object r2 = r7.next()
                androidx.camera.core.impl.j0 r2 = (androidx.camera.core.impl.j0) r2
                androidx.camera.core.impl.j0$a r3 = androidx.camera.core.impl.j0.a.k(r2)
                int r4 = r2.g()
                r5 = 5
                if (r4 != r5) goto L_0x0063
                androidx.camera.camera2.internal.x r4 = r6.f3523c
                androidx.camera.camera2.internal.i4 r4 = r4.U()
                boolean r4 = r4.g()
                if (r4 != 0) goto L_0x0063
                androidx.camera.camera2.internal.x r4 = r6.f3523c
                androidx.camera.camera2.internal.i4 r4 = r4.U()
                boolean r4 = r4.c()
                if (r4 != 0) goto L_0x0063
                androidx.camera.camera2.internal.x r4 = r6.f3523c
                androidx.camera.camera2.internal.i4 r4 = r4.U()
                androidx.camera.core.q1 r4 = r4.e()
                if (r4 == 0) goto L_0x0057
                androidx.camera.camera2.internal.x r5 = r6.f3523c
                androidx.camera.camera2.internal.i4 r5 = r5.U()
                boolean r5 = r5.f(r4)
                if (r5 == 0) goto L_0x0057
                r5 = 1
                goto L_0x0058
            L_0x0057:
                r5 = 0
            L_0x0058:
                if (r5 == 0) goto L_0x0063
                androidx.camera.core.m1 r4 = r4.e3()
                androidx.camera.core.impl.q r4 = androidx.camera.core.impl.r.a(r4)
                goto L_0x0064
            L_0x0063:
                r4 = 0
            L_0x0064:
                if (r4 == 0) goto L_0x006a
                r3.s(r4)
                goto L_0x006d
            L_0x006a:
                r6.h(r3, r2)
            L_0x006d:
                androidx.camera.camera2.internal.compat.workaround.m r2 = r6.f3524d
                boolean r2 = r2.c(r8)
                if (r2 == 0) goto L_0x0078
                r6.g(r3)
            L_0x0078:
                androidx.camera.camera2.internal.z0 r2 = new androidx.camera.camera2.internal.z0
                r2.<init>(r6, r3)
                e3.a r2 = androidx.concurrent.futures.CallbackToFutureAdapter.a(r2)
                r0.add(r2)
                androidx.camera.core.impl.j0 r2 = r3.h()
                r1.add(r2)
                goto L_0x000e
            L_0x008c:
                androidx.camera.camera2.internal.x r7 = r6.f3523c
                r7.q0(r1)
                e3.a r7 = androidx.camera.core.impl.utils.futures.f.c(r0)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.y0.c.p(java.util.List, int):e3.a");
        }
    }

    interface d {
        @NonNull
        e3.a<Boolean> a(@Nullable TotalCaptureResult totalCaptureResult);

        boolean b();

        void c();
    }

    static class e implements x.c {

        /* renamed from: f  reason: collision with root package name */
        static final long f3532f = 0;

        /* renamed from: a  reason: collision with root package name */
        private CallbackToFutureAdapter.a<TotalCaptureResult> f3533a;

        /* renamed from: b  reason: collision with root package name */
        private final e3.a<TotalCaptureResult> f3534b = CallbackToFutureAdapter.a(new g1(this));

        /* renamed from: c  reason: collision with root package name */
        private final long f3535c;

        /* renamed from: d  reason: collision with root package name */
        private final a f3536d;

        /* renamed from: e  reason: collision with root package name */
        private volatile Long f3537e = null;

        interface a {
            boolean a(@NonNull TotalCaptureResult totalCaptureResult);
        }

        e(long j10, @Nullable a aVar) {
            this.f3535c = j10;
            this.f3536d = aVar;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ Object d(CallbackToFutureAdapter.a aVar) throws Exception {
            this.f3533a = aVar;
            return "waitFor3AResult";
        }

        public boolean a(@NonNull TotalCaptureResult totalCaptureResult) {
            Long l10 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l10 != null && this.f3537e == null) {
                this.f3537e = l10;
            }
            Long l11 = this.f3537e;
            if (0 == this.f3535c || l11 == null || l10 == null || l10.longValue() - l11.longValue() <= this.f3535c) {
                a aVar = this.f3536d;
                if (aVar != null && !aVar.a(totalCaptureResult)) {
                    return false;
                }
                this.f3533a.c(totalCaptureResult);
                return true;
            }
            this.f3533a.c(null);
            y1.a(y0.f3502g, "Wait for capture result timeout, current:" + l10 + " first: " + l11);
            return true;
        }

        @NonNull
        public e3.a<TotalCaptureResult> c() {
            return this.f3534b;
        }
    }

    static class f implements d {

        /* renamed from: e  reason: collision with root package name */
        private static final long f3538e = TimeUnit.SECONDS.toNanos(2);

        /* renamed from: a  reason: collision with root package name */
        private final x f3539a;

        /* renamed from: b  reason: collision with root package name */
        private final int f3540b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f3541c = false;

        /* renamed from: d  reason: collision with root package name */
        private final Executor f3542d;

        f(@NonNull x xVar, int i10, @NonNull Executor executor) {
            this.f3539a = xVar;
            this.f3540b = i10;
            this.f3542d = executor;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ Object h(CallbackToFutureAdapter.a aVar) throws Exception {
            this.f3539a.R().g(aVar, true);
            return "TorchOn";
        }

        /* access modifiers changed from: private */
        public /* synthetic */ e3.a j(Void voidR) throws Exception {
            return y0.f(f3538e, this.f3539a, new h1());
        }

        @NonNull
        public e3.a<Boolean> a(@Nullable TotalCaptureResult totalCaptureResult) {
            if (y0.b(this.f3540b, totalCaptureResult)) {
                if (this.f3539a.Z()) {
                    y1.a(y0.f3502g, "Torch already on, not turn on");
                } else {
                    y1.a(y0.f3502g, "Turn on torch");
                    this.f3541c = true;
                    return androidx.camera.core.impl.utils.futures.d.b(CallbackToFutureAdapter.a(new i1(this))).f(new j1(this), this.f3542d).e(new k1(), androidx.camera.core.impl.utils.executor.a.a());
                }
            }
            return androidx.camera.core.impl.utils.futures.f.h(Boolean.FALSE);
        }

        public boolean b() {
            return this.f3540b == 0;
        }

        public void c() {
            if (this.f3541c) {
                this.f3539a.R().g((CallbackToFutureAdapter.a<Void>) null, false);
                y1.a(y0.f3502g, "Turn off torch");
            }
        }
    }

    static {
        CameraCaptureMetaData.AeState aeState = CameraCaptureMetaData.AeState.CONVERGED;
        CameraCaptureMetaData.AeState aeState2 = CameraCaptureMetaData.AeState.FLASH_REQUIRED;
        CameraCaptureMetaData.AeState aeState3 = CameraCaptureMetaData.AeState.UNKNOWN;
        Set<CameraCaptureMetaData.AeState> unmodifiableSet = Collections.unmodifiableSet(EnumSet.of(aeState, aeState2, aeState3));
        f3505j = unmodifiableSet;
        EnumSet<CameraCaptureMetaData.AeState> copyOf = EnumSet.copyOf(unmodifiableSet);
        copyOf.remove(aeState2);
        copyOf.remove(aeState3);
        f3506k = Collections.unmodifiableSet(copyOf);
    }

    y0(@NonNull x xVar, @NonNull b0 b0Var, @NonNull a2 a2Var, @NonNull Executor executor) {
        boolean z10 = true;
        this.f3507a = xVar;
        Integer num = (Integer) b0Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.f3511e = (num == null || num.intValue() != 2) ? false : z10;
        this.f3510d = executor;
        this.f3509c = a2Var;
        this.f3508b = new s(a2Var);
    }

    /* access modifiers changed from: package-private */
    public static boolean a(@Nullable TotalCaptureResult totalCaptureResult, boolean z10) {
        if (totalCaptureResult == null) {
            return false;
        }
        i iVar = new i(totalCaptureResult);
        boolean z11 = iVar.h() == CameraCaptureMetaData.AfMode.OFF || iVar.h() == CameraCaptureMetaData.AfMode.UNKNOWN || f3503h.contains(iVar.f());
        boolean z12 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 0;
        boolean z13 = !z10 ? z12 || f3505j.contains(iVar.i()) : z12 || f3506k.contains(iVar.i());
        boolean z14 = (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AWB_MODE)).intValue() == 0) || f3504i.contains(iVar.g());
        y1.a(f3502g, "checkCaptureResult, AE=" + iVar.i() + " AF =" + iVar.f() + " AWB=" + iVar.g());
        return z11 && z13 && z14;
    }

    static boolean b(int i10, @Nullable TotalCaptureResult totalCaptureResult) {
        if (i10 == 0) {
            Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
            return num != null && num.intValue() == 4;
        } else if (i10 == 1) {
            return true;
        } else {
            if (i10 == 2) {
                return false;
            }
            throw new AssertionError(i10);
        }
    }

    private boolean c(int i10) {
        return this.f3508b.a() || this.f3512f == 3 || i10 == 1;
    }

    @NonNull
    static e3.a<TotalCaptureResult> f(long j10, @NonNull x xVar, @Nullable e.a aVar) {
        e eVar = new e(j10, aVar);
        xVar.B(eVar);
        return eVar.c();
    }

    public void d(int i10) {
        this.f3512f = i10;
    }

    @NonNull
    public e3.a<List<Void>> e(@NonNull List<j0> list, int i10, int i11, int i12) {
        m mVar = new m(this.f3509c);
        c cVar = new c(this.f3512f, this.f3510d, this.f3507a, this.f3511e, mVar);
        if (i10 == 0) {
            cVar.f(new b(this.f3507a));
        }
        cVar.f(c(i12) ? new f(this.f3507a, i11, this.f3510d) : new a(this.f3507a, i11, mVar));
        return androidx.camera.core.impl.utils.futures.f.j(cVar.i(list, i11));
    }
}
