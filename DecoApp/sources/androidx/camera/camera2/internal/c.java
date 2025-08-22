package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.camera2.internal.g4;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;

@RequiresApi(30)
final class c implements g4.b {

    /* renamed from: f  reason: collision with root package name */
    public static final float f2940f = 1.0f;

    /* renamed from: a  reason: collision with root package name */
    private final b0 f2941a;

    /* renamed from: b  reason: collision with root package name */
    private final Range<Float> f2942b;

    /* renamed from: c  reason: collision with root package name */
    private float f2943c = 1.0f;

    /* renamed from: d  reason: collision with root package name */
    private CallbackToFutureAdapter.a<Void> f2944d;

    /* renamed from: e  reason: collision with root package name */
    private float f2945e = 1.0f;

    c(@NonNull b0 b0Var) {
        this.f2941a = b0Var;
        this.f2942b = (Range) b0Var.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
    }

    public void a(@NonNull TotalCaptureResult totalCaptureResult) {
        if (this.f2944d != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Float f10 = request == null ? null : (Float) request.get(CaptureRequest.CONTROL_ZOOM_RATIO);
            if (f10 != null) {
                if (this.f2945e == f10.floatValue()) {
                    this.f2944d.c(null);
                    this.f2944d = null;
                }
            }
        }
    }

    public void b(@NonNull b.a aVar) {
        aVar.h(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(this.f2943c));
    }

    public void c(float f10, @NonNull CallbackToFutureAdapter.a<Void> aVar) {
        this.f2943c = f10;
        CallbackToFutureAdapter.a<Void> aVar2 = this.f2944d;
        if (aVar2 != null) {
            aVar2.f(new CameraControl.OperationCanceledException("There is a new zoomRatio being set"));
        }
        this.f2945e = this.f2943c;
        this.f2944d = aVar;
    }

    public float d() {
        return this.f2942b.getLower().floatValue();
    }

    public void e() {
        this.f2943c = 1.0f;
        CallbackToFutureAdapter.a<Void> aVar = this.f2944d;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            this.f2944d = null;
        }
    }

    public float f() {
        return this.f2942b.getUpper().floatValue();
    }

    @NonNull
    public Rect g() {
        return (Rect) r.l((Rect) this.f2941a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }
}
