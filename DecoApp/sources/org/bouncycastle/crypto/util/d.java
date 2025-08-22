package org.bouncycastle.crypto.util;

import java.security.SecureRandom;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.crypto.generators.f;
import org.bouncycastle.crypto.generators.g;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.y;
import un.a;

public class d {
    private d() {
    }

    private static j a(SecureRandom secureRandom, int i10) {
        j jVar = new j();
        jVar.b(new y(secureRandom, i10));
        return jVar;
    }

    public static j b(org.bouncycastle.asn1.y yVar, SecureRandom secureRandom) throws IllegalArgumentException {
        if (org.bouncycastle.asn1.nist.d.f96619y.T(yVar)) {
            return a(secureRandom, 128);
        }
        if (org.bouncycastle.asn1.nist.d.G.T(yVar)) {
            return a(secureRandom, 192);
        }
        if (org.bouncycastle.asn1.nist.d.O.T(yVar)) {
            return a(secureRandom, 256);
        }
        if (org.bouncycastle.asn1.nist.d.C.T(yVar)) {
            return a(secureRandom, 128);
        }
        if (org.bouncycastle.asn1.nist.d.K.T(yVar)) {
            return a(secureRandom, 192);
        }
        if (org.bouncycastle.asn1.nist.d.S.T(yVar)) {
            return a(secureRandom, 256);
        }
        if (org.bouncycastle.asn1.nist.d.D.T(yVar)) {
            return a(secureRandom, 128);
        }
        if (org.bouncycastle.asn1.nist.d.L.T(yVar)) {
            return a(secureRandom, 192);
        }
        if (org.bouncycastle.asn1.nist.d.T.T(yVar)) {
            return a(secureRandom, 256);
        }
        if (s.B5.T(yVar)) {
            g gVar = new g();
            gVar.b(new y(secureRandom, 192));
            return gVar;
        } else if (a.f98372a.T(yVar)) {
            return a(secureRandom, 128);
        } else {
            if (a.f98373b.T(yVar)) {
                return a(secureRandom, 192);
            }
            if (a.f98374c.T(yVar)) {
                return a(secureRandom, 256);
            }
            if (qn.a.f98240a.T(yVar)) {
                return a(secureRandom, 128);
            }
            if (a.f67701b.T(yVar)) {
                return a(secureRandom, 128);
            }
            if (b.f96696e.T(yVar)) {
                f fVar = new f();
                fVar.b(new y(secureRandom, 64));
                return fVar;
            } else if (s.D5.T(yVar)) {
                return a(secureRandom, 128);
            } else {
                if (s.C5.T(yVar)) {
                    return a(secureRandom, 128);
                }
                throw new IllegalArgumentException("cannot recognise cipher: " + yVar);
            }
        }
    }
}
