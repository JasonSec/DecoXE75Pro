package androidx.camera.camera2.internal;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.internal.compat.workaround.j;
import androidx.camera.core.impl.a1;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.o2;

@RequiresApi(21)
final class z2 extends v0 {

    /* renamed from: c  reason: collision with root package name */
    static final z2 f3557c = new z2(new j());
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final j f3558b;

    private z2(@NonNull j jVar) {
        this.f3558b = jVar;
    }

    public void a(@NonNull o2<?> o2Var, @NonNull j0.a aVar) {
        super.a(o2Var, aVar);
        if (o2Var instanceof a1) {
            a1 a1Var = (a1) o2Var;
            b.a aVar2 = new b.a();
            if (a1Var.w0()) {
                this.f3558b.a(a1Var.k0(), aVar2);
            }
            aVar.e(aVar2.c());
            return;
        }
        throw new IllegalArgumentException("config is not ImageCaptureConfig");
    }
}
