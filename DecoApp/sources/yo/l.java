package yo;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;

public class l extends w {

    /* renamed from: a  reason: collision with root package name */
    private final t f104552a;

    /* renamed from: b  reason: collision with root package name */
    private final int f104553b;

    /* renamed from: c  reason: collision with root package name */
    private final b f104554c;

    public l(int i10, b bVar) {
        this.f104552a = new t(0);
        this.f104553b = i10;
        this.f104554c = bVar;
    }

    private l(f0 f0Var) {
        this.f104552a = t.Z(f0Var.c0(0));
        this.f104553b = t.Z(f0Var.c0(1)).i0();
        this.f104554c = b.K(f0Var.c0(2));
    }

    public static l K(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(f0.a0(obj));
        }
        return null;
    }

    public int J() {
        return this.f104553b;
    }

    public b L() {
        return this.f104554c;
    }

    public c0 o() {
        i iVar = new i();
        iVar.a(this.f104552a);
        iVar.a(new t((long) this.f104553b));
        iVar.a(this.f104554c);
        return new j2(iVar);
    }
}
