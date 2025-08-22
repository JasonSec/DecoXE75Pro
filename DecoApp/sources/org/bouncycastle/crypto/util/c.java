package org.bouncycastle.crypto.util;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheResponseStatus;
import java.io.OutputStream;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.v;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.crypto.engines.j;
import org.bouncycastle.crypto.engines.o0;
import org.bouncycastle.crypto.engines.q0;
import org.bouncycastle.crypto.engines.t;
import org.bouncycastle.crypto.h;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.k0;
import org.bouncycastle.crypto.modes.a;
import org.bouncycastle.crypto.modes.n;
import org.bouncycastle.crypto.paddings.e;
import org.bouncycastle.crypto.params.a2;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final short[] f67705a = {93, 190, 155, 139, 17, 153, 110, 77, 89, 243, 133, 166, 63, 183, 131, 197, 228, 115, 107, 58, 104, 90, 192, 71, 160, 100, 52, 12, 241, 208, 82, 165, 185, 30, 150, 67, 65, 216, 212, 44, 219, 248, 7, 119, 42, 202, 235, 239, 16, 28, 22, 13, 56, 114, 47, 137, 193, 249, 128, 196, 109, 174, 48, 61, 206, 32, 99, 254, 230, 26, 199, 184, 80, 232, 36, 23, 252, 37, 111, 187, 106, 163, 68, 83, 217, 162, 1, 171, 188, 182, 31, 152, 238, 154, 167, 45, 79, 158, 142, 172, 224, 198, 73, 70, 41, 244, 148, 138, 175, 225, 91, 195, 179, 123, 87, 209, 124, 156, 237, 135, 64, 140, 226, 203, 147, 20, 201, 97, 46, 229, 204, 246, 94, 168, 92, 214, 117, 141, 98, 149, 88, 105, 118, 161, 74, 181, 85, 9, 120, 51, BinaryMemcacheResponseStatus.ENOMEM, 215, 221, 121, 245, 27, 11, 222, 38, 33, 40, 116, 4, 151, 86, 223, 60, 240, 55, 57, 220, 255, 6, 164, 234, 66, 8, 218, 180, 113, 176, 207, 18, 122, 78, 250, 108, 29, 132, 0, 200, 127, 145, 69, 170, 43, 194, 177, 143, 213, 186, 242, 173, 25, 178, 103, 54, 247, 15, 10, 146, 125, 227, 157, 233, 144, 62, 35, 39, 102, 19, 236, BinaryMemcacheResponseStatus.UNKNOWN_COMMAND, 21, 189, 34, 191, 159, 126, 169, 81, 75, 76, 251, 2, 211, 112, 134, 49, 231, 59, 5, 3, 84, 96, 72, 101, 24, 210, 205, 95, 50, 136, 14, 53, 253};

    private static a a(y yVar) {
        if (d.C.T(yVar) || d.K.T(yVar) || d.S.T(yVar)) {
            return new n(new org.bouncycastle.crypto.engines.a());
        }
        if (d.D.T(yVar) || d.L.T(yVar) || d.T.T(yVar)) {
            return new org.bouncycastle.crypto.modes.d(new org.bouncycastle.crypto.engines.a());
        }
        throw new IllegalArgumentException("cannot recognise cipher: " + yVar);
    }

    private static h b(y yVar) throws IllegalArgumentException {
        org.bouncycastle.crypto.modes.c cVar;
        if (d.f96619y.T(yVar) || d.G.T(yVar) || d.O.T(yVar)) {
            cVar = new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.a());
        } else if (s.B5.T(yVar)) {
            cVar = new org.bouncycastle.crypto.modes.c(new t());
        } else if (b.f96696e.T(yVar)) {
            cVar = new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.s());
        } else if (s.C5.T(yVar)) {
            cVar = new org.bouncycastle.crypto.modes.c(new o0());
        } else if (org.bouncycastle.asn1.misc.c.f96542u.T(yVar)) {
            cVar = new org.bouncycastle.crypto.modes.c(new j());
        } else {
            throw new IllegalArgumentException("cannot recognise cipher: " + yVar);
        }
        return new e(cVar, new org.bouncycastle.crypto.paddings.d());
    }

    public static Object c(boolean z10, k kVar, org.bouncycastle.asn1.x509.b bVar) throws IllegalArgumentException {
        a a10;
        org.bouncycastle.crypto.params.a aVar;
        v1 v1Var;
        y J = bVar.J();
        if (J.T(s.D5)) {
            q0 q0Var = new q0();
            q0Var.a(z10, kVar);
            return q0Var;
        }
        if (J.T(d.C) || J.T(d.K) || J.T(d.S)) {
            a10 = a(bVar.J());
            lo.c K = lo.c.K(bVar.Q());
            if (kVar instanceof n1) {
                aVar = new org.bouncycastle.crypto.params.a((n1) kVar, K.J() * 8, K.L());
            } else {
                throw new IllegalArgumentException("key data must be accessible for GCM operation");
            }
        } else if (J.T(d.D) || J.T(d.L) || J.T(d.T)) {
            a10 = a(bVar.J());
            lo.a K2 = lo.a.K(bVar.Q());
            if (kVar instanceof n1) {
                aVar = new org.bouncycastle.crypto.params.a((n1) kVar, K2.J() * 8, K2.L());
            } else {
                throw new IllegalArgumentException("key data must be accessible for GCM operation");
            }
        } else {
            h b10 = b(bVar.J());
            c0 o10 = bVar.Q().o();
            if (o10 != null && !(o10 instanceof u)) {
                if (J.T(s.B5) || J.T(a.f67700a) || J.T(d.f96619y) || J.T(d.G) || J.T(d.O) || J.T(un.a.f98372a) || J.T(un.a.f98373b) || J.T(un.a.f98374c) || J.T(qn.a.f98240a) || J.T(b.f96696e)) {
                    v1Var = new v1(kVar, z.Z(o10).b0());
                } else if (J.T(a.f67701b)) {
                    v1Var = new v1(kVar, org.bouncycastle.asn1.misc.a.K(o10).J());
                } else if (J.T(s.C5)) {
                    v K3 = v.K(o10);
                    v1Var = new v1(new a2(((n1) kVar).a(), f67705a[K3.L().intValue()]), K3.J());
                } else {
                    throw new IllegalArgumentException("cannot match parameters");
                }
                b10.f(z10, v1Var);
            } else if (J.T(s.B5) || J.T(a.f67700a) || J.T(a.f67701b)) {
                b10.f(z10, new v1(kVar, new byte[8]));
            } else {
                b10.f(z10, kVar);
            }
            return b10;
        }
        a10.a(z10, aVar);
        return a10;
    }

    public static org.bouncycastle.crypto.io.b d(OutputStream outputStream, Object obj) {
        if (obj instanceof h) {
            return new org.bouncycastle.crypto.io.b(outputStream, (h) obj);
        }
        if (obj instanceof k0) {
            return new org.bouncycastle.crypto.io.b(outputStream, (k0) obj);
        }
        if (obj instanceof a) {
            return new org.bouncycastle.crypto.io.b(outputStream, (a) obj);
        }
        throw new IllegalArgumentException("unknown cipher object: " + obj);
    }
}
