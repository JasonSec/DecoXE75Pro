package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RequiresApi(21)
public final class t1 {

    private static final class a extends CameraDevice.StateCallback {

        /* renamed from: a  reason: collision with root package name */
        private final List<CameraDevice.StateCallback> f3401a = new ArrayList();

        a(@NonNull List<CameraDevice.StateCallback> list) {
            for (CameraDevice.StateCallback next : list) {
                if (!(next instanceof b)) {
                    this.f3401a.add(next);
                }
            }
        }

        public void onClosed(@NonNull CameraDevice cameraDevice) {
            for (CameraDevice.StateCallback onClosed : this.f3401a) {
                onClosed.onClosed(cameraDevice);
            }
        }

        public void onDisconnected(@NonNull CameraDevice cameraDevice) {
            for (CameraDevice.StateCallback onDisconnected : this.f3401a) {
                onDisconnected.onDisconnected(cameraDevice);
            }
        }

        public void onError(@NonNull CameraDevice cameraDevice, int i10) {
            for (CameraDevice.StateCallback onError : this.f3401a) {
                onError.onError(cameraDevice, i10);
            }
        }

        public void onOpened(@NonNull CameraDevice cameraDevice) {
            for (CameraDevice.StateCallback onOpened : this.f3401a) {
                onOpened.onOpened(cameraDevice);
            }
        }
    }

    static final class b extends CameraDevice.StateCallback {
        b() {
        }

        public void onClosed(@NonNull CameraDevice cameraDevice) {
        }

        public void onDisconnected(@NonNull CameraDevice cameraDevice) {
        }

        public void onError(@NonNull CameraDevice cameraDevice, int i10) {
        }

        public void onOpened(@NonNull CameraDevice cameraDevice) {
        }
    }

    private t1() {
    }

    @NonNull
    public static CameraDevice.StateCallback a(@NonNull List<CameraDevice.StateCallback> list) {
        return list.isEmpty() ? c() : list.size() == 1 ? list.get(0) : new a(list);
    }

    @NonNull
    public static CameraDevice.StateCallback b(@NonNull CameraDevice.StateCallback... stateCallbackArr) {
        return a(Arrays.asList(stateCallbackArr));
    }

    @NonNull
    public static CameraDevice.StateCallback c() {
        return new b();
    }
}
