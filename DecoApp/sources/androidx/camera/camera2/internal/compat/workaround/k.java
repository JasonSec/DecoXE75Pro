package androidx.camera.camera2.internal.compat.workaround;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.camera2.internal.compat.quirk.l;
import androidx.camera.camera2.internal.compat.quirk.o;
import androidx.camera.core.impl.SurfaceConfig;

@RequiresApi(21)
public class k {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final o f3117a;

    public k() {
        this((o) l.a(o.class));
    }

    @VisibleForTesting
    k(@Nullable o oVar) {
        this.f3117a = oVar;
    }

    @NonNull
    public Size a(@NonNull Size size) {
        Size a10;
        o oVar = this.f3117a;
        if (oVar == null || (a10 = oVar.a(SurfaceConfig.ConfigType.PRIV)) == null) {
            return size;
        }
        return a10.getWidth() * a10.getHeight() > size.getWidth() * size.getHeight() ? a10 : size;
    }
}
