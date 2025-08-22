package oo;

import java.io.IOException;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.sec.d;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.oer.its.q;
import org.bouncycastle.oer.its.r;
import org.bouncycastle.oer.its.s;
import org.bouncycastle.oer.its.t1;
import org.bouncycastle.util.b;

public class a {
    public static t1 a(y yVar, byte[] bArr) {
        f0 a02 = f0.a0(bArr);
        if (yVar.T(d.H)) {
            return new t1(0, new s(new q(0, new f2(b.b(32, t.Z(a02.c0(0)).c0()))), new f2(b.b(32, t.Z(a02.c0(1)).c0()))));
        }
        if (yVar.T(org.bouncycastle.asn1.teletrust.b.f97027u)) {
            return new t1(1, new s(new q(0, new f2(b.b(32, t.Z(a02.c0(0)).c0()))), new f2(b.b(32, t.Z(a02.c0(1)).c0()))));
        }
        if (yVar.T(org.bouncycastle.asn1.teletrust.b.f97031y)) {
            return new t1(3, new org.bouncycastle.oer.its.t(new r(0, new f2(b.b(48, t.Z(a02.c0(0)).c0()))), new f2(b.b(48, t.Z(a02.c0(1)).c0()))));
        }
        throw new IllegalArgumentException("unknown curveID");
    }

    public static byte[] b(t1 t1Var) {
        z zVar;
        byte[] bArr;
        if (t1Var.K() == 0 || t1Var.K() == 1) {
            s K = s.K(t1Var.Q());
            bArr = z.Z(K.L().S()).b0();
            zVar = K.Q();
        } else {
            org.bouncycastle.oer.its.t J = org.bouncycastle.oer.its.t.J(t1Var.Q());
            bArr = z.Z(J.K().S()).b0();
            zVar = J.L();
        }
        try {
            return new j2(new h[]{new t(b.i(bArr)), new t(b.i(zVar.b0()))}).getEncoded();
        } catch (IOException unused) {
            throw new RuntimeException("der encoding r & s");
        }
    }
}
