package org.bouncycastle.pqc.crypto.util;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.pqc.crypto.lms.f;
import org.bouncycastle.pqc.crypto.newhope.g;
import org.bouncycastle.pqc.crypto.qtesla.e;
import org.bouncycastle.pqc.crypto.sphincs.i;
import org.bouncycastle.pqc.crypto.xmss.BDS;
import org.bouncycastle.pqc.crypto.xmss.BDSStateMap;
import org.bouncycastle.pqc.crypto.xmss.d0;
import org.bouncycastle.pqc.crypto.xmss.e0;
import org.bouncycastle.pqc.crypto.xmss.k0;
import org.bouncycastle.pqc.crypto.xmss.w;
import org.bouncycastle.pqc.crypto.xmss.x;
import org.bouncycastle.util.o;
import yo.k;
import yo.l;
import yo.m;
import yo.n;
import yo.p;

public class a {
    private static short[] a(byte[] bArr) {
        int length = bArr.length / 2;
        short[] sArr = new short[length];
        for (int i10 = 0; i10 != length; i10++) {
            sArr[i10] = o.y(bArr, i10 * 2);
        }
        return sArr;
    }

    public static c b(InputStream inputStream) throws IOException {
        return c(u.K(new s(inputStream).r()));
    }

    public static c c(u uVar) throws IOException {
        y J = uVar.S().J();
        if (J.i0(dn.a.W)) {
            return new e(e.e(uVar.S()), z.Z(uVar.Y()).b0());
        } else if (J.T(dn.a.f87592s)) {
            return new i(z.Z(uVar.Y()).b0(), e.g(k.J(uVar.S().Q())));
        } else {
            if (J.T(dn.a.f87577f0)) {
                return new g(a(z.Z(uVar.Y()).b0()));
            }
            if (J.T(org.bouncycastle.asn1.pkcs.s.J6)) {
                byte[] b02 = z.Z(uVar.Y()).b0();
                d T = uVar.T();
                if (o.a(b02, 0) == 1) {
                    if (T == null) {
                        return org.bouncycastle.pqc.crypto.lms.u.m(org.bouncycastle.util.a.W(b02, 4, b02.length));
                    }
                    byte[] d02 = T.d0();
                    return org.bouncycastle.pqc.crypto.lms.u.n(org.bouncycastle.util.a.W(b02, 4, b02.length), org.bouncycastle.util.a.W(d02, 4, d02.length));
                } else if (T == null) {
                    return f.i(org.bouncycastle.util.a.W(b02, 4, b02.length));
                } else {
                    return f.j(org.bouncycastle.util.a.W(b02, 4, b02.length), T.d0());
                }
            } else if (J.T(dn.a.f87596w)) {
                l K = l.K(uVar.S().Q());
                y J2 = K.L().J();
                p L = p.L(uVar.Y());
                try {
                    e0.b p10 = new e0.b(new d0(K.J(), e.b(J2))).l(L.K()).r(L.W()).q(L.V()).o(L.S()).p(L.T());
                    if (L.X() != 0) {
                        p10.m(L.Q());
                    }
                    if (L.J() != null) {
                        p10.k(((BDS) k0.g(L.J(), BDS.class)).withWOTSDigest(J2));
                    }
                    return p10.j();
                } catch (ClassNotFoundException e10) {
                    throw new IOException("ClassNotFoundException processing BDS state: " + e10.getMessage());
                }
            } else if (J.T(yo.g.F)) {
                m K2 = m.K(uVar.S().Q());
                y J3 = K2.Q().J();
                try {
                    n L2 = n.L(uVar.Y());
                    x.b q10 = new x.b(new w(K2.J(), K2.L(), e.b(J3))).m(L2.K()).s(L2.W()).r(L2.V()).p(L2.S()).q(L2.T());
                    if (L2.X() != 0) {
                        q10.n(L2.Q());
                    }
                    if (L2.J() != null) {
                        q10.l(((BDSStateMap) k0.g(L2.J(), BDSStateMap.class)).withWOTSDigest(J3));
                    }
                    return q10.k();
                } catch (ClassNotFoundException e11) {
                    throw new IOException("ClassNotFoundException processing BDS state: " + e11.getMessage());
                }
            } else if (J.T(yo.g.f104519n)) {
                yo.c Q = yo.c.Q(uVar.Y());
                return new org.bouncycastle.pqc.crypto.mceliece.g(Q.T(), Q.S(), Q.K(), Q.L(), Q.V(), e.c(Q.J().J()));
            } else {
                throw new RuntimeException("algorithm identifier in private key not recognised");
            }
        }
    }

    public static c d(byte[] bArr) throws IOException {
        return c(u.K(c0.V(bArr)));
    }
}
