package yo;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;
import org.bouncycastle.pqc.math.linearalgebra.e;

public class d extends w {

    /* renamed from: a  reason: collision with root package name */
    private final int f104492a;

    /* renamed from: b  reason: collision with root package name */
    private final int f104493b;

    /* renamed from: c  reason: collision with root package name */
    private final e f104494c;

    /* renamed from: d  reason: collision with root package name */
    private final b f104495d;

    public d(int i10, int i11, e eVar, b bVar) {
        this.f104492a = i10;
        this.f104493b = i11;
        this.f104494c = new e(eVar.b());
        this.f104495d = bVar;
    }

    private d(f0 f0Var) {
        this.f104492a = ((t) f0Var.c0(0)).i0();
        this.f104493b = ((t) f0Var.c0(1)).i0();
        this.f104494c = new e(((z) f0Var.c0(2)).b0());
        this.f104495d = b.K(f0Var.c0(3));
    }

    public static d L(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(f0.a0(obj));
        }
        return null;
    }

    public b J() {
        return this.f104495d;
    }

    public e K() {
        return this.f104494c;
    }

    public int Q() {
        return this.f104492a;
    }

    public int S() {
        return this.f104493b;
    }

    public c0 o() {
        i iVar = new i();
        iVar.a(new t((long) this.f104492a));
        iVar.a(new t((long) this.f104493b));
        iVar.a(new f2(this.f104494c.b()));
        iVar.a(this.f104495d);
        return new j2(iVar);
    }
}
