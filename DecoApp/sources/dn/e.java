package dn;

import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.t;

public class e extends w {

    /* renamed from: a  reason: collision with root package name */
    private final t f87606a;

    /* renamed from: b  reason: collision with root package name */
    private final b0 f87607b;

    /* renamed from: c  reason: collision with root package name */
    private d f87608c;

    /* renamed from: d  reason: collision with root package name */
    private c0 f87609d;

    private e(f0 f0Var) {
        this.f87606a = t.L(f0Var.c0(0));
        this.f87607b = b0.K(f0Var.c0(1));
        if (f0Var.size() > 2) {
            for (int i10 = 2; i10 != f0Var.size(); i10++) {
                n0 k02 = n0.k0(f0Var.c0(i10));
                int n10 = k02.n();
                if (n10 == 0) {
                    this.f87608c = d.Q(k02, false);
                } else if (n10 == 1) {
                    this.f87609d = c0.Q(k02, false);
                } else {
                    throw new IllegalArgumentException("unknown tag in tagged field");
                }
            }
        }
    }

    public e(t tVar, b0 b0Var) {
        this(tVar, b0Var, (d) null, (c0) null);
    }

    public e(t tVar, b0 b0Var, d dVar, c0 c0Var) {
        this.f87606a = tVar;
        this.f87607b = b0Var;
        this.f87608c = dVar;
        this.f87609d = c0Var;
    }

    public static e S(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(f0.a0(obj));
        }
        return null;
    }

    public c0 J() {
        return this.f87609d;
    }

    public d K() {
        return this.f87608c;
    }

    public b0 L() {
        return this.f87607b;
    }

    public t Q() {
        return this.f87606a;
    }

    public org.bouncycastle.asn1.c0 o() {
        i iVar = new i(4);
        iVar.a(this.f87606a);
        iVar.a(this.f87607b);
        d dVar = this.f87608c;
        if (dVar != null) {
            iVar.a(new n2(false, 0, (h) dVar));
        }
        c0 c0Var = this.f87609d;
        if (c0Var != null) {
            iVar.a(new n2(false, 1, (h) c0Var));
        }
        return new j2(iVar);
    }
}
