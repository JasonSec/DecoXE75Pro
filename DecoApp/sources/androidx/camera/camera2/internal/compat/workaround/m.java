package androidx.camera.camera2.internal.compat.workaround;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.quirk.d;
import androidx.camera.core.impl.a2;

@RequiresApi(21)
public class m {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f3119a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f3120b = false;

    public m(@NonNull a2 a2Var) {
        boolean z10 = false;
        this.f3119a = a2Var.b(d.class) != null ? true : z10;
    }

    public void a() {
        this.f3120b = false;
    }

    public void b() {
        this.f3120b = true;
    }

    public boolean c(int i10) {
        return this.f3120b && i10 == 0 && this.f3119a;
    }
}
