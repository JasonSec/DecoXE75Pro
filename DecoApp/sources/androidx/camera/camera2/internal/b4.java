package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.camera2.internal.compat.workaround.f;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.utils.t;
import androidx.camera.core.y1;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import e3.a;
import java.util.concurrent.Executor;

@RequiresApi(21)
final class b4 {

    /* renamed from: h  reason: collision with root package name */
    private static final String f2931h = "TorchControl";

    /* renamed from: i  reason: collision with root package name */
    static final int f2932i = 0;

    /* renamed from: a  reason: collision with root package name */
    private final x f2933a;

    /* renamed from: b  reason: collision with root package name */
    private final f0<Integer> f2934b = new f0<>(0);

    /* renamed from: c  reason: collision with root package name */
    private final boolean f2935c;

    /* renamed from: d  reason: collision with root package name */
    private final Executor f2936d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f2937e;

    /* renamed from: f  reason: collision with root package name */
    CallbackToFutureAdapter.a<Void> f2938f;

    /* renamed from: g  reason: collision with root package name */
    boolean f2939g;

    b4(@NonNull x xVar, @NonNull b0 b0Var, @NonNull Executor executor) {
        this.f2933a = xVar;
        this.f2936d = executor;
        this.f2935c = f.c(b0Var);
        xVar.B(new a4(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object h(boolean z10, CallbackToFutureAdapter.a aVar) throws Exception {
        this.f2936d.execute(new y3(this, aVar, z10));
        return "enableTorch: " + z10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean i(TotalCaptureResult totalCaptureResult) {
        if (this.f2938f != null) {
            Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
            if ((num != null && num.intValue() == 2) == this.f2939g) {
                this.f2938f.c(null);
                this.f2938f = null;
            }
        }
        return false;
    }

    private <T> void k(@NonNull f0<T> f0Var, T t10) {
        if (t.d()) {
            f0Var.q(t10);
        } else {
            f0Var.n(t10);
        }
    }

    /* access modifiers changed from: package-private */
    public a<Void> d(boolean z10) {
        if (!this.f2935c) {
            y1.a(f2931h, "Unable to enableTorch due to there is no flash unit.");
            return androidx.camera.core.impl.utils.futures.f.f(new IllegalStateException("No flash unit"));
        }
        k(this.f2934b, Integer.valueOf(z10 ? 1 : 0));
        return CallbackToFutureAdapter.a(new z3(this, z10));
    }

    /* access modifiers changed from: package-private */
    /* renamed from: e */
    public void g(@Nullable CallbackToFutureAdapter.a<Void> aVar, boolean z10) {
        if (!this.f2935c) {
            if (aVar != null) {
                aVar.f(new IllegalStateException("No flash unit"));
            }
        } else if (!this.f2937e) {
            k(this.f2934b, 0);
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            }
        } else {
            this.f2939g = z10;
            this.f2933a.E(z10);
            k(this.f2934b, Integer.valueOf(z10 ? 1 : 0));
            CallbackToFutureAdapter.a<Void> aVar2 = this.f2938f;
            if (aVar2 != null) {
                aVar2.f(new CameraControl.OperationCanceledException("There is a new enableTorch being set"));
            }
            this.f2938f = aVar;
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LiveData<Integer> f() {
        return this.f2934b;
    }

    /* access modifiers changed from: package-private */
    public void j(boolean z10) {
        if (this.f2937e != z10) {
            this.f2937e = z10;
            if (!z10) {
                if (this.f2939g) {
                    this.f2939g = false;
                    this.f2933a.E(false);
                    k(this.f2934b, 0);
                }
                CallbackToFutureAdapter.a<Void> aVar = this.f2938f;
                if (aVar != null) {
                    aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
                    this.f2938f = null;
                }
            }
        }
    }
}
