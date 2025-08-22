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
import org.bouncycastle.asn1.z;

public class m extends w {

    /* renamed from: a  reason: collision with root package name */
    private b f87718a;

    /* renamed from: b  reason: collision with root package name */
    private b f87719b;

    /* renamed from: c  reason: collision with root package name */
    private d f87720c;

    /* renamed from: d  reason: collision with root package name */
    private b f87721d;

    /* renamed from: e  reason: collision with root package name */
    private z f87722e;

    /* renamed from: f  reason: collision with root package name */
    private d f87723f;

    private m(f0 f0Var) {
        int i10 = 0;
        while (f0Var.c0(i10) instanceof n0) {
            n0 n0Var = (n0) f0Var.c0(i10);
            int n10 = n0Var.n();
            if (n10 == 0) {
                this.f87718a = b.L(n0Var, false);
            } else if (n10 == 1) {
                this.f87719b = b.L(n0Var, false);
            } else if (n10 == 2) {
                this.f87720c = d.c0(n0Var, false);
            } else if (n10 == 3) {
                this.f87721d = b.L(n0Var, false);
            } else if (n10 == 4) {
                this.f87722e = z.a0(n0Var, false);
            } else {
                throw new IllegalArgumentException("Unknown tag encountered: " + n0Var.n());
            }
            i10++;
        }
        this.f87723f = d.b0(f0Var.c0(i10));
    }

    public m(b bVar, b bVar2, d dVar, b bVar3, z zVar, d dVar2) {
        if (dVar2 != null) {
            this.f87718a = bVar;
            this.f87719b = bVar2;
            this.f87720c = dVar;
            this.f87721d = bVar3;
            this.f87722e = zVar;
            this.f87723f = dVar2;
            return;
        }
        throw new IllegalArgumentException("'encValue' cannot be null");
    }

    private void J(i iVar, int i10, h hVar) {
        if (hVar != null) {
            iVar.a(new n2(false, i10, hVar));
        }
    }

    public static m Q(Object obj) {
        if (obj instanceof m) {
            return (m) obj;
        }
        if (obj != null) {
            return new m(f0.a0(obj));
        }
        return null;
    }

    public d K() {
        return this.f87720c;
    }

    public d L() {
        return this.f87723f;
    }

    public b S() {
        return this.f87718a;
    }

    public b T() {
        return this.f87721d;
    }

    public b V() {
        return this.f87719b;
    }

    public z W() {
        return this.f87722e;
    }

    public c0 o() {
        i iVar = new i(6);
        J(iVar, 0, this.f87718a);
        J(iVar, 1, this.f87719b);
        J(iVar, 2, this.f87720c);
        J(iVar, 3, this.f87721d);
        J(iVar, 4, this.f87722e);
        iVar.a(this.f87723f);
        return new j2(iVar);
    }
}
