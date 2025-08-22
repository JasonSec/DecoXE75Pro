package gn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cmp.c;
import org.bouncycastle.asn1.cmp.r;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;

public class q extends w {

    /* renamed from: a  reason: collision with root package name */
    private b f87734a;

    /* renamed from: b  reason: collision with root package name */
    private d f87735b;

    public q(r rVar, u1 u1Var) {
        this(new b(c.f95676a, rVar), u1Var);
    }

    private q(f0 f0Var) {
        this.f87734a = b.K(f0Var.c0(0));
        this.f87735b = d.b0(f0Var.c0(1));
    }

    public q(b bVar, u1 u1Var) {
        this.f87734a = bVar;
        this.f87735b = u1Var;
    }

    public static q K(Object obj) {
        if (obj instanceof q) {
            return (q) obj;
        }
        if (obj != null) {
            return new q(f0.a0(obj));
        }
        return null;
    }

    public static q L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public b J() {
        return this.f87734a;
    }

    public d Q() {
        return this.f87735b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f87734a);
        iVar.a(this.f87735b);
        return new j2(iVar);
    }
}
