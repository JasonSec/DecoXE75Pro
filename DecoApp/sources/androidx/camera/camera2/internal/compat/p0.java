package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import androidx.annotation.RestrictTo;
import androidx.camera.camera2.internal.compat.a;
import androidx.camera.core.impl.utils.r;
import java.util.Map;
import java.util.concurrent.Executor;

@RequiresApi(21)
public final class p0 {

    /* renamed from: a  reason: collision with root package name */
    private final b f3022a;
    @GuardedBy("mCameraCharacteristicsMap")

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, b0> f3023b = new ArrayMap(4);

    @RequiresApi(21)
    static final class a extends CameraManager.AvailabilityCallback {

        /* renamed from: a  reason: collision with root package name */
        private final Executor f3024a;

        /* renamed from: b  reason: collision with root package name */
        final CameraManager.AvailabilityCallback f3025b;

        /* renamed from: c  reason: collision with root package name */
        private final Object f3026c = new Object();
        @GuardedBy("mLock")

        /* renamed from: d  reason: collision with root package name */
        private boolean f3027d = false;

        a(@NonNull Executor executor, @NonNull CameraManager.AvailabilityCallback availabilityCallback) {
            this.f3024a = executor;
            this.f3025b = availabilityCallback;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d() {
            a.e.a(this.f3025b);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(String str) {
            this.f3025b.onCameraAvailable(str);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void f(String str) {
            this.f3025b.onCameraUnavailable(str);
        }

        /* access modifiers changed from: package-private */
        public void g() {
            synchronized (this.f3026c) {
                this.f3027d = true;
            }
        }

        @RequiresApi(29)
        public void onCameraAccessPrioritiesChanged() {
            synchronized (this.f3026c) {
                if (!this.f3027d) {
                    this.f3024a.execute(new m0(this));
                }
            }
        }

        public void onCameraAvailable(@NonNull String str) {
            synchronized (this.f3026c) {
                if (!this.f3027d) {
                    this.f3024a.execute(new o0(this, str));
                }
            }
        }

        public void onCameraUnavailable(@NonNull String str) {
            synchronized (this.f3026c) {
                if (!this.f3027d) {
                    this.f3024a.execute(new n0(this, str));
                }
            }
        }
    }

    public interface b {
        @NonNull
        static b g(@NonNull Context context, @NonNull Handler handler) {
            int i10 = Build.VERSION.SDK_INT;
            return i10 >= 29 ? new t0(context) : i10 >= 28 ? s0.i(context) : u0.h(context, handler);
        }

        @NonNull
        CameraManager a();

        void b(@NonNull Executor executor, @NonNull CameraManager.AvailabilityCallback availabilityCallback);

        @NonNull
        CameraCharacteristics c(@NonNull String str) throws CameraAccessExceptionCompat;

        @RequiresPermission("android.permission.CAMERA")
        void d(@NonNull String str, @NonNull Executor executor, @NonNull CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat;

        @NonNull
        String[] e() throws CameraAccessExceptionCompat;

        void f(@NonNull CameraManager.AvailabilityCallback availabilityCallback);
    }

    private p0(b bVar) {
        this.f3022a = bVar;
    }

    @NonNull
    public static p0 a(@NonNull Context context) {
        return b(context, r.a());
    }

    @NonNull
    public static p0 b(@NonNull Context context, @NonNull Handler handler) {
        return new p0(b.g(context, handler));
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.TESTS})
    public static p0 c(@NonNull b bVar) {
        return new p0(bVar);
    }

    @NonNull
    public b0 d(@NonNull String str) throws CameraAccessExceptionCompat {
        b0 b0Var;
        synchronized (this.f3023b) {
            b0Var = this.f3023b.get(str);
            if (b0Var == null) {
                try {
                    b0Var = b0.e(this.f3022a.c(str));
                    this.f3023b.put(str, b0Var);
                } catch (AssertionError e10) {
                    throw new CameraAccessExceptionCompat(CameraAccessExceptionCompat.CAMERA_CHARACTERISTICS_CREATION_ERROR, e10.getMessage(), e10);
                }
            }
        }
        return b0Var;
    }

    @NonNull
    public String[] e() throws CameraAccessExceptionCompat {
        return this.f3022a.e();
    }

    @RequiresPermission("android.permission.CAMERA")
    public void f(@NonNull String str, @NonNull Executor executor, @NonNull CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat {
        this.f3022a.d(str, executor, stateCallback);
    }

    public void g(@NonNull Executor executor, @NonNull CameraManager.AvailabilityCallback availabilityCallback) {
        this.f3022a.b(executor, availabilityCallback);
    }

    public void h(@NonNull CameraManager.AvailabilityCallback availabilityCallback) {
        this.f3022a.f(availabilityCallback);
    }

    @NonNull
    public CameraManager i() {
        return this.f3022a.a();
    }
}
