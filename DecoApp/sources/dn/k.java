package dn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.pkcs.m;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class k extends w {

    /* renamed from: a  reason: collision with root package name */
    private final b f87629a;

    /* renamed from: b  reason: collision with root package name */
    private final m f87630b;

    /* renamed from: c  reason: collision with root package name */
    private final z f87631c;

    private k(f0 f0Var) {
        this.f87629a = b.K(f0Var.c0(0));
        this.f87630b = m.K(f0Var.c0(1));
        this.f87631c = z.Z(f0Var.c0(2));
    }

    public k(b bVar, m mVar, byte[] bArr) {
        this.f87629a = bVar;
        this.f87630b = mVar;
        this.f87631c = new f2(a.p(bArr));
    }

    public static k J(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj != null) {
            return new k(f0.a0(obj));
        }
        return null;
    }

    public byte[] K() {
        return a.p(this.f87631c.b0());
    }

    public b L() {
        return this.f87629a;
    }

    public m Q() {
        return this.f87630b;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f87629a);
        iVar.a(this.f87630b);
        iVar.a(this.f87631c);
        return new j2(iVar);
    }
}
