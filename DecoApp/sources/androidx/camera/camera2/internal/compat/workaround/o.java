package androidx.camera.camera2.internal.compat.workaround;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.camera2.internal.compat.quirk.l;
import androidx.camera.core.impl.SurfaceConfig;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(21)
public class o {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.quirk.o f3121a;

    public o() {
        this((androidx.camera.camera2.internal.compat.quirk.o) l.a(androidx.camera.camera2.internal.compat.quirk.o.class));
    }

    @VisibleForTesting
    o(@Nullable androidx.camera.camera2.internal.compat.quirk.o oVar) {
        this.f3121a = oVar;
    }

    @NonNull
    public List<Size> a(@NonNull SurfaceConfig.ConfigType configType, @NonNull List<Size> list) {
        Size a10;
        androidx.camera.camera2.internal.compat.quirk.o oVar = this.f3121a;
        if (oVar == null || (a10 = oVar.a(configType)) == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(a10);
        for (Size next : list) {
            if (!next.equals(a10)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }
}
