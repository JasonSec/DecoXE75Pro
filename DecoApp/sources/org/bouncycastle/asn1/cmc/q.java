package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class q extends w {

    /* renamed from: a  reason: collision with root package name */
    private final j0 f95623a;

    /* renamed from: b  reason: collision with root package name */
    private final n f95624b;

    /* renamed from: c  reason: collision with root package name */
    private final b f95625c;

    /* renamed from: d  reason: collision with root package name */
    private final b f95626d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f95627e;

    public q(j0 j0Var, n nVar, b bVar, b bVar2, byte[] bArr) {
        this.f95623a = j0Var;
        this.f95624b = nVar;
        this.f95625c = bVar;
        this.f95626d = bVar2;
        this.f95627e = a.p(bArr);
    }

    private q(f0 f0Var) {
        if (f0Var.size() == 5) {
            this.f95623a = j0.J(f0Var.c0(0));
            this.f95624b = n.L(f0Var.c0(1));
            this.f95625c = b.K(f0Var.c0(2));
            this.f95626d = b.K(f0Var.c0(3));
            this.f95627e = a.p(z.Z(f0Var.c0(4)).b0());
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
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

    public n J() {
        return this.f95624b;
    }

    public j0 L() {
        return this.f95623a;
    }

    public b Q() {
        return this.f95625c;
    }

    public byte[] S() {
        return a.p(this.f95627e);
    }

    public b T() {
        return this.f95626d;
    }

    public c0 o() {
        i iVar = new i(5);
        iVar.a(this.f95623a);
        iVar.a(this.f95624b);
        iVar.a(this.f95625c);
        iVar.a(this.f95626d);
        iVar.a(new f2(this.f95627e));
        return new j2(iVar);
    }
}
