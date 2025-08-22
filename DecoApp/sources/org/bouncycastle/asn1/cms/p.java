package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;

public class p extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f95948a;

    /* renamed from: b  reason: collision with root package name */
    private b f95949b;

    /* renamed from: c  reason: collision with root package name */
    private n f95950c;

    /* renamed from: d  reason: collision with root package name */
    private z f95951d;

    private p(f0 f0Var) {
        this.f95948a = (t) f0Var.c0(0);
        this.f95949b = b.K(f0Var.c0(1));
        this.f95950c = n.L(f0Var.c0(2));
        this.f95951d = z.Z(f0Var.c0(3));
    }

    public p(b bVar, n nVar, byte[] bArr) {
        this.f95948a = new t(0);
        this.f95949b = bVar;
        this.f95950c = nVar;
        this.f95951d = new f2(bArr);
    }

    public static p Q(Object obj) {
        if (obj instanceof p) {
            return (p) obj;
        }
        if (obj != null) {
            return new p(f0.a0(obj));
        }
        return null;
    }

    public static p S(n0 n0Var, boolean z10) {
        return Q(f0.b0(n0Var, z10));
    }

    public byte[] J() {
        return this.f95951d.b0();
    }

    public b K() {
        return this.f95949b;
    }

    public n L() {
        return this.f95950c;
    }

    public t T() {
        return this.f95948a;
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f95948a);
        iVar.a(this.f95949b);
        iVar.a(this.f95950c);
        iVar.a(this.f95951d);
        return new i1(iVar);
    }
}
