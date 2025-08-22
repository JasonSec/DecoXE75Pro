package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RequiresApi(21)
public final class r1 {

    @RequiresApi(21)
    static final class a extends CameraCaptureSession.StateCallback {

        /* renamed from: a  reason: collision with root package name */
        private final List<CameraCaptureSession.StateCallback> f3375a = new ArrayList();

        a(@NonNull List<CameraCaptureSession.StateCallback> list) {
            for (CameraCaptureSession.StateCallback next : list) {
                if (!(next instanceof b)) {
                    this.f3375a.add(next);
                }
            }
        }

        public void onActive(@NonNull CameraCaptureSession cameraCaptureSession) {
            for (CameraCaptureSession.StateCallback onActive : this.f3375a) {
                onActive.onActive(cameraCaptureSession);
            }
        }

        @RequiresApi(api = 26)
        public void onCaptureQueueEmpty(@NonNull CameraCaptureSession cameraCaptureSession) {
            for (CameraCaptureSession.StateCallback b10 : this.f3375a) {
                a.d.b(b10, cameraCaptureSession);
            }
        }

        public void onClosed(@NonNull CameraCaptureSession cameraCaptureSession) {
            for (CameraCaptureSession.StateCallback onClosed : this.f3375a) {
                onClosed.onClosed(cameraCaptureSession);
            }
        }

        public void onConfigureFailed(@NonNull CameraCaptureSession cameraCaptureSession) {
            for (CameraCaptureSession.StateCallback onConfigureFailed : this.f3375a) {
                onConfigureFailed.onConfigureFailed(cameraCaptureSession);
            }
        }

        public void onConfigured(@NonNull CameraCaptureSession cameraCaptureSession) {
            for (CameraCaptureSession.StateCallback onConfigured : this.f3375a) {
                onConfigured.onConfigured(cameraCaptureSession);
            }
        }

        public void onReady(@NonNull CameraCaptureSession cameraCaptureSession) {
            for (CameraCaptureSession.StateCallback onReady : this.f3375a) {
                onReady.onReady(cameraCaptureSession);
            }
        }

        @RequiresApi(api = 23)
        public void onSurfacePrepared(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull Surface surface) {
            for (CameraCaptureSession.StateCallback a10 : this.f3375a) {
                a.b.a(a10, cameraCaptureSession, surface);
            }
        }
    }

    static final class b extends CameraCaptureSession.StateCallback {
        b() {
        }

        public void onActive(@NonNull CameraCaptureSession cameraCaptureSession) {
        }

        public void onCaptureQueueEmpty(@NonNull CameraCaptureSession cameraCaptureSession) {
        }

        public void onClosed(@NonNull CameraCaptureSession cameraCaptureSession) {
        }

        public void onConfigureFailed(@NonNull CameraCaptureSession cameraCaptureSession) {
        }

        public void onConfigured(@NonNull CameraCaptureSession cameraCaptureSession) {
        }

        public void onReady(@NonNull CameraCaptureSession cameraCaptureSession) {
        }

        public void onSurfacePrepared(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull Surface surface) {
        }
    }

    private r1() {
    }

    @NonNull
    public static CameraCaptureSession.StateCallback a(@NonNull List<CameraCaptureSession.StateCallback> list) {
        return list.isEmpty() ? c() : list.size() == 1 ? list.get(0) : new a(list);
    }

    @NonNull
    public static CameraCaptureSession.StateCallback b(@NonNull CameraCaptureSession.StateCallback... stateCallbackArr) {
        return a(Arrays.asList(stateCallbackArr));
    }

    @NonNull
    public static CameraCaptureSession.StateCallback c() {
        return new b();
    }
}
