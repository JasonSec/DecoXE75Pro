package androidx.camera.camera2.internal.compat.workaround;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.quirk.k;
import androidx.camera.camera2.internal.compat.quirk.l;
import androidx.camera.camera2.internal.compat.quirk.s;
import androidx.camera.core.impl.a2;

@RequiresApi(21)
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f3106a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f3107b;

    public b(@NonNull a2 a2Var) {
        this.f3106a = a2Var.a(s.class);
        this.f3107b = l.a(k.class) != null;
    }

    public int a(int i10) {
        if ((this.f3106a || this.f3107b) && i10 == 2) {
            return 1;
        }
        return i10;
    }
}
