package lo;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f16245a;

    /* renamed from: b  reason: collision with root package name */
    private int f16246b;

    private a(f0 f0Var) {
        this.f16245a = z.Z(f0Var.c0(0)).b0();
        this.f16246b = f0Var.size() == 2 ? t.Z(f0Var.c0(1)).i0() : 12;
    }

    public a(byte[] bArr, int i10) {
        this.f16245a = org.bouncycastle.util.a.p(bArr);
        this.f16246b = i10;
    }

    public static a K(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(f0.a0(obj));
        }
        return null;
    }

    public int J() {
        return this.f16246b;
    }

    public byte[] L() {
        return org.bouncycastle.util.a.p(this.f16245a);
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(new f2(this.f16245a));
        if (this.f16246b != 12) {
            iVar.a(new t((long) this.f16246b));
        }
        return new j2(iVar);
    }
}
