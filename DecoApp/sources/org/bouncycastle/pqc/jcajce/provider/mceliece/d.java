package org.bouncycastle.pqc.jcajce.provider.mceliece;

import org.bouncycastle.pqc.math.linearalgebra.e;
import org.bouncycastle.pqc.math.linearalgebra.g;
import org.bouncycastle.pqc.math.linearalgebra.h;
import org.bouncycastle.pqc.math.linearalgebra.s;
import org.bouncycastle.pqc.math.linearalgebra.x;
import org.bouncycastle.pqc.math.linearalgebra.y;

public final class d {
    private d() {
    }

    public static g[] a(org.bouncycastle.pqc.crypto.mceliece.g gVar, g gVar2) {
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

    public static g[] b(BCMcElieceCCA2PrivateKey bCMcElieceCCA2PrivateKey, g gVar) {
        int k10 = bCMcElieceCCA2PrivateKey.getK();
        x p10 = bCMcElieceCCA2PrivateKey.getP();
        h field = bCMcElieceCCA2PrivateKey.getField();
        y goppaPoly = bCMcElieceCCA2PrivateKey.getGoppaPoly();
        e h10 = bCMcElieceCCA2PrivateKey.getH();
        y[] qInv = bCMcElieceCCA2PrivateKey.getQInv();
        g gVar2 = (g) gVar.e(p10.a());
        g c10 = s.c((g) h10.i(gVar2), field, goppaPoly, qInv);
        return new g[]{((g) ((g) gVar2.a(c10)).e(p10)).h(k10), (g) c10.e(p10)};
    }

    public static g c(org.bouncycastle.pqc.crypto.mceliece.h hVar, g gVar, g gVar2) {
        return (g) hVar.g().A(gVar).a(gVar2);
    }

    public static g d(BCMcElieceCCA2PublicKey bCMcElieceCCA2PublicKey, g gVar, g gVar2) {
        return (g) bCMcElieceCCA2PublicKey.getG().A(gVar).a(gVar2);
    }
}
