package androidx.camera.camera2.internal;

import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.Rational;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.internal.compat.workaround.l;
import androidx.camera.camera2.internal.x;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.core.CameraControl;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.c2;
import androidx.camera.core.i0;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.q;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

@RequiresApi(21)
@OptIn(markerClass = {ExperimentalCamera2Interop.class})
class x2 {

    /* renamed from: v  reason: collision with root package name */
    static final long f3471v = 5000;

    /* renamed from: w  reason: collision with root package name */
    private static final MeteringRectangle[] f3472w = new MeteringRectangle[0];

    /* renamed from: a  reason: collision with root package name */
    private final x f3473a;

    /* renamed from: b  reason: collision with root package name */
    final Executor f3474b;

    /* renamed from: c  reason: collision with root package name */
    private final ScheduledExecutorService f3475c;

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f3476d = false;

    /* renamed from: e  reason: collision with root package name */
    private volatile Rational f3477e = null;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private final l f3478f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f3479g = false;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    Integer f3480h = 0;

    /* renamed from: i  reason: collision with root package name */
    private ScheduledFuture<?> f3481i;

    /* renamed from: j  reason: collision with root package name */
    private ScheduledFuture<?> f3482j;

    /* renamed from: k  reason: collision with root package name */
    long f3483k = 0;

    /* renamed from: l  reason: collision with root package name */
    boolean f3484l = false;

    /* renamed from: m  reason: collision with root package name */
    boolean f3485m = false;

    /* renamed from: n  reason: collision with root package name */
    private int f3486n = 1;

    /* renamed from: o  reason: collision with root package name */
    private x.c f3487o = null;

    /* renamed from: p  reason: collision with root package name */
    private x.c f3488p = null;

    /* renamed from: q  reason: collision with root package name */
    private MeteringRectangle[] f3489q;

    /* renamed from: r  reason: collision with root package name */
    private MeteringRectangle[] f3490r;

    /* renamed from: s  reason: collision with root package name */
    private MeteringRectangle[] f3491s;

    /* renamed from: t  reason: collision with root package name */
    CallbackToFutureAdapter.a<i0> f3492t;

    /* renamed from: u  reason: collision with root package name */
    CallbackToFutureAdapter.a<Void> f3493u;

    class a extends o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CallbackToFutureAdapter.a f3494a;

        a(CallbackToFutureAdapter.a aVar) {
            this.f3494a = aVar;
        }

        public void a() {
            CallbackToFutureAdapter.a aVar = this.f3494a;
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is closed"));
            }
        }

        public void b(@NonNull q qVar) {
            CallbackToFutureAdapter.a aVar = this.f3494a;
            if (aVar != null) {
                aVar.c(qVar);
            }
        }

        public void c(@NonNull CameraCaptureFailure cameraCaptureFailure) {
            CallbackToFutureAdapter.a aVar = this.f3494a;
            if (aVar != null) {
                aVar.f(new CameraControlInternal.CameraControlException(cameraCaptureFailure));
            }
        }
    }

    class b extends o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CallbackToFutureAdapter.a f3496a;

        b(CallbackToFutureAdapter.a aVar) {
            this.f3496a = aVar;
        }

        public void a() {
            CallbackToFutureAdapter.a aVar = this.f3496a;
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is closed"));
            }
        }

        public void b(@NonNull q qVar) {
            CallbackToFutureAdapter.a aVar = this.f3496a;
            if (aVar != null) {
                aVar.c(null);
            }
        }

        public void c(@NonNull CameraCaptureFailure cameraCaptureFailure) {
            CallbackToFutureAdapter.a aVar = this.f3496a;
            if (aVar != null) {
                aVar.f(new CameraControlInternal.CameraControlException(cameraCaptureFailure));
            }
        }
    }

    x2(@NonNull x xVar, @NonNull ScheduledExecutorService scheduledExecutorService, @NonNull Executor executor, @NonNull a2 a2Var) {
        MeteringRectangle[] meteringRectangleArr = f3472w;
        this.f3489q = meteringRectangleArr;
        this.f3490r = meteringRectangleArr;
        this.f3491s = meteringRectangleArr;
        this.f3492t = null;
        this.f3493u = null;
        this.f3473a = xVar;
        this.f3474b = executor;
        this.f3475c = scheduledExecutorService;
        this.f3478f = new l(a2Var);
    }

    @NonNull
    private List<MeteringRectangle> A(@NonNull List<c2> list, int i10, @NonNull Rational rational, @NonNull Rect rect, int i11) {
        if (list.isEmpty() || i10 == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Rational rational2 = new Rational(rect.width(), rect.height());
        for (c2 next : list) {
            if (arrayList.size() == i10) {
                break;
            } else if (D(next)) {
                MeteringRectangle z10 = z(next, y(next, rational2, rational, i11, this.f3478f), rect);
                if (!(z10.getWidth() == 0 || z10.getHeight() == 0)) {
                    arrayList.add(z10);
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    private boolean B() {
        return this.f3473a.P(1) == 1;
    }

    private static boolean D(@NonNull c2 c2Var) {
        return c2Var.c() >= 0.0f && c2Var.c() <= 1.0f && c2Var.d() >= 0.0f && c2Var.d() <= 1.0f;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object F(CallbackToFutureAdapter.a aVar) throws Exception {
        this.f3474b.execute(new r2(this, aVar));
        return "cancelFocusAndMetering";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean G(int i10, long j10, TotalCaptureResult totalCaptureResult) {
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() != i10 || !x.Y(totalCaptureResult, j10)) {
            return false;
        }
        r();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean H(boolean z10, long j10, TotalCaptureResult totalCaptureResult) {
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
        if (S()) {
            if (z10 && num != null) {
                if (this.f3480h.intValue() == 3) {
                    if (num.intValue() != 4) {
                        if (num.intValue() == 5) {
                            this.f3485m = false;
                            this.f3484l = true;
                        }
                    }
                }
            }
            this.f3485m = true;
            this.f3484l = true;
        }
        if (!this.f3484l || !x.Y(totalCaptureResult, j10)) {
            if (!this.f3480h.equals(num) && num != null) {
                this.f3480h = num;
            }
            return false;
        }
        q(this.f3485m);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(long j10) {
        if (j10 == this.f3483k) {
            this.f3485m = false;
            q(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(long j10) {
        this.f3474b.execute(new s2(this, j10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(long j10) {
        if (j10 == this.f3483k) {
            o();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(long j10) {
        this.f3474b.execute(new n2(this, j10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object N(FocusMeteringAction focusMeteringAction, long j10, CallbackToFutureAdapter.a aVar) throws Exception {
        this.f3474b.execute(new p2(this, aVar, focusMeteringAction, j10));
        return "startFocusAndMetering";
    }

    private static int O(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i12), i11);
    }

    private boolean S() {
        return this.f3489q.length > 0;
    }

    private void p() {
        ScheduledFuture<?> scheduledFuture = this.f3482j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f3482j = null;
        }
    }

    private void r() {
        CallbackToFutureAdapter.a<Void> aVar = this.f3493u;
        if (aVar != null) {
            aVar.c(null);
            this.f3493u = null;
        }
    }

    private void s() {
        ScheduledFuture<?> scheduledFuture = this.f3481i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f3481i = null;
        }
    }

    private void t(@NonNull MeteringRectangle[] meteringRectangleArr, @NonNull MeteringRectangle[] meteringRectangleArr2, @NonNull MeteringRectangle[] meteringRectangleArr3, FocusMeteringAction focusMeteringAction, long j10) {
        long j11;
        this.f3473a.k0(this.f3487o);
        s();
        p();
        this.f3489q = meteringRectangleArr;
        this.f3490r = meteringRectangleArr2;
        this.f3491s = meteringRectangleArr3;
        if (S()) {
            this.f3479g = true;
            this.f3484l = false;
            this.f3485m = false;
            j11 = this.f3473a.t0();
            X((CallbackToFutureAdapter.a<q>) null, true);
        } else {
            this.f3479g = false;
            this.f3484l = true;
            this.f3485m = false;
            j11 = this.f3473a.t0();
        }
        this.f3480h = 0;
        t2 t2Var = new t2(this, B(), j11);
        this.f3487o = t2Var;
        this.f3473a.B(t2Var);
        long j12 = this.f3483k + 1;
        this.f3483k = j12;
        u2 u2Var = new u2(this, j12);
        ScheduledExecutorService scheduledExecutorService = this.f3475c;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f3482j = scheduledExecutorService.schedule(u2Var, j10, timeUnit);
        if (focusMeteringAction.e()) {
            this.f3481i = this.f3475c.schedule(new v2(this, j12), focusMeteringAction.a(), timeUnit);
        }
    }

    private void u(String str) {
        this.f3473a.k0(this.f3487o);
        CallbackToFutureAdapter.a<i0> aVar = this.f3492t;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException(str));
            this.f3492t = null;
        }
    }

    private void v(String str) {
        this.f3473a.k0(this.f3488p);
        CallbackToFutureAdapter.a<Void> aVar = this.f3493u;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException(str));
            this.f3493u = null;
        }
    }

    private Rational x() {
        if (this.f3477e != null) {
            return this.f3477e;
        }
        Rect G = this.f3473a.G();
        return new Rational(G.width(), G.height());
    }

    private static PointF y(@NonNull c2 c2Var, @NonNull Rational rational, @NonNull Rational rational2, int i10, l lVar) {
        if (c2Var.b() != null) {
            rational2 = c2Var.b();
        }
        PointF a10 = lVar.a(c2Var, i10);
        if (!rational2.equals(rational)) {
            if (rational2.compareTo(rational) > 0) {
                float doubleValue = (float) (rational2.doubleValue() / rational.doubleValue());
                a10.y = (((float) ((((double) doubleValue) - 1.0d) / 2.0d)) + a10.y) * (1.0f / doubleValue);
            } else {
                float doubleValue2 = (float) (rational.doubleValue() / rational2.doubleValue());
                a10.x = (((float) ((((double) doubleValue2) - 1.0d) / 2.0d)) + a10.x) * (1.0f / doubleValue2);
            }
        }
        return a10;
    }

    private static MeteringRectangle z(c2 c2Var, PointF pointF, Rect rect) {
        int width = (int) (((float) rect.left) + (pointF.x * ((float) rect.width())));
        int height = (int) (((float) rect.top) + (pointF.y * ((float) rect.height())));
        int a10 = ((int) (c2Var.a() * ((float) rect.width()))) / 2;
        int a11 = ((int) (c2Var.a() * ((float) rect.height()))) / 2;
        Rect rect2 = new Rect(width - a10, height - a11, width + a10, height + a11);
        rect2.left = O(rect2.left, rect.right, rect.left);
        rect2.right = O(rect2.right, rect.right, rect.left);
        rect2.top = O(rect2.top, rect.bottom, rect.top);
        rect2.bottom = O(rect2.bottom, rect.bottom, rect.top);
        return new MeteringRectangle(rect2, 1000);
    }

    /* access modifiers changed from: package-private */
    public boolean C(@NonNull FocusMeteringAction focusMeteringAction) {
        Rect G = this.f3473a.G();
        Rational x10 = x();
        Rect rect = G;
        return !A(focusMeteringAction.c(), this.f3473a.L(), x10, rect, 1).isEmpty() || !A(focusMeteringAction.b(), this.f3473a.K(), x10, rect, 2).isEmpty() || !A(focusMeteringAction.d(), this.f3473a.M(), x10, rect, 4).isEmpty();
    }

    /* access modifiers changed from: package-private */
    public void P(boolean z10) {
        if (z10 != this.f3476d) {
            this.f3476d = z10;
            if (!this.f3476d) {
                o();
            }
        }
    }

    public void Q(@Nullable Rational rational) {
        this.f3477e = rational;
    }

    /* access modifiers changed from: package-private */
    public void R(int i10) {
        this.f3486n = i10;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public e3.a<i0> T(@NonNull FocusMeteringAction focusMeteringAction) {
        return U(focusMeteringAction, 5000);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @NonNull
    public e3.a<i0> U(@NonNull FocusMeteringAction focusMeteringAction, long j10) {
        return CallbackToFutureAdapter.a(new o2(this, focusMeteringAction, j10));
    }

    /* access modifiers changed from: package-private */
    /* renamed from: V */
    public void M(@NonNull CallbackToFutureAdapter.a<i0> aVar, @NonNull FocusMeteringAction focusMeteringAction, long j10) {
        if (!this.f3476d) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            return;
        }
        Rect G = this.f3473a.G();
        Rational x10 = x();
        Rational rational = x10;
        Rect rect = G;
        List<MeteringRectangle> A = A(focusMeteringAction.c(), this.f3473a.L(), rational, rect, 1);
        List<MeteringRectangle> A2 = A(focusMeteringAction.b(), this.f3473a.K(), rational, rect, 2);
        List<MeteringRectangle> A3 = A(focusMeteringAction.d(), this.f3473a.M(), rational, rect, 4);
        if (!A.isEmpty() || !A2.isEmpty() || !A3.isEmpty()) {
            u("Cancelled by another startFocusAndMetering()");
            v("Cancelled by another startFocusAndMetering()");
            s();
            this.f3492t = aVar;
            MeteringRectangle[] meteringRectangleArr = f3472w;
            t((MeteringRectangle[]) A.toArray(meteringRectangleArr), (MeteringRectangle[]) A2.toArray(meteringRectangleArr), (MeteringRectangle[]) A3.toArray(meteringRectangleArr), focusMeteringAction, j10);
            return;
        }
        aVar.f(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints is supported on this camera."));
    }

    /* access modifiers changed from: package-private */
    public void W(@Nullable CallbackToFutureAdapter.a<Void> aVar) {
        if (this.f3476d) {
            j0.a aVar2 = new j0.a();
            aVar2.u(this.f3486n);
            aVar2.v(true);
            b.a aVar3 = new b.a();
            aVar3.h(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
            aVar2.e(aVar3.c());
            aVar2.c(new b(aVar));
            this.f3473a.q0(Collections.singletonList(aVar2.h()));
        } else if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
        }
    }

    /* access modifiers changed from: package-private */
    public void X(@Nullable CallbackToFutureAdapter.a<q> aVar, boolean z10) {
        if (this.f3476d) {
            j0.a aVar2 = new j0.a();
            aVar2.u(this.f3486n);
            aVar2.v(true);
            b.a aVar3 = new b.a();
            aVar3.h(CaptureRequest.CONTROL_AF_TRIGGER, 1);
            if (z10) {
                aVar3.h(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(this.f3473a.O(1)));
            }
            aVar2.e(aVar3.c());
            aVar2.c(new a(aVar));
            this.f3473a.q0(Collections.singletonList(aVar2.h()));
        } else if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
        }
    }

    /* access modifiers changed from: package-private */
    public void k(@NonNull b.a aVar) {
        aVar.h(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(this.f3473a.P(this.f3479g ? 1 : w())));
        MeteringRectangle[] meteringRectangleArr = this.f3489q;
        if (meteringRectangleArr.length != 0) {
            aVar.h(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr);
        }
        MeteringRectangle[] meteringRectangleArr2 = this.f3490r;
        if (meteringRectangleArr2.length != 0) {
            aVar.h(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2);
        }
        MeteringRectangle[] meteringRectangleArr3 = this.f3491s;
        if (meteringRectangleArr3.length != 0) {
            aVar.h(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3);
        }
    }

    /* access modifiers changed from: package-private */
    public void l(boolean z10, boolean z11) {
        if (this.f3476d) {
            j0.a aVar = new j0.a();
            aVar.v(true);
            aVar.u(this.f3486n);
            b.a aVar2 = new b.a();
            if (z10) {
                aVar2.h(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            }
            if (z11) {
                aVar2.h(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
            }
            aVar.e(aVar2.c());
            this.f3473a.q0(Collections.singletonList(aVar.h()));
        }
    }

    /* access modifiers changed from: package-private */
    public e3.a<Void> m() {
        return CallbackToFutureAdapter.a(new q2(this));
    }

    /* access modifiers changed from: package-private */
    /* renamed from: n */
    public void E(@Nullable CallbackToFutureAdapter.a<Void> aVar) {
        v("Cancelled by another cancelFocusAndMetering()");
        u("Cancelled by cancelFocusAndMetering()");
        this.f3493u = aVar;
        s();
        p();
        if (S()) {
            l(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = f3472w;
        this.f3489q = meteringRectangleArr;
        this.f3490r = meteringRectangleArr;
        this.f3491s = meteringRectangleArr;
        this.f3479g = false;
        long t02 = this.f3473a.t0();
        if (this.f3493u != null) {
            w2 w2Var = new w2(this, this.f3473a.P(w()), t02);
            this.f3488p = w2Var;
            this.f3473a.B(w2Var);
        }
    }

    /* access modifiers changed from: package-private */
    public void o() {
        E((CallbackToFutureAdapter.a<Void>) null);
    }

    /* access modifiers changed from: package-private */
    public void q(boolean z10) {
        p();
        CallbackToFutureAdapter.a<i0> aVar = this.f3492t;
        if (aVar != null) {
            aVar.c(i0.a(z10));
            this.f3492t = null;
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public int w() {
        return this.f3486n != 3 ? 4 : 3;
    }
}
