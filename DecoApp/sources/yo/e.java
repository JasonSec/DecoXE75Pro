package yo;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.pqc.math.linearalgebra.h;
import org.bouncycastle.pqc.math.linearalgebra.x;
import org.bouncycastle.pqc.math.linearalgebra.y;

public class e extends w {

    /* renamed from: a  reason: collision with root package name */
    private int f104496a;

    /* renamed from: b  reason: collision with root package name */
    private int f104497b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f104498c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f104499d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f104500e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f104501f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f104502g;

    public e(int i10, int i11, h hVar, y yVar, x xVar, x xVar2, org.bouncycastle.pqc.math.linearalgebra.e eVar) {
        this.f104496a = i10;
        this.f104497b = i11;
        this.f104498c = hVar.e();
        this.f104499d = yVar.o();
        this.f104500e = eVar.b();
        this.f104501f = xVar.b();
        this.f104502g = xVar2.b();
    }

    private e(f0 f0Var) {
        this.f104496a = ((t) f0Var.c0(0)).i0();
        this.f104497b = ((t) f0Var.c0(1)).i0();
        this.f104498c = ((z) f0Var.c0(2)).b0();
        this.f104499d = ((z) f0Var.c0(3)).b0();
        this.f104501f = ((z) f0Var.c0(4)).b0();
        this.f104502g = ((z) f0Var.c0(5)).b0();
        this.f104500e = ((z) f0Var.c0(6)).b0();
    }

    public static e L(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(f0.a0(obj));
        }
        return null;
    }

    public h J() {
        return new h(this.f104498c);
    }

    public y K() {
        return new y(J(), this.f104499d);
    }

    public int Q() {
        return this.f104497b;
    }

    public int S() {
        return this.f104496a;
    }

    public x T() {
        return new x(this.f104501f);
    }

    public x V() {
        return new x(this.f104502g);
    }

    public org.bouncycastle.pqc.math.linearalgebra.e W() {
        return new org.bouncycastle.pqc.math.linearalgebra.e(this.f104500e);
    }

    public c0 o() {
        i iVar = new i();
        iVar.a(new t((long) this.f104496a));
        iVar.a(new t((long) this.f104497b));
        iVar.a(new f2(this.f104498c));
        iVar.a(new f2(this.f104499d));
        iVar.a(new f2(this.f104501f));
        iVar.a(new f2(this.f104502g));
        iVar.a(new f2(this.f104500e));
        return new j2(iVar);
    }
}
