package org.bouncycastle.asn1.cms;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;

public class q0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final b f95958a;

    /* renamed from: b  reason: collision with root package name */
    private final BigInteger f95959b;

    private q0(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f95958a = b.K(f0Var.c0(0));
            this.f95959b = t.Z(f0Var.c0(1)).c0();
            return;
        }
        throw new IllegalArgumentException("ASN.1 SEQUENCE should be of length 2");
    }

    public q0(b bVar, int i10) {
        this.f95958a = bVar;
        this.f95959b = BigInteger.valueOf((long) i10);
    }

    public static q0 J(Object obj) {
        if (obj instanceof q0) {
            return (q0) obj;
        }
        if (obj != null) {
            return new q0(f0.a0(obj));
        }
        return null;
    }

    public b K() {
        return this.f95958a;
    }

    public BigInteger L() {
        return this.f95959b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f95958a);
        iVar.a(new t(this.f95959b));
        return new j2(iVar);
    }
}
