package org.bouncycastle.asn1.tsp;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;

public class g extends w {

    /* renamed from: f  reason: collision with root package name */
    private static final y f97049f = new y("1.3.6.1.5.5.11.0.2.1");

    /* renamed from: a  reason: collision with root package name */
    private t f97050a = new t(1);

    /* renamed from: b  reason: collision with root package name */
    private f0 f97051b;

    /* renamed from: c  reason: collision with root package name */
    private e f97052c;

    /* renamed from: d  reason: collision with root package name */
    private f f97053d;

    /* renamed from: e  reason: collision with root package name */
    private d f97054e;

    private g(f0 f0Var) {
        if (f0Var.size() >= 3 || f0Var.size() <= 5) {
            t Z = t.Z(f0Var.c0(0));
            if (Z.d0(1)) {
                this.f97050a = Z;
                this.f97051b = f0.a0(f0Var.c0(1));
                int i10 = 2;
                while (i10 != f0Var.size() - 1) {
                    h c02 = f0Var.c0(i10);
                    if (c02 instanceof n0) {
                        n0 n0Var = (n0) c02;
                        int n10 = n0Var.n();
                        if (n10 == 0) {
                            this.f97052c = e.L(n0Var, false);
                        } else if (n10 == 1) {
                            this.f97053d = f.K(n0Var, false);
                        } else {
                            throw new IllegalArgumentException("unknown tag in getInstance: " + n0Var.n());
                        }
                        i10++;
                    } else {
                        throw new IllegalArgumentException("unknown object in getInstance: " + c02.getClass().getName());
                    }
                }
                this.f97054e = d.L(f0Var.c0(f0Var.size() - 1));
                return;
            }
            throw new IllegalArgumentException("incompatible version");
        }
        throw new IllegalArgumentException("wrong sequence size in constructor: " + f0Var.size());
    }

    public g(e eVar, f fVar, b bVar) {
        this.f97051b = new j2((h) bVar.K());
        this.f97052c = eVar;
        this.f97053d = fVar;
        this.f97054e = new d(new c(bVar));
    }

    private g(g gVar, d dVar, b bVar) {
        f0 f0Var;
        boolean z10;
        this.f97050a = gVar.f97050a;
        if (bVar != null) {
            b K = bVar.K();
            i iVar = new i();
            Enumeration d02 = gVar.f97051b.d0();
            while (true) {
                if (!d02.hasMoreElements()) {
                    z10 = false;
                    break;
                }
                b K2 = b.K(d02.nextElement());
                iVar.a(K2);
                if (K2.equals(K)) {
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                iVar.a(K);
                f0Var = new j2(iVar);
                this.f97051b = f0Var;
                this.f97052c = gVar.f97052c;
                this.f97053d = gVar.f97053d;
                this.f97054e = dVar;
            }
        }
        f0Var = gVar.f97051b;
        this.f97051b = f0Var;
        this.f97052c = gVar.f97052c;
        this.f97053d = gVar.f97053d;
        this.f97054e = dVar;
    }

    public g(b[] bVarArr, e eVar, f fVar, d dVar) {
        this.f97051b = new j2((h[]) bVarArr);
        this.f97052c = eVar;
        this.f97053d = fVar;
        this.f97054e = dVar;
    }

    public static g Q(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(f0.a0(obj));
        }
        return null;
    }

    public static g S(n0 n0Var, boolean z10) {
        return Q(f0.b0(n0Var, z10));
    }

    public g J(b bVar, boolean z10) {
        if (z10) {
            return new g(this, this.f97054e.J(new c(bVar)), bVar);
        }
        c[] K = this.f97054e.K();
        K[K.length - 1] = K[K.length - 1].J(bVar);
        return new g(this, new d(K), (b) null);
    }

    public d K() {
        return this.f97054e;
    }

    public b[] L() {
        int size = this.f97051b.size();
        b[] bVarArr = new b[size];
        for (int i10 = 0; i10 != size; i10++) {
            bVarArr[i10] = b.K(this.f97051b.c0(i10));
        }
        return bVarArr;
    }

    public c0 o() {
        i iVar = new i(5);
        iVar.a(this.f97050a);
        iVar.a(this.f97051b);
        e eVar = this.f97052c;
        if (eVar != null) {
            iVar.a(new n2(false, 0, (h) eVar));
        }
        f fVar = this.f97053d;
        if (fVar != null) {
            iVar.a(new n2(false, 1, (h) fVar));
        }
        iVar.a(this.f97054e);
        return new j2(iVar);
    }

    public String toString() {
        return "EvidenceRecord: Oid(" + f97049f + ")";
    }
}
