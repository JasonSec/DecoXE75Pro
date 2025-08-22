package dn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class l extends w {

    /* renamed from: a  reason: collision with root package name */
    private final y f87632a;

    /* renamed from: b  reason: collision with root package name */
    private final z f87633b;

    private l(f0 f0Var) {
        this.f87632a = y.e0(f0Var.c0(0));
        this.f87633b = z.Z(f0Var.c0(1));
    }

    public l(y yVar, byte[] bArr) {
        this.f87632a = yVar;
        this.f87633b = new f2(a.p(bArr));
    }

    public static l J(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(f0.a0(obj));
        }
        return null;
    }

    public y K() {
        return this.f87632a;
    }

    public byte[] L() {
        return a.p(this.f87633b.b0());
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f87632a);
        iVar.a(this.f87633b);
        return new j2(iVar);
    }
}
