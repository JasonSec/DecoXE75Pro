package in;

import org.bouncycastle.asn1.cmp.b0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.x509.s0;
import org.bouncycastle.asn1.x509.t;
import org.bouncycastle.asn1.x509.z;

public class c {

    /* renamed from: k  reason: collision with root package name */
    private static final int f87794k = 1;

    /* renamed from: l  reason: collision with root package name */
    private static final int f87795l = 0;

    /* renamed from: m  reason: collision with root package name */
    private static final int f87796m = 1;

    /* renamed from: n  reason: collision with root package name */
    private static final int f87797n = 2;

    /* renamed from: o  reason: collision with root package name */
    private static final int f87798o = 3;

    /* renamed from: a  reason: collision with root package name */
    private int f87799a = 1;

    /* renamed from: b  reason: collision with root package name */
    private g f87800b;

    /* renamed from: c  reason: collision with root package name */
    private t f87801c;

    /* renamed from: d  reason: collision with root package name */
    private org.bouncycastle.asn1.t f87802d;

    /* renamed from: e  reason: collision with root package name */
    private j f87803e;

    /* renamed from: f  reason: collision with root package name */
    private b0 f87804f;

    /* renamed from: g  reason: collision with root package name */
    private s0 f87805g;

    /* renamed from: h  reason: collision with root package name */
    private h0 f87806h;

    /* renamed from: i  reason: collision with root package name */
    private f0 f87807i;

    /* renamed from: j  reason: collision with root package name */
    private z f87808j;

    public c(g gVar, t tVar, org.bouncycastle.asn1.t tVar2, j jVar) {
        this.f87800b = gVar;
        this.f87801c = tVar;
        this.f87802d = tVar2;
        this.f87803e = jVar;
    }

    public b a() {
        i iVar = new i(10);
        if (this.f87799a != 1) {
            iVar.a(new org.bouncycastle.asn1.t((long) this.f87799a));
        }
        iVar.a(this.f87800b);
        iVar.a(this.f87801c);
        iVar.a(this.f87802d);
        iVar.a(this.f87803e);
        b0 b0Var = this.f87804f;
        if (b0Var != null) {
            iVar.a(new n2(false, 0, (h) b0Var));
        }
        s0 s0Var = this.f87805g;
        if (s0Var != null) {
            iVar.a(new n2(false, 1, (h) s0Var));
        }
        h0 h0Var = this.f87806h;
        if (h0Var != null) {
            iVar.a(new n2(false, 2, (h) h0Var));
        }
        f0 f0Var = this.f87807i;
        if (f0Var != null) {
            iVar.a(new n2(false, 3, (h) f0Var));
        }
        z zVar = this.f87808j;
        if (zVar != null) {
            iVar.a(zVar);
        }
        return b.S(new j2(iVar));
    }

    public void b(n[] nVarArr) {
        this.f87807i = new j2((h[]) nVarArr);
    }

    public void c(g gVar) {
        this.f87800b = gVar;
    }

    public void d(b0 b0Var) {
        this.f87804f = b0Var;
    }

    public void e(z zVar) {
        this.f87808j = zVar;
    }

    public void f(t tVar) {
        this.f87801c = tVar;
    }

    public void g(s0 s0Var) {
        this.f87805g = s0Var;
    }

    public void h(h0 h0Var) {
        this.f87806h = h0Var;
    }

    public void i(j jVar) {
        this.f87803e = jVar;
    }

    public void j(org.bouncycastle.asn1.t tVar) {
        this.f87802d = tVar;
    }

    public void k(int i10) {
        this.f87799a = i10;
    }
}
