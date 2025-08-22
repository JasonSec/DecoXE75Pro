package androidx.camera.core.internal.compat.workaround;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.j0;
import androidx.camera.core.internal.compat.quirk.c;
import androidx.camera.core.q1;

@RequiresApi(21)
public class a {
    public boolean a() {
        c cVar = (c) androidx.camera.core.internal.compat.quirk.a.a(c.class);
        return cVar == null || cVar.c(j0.f4264i);
    }

    public boolean b(@NonNull q1 q1Var) {
        return a() && q1Var.getFormat() == 256;
    }
}
