package on;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    private b f94372a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f94373b;

    private a(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f94372a = b.K(f0Var.c0(0));
            this.f94373b = z.Z(f0Var.c0(1)).b0();
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public a(b bVar, byte[] bArr) {
        this.f94372a = bVar;
        byte[] bArr2 = new byte[bArr.length];
        this.f94373b = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
    }

    public static a L(Object obj) {
        if (obj == null || (obj instanceof a)) {
            return (a) obj;
        }
        if (obj instanceof f0) {
            return new a((f0) obj);
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public byte[] J() {
        return org.bouncycastle.util.a.p(this.f94373b);
    }

    public b K() {
        return this.f94372a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f94372a);
        iVar.a(new f2(this.f94373b));
        return new j2(iVar);
    }
}
