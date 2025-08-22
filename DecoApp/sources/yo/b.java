package yo;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f104484a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f104485b;

    private b(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f104484a = t.Z(f0Var.c0(0));
            this.f104485b = z.Z(f0Var.c0(1)).b0();
            return;
        }
        throw new IllegalArgumentException("size of seq = " + f0Var.size());
    }

    public b(byte[] bArr) {
        this.f104484a = new t(0);
        this.f104485b = bArr;
    }

    public static b J(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(f0.a0(obj));
        }
        return null;
    }

    public byte[] K() {
        return a.p(this.f104485b);
    }

    public c0 o() {
        i iVar = new i();
        iVar.a(this.f104484a);
        iVar.a(new f2(this.f104485b));
        return new j2(iVar);
    }
}
