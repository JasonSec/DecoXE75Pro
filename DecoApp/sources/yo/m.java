package yo;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;

public class m extends w {

    /* renamed from: a  reason: collision with root package name */
    private final t f104555a;

    /* renamed from: b  reason: collision with root package name */
    private final int f104556b;

    /* renamed from: c  reason: collision with root package name */
    private final int f104557c;

    /* renamed from: d  reason: collision with root package name */
    private final b f104558d;

    public m(int i10, int i11, b bVar) {
        this.f104555a = new t(0);
        this.f104556b = i10;
        this.f104557c = i11;
        this.f104558d = bVar;
    }

    private m(f0 f0Var) {
        this.f104555a = t.Z(f0Var.c0(0));
        this.f104556b = t.Z(f0Var.c0(1)).i0();
        this.f104557c = t.Z(f0Var.c0(2)).i0();
        this.f104558d = b.K(f0Var.c0(3));
    }

    public static m K(Object obj) {
        if (obj instanceof m) {
            return (m) obj;
        }
        if (obj != null) {
            return new m(f0.a0(obj));
        }
        return null;
    }

    public int J() {
        return this.f104556b;
    }

    public int L() {
        return this.f104557c;
    }

    public b Q() {
        return this.f104558d;
    }

    public c0 o() {
        i iVar = new i();
        iVar.a(this.f104555a);
        iVar.a(new t((long) this.f104556b));
        iVar.a(new t((long) this.f104557c));
        iVar.a(this.f104558d);
        return new j2(iVar);
    }
}
