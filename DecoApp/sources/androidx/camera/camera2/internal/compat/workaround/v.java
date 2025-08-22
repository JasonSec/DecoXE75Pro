package androidx.camera.camera2.internal.compat.workaround;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.camera2.internal.compat.quirk.i;
import androidx.camera.camera2.internal.k3;
import androidx.camera.camera2.internal.u0;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.utils.futures.d;
import androidx.camera.core.impl.utils.futures.f;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(21)
public class v {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f3133a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f3134b = new Object();
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final e3.a<Void> f3135c;

    /* renamed from: d  reason: collision with root package name */
    CallbackToFutureAdapter.a<Void> f3136d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f3137e;

    /* renamed from: f  reason: collision with root package name */
    private final CameraCaptureSession.CaptureCallback f3138f = new a();

    class a extends CameraCaptureSession.CaptureCallback {
        a() {
        }

        public void onCaptureSequenceAborted(@NonNull CameraCaptureSession cameraCaptureSession, int i10) {
            CallbackToFutureAdapter.a<Void> aVar = v.this.f3136d;
            if (aVar != null) {
                aVar.d();
                v.this.f3136d = null;
            }
        }

        public void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
            CallbackToFutureAdapter.a<Void> aVar = v.this.f3136d;
            if (aVar != null) {
                aVar.c(null);
                v.this.f3136d = null;
            }
        }
    }

    @FunctionalInterface
    public interface b {
        @NonNull
        e3.a<Void> a(@NonNull CameraDevice cameraDevice, @NonNull SessionConfigurationCompat sessionConfigurationCompat, @NonNull List<DeferrableSurface> list);
    }

    @FunctionalInterface
    public interface c {
        int a(@NonNull CaptureRequest captureRequest, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;
    }

    public v(@NonNull a2 a2Var) {
        this.f3133a = a2Var.a(i.class);
        this.f3135c = i() ? CallbackToFutureAdapter.a(new t(this)) : f.h(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object d(CallbackToFutureAdapter.a aVar) throws Exception {
        this.f3136d = aVar;
        return "WaitForRepeatingRequestStart[" + this + "]";
    }

    @NonNull
    public e3.a<Void> c() {
        return f.j(this.f3135c);
    }

    public void f() {
        synchronized (this.f3134b) {
            if (i() && !this.f3137e) {
                this.f3135c.cancel(true);
            }
        }
    }

    @NonNull
    public e3.a<Void> g(@NonNull CameraDevice cameraDevice, @NonNull SessionConfigurationCompat sessionConfigurationCompat, @NonNull List<DeferrableSurface> list, @NonNull List<k3> list2, @NonNull b bVar) {
        ArrayList arrayList = new ArrayList();
        for (k3 t10 : list2) {
            arrayList.add(t10.t());
        }
        return d.b(f.n(arrayList)).f(new u(bVar, cameraDevice, sessionConfigurationCompat, list), androidx.camera.core.impl.utils.executor.a.a());
    }

    public int h(@NonNull CaptureRequest captureRequest, @NonNull CameraCaptureSession.CaptureCallback captureCallback, @NonNull c cVar) throws CameraAccessException {
        int a10;
        synchronized (this.f3134b) {
            if (i()) {
                captureCallback = u0.b(this.f3138f, captureCallback);
                this.f3137e = true;
            }
            a10 = cVar.a(captureRequest, captureCallback);
        }
        return a10;
    }

    public boolean i() {
        return this.f3133a;
    }
}
