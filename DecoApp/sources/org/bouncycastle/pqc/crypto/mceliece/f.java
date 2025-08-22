package org.bouncycastle.pqc.crypto.mceliece;

import org.bouncycastle.pqc.math.linearalgebra.e;
import org.bouncycastle.pqc.math.linearalgebra.g;
import org.bouncycastle.pqc.math.linearalgebra.h;
import org.bouncycastle.pqc.math.linearalgebra.s;
import org.bouncycastle.pqc.math.linearalgebra.x;
import org.bouncycastle.pqc.math.linearalgebra.y;

final class f {
    private f() {
    }

    public static g[] a(g gVar, g gVar2) {
        int j10 = gVar.j();
        x l10 = gVar.l();
        h g10 = gVar.g();
        y h10 = gVar.h();
        e i10 = gVar.i();
        y[] m10 = gVar.m();
        g gVar3 = (g) gVar2.e(l10.a());
        g c10 = s.c((g) i10.i(gVar3), g10, h10, m10);
        return new g[]{((g) ((g) gVar3.a(c10)).e(l10)).h(j10), (g) c10.e(l10)};
    }

    public static g b(h hVar, g gVar, g gVar2) {
        return (g) hVar.g().A(gVar).a(gVar2);
    }
}
