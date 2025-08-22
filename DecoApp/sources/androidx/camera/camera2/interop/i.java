package androidx.camera.camera2.interop;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.internal.x;
import androidx.camera.camera2.interop.m;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.utils.futures.f;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import e3.a;
import java.util.concurrent.Executor;

@RequiresApi(21)
@ExperimentalCamera2Interop
public final class i {
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: i  reason: collision with root package name */
    public static final String f3573i = "Camera2CameraControl";

    /* renamed from: a  reason: collision with root package name */
    private boolean f3574a = false;

    /* renamed from: b  reason: collision with root package name */
    private boolean f3575b = false;

    /* renamed from: c  reason: collision with root package name */
    private final x f3576c;

    /* renamed from: d  reason: collision with root package name */
    final Executor f3577d;

    /* renamed from: e  reason: collision with root package name */
    final Object f3578e = new Object();
    @GuardedBy("mLock")

    /* renamed from: f  reason: collision with root package name */
    private b.a f3579f = new b.a();

    /* renamed from: g  reason: collision with root package name */
    CallbackToFutureAdapter.a<Void> f3580g;

    /* renamed from: h  reason: collision with root package name */
    private final x.c f3581h = new e(this);

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public i(@NonNull x xVar, @NonNull Executor executor) {
        this.f3576c = xVar;
        this.f3577d = executor;
    }

    /* access modifiers changed from: private */
    /* renamed from: B */
    public void w(CallbackToFutureAdapter.a<Void> aVar) {
        this.f3575b = true;
        CallbackToFutureAdapter.a<Void> aVar2 = this.f3580g;
        if (aVar2 == null) {
            aVar2 = null;
        }
        this.f3580g = aVar;
        if (this.f3574a) {
            C();
        }
        if (aVar2 != null) {
            aVar2.f(new CameraControl.OperationCanceledException("Camera2CameraControl was updated with new options."));
        }
    }

    private void C() {
        this.f3576c.r0();
        this.f3575b = false;
    }

    private void j(@NonNull m mVar) {
        synchronized (this.f3578e) {
            for (Config.a next : mVar.g()) {
                this.f3579f.e().t(next, mVar.c(next));
            }
        }
    }

    private void l() {
        synchronized (this.f3578e) {
            this.f3579f = new b.a();
        }
    }

    @NonNull
    public static i m(@NonNull CameraControl cameraControl) {
        r.b(cameraControl instanceof x, "CameraControl doesn't contain Camera2 implementation.");
        return ((x) cameraControl).F();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object r(CallbackToFutureAdapter.a aVar) throws Exception {
        this.f3577d.execute(new a(this, aVar));
        return "addCaptureRequestOptions";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object t(CallbackToFutureAdapter.a aVar) throws Exception {
        this.f3577d.execute(new g(this, aVar));
        return "clearCaptureRequestOptions";
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ boolean u(android.hardware.camera2.TotalCaptureResult r3) {
        /*
            r2 = this;
            androidx.concurrent.futures.CallbackToFutureAdapter$a<java.lang.Void> r0 = r2.f3580g
            r1 = 0
            if (r0 == 0) goto L_0x0032
            android.hardware.camera2.CaptureRequest r3 = r3.getRequest()
            java.lang.Object r3 = r3.getTag()
            boolean r0 = r3 instanceof androidx.camera.core.impl.j2
            if (r0 == 0) goto L_0x0032
            androidx.camera.core.impl.j2 r3 = (androidx.camera.core.impl.j2) r3
            java.lang.String r0 = "Camera2CameraControl"
            java.lang.Object r3 = r3.d(r0)
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto L_0x0032
            androidx.concurrent.futures.CallbackToFutureAdapter$a<java.lang.Void> r0 = r2.f3580g
            int r0 = r0.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L_0x0032
            androidx.concurrent.futures.CallbackToFutureAdapter$a<java.lang.Void> r3 = r2.f3580g
            r2.f3580g = r1
            goto L_0x0033
        L_0x0032:
            r3 = r1
        L_0x0033:
            if (r3 == 0) goto L_0x0038
            r3.c(r1)
        L_0x0038:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.interop.i.u(android.hardware.camera2.TotalCaptureResult):boolean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object x(CallbackToFutureAdapter.a aVar) throws Exception {
        this.f3577d.execute(new h(this, aVar));
        return "setCaptureRequestOptions";
    }

    /* access modifiers changed from: private */
    /* renamed from: z */
    public void v(boolean z10) {
        if (this.f3574a != z10) {
            this.f3574a = z10;
            if (!z10) {
                CallbackToFutureAdapter.a<Void> aVar = this.f3580g;
                if (aVar != null) {
                    aVar.f(new CameraControl.OperationCanceledException("The camera control has became inactive."));
                    this.f3580g = null;
                }
            } else if (this.f3575b) {
                C();
            }
        }
    }

    @NonNull
    public a<Void> A(@NonNull m mVar) {
        l();
        j(mVar);
        return f.j(CallbackToFutureAdapter.a(new f(this)));
    }

    @NonNull
    public a<Void> i(@NonNull m mVar) {
        j(mVar);
        return f.j(CallbackToFutureAdapter.a(new d(this)));
    }

    @NonNull
    public a<Void> k() {
        l();
        return f.j(CallbackToFutureAdapter.a(new c(this)));
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public b n() {
        b d10;
        synchronized (this.f3578e) {
            if (this.f3580g != null) {
                this.f3579f.e().t(b.M, Integer.valueOf(this.f3580g.hashCode()));
            }
            d10 = this.f3579f.c();
        }
        return d10;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public x.c o() {
        return this.f3581h;
    }

    @NonNull
    public m p() {
        m g10;
        synchronized (this.f3578e) {
            g10 = m.a.i(this.f3579f.c()).c();
        }
        return g10;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void y(boolean z10) {
        this.f3577d.execute(new b(this, z10));
    }
}
