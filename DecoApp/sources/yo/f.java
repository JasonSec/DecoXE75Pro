package yo;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.pqc.math.linearalgebra.e;

public class f extends w {

    /* renamed from: a  reason: collision with root package name */
    private final int f104503a;

    /* renamed from: b  reason: collision with root package name */
    private final int f104504b;

    /* renamed from: c  reason: collision with root package name */
    private final e f104505c;

    public f(int i10, int i11, e eVar) {
        this.f104503a = i10;
        this.f104504b = i11;
        this.f104505c = new e(eVar);
    }

    private f(f0 f0Var) {
        this.f104503a = ((t) f0Var.c0(0)).i0();
        this.f104504b = ((t) f0Var.c0(1)).i0();
        this.f104505c = new e(((z) f0Var.c0(2)).b0());
    }

    public static f K(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(f0.a0(obj));
        }
        return null;
    }

    public e J() {
        return new e(this.f104505c);
    }

    public int L() {
        return this.f104503a;
    }

    public int Q() {
        return this.f104504b;
    }

    public c0 o() {
        i iVar = new i();
        iVar.a(new t((long) this.f104503a));
        iVar.a(new t((long) this.f104504b));
        iVar.a(new f2(this.f104505c.b()));
        return new j2(iVar);
    }
}
