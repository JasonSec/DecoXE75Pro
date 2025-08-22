package org.bouncycastle.crypto.util;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheResponseStatus;
import java.security.SecureRandom;
import lo.c;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.v;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cms.a0;

public class a {

    /* renamed from: a  reason: collision with root package name */
    static final y f67700a = new y(a0.f21710f).g0();

    /* renamed from: b  reason: collision with root package name */
    static final y f67701b = new y(a0.f21711g).g0();

    /* renamed from: c  reason: collision with root package name */
    private static final short[] f67702c = {189, 86, 234, 242, 162, 241, 172, 42, 176, 147, 209, 156, 27, 51, 253, 208, 48, 4, 182, 220, 125, 223, 50, 75, 247, 203, 69, 155, 49, 187, 33, 90, 65, 159, 225, 217, 74, 77, 158, 218, 160, 104, 44, 195, 39, 95, 128, 54, 62, 238, 251, 149, 26, 254, 206, 168, 52, 169, 19, 240, 166, 63, 216, 12, 120, 36, 175, 35, 82, 193, 103, 23, 245, 102, 144, 231, 232, 7, 184, 96, 72, 230, 30, 83, 243, 146, 164, 114, 140, 8, 21, 110, 134, 0, 132, 250, 244, 127, 138, 66, 25, 246, 219, 205, 20, 141, 80, 18, 186, 60, 6, 78, 236, 179, 53, 17, 161, 136, 142, 43, 148, 153, 183, 113, 116, 211, 228, 191, 58, 222, 150, 14, 188, 10, 237, 119, 252, 55, 107, 3, 121, 137, 98, 198, 215, 192, 210, 124, 106, 139, 34, 163, 91, 5, 93, 2, 117, 213, 97, 227, 24, 143, 85, 81, 173, 31, 11, 94, 133, 229, 194, 87, 99, 202, 61, 108, 180, 197, 204, 112, 178, 145, 89, 13, 71, 32, 200, 79, 88, 224, 1, 226, 22, 56, 196, 111, 59, 15, 101, 70, 190, 126, 45, 123, BinaryMemcacheResponseStatus.ENOMEM, 249, 64, 181, 29, 115, 248, 235, 38, 199, 135, 151, 37, 84, 177, 40, 170, 152, 157, 165, 100, 109, 122, 212, 16, BinaryMemcacheResponseStatus.UNKNOWN_COMMAND, 68, 239, 73, 214, 174, 46, 221, 118, 92, 47, 167, 28, 201, 9, 105, 154, 131, 207, 41, 57, 185, 233, 76, 255, 67, 171};

    private a() {
    }

    public static b a(y yVar, int i10, SecureRandom secureRandom) throws IllegalArgumentException {
        if (yVar.T(d.f96619y) || yVar.T(d.G) || yVar.T(d.O) || yVar.T(un.a.f98372a) || yVar.T(un.a.f98373b) || yVar.T(un.a.f98374c) || yVar.T(qn.a.f98240a)) {
            byte[] bArr = new byte[16];
            secureRandom.nextBytes(bArr);
            return new b(yVar, new f2(bArr));
        } else if (yVar.T(d.C) || yVar.T(d.K) || yVar.T(d.S)) {
            byte[] bArr2 = new byte[12];
            secureRandom.nextBytes(bArr2);
            return new b(yVar, new c(bArr2, 16));
        } else if (yVar.T(d.D) || yVar.T(d.L) || yVar.T(d.T)) {
            byte[] bArr3 = new byte[8];
            secureRandom.nextBytes(bArr3);
            return new b(yVar, new lo.a(bArr3, 16));
        } else if (yVar.T(s.B5) || yVar.T(f67700a) || yVar.T(org.bouncycastle.asn1.oiw.b.f96696e)) {
            byte[] bArr4 = new byte[8];
            secureRandom.nextBytes(bArr4);
            return new b(yVar, new f2(bArr4));
        } else if (yVar.T(f67701b)) {
            byte[] bArr5 = new byte[8];
            secureRandom.nextBytes(bArr5);
            return new b(yVar, new org.bouncycastle.asn1.misc.a(bArr5, i10));
        } else if (yVar.T(s.D5)) {
            return new b(yVar, d2.f96091b);
        } else {
            if (yVar.T(s.C5)) {
                byte[] bArr6 = new byte[8];
                secureRandom.nextBytes(bArr6);
                return new b(yVar, new v(f67702c[128], bArr6));
            }
            throw new IllegalArgumentException("unable to match algorithm");
        }
    }
}
