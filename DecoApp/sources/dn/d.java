package dn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class d extends w {

    /* renamed from: a  reason: collision with root package name */
    private final b f87604a;

    /* renamed from: b  reason: collision with root package name */
    private final z f87605b;

    private d(f0 f0Var) {
        this.f87604a = b.K(f0Var.c0(0));
        this.f87605b = z.Z(f0Var.c0(1));
    }

    public d(b bVar, byte[] bArr) {
        this.f87604a = bVar;
        this.f87605b = new f2(a.p(bArr));
    }

    public static d K(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(f0.a0(obj));
        }
        return null;
    }

    public byte[] J() {
        return a.p(this.f87605b.b0());
    }

    public b L() {
        return this.f87604a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f87604a);
        iVar.a(this.f87605b);
        return new j2(iVar);
    }
}
