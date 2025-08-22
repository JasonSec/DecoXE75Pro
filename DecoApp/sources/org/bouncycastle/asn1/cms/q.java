package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;

public class q extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f95955a;

    /* renamed from: b  reason: collision with root package name */
    private b f95956b;

    /* renamed from: c  reason: collision with root package name */
    private z f95957c;

    private q(f0 f0Var) {
        if (f0Var.size() >= 2) {
            this.f95955a = (y) f0Var.c0(0);
            this.f95956b = b.K(f0Var.c0(1));
            if (f0Var.size() > 2) {
                this.f95957c = z.a0((n0) f0Var.c0(2), false);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Truncated Sequence Found");
    }

    public q(y yVar, b bVar, z zVar) {
        this.f95955a = yVar;
        this.f95956b = bVar;
        this.f95957c = zVar;
    }

    public static q Q(Object obj) {
        if (obj instanceof q) {
            return (q) obj;
        }
        if (obj != null) {
            return new q(f0.a0(obj));
        }
        return null;
    }

    public b J() {
        return this.f95956b;
    }

    public y K() {
        return this.f95955a;
    }

    public z L() {
        return this.f95957c;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f95955a);
        iVar.a(this.f95956b);
        z zVar = this.f95957c;
        if (zVar != null) {
            iVar.a(new n1(false, 0, (h) zVar));
        }
        return new i1(iVar);
    }
}
