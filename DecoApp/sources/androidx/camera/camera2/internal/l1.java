package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.camera2.interop.m;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.q;
import androidx.camera.core.y1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RequiresApi(21)
class l1 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f3267a = "Camera2CaptureRequestBuilder";

    @RequiresApi(23)
    static class a {
        private a() {
        }

        @DoNotInline
        static CaptureRequest.Builder a(@NonNull CameraDevice cameraDevice, @NonNull TotalCaptureResult totalCaptureResult) throws CameraAccessException {
            return cameraDevice.createReprocessCaptureRequest(totalCaptureResult);
        }
    }

    private l1() {
    }

    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    private static void a(CaptureRequest.Builder builder, Config config) {
        m g10 = m.a.i(config).c();
        for (Config.a next : g10.g()) {
            CaptureRequest.Key key = (CaptureRequest.Key) next.d();
            try {
                builder.set(key, g10.c(next));
            } catch (IllegalArgumentException unused) {
                y1.c(f3267a, "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    @Nullable
    public static CaptureRequest b(@NonNull j0 j0Var, @Nullable CameraDevice cameraDevice, @NonNull Map<DeferrableSurface, Surface> map) throws CameraAccessException {
        CaptureRequest.Builder builder;
        if (cameraDevice == null) {
            return null;
        }
        List<Surface> d10 = d(j0Var.e(), map);
        if (d10.isEmpty()) {
            return null;
        }
        q c10 = j0Var.c();
        if (j0Var.g() != 5 || c10 == null || !(c10.e() instanceof TotalCaptureResult)) {
            y1.a(f3267a, "createCaptureRequest");
            builder = cameraDevice.createCaptureRequest(j0Var.g());
        } else {
            y1.a(f3267a, "createReprocessCaptureRequest");
            builder = a.a(cameraDevice, (TotalCaptureResult) c10.e());
        }
        a(builder, j0Var.d());
        Config d11 = j0Var.d();
        Config.a<Integer> aVar = j0.f4264i;
        if (d11.d(aVar)) {
            builder.set(CaptureRequest.JPEG_ORIENTATION, (Integer) j0Var.d().c(aVar));
        }
        Config d12 = j0Var.d();
        Config.a<Integer> aVar2 = j0.f4265j;
        if (d12.d(aVar2)) {
            builder.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) j0Var.d().c(aVar2)).byteValue()));
        }
        for (Surface addTarget : d10) {
            builder.addTarget(addTarget);
        }
        builder.setTag(j0Var.f());
        return builder.build();
    }

    @Nullable
    public static CaptureRequest c(@NonNull j0 j0Var, @Nullable CameraDevice cameraDevice) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        CaptureRequest.Builder createCaptureRequest = cameraDevice.createCaptureRequest(j0Var.g());
        a(createCaptureRequest, j0Var.d());
        return createCaptureRequest.build();
    }

    @NonNull
    private static List<Surface> d(List<DeferrableSurface> list, Map<DeferrableSurface, Surface> map) {
        ArrayList arrayList = new ArrayList();
        for (DeferrableSurface deferrableSurface : list) {
            Surface surface = map.get(deferrableSurface);
            if (surface != null) {
                arrayList.add(surface);
            } else {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
        }
        return arrayList;
    }
}
