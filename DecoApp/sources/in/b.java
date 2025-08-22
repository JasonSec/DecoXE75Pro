package in;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cmp.b0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.s0;
import org.bouncycastle.asn1.x509.t;
import org.bouncycastle.asn1.x509.z;

public class b extends w {

    /* renamed from: k  reason: collision with root package name */
    private static final int f87779k = 1;

    /* renamed from: l  reason: collision with root package name */
    private static final int f87780l = 0;

    /* renamed from: m  reason: collision with root package name */
    private static final int f87781m = 1;

    /* renamed from: n  reason: collision with root package name */
    private static final int f87782n = 2;

    /* renamed from: o  reason: collision with root package name */
    private static final int f87783o = 3;

    /* renamed from: a  reason: collision with root package name */
    private int f87784a = 1;

    /* renamed from: b  reason: collision with root package name */
    private g f87785b;

    /* renamed from: c  reason: collision with root package name */
    private t f87786c;

    /* renamed from: d  reason: collision with root package name */
    private org.bouncycastle.asn1.t f87787d;

    /* renamed from: e  reason: collision with root package name */
    private j f87788e;

    /* renamed from: f  reason: collision with root package name */
    private b0 f87789f;

    /* renamed from: g  reason: collision with root package name */
    private s0 f87790g;

    /* renamed from: h  reason: collision with root package name */
    private h0 f87791h;

    /* renamed from: i  reason: collision with root package name */
    private f0 f87792i;

    /* renamed from: j  reason: collision with root package name */
    private z f87793j;

    public b(g gVar, t tVar, org.bouncycastle.asn1.t tVar2, j jVar) {
        this.f87785b = gVar;
        this.f87786c = tVar;
        this.f87787d = tVar2;
        this.f87788e = jVar;
    }

    private b(f0 f0Var) {
        int i10;
        h c02 = f0Var.c0(0);
        try {
            this.f87784a = org.bouncycastle.asn1.t.Z(c02).i0();
            try {
                c02 = f0Var.c0(1);
            } catch (IllegalArgumentException unused) {
            }
            i10 = 2;
        } catch (IllegalArgumentException unused2) {
            i10 = 1;
        }
        this.f87785b = g.Q(c02);
        int i11 = i10 + 1;
        this.f87786c = t.L(f0Var.c0(i10));
        int i12 = i11 + 1;
        this.f87787d = org.bouncycastle.asn1.t.Z(f0Var.c0(i11));
        int i13 = i12 + 1;
        this.f87788e = j.K(f0Var.c0(i12));
        while (i13 < f0Var.size()) {
            int i14 = i13 + 1;
            h c03 = f0Var.c0(i13);
            if (c03 instanceof n0) {
                n0 k02 = n0.k0(c03);
                int n10 = k02.n();
                if (n10 == 0) {
                    this.f87789f = b0.L(k02, false);
                } else if (n10 == 1) {
                    this.f87790g = s0.J(f0.b0(k02, false));
                } else if (n10 == 2) {
                    this.f87791h = h0.a0(k02, false);
                } else if (n10 == 3) {
                    this.f87792i = f0.b0(k02, false);
                } else {
                    throw new IllegalArgumentException("Unknown tag encountered: " + n10);
                }
            } else {
                try {
                    this.f87793j = z.X(c03);
                } catch (IllegalArgumentException unused3) {
                }
            }
            i13 = i14;
        }
    }

    public static b S(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(f0.a0(obj));
        }
        return null;
    }

    public static b T(n0 n0Var, boolean z10) {
        return S(f0.b0(n0Var, z10));
    }

    private void b0(g gVar) {
        this.f87785b = gVar;
    }

    private void c0(t tVar) {
        this.f87786c = tVar;
    }

    private void d0(int i10) {
        this.f87784a = i10;
    }

    public n[] J() {
        f0 f0Var = this.f87792i;
        if (f0Var != null) {
            return n.J(f0Var);
        }
        return null;
    }

    public g K() {
        return this.f87785b;
    }

    public b0 L() {
        return this.f87789f;
    }

    public z Q() {
        return this.f87793j;
    }

    public t V() {
        return this.f87786c;
    }

    public s0 W() {
        return this.f87790g;
    }

    public h0 X() {
        return this.f87791h;
    }

    public j Y() {
        return this.f87788e;
    }

    public org.bouncycastle.asn1.t Z() {
        return this.f87787d;
    }

    public int a0() {
        return this.f87784a;
    }

    public c0 o() {
        i iVar = new i(10);
        if (this.f87784a != 1) {
            iVar.a(new org.bouncycastle.asn1.t((long) this.f87784a));
        }
        iVar.a(this.f87785b);
        iVar.a(this.f87786c);
        iVar.a(this.f87787d);
        iVar.a(this.f87788e);
        b0 b0Var = this.f87789f;
        if (b0Var != null) {
            iVar.a(new n2(false, 0, (h) b0Var));
        }
        s0 s0Var = this.f87790g;
        if (s0Var != null) {
            iVar.a(new n2(false, 1, (h) s0Var));
        }
        h0 h0Var = this.f87791h;
        if (h0Var != null) {
            iVar.a(new n2(false, 2, (h) h0Var));
        }
        f0 f0Var = this.f87792i;
        if (f0Var != null) {
            iVar.a(new n2(false, 3, (h) f0Var));
        }
        z zVar = this.f87793j;
        if (zVar != null) {
            iVar.a(zVar);
        }
        return new j2(iVar);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("DVCSCertInfo {\n");
        if (this.f87784a != 1) {
            stringBuffer.append("version: " + this.f87784a + "\n");
        }
        stringBuffer.append("dvReqInfo: " + this.f87785b + "\n");
        stringBuffer.append("messageImprint: " + this.f87786c + "\n");
        stringBuffer.append("serialNumber: " + this.f87787d + "\n");
        stringBuffer.append("responseTime: " + this.f87788e + "\n");
        if (this.f87789f != null) {
            stringBuffer.append("dvStatus: " + this.f87789f + "\n");
        }
        if (this.f87790g != null) {
            stringBuffer.append("policy: " + this.f87790g + "\n");
        }
        if (this.f87791h != null) {
            stringBuffer.append("reqSignature: " + this.f87791h + "\n");
        }
        if (this.f87792i != null) {
            stringBuffer.append("certs: " + this.f87792i + "\n");
        }
        if (this.f87793j != null) {
            stringBuffer.append("extensions: " + this.f87793j + "\n");
        }
        stringBuffer.append("}\n");
        return stringBuffer.toString();
    }
}
