package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.camera2.internal.compat.workaround.g;
import androidx.camera.camera2.internal.compat.workaround.h;
import androidx.camera.camera2.internal.compat.workaround.v;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.utils.futures.f;
import androidx.camera.core.y1;
import e3.a;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

@RequiresApi(21)
class v3 extends q3 {

    /* renamed from: v  reason: collision with root package name */
    private static final String f3420v = "SyncCaptureSessionImpl";

    /* renamed from: p  reason: collision with root package name */
    private final Object f3421p = new Object();
    @GuardedBy("mObjectLock")
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private List<DeferrableSurface> f3422q;
    @GuardedBy("mObjectLock")
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    a<Void> f3423r;

    /* renamed from: s  reason: collision with root package name */
    private final h f3424s;

    /* renamed from: t  reason: collision with root package name */
    private final v f3425t;

    /* renamed from: u  reason: collision with root package name */
    private final g f3426u;

    v3(@NonNull a2 a2Var, @NonNull a2 a2Var2, @NonNull f2 f2Var, @NonNull Executor executor, @NonNull ScheduledExecutorService scheduledExecutorService, @NonNull Handler handler) {
        super(f2Var, executor, scheduledExecutorService, handler);
        this.f3424s = new h(a2Var, a2Var2);
        this.f3425t = new v(a2Var);
        this.f3426u = new g(a2Var2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V() {
        U("Session call super.close()");
        super.close();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(k3 k3Var) {
        super.y(k3Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ a X(CameraDevice cameraDevice, SessionConfigurationCompat sessionConfigurationCompat, List list) {
        return super.m(cameraDevice, sessionConfigurationCompat, list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ int Y(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return super.l(captureRequest, captureCallback);
    }

    /* access modifiers changed from: package-private */
    public void U(String str) {
        y1.a(f3420v, "[" + this + "] " + str);
    }

    public void close() {
        U("Session call close()");
        this.f3425t.f();
        this.f3425t.c().addListener(new r3(this), a());
    }

    public int l(@NonNull CaptureRequest captureRequest, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f3425t.h(captureRequest, captureCallback, new u3(this));
    }

    @NonNull
    public a<Void> m(@NonNull CameraDevice cameraDevice, @NonNull SessionConfigurationCompat sessionConfigurationCompat, @NonNull List<DeferrableSurface> list) {
        a<Void> j10;
        synchronized (this.f3421p) {
            a<Void> g10 = this.f3425t.g(cameraDevice, sessionConfigurationCompat, list, this.f3354b.e(), new s3(this));
            this.f3423r = g10;
            j10 = f.j(g10);
        }
        return j10;
    }

    @NonNull
    public a<List<Surface>> o(@NonNull List<DeferrableSurface> list, long j10) {
        a<List<Surface>> o10;
        synchronized (this.f3421p) {
            this.f3422q = list;
            o10 = super.o(list, j10);
        }
        return o10;
    }

    public boolean stop() {
        boolean stop;
        synchronized (this.f3421p) {
            if (J()) {
                this.f3424s.a(this.f3422q);
            } else {
                a<Void> aVar = this.f3423r;
                if (aVar != null) {
                    aVar.cancel(true);
                }
            }
            stop = super.stop();
        }
        return stop;
    }

    @NonNull
    public a<Void> t() {
        return this.f3425t.c();
    }

    public void w(@NonNull k3 k3Var) {
        synchronized (this.f3421p) {
            this.f3424s.a(this.f3422q);
        }
        U("onClosed()");
        super.w(k3Var);
    }

    public void y(@NonNull k3 k3Var) {
        U("Session onConfigured()");
        this.f3426u.c(k3Var, this.f3354b.f(), this.f3354b.d(), new t3(this));
    }
}
