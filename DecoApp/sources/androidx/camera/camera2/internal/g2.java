package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.annotation.NonNull;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.camera2.internal.g4;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;

@RequiresApi(21)
final class g2 implements g4.b {

    /* renamed from: e  reason: collision with root package name */
    public static final float f3192e = 1.0f;

    /* renamed from: a  reason: collision with root package name */
    private final b0 f3193a;

    /* renamed from: b  reason: collision with root package name */
    private Rect f3194b = null;

    /* renamed from: c  reason: collision with root package name */
    private CallbackToFutureAdapter.a<Void> f3195c;

    /* renamed from: d  reason: collision with root package name */
    private Rect f3196d = null;

    g2(@NonNull b0 b0Var) {
        this.f3193a = b0Var;
    }

    @NonNull
    private static Rect h(@NonNull Rect rect, float f10) {
        float width = ((float) rect.width()) / f10;
        float height = ((float) rect.height()) / f10;
        float width2 = (((float) rect.width()) - width) / 2.0f;
        float height2 = (((float) rect.height()) - height) / 2.0f;
        return new Rect((int) width2, (int) height2, (int) (width2 + width), (int) (height2 + height));
    }

    private Rect i() {
        return (Rect) r.l((Rect) this.f3193a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    public void a(@NonNull TotalCaptureResult totalCaptureResult) {
        if (this.f3195c != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = this.f3196d;
            if (rect2 != null && rect2.equals(rect)) {
                this.f3195c.c(null);
                this.f3195c = null;
                this.f3196d = null;
            }
        }
    }

    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    public void b(@NonNull b.a aVar) {
        Rect rect = this.f3194b;
        if (rect != null) {
            aVar.h(CaptureRequest.SCALER_CROP_REGION, rect);
        }
    }

    public void c(float f10, @NonNull CallbackToFutureAdapter.a<Void> aVar) {
        this.f3194b = h(i(), f10);
        CallbackToFutureAdapter.a<Void> aVar2 = this.f3195c;
        if (aVar2 != null) {
            aVar2.f(new CameraControl.OperationCanceledException("There is a new zoomRatio being set"));
        }
        this.f3196d = this.f3194b;
        this.f3195c = aVar;
    }

    public float d() {
        return 1.0f;
    }

    public void e() {
        this.f3196d = null;
        this.f3194b = null;
        CallbackToFutureAdapter.a<Void> aVar = this.f3195c;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            this.f3195c = null;
        }
    }

    public float f() {
        Float f10 = (Float) this.f3193a.a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f10 == null) {
            return 1.0f;
        }
        return f10.floatValue() < d() ? d() : f10.floatValue();
    }

    @NonNull
    public Rect g() {
        Rect rect = this.f3194b;
        return rect != null ? rect : i();
    }
}
