package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import androidx.camera.camera2.internal.compat.c0;
import androidx.camera.camera2.internal.compat.p0;
import androidx.core.util.r;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

@RequiresApi(21)
class u0 implements p0.b {

    /* renamed from: a  reason: collision with root package name */
    final CameraManager f3097a;

    /* renamed from: b  reason: collision with root package name */
    final Object f3098b;

    static final class a {
        @GuardedBy("mWrapperMap")

        /* renamed from: a  reason: collision with root package name */
        final Map<CameraManager.AvailabilityCallback, p0.a> f3099a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        final Handler f3100b;

        a(@NonNull Handler handler) {
            this.f3100b = handler;
        }
    }

    u0(@NonNull Context context, @Nullable Object obj) {
        this.f3097a = (CameraManager) context.getSystemService(ModuleType.MODULE_TYPE.CAMERA);
        this.f3098b = obj;
    }

    static u0 h(@NonNull Context context, @NonNull Handler handler) {
        return new u0(context, new a(handler));
    }

    @NonNull
    public CameraManager a() {
        return this.f3097a;
    }

    public void b(@NonNull Executor executor, @NonNull CameraManager.AvailabilityCallback availabilityCallback) {
        p0.a aVar;
        if (executor != null) {
            a aVar2 = (a) this.f3098b;
            if (availabilityCallback != null) {
                synchronized (aVar2.f3099a) {
                    aVar = aVar2.f3099a.get(availabilityCallback);
                    if (aVar == null) {
                        aVar = new p0.a(executor, availabilityCallback);
                        aVar2.f3099a.put(availabilityCallback, aVar);
                    }
                }
            } else {
                aVar = null;
            }
            this.f3097a.registerAvailabilityCallback(aVar, aVar2.f3100b);
            return;
        }
        throw new IllegalArgumentException("executor was null");
    }

    @NonNull
    public CameraCharacteristics c(@NonNull String str) throws CameraAccessExceptionCompat {
        try {
            return this.f3097a.getCameraCharacteristics(str);
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e10);
        }
    }

    @RequiresPermission("android.permission.CAMERA")
    public void d(@NonNull String str, @NonNull Executor executor, @NonNull CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat {
        r.l(executor);
        r.l(stateCallback);
        try {
            this.f3097a.openCamera(str, new c0.b(executor, stateCallback), ((a) this.f3098b).f3100b);
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e10);
        }
    }

    @NonNull
    public String[] e() throws CameraAccessExceptionCompat {
        try {
            return this.f3097a.getCameraIdList();
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e10);
        }
    }

    public void f(@NonNull CameraManager.AvailabilityCallback availabilityCallback) {
        p0.a aVar;
        if (availabilityCallback != null) {
            a aVar2 = (a) this.f3098b;
            synchronized (aVar2.f3099a) {
                aVar = aVar2.f3099a.remove(availabilityCallback);
            }
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar.g();
        }
        this.f3097a.unregisterAvailabilityCallback(aVar);
    }
}
