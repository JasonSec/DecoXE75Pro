package androidx.camera.camera2.internal.compat.quirk;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.z1;

@RequiresApi(21)
public class l {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private static final a2 f3076a = new a2(m.a());

    private l() {
    }

    @Nullable
    public static <T extends z1> T a(@NonNull Class<T> cls) {
        return f3076a.b(cls);
    }

    @NonNull
    public static a2 b() {
        return f3076a;
    }
}
