package org.bouncycastle.asn1.cmp;

import gn.c;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;

public class q extends w {

    /* renamed from: a  reason: collision with root package name */
    private b f95754a;

    /* renamed from: b  reason: collision with root package name */
    private c f95755b;

    /* renamed from: c  reason: collision with root package name */
    private d f95756c;

    private q(f0 f0Var) {
        int size = f0Var.size() - 1;
        this.f95756c = d.b0(f0Var.c0(size));
        for (int i10 = size - 1; i10 >= 0; i10--) {
            n0 n0Var = (n0) f0Var.c0(i10);
            if (n0Var.n() == 0) {
                this.f95754a = b.L(n0Var, true);
            } else {
                this.f95755b = c.K(n0Var, true);
            }
        }
    }

    public q(b bVar, c cVar, u1 u1Var) {
        this.f95754a = bVar;
        this.f95755b = cVar;
        this.f95756c = u1Var;
    }

    public q(b bVar, c cVar, byte[] bArr) {
        this(bVar, cVar, new u1(bArr));
    }

    private void J(i iVar, int i10, h hVar) {
        if (hVar != null) {
            iVar.a(new n2(true, i10, hVar));
        }
    }

    public static q S(Object obj) {
        if (obj instanceof q) {
            return (q) obj;
        }
        if (obj != null) {
            return new q(f0.a0(obj));
        }
        return null;
    }

    public c K() {
        return this.f95755b;
    }

    public b L() {
        return this.f95754a;
    }

    public d Q() {
        return this.f95756c;
    }

    public c0 o() {
        i iVar = new i(3);
        J(iVar, 0, this.f95754a);
        J(iVar, 1, this.f95755b);
        iVar.a(this.f95756c);
        return new j2(iVar);
    }
}
