package androidx.camera.camera2.internal;

import androidx.annotation.NonNull;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.impl.d;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.r1;
import androidx.camera.core.impl.w1;

@RequiresApi(21)
final class o1 implements SessionConfig.d {

    /* renamed from: a  reason: collision with root package name */
    static final o1 f3326a = new o1();

    o1() {
    }

    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    public void a(@NonNull o2<?> o2Var, @NonNull SessionConfig.b bVar) {
        SessionConfig p10 = o2Var.p((SessionConfig) null);
        Config h02 = w1.h0();
        int l10 = SessionConfig.a().l();
        if (p10 != null) {
            l10 = p10.l();
            bVar.b(p10.b());
            bVar.d(p10.i());
            bVar.c(p10.g());
            h02 = p10.d();
        }
        bVar.u(h02);
        b bVar2 = new b(o2Var);
        bVar.w(bVar2.m0(l10));
        bVar.f(bVar2.n0(t1.c()));
        bVar.l(bVar2.q0(r1.c()));
        bVar.e(y1.d(bVar2.p0(u0.c())));
        r1 k02 = r1.k0();
        k02.t(b.L, bVar2.j0(d.e()));
        k02.t(b.N, bVar2.o0((String) null));
        k02.t(b.H, Long.valueOf(bVar2.r0(-1)));
        bVar.h(k02);
        bVar.h(bVar2.k0());
    }
}
