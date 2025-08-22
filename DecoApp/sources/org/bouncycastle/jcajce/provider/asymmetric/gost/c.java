package org.bouncycastle.jcajce.provider.asymmetric.gost;

import java.math.BigInteger;
import org.bouncycastle.crypto.params.b1;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.a;
import org.bouncycastle.util.h;

class c {
    c() {
    }

    private static String a(BigInteger bigInteger, b1 b1Var) {
        return new h(a.C(bigInteger.toByteArray(), b1Var.b().toByteArray(), b1Var.a().toByteArray())).toString();
    }

    static String b(String str, BigInteger bigInteger, b1 b1Var) {
        StringBuffer stringBuffer = new StringBuffer();
        String e10 = Strings.e();
        BigInteger modPow = b1Var.a().modPow(bigInteger, b1Var.b());
        stringBuffer.append(str);
        stringBuffer.append(" Private Key [");
        stringBuffer.append(a(modPow, b1Var));
        stringBuffer.append("]");
        stringBuffer.append(e10);
        stringBuffer.append("                  Y: ");
        stringBuffer.append(modPow.toString(16));
        stringBuffer.append(e10);
        return stringBuffer.toString();
    }

    static String c(String str, BigInteger bigInteger, b1 b1Var) {
        StringBuffer stringBuffer = new StringBuffer();
        String e10 = Strings.e();
        stringBuffer.append(str);
        stringBuffer.append(" Public Key [");
        stringBuffer.append(a(bigInteger, b1Var));
        stringBuffer.append("]");
        stringBuffer.append(e10);
        stringBuffer.append("                 Y: ");
        stringBuffer.append(bigInteger.toString(16));
        stringBuffer.append(e10);
        return stringBuffer.toString();
    }
}
