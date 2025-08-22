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
import org.bouncycastle.pqc.math.linearalgebra.h;
import org.bouncycastle.pqc.math.linearalgebra.x;
import org.bouncycastle.pqc.math.linearalgebra.y;

public class c extends w {

    /* renamed from: a  reason: collision with root package name */
    private int f104486a;

    /* renamed from: b  reason: collision with root package name */
    private int f104487b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f104488c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f104489d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f104490e;

    /* renamed from: f  reason: collision with root package name */
    private b f104491f;

    public c(int i10, int i11, h hVar, y yVar, x xVar, b bVar) {
        this.f104486a = i10;
        this.f104487b = i11;
        this.f104488c = hVar.e();
        this.f104489d = yVar.o();
        this.f104490e = xVar.b();
        this.f104491f = bVar;
    }

    private c(f0 f0Var) {
        this.f104486a = ((t) f0Var.c0(0)).i0();
        this.f104487b = ((t) f0Var.c0(1)).i0();
        this.f104488c = ((z) f0Var.c0(2)).b0();
        this.f104489d = ((z) f0Var.c0(3)).b0();
        this.f104490e = ((z) f0Var.c0(4)).b0();
        this.f104491f = b.K(f0Var.c0(5));
    }

    public static c Q(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(f0.a0(obj));
        }
        return null;
    }

    public b J() {
        return this.f104491f;
    }

    public h K() {
        return new h(this.f104488c);
    }

    public y L() {
        return new y(K(), this.f104489d);
    }

    public int S() {
        return this.f104487b;
    }

    public int T() {
        return this.f104486a;
    }

    public x V() {
        return new x(this.f104490e);
    }

    public c0 o() {
        i iVar = new i();
        iVar.a(new t((long) this.f104486a));
        iVar.a(new t((long) this.f104487b));
        iVar.a(new f2(this.f104488c));
        iVar.a(new f2(this.f104489d));
        iVar.a(new f2(this.f104490e));
        iVar.a(this.f104491f);
        return new j2(iVar);
    }
}
