package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.util.Strings;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<String> f99072a;

    static {
        HashSet hashSet = new HashSet();
        f99072a = hashSet;
        hashSet.add("DES");
        hashSet.add("DESEDE");
        hashSet.add(b.f96696e.d0());
        hashSet.add(s.B5.d0());
        hashSet.add(s.W7.d0());
    }

    public static boolean a(String str) {
        return f99072a.contains(Strings.o(str));
    }

    public static void b(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            bArr[i10] = (byte) (((((b10 >> 7) ^ ((((((b10 >> 1) ^ (b10 >> 2)) ^ (b10 >> 3)) ^ (b10 >> 4)) ^ (b10 >> 5)) ^ (b10 >> 6))) ^ 1) & 1) | (b10 & 254));
        }
    }
}
