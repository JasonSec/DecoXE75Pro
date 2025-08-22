package org.bouncycastle.jcajce.provider.asymmetric.dh;

import java.math.BigInteger;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.a;
import org.bouncycastle.util.h;

class c {
    c() {
    }

    private static String a(BigInteger bigInteger, q qVar) {
        return new h(a.C(bigInteger.toByteArray(), qVar.f().toByteArray(), qVar.b().toByteArray())).toString();
    }

    static String b(String str, BigInteger bigInteger, q qVar) {
        StringBuffer stringBuffer = new StringBuffer();
        String e10 = Strings.e();
        BigInteger modPow = qVar.b().modPow(bigInteger, qVar.f());
        stringBuffer.append(str);
        stringBuffer.append(" Private Key [");
        stringBuffer.append(a(modPow, qVar));
        stringBuffer.append("]");
        stringBuffer.append(e10);
        stringBuffer.append("              Y: ");
        stringBuffer.append(modPow.toString(16));
        stringBuffer.append(e10);
        return stringBuffer.toString();
    }

    static String c(String str, BigInteger bigInteger, q qVar) {
        StringBuffer stringBuffer = new StringBuffer();
        String e10 = Strings.e();
        stringBuffer.append(str);
        stringBuffer.append(" Public Key [");
        stringBuffer.append(a(bigInteger, qVar));
        stringBuffer.append("]");
        stringBuffer.append(e10);
        stringBuffer.append("             Y: ");
        stringBuffer.append(bigInteger.toString(16));
        stringBuffer.append(e10);
        return stringBuffer.toString();
    }
}
