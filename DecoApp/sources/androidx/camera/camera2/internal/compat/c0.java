package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.core.impl.utils.r;
import java.util.concurrent.Executor;

@RequiresApi(21)
public final class c0 {
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: b  reason: collision with root package name */
    public static final int f2956b = 0;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: c  reason: collision with root package name */
    public static final int f2957c = 1;

    /* renamed from: a  reason: collision with root package name */
    private final a f2958a;

    interface a {
        @NonNull
        CameraDevice a();

        void b(@NonNull SessionConfigurationCompat sessionConfigurationCompat) throws CameraAccessExceptionCompat;
    }

    @RequiresApi(21)
    static final class b extends CameraDevice.StateCallback {

        /* renamed from: a  reason: collision with root package name */
        final CameraDevice.StateCallback f2959a;

        /* renamed from: b  reason: collision with root package name */
        private final Executor f2960b;

        b(@NonNull Executor executor, @NonNull CameraDevice.StateCallback stateCallback) {
            this.f2960b = executor;
            this.f2959a = stateCallback;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(CameraDevice cameraDevice) {
            this.f2959a.onClosed(cameraDevice);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void f(CameraDevice cameraDevice) {
            this.f2959a.onDisconnected(cameraDevice);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void g(CameraDevice cameraDevice, int i10) {
            this.f2959a.onError(cameraDevice, i10);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void h(CameraDevice cameraDevice) {
            this.f2959a.onOpened(cameraDevice);
        }

        public void onClosed(@NonNull CameraDevice cameraDevice) {
            this.f2960b.execute(new d0(this, cameraDevice));
        }

        public void onDisconnected(@NonNull CameraDevice cameraDevice) {
            this.f2960b.execute(new e0(this, cameraDevice));
        }

        public void onError(@NonNull CameraDevice cameraDevice, int i10) {
            this.f2960b.execute(new g0(this, cameraDevice, i10));
        }

        public void onOpened(@NonNull CameraDevice cameraDevice) {
            this.f2960b.execute(new f0(this, cameraDevice));
        }
    }

    private c0(@NonNull CameraDevice cameraDevice, @NonNull Handler handler) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f2958a = new k0(cameraDevice);
        } else {
            this.f2958a = i0.i(cameraDevice, handler);
        }
    }

    @NonNull
    public static c0 c(@NonNull CameraDevice cameraDevice) {
        return d(cameraDevice, r.a());
    }

    @NonNull
    public static c0 d(@NonNull CameraDevice cameraDevice, @NonNull Handler handler) {
        return new c0(cameraDevice, handler);
    }

    public void a(@NonNull SessionConfigurationCompat sessionConfigurationCompat) throws CameraAccessExceptionCompat {
        this.f2958a.b(sessionConfigurationCompat);
    }

    @NonNull
    public CameraDevice b() {
        return this.f2958a.a();
    }
}
