package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@RequiresApi(21)
public class b0 {
    @GuardedBy("this")
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<CameraCharacteristics.Key<?>, Object> f2954a = new HashMap();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final a f2955b;

    public interface a {
        @NonNull
        CameraCharacteristics a();

        @Nullable
        <T> T b(@NonNull CameraCharacteristics.Key<T> key);

        @NonNull
        Set<String> c();
    }

    private b0(@NonNull CameraCharacteristics cameraCharacteristics) {
        this.f2955b = Build.VERSION.SDK_INT >= 28 ? new z(cameraCharacteristics) : new a0(cameraCharacteristics);
    }

    private boolean c(@NonNull CameraCharacteristics.Key<?> key) {
        return key.equals(CameraCharacteristics.SENSOR_ORIENTATION);
    }

    @VisibleForTesting(otherwise = 3)
    @NonNull
    public static b0 e(@NonNull CameraCharacteristics cameraCharacteristics) {
        return new b0(cameraCharacteristics);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0026, code lost:
        return r0;
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <T> T a(@androidx.annotation.NonNull android.hardware.camera2.CameraCharacteristics.Key<T> r3) {
        /*
            r2 = this;
            boolean r0 = r2.c(r3)
            if (r0 == 0) goto L_0x000d
            androidx.camera.camera2.internal.compat.b0$a r0 = r2.f2955b
            java.lang.Object r3 = r0.b(r3)
            return r3
        L_0x000d:
            monitor-enter(r2)
            java.util.Map<android.hardware.camera2.CameraCharacteristics$Key<?>, java.lang.Object> r0 = r2.f2954a     // Catch:{ all -> 0x0027 }
            java.lang.Object r0 = r0.get(r3)     // Catch:{ all -> 0x0027 }
            if (r0 == 0) goto L_0x0018
            monitor-exit(r2)     // Catch:{ all -> 0x0027 }
            return r0
        L_0x0018:
            androidx.camera.camera2.internal.compat.b0$a r0 = r2.f2955b     // Catch:{ all -> 0x0027 }
            java.lang.Object r0 = r0.b(r3)     // Catch:{ all -> 0x0027 }
            if (r0 == 0) goto L_0x0025
            java.util.Map<android.hardware.camera2.CameraCharacteristics$Key<?>, java.lang.Object> r1 = r2.f2954a     // Catch:{ all -> 0x0027 }
            r1.put(r3, r0)     // Catch:{ all -> 0x0027 }
        L_0x0025:
            monitor-exit(r2)     // Catch:{ all -> 0x0027 }
            return r0
        L_0x0027:
            r3 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0027 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.compat.b0.a(android.hardware.camera2.CameraCharacteristics$Key):java.lang.Object");
    }

    @NonNull
    public Set<String> b() {
        return this.f2955b.c();
    }

    @NonNull
    public CameraCharacteristics d() {
        return this.f2955b.a();
    }
}
