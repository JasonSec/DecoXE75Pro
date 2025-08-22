package org.bouncycastle.jcajce.util;

import java.io.IOException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x9.j;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.x9.n;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.crypto.ec.a;
import org.bouncycastle.math.ec.e;

public class ECKeyUtil {

    private static class ECPublicKeyWithCompression implements ECPublicKey {
        private final ECPublicKey ecPublicKey;

        public ECPublicKeyWithCompression(ECPublicKey eCPublicKey) {
            this.ecPublicKey = eCPublicKey;
        }

        public String getAlgorithm() {
            return this.ecPublicKey.getAlgorithm();
        }

        public byte[] getEncoded() {
            e eVar;
            c1 L = c1.L(this.ecPublicKey.getEncoded());
            j J = j.J(L.J().Q());
            if (J.S()) {
                y yVar = (y) J.L();
                l k10 = a.k(yVar);
                if (k10 == null) {
                    k10 = org.bouncycastle.asn1.x9.e.c(yVar);
                }
                eVar = k10.K();
            } else if (!J.Q()) {
                eVar = l.V(J.L()).K();
            } else {
                throw new IllegalStateException("unable to identify implictlyCA");
            }
            try {
                return new c1(L.J(), z.Z(new n(eVar.k(L.T().d0()), true).o()).b0()).getEncoded();
            } catch (IOException e10) {
                throw new IllegalStateException("unable to encode EC public key: " + e10.getMessage());
            }
        }

        public String getFormat() {
            return this.ecPublicKey.getFormat();
        }

        public ECParameterSpec getParams() {
            return this.ecPublicKey.getParams();
        }

        public ECPoint getW() {
            return this.ecPublicKey.getW();
        }
    }

    public static ECPublicKey a(ECPublicKey eCPublicKey) {
        return new ECPublicKeyWithCompression(eCPublicKey);
    }
}
