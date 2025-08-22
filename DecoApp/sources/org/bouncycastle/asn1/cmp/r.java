package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;

public class r extends w {

    /* renamed from: a  reason: collision with root package name */
    private z f95757a;

    /* renamed from: b  reason: collision with root package name */
    private b f95758b;

    /* renamed from: c  reason: collision with root package name */
    private t f95759c;

    /* renamed from: d  reason: collision with root package name */
    private b f95760d;

    private r(f0 f0Var) {
        this.f95757a = z.Z(f0Var.c0(0));
        this.f95758b = b.K(f0Var.c0(1));
        this.f95759c = t.Z(f0Var.c0(2));
        this.f95760d = b.K(f0Var.c0(3));
    }

    public r(z zVar, b bVar, t tVar, b bVar2) {
        this.f95757a = zVar;
        this.f95758b = bVar;
        this.f95759c = tVar;
        this.f95760d = bVar2;
    }

    public r(byte[] bArr, b bVar, int i10, b bVar2) {
        this((z) new f2(bArr), bVar, new t((long) i10), bVar2);
    }

    public static r J(Object obj) {
        if (obj instanceof r) {
            return (r) obj;
        }
        if (obj != null) {
            return new r(f0.a0(obj));
        }
        return null;
    }

    public t K() {
        return this.f95759c;
    }

    public b L() {
        return this.f95760d;
    }

    public b Q() {
        return this.f95758b;
    }

    public z S() {
        return this.f95757a;
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f95757a);
        iVar.a(this.f95758b);
        iVar.a(this.f95759c);
        iVar.a(this.f95760d);
        return new j2(iVar);
    }
}
