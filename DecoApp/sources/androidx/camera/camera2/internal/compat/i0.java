package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.d;
import androidx.camera.camera2.internal.compat.l0;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.camera2.internal.compat.params.a;
import androidx.camera.camera2.internal.compat.params.c;
import androidx.core.util.r;
import java.util.List;

@RequiresApi(24)
class i0 extends h0 {
    i0(@NonNull CameraDevice cameraDevice, @Nullable Object obj) {
        super(cameraDevice, obj);
    }

    static i0 i(@NonNull CameraDevice cameraDevice, @NonNull Handler handler) {
        return new i0(cameraDevice, new l0.a(handler));
    }

    public void b(@NonNull SessionConfigurationCompat sessionConfigurationCompat) throws CameraAccessExceptionCompat {
        l0.d(this.f3006a, sessionConfigurationCompat);
        d.c cVar = new d.c(sessionConfigurationCompat.a(), sessionConfigurationCompat.f());
        List<c> c10 = sessionConfigurationCompat.c();
        Handler handler = ((l0.a) r.l((l0.a) this.f3007b)).f3008a;
        a b10 = sessionConfigurationCompat.b();
        if (b10 != null) {
            try {
                InputConfiguration inputConfiguration = (InputConfiguration) b10.e();
                r.l(inputConfiguration);
                this.f3006a.createReprocessableCaptureSessionByConfigurations(inputConfiguration, SessionConfigurationCompat.i(c10), cVar, handler);
            } catch (CameraAccessException e10) {
                throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e10);
            }
        } else if (sessionConfigurationCompat.e() == 1) {
            this.f3006a.createConstrainedHighSpeedCaptureSession(l0.g(c10), cVar, handler);
        } else {
            this.f3006a.createCaptureSessionByOutputConfigurations(SessionConfigurationCompat.i(c10), cVar, handler);
        }
    }
}
