package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class b1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f97229a;

    protected b1(z zVar) {
        this(zVar.b0());
    }

    public b1(byte[] bArr) {
        this.f97229a = a.p(bArr);
    }

    public static b1 J(z zVar) {
        return K(z.W(zVar, y.f97627e));
    }

    public static b1 K(Object obj) {
        if (obj instanceof b1) {
            return (b1) obj;
        }
        if (obj != null) {
            return new b1(z.Z(obj));
        }
        return null;
    }

    public static b1 L(n0 n0Var, boolean z10) {
        return K(z.a0(n0Var, z10));
    }

    public byte[] Q() {
        return a.p(this.f97229a);
    }

    public c0 o() {
        return new f2(Q());
    }
}
