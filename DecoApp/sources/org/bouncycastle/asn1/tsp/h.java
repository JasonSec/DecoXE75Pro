package org.bouncycastle.asn1.tsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class h extends w {

    /* renamed from: a  reason: collision with root package name */
    b f97055a;

    /* renamed from: b  reason: collision with root package name */
    byte[] f97056b;

    private h(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f97055a = b.K(f0Var.c0(0));
            this.f97056b = z.Z(f0Var.c0(1)).b0();
            return;
        }
        throw new IllegalArgumentException("sequence has wrong number of elements");
    }

    public h(b bVar, byte[] bArr) {
        this.f97055a = bVar;
        this.f97056b = a.p(bArr);
    }

    public static h L(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(f0.a0(obj));
        }
        return null;
    }

    public b J() {
        return this.f97055a;
    }

    public byte[] K() {
        return a.p(this.f97056b);
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97055a);
        iVar.a(new f2(this.f97056b));
        return new j2(iVar);
    }
}
