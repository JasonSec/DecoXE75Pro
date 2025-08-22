package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class r extends w {

    /* renamed from: a  reason: collision with root package name */
    t f96790a;

    /* renamed from: b  reason: collision with root package name */
    z f96791b;

    private r(f0 f0Var) {
        this.f96791b = (z) f0Var.c0(0);
        this.f96790a = t.Z(f0Var.c0(1));
    }

    public r(byte[] bArr, int i10) {
        this.f96791b = new f2(bArr);
        this.f96790a = new t((long) i10);
    }

    public static r K(Object obj) {
        if (obj instanceof r) {
            return (r) obj;
        }
        if (obj != null) {
            return new r(f0.a0(obj));
        }
        return null;
    }

    public byte[] J() {
        return this.f96791b.b0();
    }

    public BigInteger L() {
        return this.f96790a.c0();
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96791b);
        iVar.a(this.f96790a);
        return new j2(iVar);
    }
}
