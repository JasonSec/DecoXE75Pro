package org.bouncycastle.asn1.cryptopro;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class k extends w {

    /* renamed from: a  reason: collision with root package name */
    private final y f96080a;

    /* renamed from: b  reason: collision with root package name */
    private final c1 f96081b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f96082c;

    private k(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f96080a = y.e0(f0Var.c0(0));
            this.f96082c = z.Z(f0Var.c0(1)).b0();
            this.f96081b = null;
        } else if (f0Var.size() == 3) {
            this.f96080a = y.e0(f0Var.c0(0));
            this.f96081b = c1.Q(n0.k0(f0Var.c0(1)), false);
            this.f96082c = z.Z(f0Var.c0(2)).b0();
        } else {
            throw new IllegalArgumentException("unknown sequence length: " + f0Var.size());
        }
    }

    public k(y yVar, c1 c1Var, byte[] bArr) {
        this.f96080a = yVar;
        this.f96081b = c1Var;
        this.f96082c = a.p(bArr);
    }

    public static k L(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj != null) {
            return new k(f0.a0(obj));
        }
        return null;
    }

    public static k Q(n0 n0Var, boolean z10) {
        return new k(f0.b0(n0Var, z10));
    }

    public y J() {
        return this.f96080a;
    }

    public c1 K() {
        return this.f96081b;
    }

    public byte[] S() {
        return a.p(this.f96082c);
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f96080a);
        c1 c1Var = this.f96081b;
        if (c1Var != null) {
            iVar.a(new n2(false, 0, (h) c1Var));
        }
        iVar.a(new f2(this.f96082c));
        return new j2(iVar);
    }
}
