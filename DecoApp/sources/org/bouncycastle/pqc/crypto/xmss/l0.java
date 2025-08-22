package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.pqc.crypto.xmss.d;
import org.bouncycastle.pqc.crypto.xmss.f;

class l0 {
    l0() {
    }

    static XMSSNode a(h hVar, int i10, byte[] bArr, g0 g0Var, g gVar, int i11) {
        if (bArr.length != hVar.e().f()) {
            throw new IllegalArgumentException("size of messageDigest needs to be equal to size of digest");
        } else if (g0Var == null) {
            throw new NullPointerException("signature == null");
        } else if (gVar != null) {
            d dVar = (d) ((d.b) ((d.b) new d.b().h(gVar.b())).i(gVar.c())).n(gVar.h()).e();
            XMSSNode[] xMSSNodeArr = new XMSSNode[2];
            xMSSNodeArr[0] = b0.a(hVar, hVar.h(bArr, g0Var.c(), gVar), (f) ((f.b) ((f.b) new f.b().h(gVar.b())).i(gVar.c())).n(gVar.h()).e());
            for (int i12 = 0; i12 < i10; i12++) {
                d dVar2 = (d) ((d.b) ((d.b) ((d.b) new d.b().h(dVar.b())).i(dVar.c())).m(i12).n(dVar.h()).g(dVar.a())).e();
                if (Math.floor((double) (i11 / (1 << i12))) % 2.0d == 0.0d) {
                    dVar = (d) ((d.b) ((d.b) ((d.b) new d.b().h(dVar2.b())).i(dVar2.c())).m(dVar2.g()).n(dVar2.h() / 2).g(dVar2.a())).e();
                    XMSSNode b10 = b0.b(hVar, xMSSNodeArr[0], g0Var.a().get(i12), dVar);
                    xMSSNodeArr[1] = b10;
                    xMSSNodeArr[1] = new XMSSNode(b10.getHeight() + 1, xMSSNodeArr[1].getValue());
                } else {
                    dVar = (d) ((d.b) ((d.b) ((d.b) new d.b().h(dVar2.b())).i(dVar2.c())).m(dVar2.g()).n((dVar2.h() - 1) / 2).g(dVar2.a())).e();
                    XMSSNode b11 = b0.b(hVar, g0Var.a().get(i12), xMSSNodeArr[0], dVar);
                    xMSSNodeArr[1] = b11;
                    xMSSNodeArr[1] = new XMSSNode(b11.getHeight() + 1, xMSSNodeArr[1].getValue());
                }
                xMSSNodeArr[0] = xMSSNodeArr[1];
            }
            return xMSSNodeArr[0];
        } else {
            throw new NullPointerException("otsHashAddress == null");
        }
    }
}
