package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.camera2.internal.x;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.core.CameraControl;
import androidx.camera.core.g0;
import androidx.camera.core.impl.utils.futures.f;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import e3.a;
import java.util.concurrent.Executor;

@RequiresApi(21)
public class l2 {

    /* renamed from: g  reason: collision with root package name */
    private static final int f3268g = 0;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final x f3269a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final m2 f3270b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final Executor f3271c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f3272d = false;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private CallbackToFutureAdapter.a<Integer> f3273e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private x.c f3274f;

    l2(@NonNull x xVar, @NonNull b0 b0Var, @NonNull Executor executor) {
        this.f3269a = xVar;
        this.f3270b = new m2(b0Var, 0);
        this.f3271c = executor;
    }

    private void d() {
        CallbackToFutureAdapter.a<Integer> aVar = this.f3273e;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Cancelled by another setExposureCompensationIndex()"));
            this.f3273e = null;
        }
        x.c cVar = this.f3274f;
        if (cVar != null) {
            this.f3269a.k0(cVar);
            this.f3274f = null;
        }
    }

    static g0 e(b0 b0Var) {
        return new m2(b0Var, 0);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean g(int i10, CallbackToFutureAdapter.a aVar, TotalCaptureResult totalCaptureResult) {
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
        Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_EXPOSURE_COMPENSATION);
        if (num != null && num2 != null) {
            int intValue = num.intValue();
            if (!((intValue == 2 || intValue == 3 || intValue == 4) && num2.intValue() == i10)) {
                return false;
            }
        } else if (num2 == null || num2.intValue() != i10) {
            return false;
        }
        aVar.c(Integer.valueOf(i10));
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(CallbackToFutureAdapter.a aVar, int i10) {
        boolean z10 = false;
        if (!this.f3272d) {
            this.f3270b.e(0);
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            return;
        }
        d();
        r.o(this.f3273e == null, "mRunningCompleter should be null when starting set a new exposure compensation value");
        if (this.f3274f == null) {
            z10 = true;
        }
        r.o(z10, "mRunningCaptureResultListener should be null when starting set a new exposure compensation value");
        k2 k2Var = new k2(i10, aVar);
        this.f3274f = k2Var;
        this.f3273e = aVar;
        this.f3269a.B(k2Var);
        this.f3269a.t0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object i(int i10, CallbackToFutureAdapter.a aVar) throws Exception {
        this.f3271c.execute(new i2(this, aVar, i10));
        return "setExposureCompensationIndex[" + i10 + "]";
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public g0 f() {
        return this.f3270b;
    }

    /* access modifiers changed from: package-private */
    public void j(boolean z10) {
        if (z10 != this.f3272d) {
            this.f3272d = z10;
            if (!z10) {
                this.f3270b.e(0);
                d();
            }
        }
    }

    /* access modifiers changed from: package-private */
    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    public void k(@NonNull b.a aVar) {
        aVar.h(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.f3270b.a()));
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public a<Integer> l(int i10) {
        if (!this.f3270b.c()) {
            return f.f(new IllegalArgumentException("ExposureCompensation is not supported"));
        }
        Range<Integer> d10 = this.f3270b.d();
        if (!d10.contains(Integer.valueOf(i10))) {
            return f.f(new IllegalArgumentException("Requested ExposureCompensation " + i10 + " is not within valid range [" + d10.getUpper() + ".." + d10.getLower() + "]"));
        }
        this.f3270b.e(i10);
        return f.j(CallbackToFutureAdapter.a(new j2(this, i10)));
    }
}
