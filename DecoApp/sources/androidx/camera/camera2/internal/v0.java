package androidx.camera.camera2.internal;

import androidx.annotation.NonNull;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.w1;

@RequiresApi(21)
class v0 implements j0.b {

    /* renamed from: a  reason: collision with root package name */
    static final v0 f3413a = new v0();

    v0() {
    }

    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    public void a(@NonNull o2<?> o2Var, @NonNull j0.a aVar) {
        j0 u10 = o2Var.u((j0) null);
        Config h02 = w1.h0();
        int g10 = j0.a().g();
        if (u10 != null) {
            g10 = u10.g();
            aVar.a(u10.b());
            h02 = u10.d();
        }
        aVar.t(h02);
        b bVar = new b(o2Var);
        aVar.u(bVar.m0(g10));
        aVar.c(y1.d(bVar.p0(u0.c())));
        aVar.e(bVar.k0());
    }
}
