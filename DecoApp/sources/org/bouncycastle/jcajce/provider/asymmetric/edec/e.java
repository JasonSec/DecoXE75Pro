package org.bouncycastle.jcajce.provider.asymmetric.edec;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.n2;
import org.bouncycastle.crypto.params.p0;
import org.bouncycastle.crypto.params.q2;
import org.bouncycastle.crypto.params.s0;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.h;

class e {
    e() {
    }

    private static String a(byte[] bArr) {
        return new h(bArr).toString();
    }

    static boolean b(byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            return !b(bArr, bArr);
        }
        byte b10 = 0;
        for (int i10 = 0; i10 != bArr.length; i10++) {
            b10 |= bArr[i10] ^ bArr2[i10];
        }
        return b10 == 0;
    }

    static String c(String str, String str2, c cVar) {
        StringBuffer stringBuffer = new StringBuffer();
        String e10 = Strings.e();
        byte[] encoded = cVar instanceof q2 ? ((q2) cVar).getEncoded() : cVar instanceof s0 ? ((s0) cVar).getEncoded() : cVar instanceof n2 ? ((n2) cVar).getEncoded() : ((p0) cVar).getEncoded();
        stringBuffer.append(str2);
        stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        stringBuffer.append(str);
        stringBuffer.append(" [");
        stringBuffer.append(a(encoded));
        stringBuffer.append("]");
        stringBuffer.append(e10);
        stringBuffer.append("    public data: ");
        stringBuffer.append(org.bouncycastle.util.encoders.h.j(encoded));
        stringBuffer.append(e10);
        return stringBuffer.toString();
    }
}
