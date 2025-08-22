package androidx.camera.camera2.internal.compat.workaround;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.quirk.b;
import androidx.camera.core.c2;
import androidx.camera.core.impl.a2;

@RequiresApi(21)
public class l {

    /* renamed from: a  reason: collision with root package name */
    private final a2 f3118a;

    public l(@NonNull a2 a2Var) {
        this.f3118a = a2Var;
    }

    @NonNull
    public PointF a(@NonNull c2 c2Var, int i10) {
        return (i10 != 1 || !this.f3118a.a(b.class)) ? new PointF(c2Var.c(), c2Var.d()) : new PointF(1.0f - c2Var.c(), c2Var.d());
    }
}
