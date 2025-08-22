package gn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;

public class s extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f87743a;

    /* renamed from: b  reason: collision with root package name */
    private b f87744b;

    /* renamed from: c  reason: collision with root package name */
    private d f87745c;

    public s(t tVar, b bVar, d dVar) {
        this.f87743a = tVar;
        this.f87744b = bVar;
        this.f87745c = dVar;
    }

    private s(f0 f0Var) {
        int i10 = 0;
        if (f0Var.c0(0) instanceof n0) {
            n0 n0Var = (n0) f0Var.c0(0);
            if (n0Var.n() == 0) {
                this.f87743a = t.J(n0Var.m0());
                i10 = 1;
            } else {
                throw new IllegalArgumentException("Unknown POPOSigningKeyInput tag: " + n0Var.n());
            }
        }
        this.f87744b = b.K(f0Var.c0(i10));
        this.f87745c = d.b0(f0Var.c0(i10 + 1));
    }

    public static s K(Object obj) {
        if (obj instanceof s) {
            return (s) obj;
        }
        if (obj != null) {
            return new s(f0.a0(obj));
        }
        return null;
    }

    public static s L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public b J() {
        return this.f87744b;
    }

    public t Q() {
        return this.f87743a;
    }

    public d S() {
        return this.f87745c;
    }

    public c0 o() {
        i iVar = new i(3);
        t tVar = this.f87743a;
        if (tVar != null) {
            iVar.a(new n2(false, 0, (h) tVar));
        }
        iVar.a(this.f87744b);
        iVar.a(this.f87745c);
        return new j2(iVar);
    }
}
