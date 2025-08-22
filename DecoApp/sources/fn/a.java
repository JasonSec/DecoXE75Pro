package fn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    private final b f87663a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f87664b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f87665c;

    private a(f0 f0Var) {
        this.f87663a = b.K(f0Var.c0(0));
        if (f0Var.size() == 2) {
            this.f87664b = null;
            this.f87665c = z.a0((n0) f0Var.c0(1), true).b0();
            return;
        }
        this.f87664b = z.a0((n0) f0Var.c0(1), true).b0();
        this.f87665c = z.a0((n0) f0Var.c0(2), true).b0();
    }

    public a(b bVar, byte[] bArr) {
        this.f87663a = bVar;
        this.f87664b = null;
        this.f87665c = org.bouncycastle.util.a.p(bArr);
    }

    public a(b bVar, byte[] bArr, byte[] bArr2) {
        this.f87663a = bVar;
        this.f87664b = org.bouncycastle.util.a.p(bArr);
        this.f87665c = org.bouncycastle.util.a.p(bArr2);
    }

    public static a J(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(f0.a0(obj));
        }
        return null;
    }

    public static a K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f87663a);
        if (this.f87664b != null) {
            iVar.a(new n2(true, 0, (h) new f2(this.f87664b)));
        }
        iVar.a(new n2(true, 2, (h) new f2(this.f87665c)));
        return new j2(iVar);
    }
}
