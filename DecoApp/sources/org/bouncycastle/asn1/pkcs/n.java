package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.t;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class n extends w {

    /* renamed from: d  reason: collision with root package name */
    private static final BigInteger f96777d = BigInteger.valueOf(1);

    /* renamed from: a  reason: collision with root package name */
    t f96778a;

    /* renamed from: b  reason: collision with root package name */
    byte[] f96779b;

    /* renamed from: c  reason: collision with root package name */
    BigInteger f96780c;

    private n(f0 f0Var) {
        this.f96778a = t.L(f0Var.c0(0));
        this.f96779b = a.p(z.Z(f0Var.c0(1)).b0());
        this.f96780c = f0Var.size() == 3 ? org.bouncycastle.asn1.t.Z(f0Var.c0(2)).c0() : f96777d;
    }

    public n(t tVar, byte[] bArr, int i10) {
        this.f96778a = tVar;
        this.f96779b = a.p(bArr);
        this.f96780c = BigInteger.valueOf((long) i10);
    }

    public static n J(Object obj) {
        if (obj instanceof n) {
            return (n) obj;
        }
        if (obj != null) {
            return new n(f0.a0(obj));
        }
        return null;
    }

    public BigInteger K() {
        return this.f96780c;
    }

    public t L() {
        return this.f96778a;
    }

    public byte[] Q() {
        return a.p(this.f96779b);
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f96778a);
        iVar.a(new f2(this.f96779b));
        if (!this.f96780c.equals(f96777d)) {
            iVar.a(new org.bouncycastle.asn1.t(this.f96780c));
        }
        return new j2(iVar);
    }
}
