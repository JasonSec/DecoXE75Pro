package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;

public class m extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private z f96298a;

    /* renamed from: b  reason: collision with root package name */
    private n f96299b;

    public m(n nVar) {
        this.f96299b = nVar;
    }

    private m(z zVar) {
        this.f96298a = zVar;
    }

    public m(byte[] bArr) {
        this.f96298a = new f2(bArr);
    }

    public static m L(Object obj) {
        return obj instanceof m ? (m) obj : obj instanceof z ? new m((z) obj) : new m(n.L(obj));
    }

    public b J() {
        n nVar = this.f96299b;
        return nVar == null ? new b(org.bouncycastle.asn1.oiw.b.f96700i) : nVar.J();
    }

    public byte[] K() {
        n nVar = this.f96299b;
        return (nVar == null ? this.f96298a : nVar.K()).b0();
    }

    public c0 o() {
        n nVar = this.f96299b;
        return nVar == null ? this.f96298a : nVar.o();
    }
}
