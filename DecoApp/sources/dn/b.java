package dn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.asn1.x509.b f87600a;

    /* renamed from: b  reason: collision with root package name */
    private final z f87601b;

    private b(f0 f0Var) {
        this.f87600a = org.bouncycastle.asn1.x509.b.K(f0Var.c0(0));
        this.f87601b = z.Z(f0Var.c0(1));
    }

    public b(org.bouncycastle.asn1.x509.b bVar, byte[] bArr) {
        this.f87600a = bVar;
        this.f87601b = new f2(bArr);
    }

    public static b L(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(f0.a0(obj));
        }
        return null;
    }

    public z J() {
        return this.f87601b;
    }

    public org.bouncycastle.asn1.x509.b K() {
        return this.f87600a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f87600a);
        iVar.a(this.f87601b);
        return new j2(iVar);
    }
}
