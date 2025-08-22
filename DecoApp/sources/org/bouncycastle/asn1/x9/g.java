package org.bouncycastle.asn1.x9;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class g extends w {

    /* renamed from: a  reason: collision with root package name */
    private f f97718a;

    /* renamed from: b  reason: collision with root package name */
    private z f97719b;

    /* renamed from: c  reason: collision with root package name */
    private z f97720c;

    private g(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f97718a = f.L(d02.nextElement());
        while (d02.hasMoreElements()) {
            n0 n0Var = (n0) d02.nextElement();
            if (n0Var.n() == 0) {
                this.f97719b = (z) n0Var.m0();
            } else if (n0Var.n() == 2) {
                this.f97720c = (z) n0Var.m0();
            }
        }
    }

    public g(f fVar, z zVar, z zVar2) {
        this.f97718a = fVar;
        this.f97719b = zVar;
        this.f97720c = zVar2;
    }

    public static g J(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(f0.a0(obj));
        }
        return null;
    }

    public f K() {
        return this.f97718a;
    }

    public z L() {
        return this.f97719b;
    }

    public z Q() {
        return this.f97720c;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f97718a);
        z zVar = this.f97719b;
        if (zVar != null) {
            iVar.a(new n2(0, zVar));
        }
        iVar.a(new n2(2, this.f97720c));
        return new j2(iVar);
    }
}
