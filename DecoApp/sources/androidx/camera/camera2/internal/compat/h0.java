package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.d;
import androidx.camera.camera2.internal.compat.l0;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.camera2.internal.compat.params.a;
import androidx.core.util.r;
import java.util.List;

@RequiresApi(23)
class h0 extends l0 {
    h0(@NonNull CameraDevice cameraDevice, @Nullable Object obj) {
        super(cameraDevice, obj);
    }

    static h0 h(@NonNull CameraDevice cameraDevice, @NonNull Handler handler) {
        return new h0(cameraDevice, new l0.a(handler));
    }

    public void b(@NonNull SessionConfigurationCompat sessionConfigurationCompat) throws CameraAccessExceptionCompat {
        l0.d(this.f3006a, sessionConfigurationCompat);
        d.c cVar = new d.c(sessionConfigurationCompat.a(), sessionConfigurationCompat.f());
        List<Surface> g10 = l0.g(sessionConfigurationCompat.c());
        Handler handler = ((l0.a) r.l((l0.a) this.f3007b)).f3008a;
        a b10 = sessionConfigurationCompat.b();
        if (b10 != null) {
            try {
                InputConfiguration inputConfiguration = (InputConfiguration) b10.e();
                r.l(inputConfiguration);
                this.f3006a.createReprocessableCaptureSession(inputConfiguration, g10, cVar, handler);
            } catch (CameraAccessException e10) {
                throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e10);
            }
        } else if (sessionConfigurationCompat.e() == 1) {
            this.f3006a.createConstrainedHighSpeedCaptureSession(g10, cVar, handler);
        } else {
            f(this.f3006a, g10, cVar, handler);
        }
    }
}
