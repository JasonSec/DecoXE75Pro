package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class q extends w {

    /* renamed from: a  reason: collision with root package name */
    private o f97454a;

    /* renamed from: b  reason: collision with root package name */
    private o f97455b;

    private q(f0 f0Var) {
        if (f0Var.size() == 1 || f0Var.size() == 2) {
            Enumeration d02 = f0Var.d0();
            while (d02.hasMoreElements()) {
                n0 k02 = n0.k0(d02.nextElement());
                if (k02.n() == 0) {
                    this.f97454a = o.L(k02, true);
                } else if (k02.n() == 1) {
                    this.f97455b = o.L(k02, true);
                } else {
                    throw new IllegalArgumentException("Bad tag number: " + k02.n());
                }
            }
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public q(o oVar, o oVar2) {
        this.f97454a = oVar;
        this.f97455b = oVar2;
    }

    public static q K(Object obj) {
        if (obj == null || (obj instanceof q)) {
            return (q) obj;
        }
        if (obj instanceof f0) {
            return new q((f0) obj);
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public o J() {
        return this.f97454a;
    }

    public o L() {
        return this.f97455b;
    }

    public c0 o() {
        i iVar = new i(2);
        o oVar = this.f97454a;
        if (oVar != null) {
            iVar.a(new n2(0, oVar));
        }
        o oVar2 = this.f97455b;
        if (oVar2 != null) {
            iVar.a(new n2(1, oVar2));
        }
        return new j2(iVar);
    }
}
