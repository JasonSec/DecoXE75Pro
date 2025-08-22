package org.bouncycastle.asn1.pkcs;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;

public class j extends w {

    /* renamed from: a  reason: collision with root package name */
    private b f96771a;

    /* renamed from: b  reason: collision with root package name */
    private z f96772b;

    private j(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f96771a = b.K(d02.nextElement());
        this.f96772b = z.Z(d02.nextElement());
    }

    public j(b bVar, byte[] bArr) {
        this.f96771a = bVar;
        this.f96772b = new f2(bArr);
    }

    public static j L(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(f0.a0(obj));
        }
        return null;
    }

    public byte[] J() {
        return this.f96772b.b0();
    }

    public b K() {
        return this.f96771a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96771a);
        iVar.a(this.f96772b);
        return new j2(iVar);
    }
}
