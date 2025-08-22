package lo;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class c extends w {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f16265a;

    /* renamed from: b  reason: collision with root package name */
    private int f16266b;

    private c(f0 f0Var) {
        this.f16265a = z.Z(f0Var.c0(0)).b0();
        this.f16266b = f0Var.size() == 2 ? t.Z(f0Var.c0(1)).i0() : 12;
    }

    public c(byte[] bArr, int i10) {
        this.f16265a = a.p(bArr);
        this.f16266b = i10;
    }

    public static c K(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(f0.a0(obj));
        }
        return null;
    }

    public int J() {
        return this.f16266b;
    }

    public byte[] L() {
        return a.p(this.f16265a);
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(new f2(this.f16265a));
        if (this.f16266b != 12) {
            iVar.a(new t((long) this.f16266b));
        }
        return new j2(iVar);
    }
}
