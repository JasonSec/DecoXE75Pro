package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;

public class l extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f95930a;

    /* renamed from: b  reason: collision with root package name */
    private b f95931b;

    /* renamed from: c  reason: collision with root package name */
    private n f95932c;

    private l(f0 f0Var) {
        this.f95930a = (t) f0Var.c0(0);
        this.f95931b = b.K(f0Var.c0(1));
        this.f95932c = n.L(f0Var.c0(2));
    }

    public l(b bVar, n nVar) {
        this.f95930a = new t(0);
        this.f95931b = bVar;
        this.f95932c = nVar;
    }

    public static l L(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(f0.a0(obj));
        }
        return null;
    }

    public static l Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public b J() {
        return this.f95931b;
    }

    public n K() {
        return this.f95932c;
    }

    public t S() {
        return this.f95930a;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f95930a);
        iVar.a(this.f95931b);
        iVar.a(this.f95932c);
        return new i1(iVar);
    }
}
