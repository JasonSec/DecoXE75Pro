package androidx.camera.camera2.internal.compat.workaround;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.quirk.f0;
import androidx.camera.core.impl.a2;

@RequiresApi(21)
public class s {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f3127a;

    public s(@NonNull a2 a2Var) {
        this.f3127a = a2Var.a(f0.class);
    }

    public boolean a() {
        return this.f3127a;
    }
}
