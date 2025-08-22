package androidx.camera.camera2.internal.compat.workaround;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.quirk.l;
import androidx.camera.camera2.internal.compat.quirk.p;
import androidx.camera.core.impl.h2;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(21)
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final p f3111a = ((p) l.a(p.class));

    @NonNull
    public List<h2> a(@NonNull String str, int i10) {
        p pVar = this.f3111a;
        return pVar == null ? new ArrayList() : pVar.c(str, i10);
    }
}
