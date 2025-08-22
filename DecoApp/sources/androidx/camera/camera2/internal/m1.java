package androidx.camera.camera2.internal;

import android.content.Context;
import android.media.CamcorderProfile;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.camera2.internal.compat.p0;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.v;
import androidx.core.util.r;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@RequiresApi(21)
public final class m1 implements v {

    /* renamed from: c  reason: collision with root package name */
    private static final String f3282c = "Camera2DeviceSurfaceManager";

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, j3> f3283a;

    /* renamed from: b  reason: collision with root package name */
    private final f f3284b;

    class a implements f {
        a() {
        }

        public CamcorderProfile a(int i10, int i11) {
            return CamcorderProfile.get(i10, i11);
        }

        public boolean b(int i10, int i11) {
            return CamcorderProfile.hasProfile(i10, i11);
        }
    }

    m1(@NonNull Context context, @NonNull f fVar, @Nullable Object obj, @NonNull Set<String> set) throws CameraUnavailableException {
        this.f3283a = new HashMap();
        r.l(fVar);
        this.f3284b = fVar;
        d(context, obj instanceof p0 ? (p0) obj : p0.a(context), set);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public m1(@NonNull Context context, @Nullable Object obj, @NonNull Set<String> set) throws CameraUnavailableException {
        this(context, new a(), obj, set);
    }

    private void d(@NonNull Context context, @NonNull p0 p0Var, @NonNull Set<String> set) throws CameraUnavailableException {
        r.l(context);
        for (String next : set) {
            this.f3283a.put(next, new j3(context, next, p0Var, this.f3284b));
        }
    }

    @Nullable
    public SurfaceConfig a(@NonNull String str, int i10, @NonNull Size size) {
        j3 j3Var = this.f3283a.get(str);
        if (j3Var != null) {
            return j3Var.D(i10, size);
        }
        return null;
    }

    public boolean b(@NonNull String str, @Nullable List<SurfaceConfig> list) {
        if (list == null || list.isEmpty()) {
            return true;
        }
        j3 j3Var = this.f3283a.get(str);
        if (j3Var != null) {
            return j3Var.b(list);
        }
        return false;
    }

    @NonNull
    public Map<o2<?>, Size> c(@NonNull String str, @NonNull List<androidx.camera.core.impl.a> list, @NonNull List<o2<?>> list2) {
        r.b(!list2.isEmpty(), "No new use cases to be bound.");
        j3 j3Var = this.f3283a.get(str);
        if (j3Var != null) {
            return j3Var.r(list, list2);
        }
        throw new IllegalArgumentException("No such camera id in supported combination list: " + str);
    }
}
