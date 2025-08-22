package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.c0;
import androidx.camera.camera2.internal.compat.d;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.camera2.internal.compat.params.c;
import androidx.camera.core.y1;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(21)
class l0 implements c0.a {

    /* renamed from: a  reason: collision with root package name */
    final CameraDevice f3006a;

    /* renamed from: b  reason: collision with root package name */
    final Object f3007b;

    static class a {

        /* renamed from: a  reason: collision with root package name */
        final Handler f3008a;

        a(@NonNull Handler handler) {
            this.f3008a = handler;
        }
    }

    l0(@NonNull CameraDevice cameraDevice, @Nullable Object obj) {
        this.f3006a = (CameraDevice) r.l(cameraDevice);
        this.f3007b = obj;
    }

    private static void c(CameraDevice cameraDevice, @NonNull List<c> list) {
        String id2 = cameraDevice.getId();
        for (c d10 : list) {
            String d11 = d10.d();
            if (d11 != null && !d11.isEmpty()) {
                y1.p("CameraDeviceCompat", "Camera " + id2 + ": Camera doesn't support physicalCameraId " + d11 + ". Ignoring.");
            }
        }
    }

    static void d(CameraDevice cameraDevice, SessionConfigurationCompat sessionConfigurationCompat) {
        r.l(cameraDevice);
        r.l(sessionConfigurationCompat);
        r.l(sessionConfigurationCompat.f());
        List<c> c10 = sessionConfigurationCompat.c();
        if (c10 == null) {
            throw new IllegalArgumentException("Invalid output configurations");
        } else if (sessionConfigurationCompat.a() != null) {
            c(cameraDevice, c10);
        } else {
            throw new IllegalArgumentException("Invalid executor");
        }
    }

    static l0 e(@NonNull CameraDevice cameraDevice, @NonNull Handler handler) {
        return new l0(cameraDevice, new a(handler));
    }

    static List<Surface> g(@NonNull List<c> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (c f10 : list) {
            arrayList.add(f10.f());
        }
        return arrayList;
    }

    @NonNull
    public CameraDevice a() {
        return this.f3006a;
    }

    public void b(@NonNull SessionConfigurationCompat sessionConfigurationCompat) throws CameraAccessExceptionCompat {
        d(this.f3006a, sessionConfigurationCompat);
        if (sessionConfigurationCompat.b() != null) {
            throw new IllegalArgumentException("Reprocessing sessions not supported until API 23");
        } else if (sessionConfigurationCompat.e() != 1) {
            d.c cVar = new d.c(sessionConfigurationCompat.a(), sessionConfigurationCompat.f());
            f(this.f3006a, g(sessionConfigurationCompat.c()), cVar, ((a) this.f3007b).f3008a);
        } else {
            throw new IllegalArgumentException("High speed capture sessions not supported until API 23");
        }
    }

    /* access modifiers changed from: package-private */
    public void f(@NonNull CameraDevice cameraDevice, @NonNull List<Surface> list, @NonNull CameraCaptureSession.StateCallback stateCallback, @NonNull Handler handler) throws CameraAccessExceptionCompat {
        try {
            cameraDevice.createCaptureSession(list, stateCallback, handler);
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e10);
        }
    }
}
