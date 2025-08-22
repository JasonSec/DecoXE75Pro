package androidx.camera.camera2.internal.compat.workaround;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.quirk.d0;
import androidx.camera.camera2.internal.compat.quirk.j;
import androidx.camera.camera2.internal.compat.quirk.z;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.a2;
import androidx.camera.core.y1;
import java.util.List;

@RequiresApi(21)
public class h {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f3114a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f3115b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f3116c;

    public h(@NonNull a2 a2Var, @NonNull a2 a2Var2) {
        this.f3114a = a2Var2.a(d0.class);
        this.f3115b = a2Var.a(z.class);
        this.f3116c = a2Var.a(j.class);
    }

    public void a(@Nullable List<DeferrableSurface> list) {
        if (b() && list != null) {
            for (DeferrableSurface c10 : list) {
                c10.c();
            }
            y1.a("ForceCloseDeferrableSurface", "deferrableSurface closed");
        }
    }

    public boolean b() {
        return this.f3114a || this.f3115b || this.f3116c;
    }
}
