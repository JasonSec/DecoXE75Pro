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

public class q extends w {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f104577a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f104578b;

    private q(f0 f0Var) {
        if (t.Z(f0Var.c0(0)).d0(0)) {
            this.f104577a = a.p(z.Z(f0Var.c0(1)).b0());
            this.f104578b = a.p(z.Z(f0Var.c0(2)).b0());
            return;
        }
        throw new IllegalArgumentException("unknown version of sequence");
    }

    public q(byte[] bArr, byte[] bArr2) {
        this.f104577a = a.p(bArr);
        this.f104578b = a.p(bArr2);
    }

    public static q J(Object obj) {
        if (obj instanceof q) {
            return (q) obj;
        }
        if (obj != null) {
            return new q(f0.a0(obj));
        }
        return null;
    }

    public byte[] K() {
        return a.p(this.f104577a);
    }

    public byte[] L() {
        return a.p(this.f104578b);
    }

    public c0 o() {
        i iVar = new i();
        iVar.a(new t(0));
        iVar.a(new f2(this.f104577a));
        iVar.a(new f2(this.f104578b));
        return new j2(iVar);
    }
}
