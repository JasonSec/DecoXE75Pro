package yo;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;

public class k extends w {

    /* renamed from: a  reason: collision with root package name */
    private final t f104550a;

    /* renamed from: b  reason: collision with root package name */
    private final b f104551b;

    private k(f0 f0Var) {
        this.f104550a = t.Z(f0Var.c0(0));
        this.f104551b = b.K(f0Var.c0(1));
    }

    public k(b bVar) {
        this.f104550a = new t(0);
        this.f104551b = bVar;
    }

    public static final k J(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj != null) {
            return new k(f0.a0(obj));
        }
        return null;
    }

    public b K() {
        return this.f104551b;
    }

    public c0 o() {
        i iVar = new i();
        iVar.a(this.f104550a);
        iVar.a(this.f104551b);
        return new j2(iVar);
    }
}
