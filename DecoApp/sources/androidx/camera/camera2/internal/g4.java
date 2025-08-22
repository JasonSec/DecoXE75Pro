package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Looper;
import android.util.Range;
import androidx.annotation.FloatRange;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.camera2.internal.x;
import androidx.camera.core.CameraControl;
import androidx.camera.core.internal.f;
import androidx.camera.core.x3;
import androidx.camera.core.y1;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import java.util.concurrent.Executor;

@RequiresApi(21)
final class g4 {

    /* renamed from: h  reason: collision with root package name */
    private static final String f3199h = "ZoomControl";

    /* renamed from: i  reason: collision with root package name */
    public static final float f3200i = 1.0f;

    /* renamed from: a  reason: collision with root package name */
    private final x f3201a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f3202b;
    @GuardedBy("mCurrentZoomState")

    /* renamed from: c  reason: collision with root package name */
    private final h4 f3203c;

    /* renamed from: d  reason: collision with root package name */
    private final f0<x3> f3204d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    final b f3205e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f3206f = false;

    /* renamed from: g  reason: collision with root package name */
    private x.c f3207g = new a();

    class a implements x.c {
        a() {
        }

        public boolean a(@NonNull TotalCaptureResult totalCaptureResult) {
            g4.this.f3205e.a(totalCaptureResult);
            return false;
        }
    }

    interface b {
        void a(@NonNull TotalCaptureResult totalCaptureResult);

        void b(@NonNull b.a aVar);

        void c(float f10, @NonNull CallbackToFutureAdapter.a<Void> aVar);

        float d();

        void e();

        float f();

        @NonNull
        Rect g();
    }

    g4(@NonNull x xVar, @NonNull b0 b0Var, @NonNull Executor executor) {
        this.f3201a = xVar;
        this.f3202b = executor;
        b f10 = f(b0Var);
        this.f3205e = f10;
        h4 h4Var = new h4(f10.f(), f10.d());
        this.f3203c = h4Var;
        h4Var.h(1.0f);
        this.f3204d = new f0<>(f.f(h4Var));
        xVar.B(this.f3207g);
    }

    private static b f(@NonNull b0 b0Var) {
        return k(b0Var) ? new c(b0Var) : new g2(b0Var);
    }

    static x3 h(b0 b0Var) {
        b f10 = f(b0Var);
        h4 h4Var = new h4(f10.f(), f10.d());
        h4Var.h(1.0f);
        return f.f(h4Var);
    }

    @RequiresApi(30)
    private static Range<Float> i(b0 b0Var) {
        try {
            return (Range) b0Var.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        } catch (AssertionError e10) {
            y1.q(f3199h, "AssertionError, fail to get camera characteristic.", e10);
            return null;
        }
    }

    @VisibleForTesting
    static boolean k(b0 b0Var) {
        return Build.VERSION.SDK_INT >= 30 && i(b0Var) != null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object m(x3 x3Var, CallbackToFutureAdapter.a aVar) throws Exception {
        this.f3202b.execute(new d4(this, aVar, x3Var));
        return "setLinearZoom";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object o(x3 x3Var, CallbackToFutureAdapter.a aVar) throws Exception {
        this.f3202b.execute(new e4(this, aVar, x3Var));
        return "setZoomRatio";
    }

    /* access modifiers changed from: private */
    /* renamed from: s */
    public void n(@NonNull CallbackToFutureAdapter.a<Void> aVar, @NonNull x3 x3Var) {
        x3 f10;
        if (!this.f3206f) {
            synchronized (this.f3203c) {
                this.f3203c.h(1.0f);
                f10 = f.f(this.f3203c);
            }
            t(f10);
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            return;
        }
        t(x3Var);
        this.f3205e.c(x3Var.d(), aVar);
        this.f3201a.t0();
    }

    private void t(x3 x3Var) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.f3204d.q(x3Var);
        } else {
            this.f3204d.n(x3Var);
        }
    }

    /* access modifiers changed from: package-private */
    public void e(@NonNull b.a aVar) {
        this.f3205e.b(aVar);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Rect g() {
        return this.f3205e.g();
    }

    /* access modifiers changed from: package-private */
    public LiveData<x3> j() {
        return this.f3204d;
    }

    /* access modifiers changed from: package-private */
    public void p(boolean z10) {
        x3 f10;
        if (this.f3206f != z10) {
            this.f3206f = z10;
            if (!z10) {
                synchronized (this.f3203c) {
                    this.f3203c.h(1.0f);
                    f10 = f.f(this.f3203c);
                }
                t(f10);
                this.f3205e.e();
                this.f3201a.t0();
            }
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public e3.a<Void> q(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        x3 f11;
        synchronized (this.f3203c) {
            try {
                this.f3203c.g(f10);
                f11 = f.f(this.f3203c);
            } catch (IllegalArgumentException e10) {
                return androidx.camera.core.impl.utils.futures.f.f(e10);
            }
        }
        t(f11);
        return CallbackToFutureAdapter.a(new f4(this, f11));
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public e3.a<Void> r(float f10) {
        x3 f11;
        synchronized (this.f3203c) {
            try {
                this.f3203c.h(f10);
                f11 = f.f(this.f3203c);
            } catch (IllegalArgumentException e10) {
                return androidx.camera.core.impl.utils.futures.f.f(e10);
            }
        }
        t(f11);
        return CallbackToFutureAdapter.a(new c4(this, f11));
    }
}
