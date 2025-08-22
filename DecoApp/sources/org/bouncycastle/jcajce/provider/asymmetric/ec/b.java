package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.x9.j;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.x9.n;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.jcajce.provider.asymmetric.util.h;
import org.bouncycastle.jcajce.provider.asymmetric.util.i;
import org.bouncycastle.jce.spec.d;
import org.bouncycastle.math.ec.e;

class b {
    b() {
    }

    static c a(PublicKey publicKey) throws InvalidKeyException {
        return publicKey instanceof BCECPublicKey ? ((BCECPublicKey) publicKey).engineGetKeyParameters() : i.d(publicKey);
    }

    static l b(ECGenParameterSpec eCGenParameterSpec, qo.c cVar) {
        return d(eCGenParameterSpec.getName(), cVar);
    }

    static j c(ECParameterSpec eCParameterSpec, boolean z10) {
        if (eCParameterSpec instanceof d) {
            d dVar = (d) eCParameterSpec;
            y k10 = i.k(dVar.c());
            if (k10 == null) {
                k10 = new y(dVar.c());
            }
            return new j(k10);
        } else if (eCParameterSpec == null) {
            return new j((u) d2.f96091b);
        } else {
            e b10 = h.b(eCParameterSpec.getCurve());
            return new j(new l(b10, new n(h.f(b10, eCParameterSpec.getGenerator()), z10), eCParameterSpec.getOrder(), BigInteger.valueOf((long) eCParameterSpec.getCofactor()), eCParameterSpec.getCurve().getSeed()));
        }
    }

    static l d(String str, qo.c cVar) {
        if (str == null || str.length() < 1) {
            return null;
        }
        int indexOf = str.indexOf(32);
        if (indexOf > 0) {
            str = str.substring(indexOf + 1);
        }
        y e10 = e(str);
        if (e10 == null) {
            return i.i(str);
        }
        l j10 = i.j(e10);
        return (j10 != null || cVar == null) ? j10 : (l) cVar.a().get(e10);
    }

    private static y e(String str) {
        char charAt = str.charAt(0);
        if (charAt < '0' || charAt > '2') {
            return null;
        }
        try {
            return new y(str);
        } catch (Exception unused) {
            return null;
        }
    }
}
