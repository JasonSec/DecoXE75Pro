package androidx.camera.view.internal.compat.quirk;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.z1;

@RequiresApi(21)
public class a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private static final a2 f5277a = new a2(b.a());

    private a() {
    }

    @Nullable
    public static <T extends z1> T a(@NonNull Class<T> cls) {
        return f5277a.b(cls);
    }
}
