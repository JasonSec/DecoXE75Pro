package in;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;

public class m extends w {

    /* renamed from: b  reason: collision with root package name */
    public static final m f87863b = new m(1);

    /* renamed from: c  reason: collision with root package name */
    public static final m f87864c = new m(2);

    /* renamed from: d  reason: collision with root package name */
    public static final m f87865d = new m(3);

    /* renamed from: e  reason: collision with root package name */
    public static final m f87866e = new m(4);

    /* renamed from: a  reason: collision with root package name */
    private k f87867a;

    public m(int i10) {
        this.f87867a = new k(i10);
    }

    private m(k kVar) {
        this.f87867a = kVar;
    }

    public static m J(Object obj) {
        if (obj instanceof m) {
            return (m) obj;
        }
        if (obj != null) {
            return new m(k.Z(obj));
        }
        return null;
    }

    public static m K(n0 n0Var, boolean z10) {
        return J(k.a0(n0Var, z10));
    }

    public BigInteger L() {
        return this.f87867a.b0();
    }

    public c0 o() {
        return this.f87867a;
    }

    public String toString() {
        int e02 = this.f87867a.e0();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        sb2.append(e02);
        sb2.append(e02 == f87863b.f87867a.e0() ? "(CPD)" : e02 == f87864c.f87867a.e0() ? "(VSD)" : e02 == f87865d.f87867a.e0() ? "(VPKC)" : e02 == f87866e.f87867a.e0() ? "(CCPD)" : "?");
        return sb2.toString();
    }
}
