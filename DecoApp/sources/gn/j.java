package gn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cms.y;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class j extends w {

    /* renamed from: a  reason: collision with root package name */
    private final y f87712a;

    /* renamed from: b  reason: collision with root package name */
    private final z f87713b;

    public j(y yVar, byte[] bArr) {
        this.f87712a = yVar;
        this.f87713b = new f2(a.p(bArr));
    }

    private j(f0 f0Var) {
        h c02;
        if (f0Var.size() == 1) {
            this.f87712a = null;
            c02 = f0Var.c0(0);
        } else if (f0Var.size() == 2) {
            this.f87712a = y.J(f0Var.c0(0));
            c02 = f0Var.c0(1);
        } else {
            throw new IllegalArgumentException("sequence wrong length for DhSigStatic");
        }
        this.f87713b = z.Z(c02);
    }

    public j(byte[] bArr) {
        this((y) null, bArr);
    }

    public static j K(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(f0.a0(obj));
        }
        return null;
    }

    public byte[] J() {
        return a.p(this.f87713b.b0());
    }

    public y L() {
        return this.f87712a;
    }

    public c0 o() {
        i iVar = new i(2);
        y yVar = this.f87712a;
        if (yVar != null) {
            iVar.a(yVar);
        }
        iVar.a(this.f87713b);
        return new j2(iVar);
    }
}
