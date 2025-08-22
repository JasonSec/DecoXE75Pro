package org.bouncycastle.asn1.cmc;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.m;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class f0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final d f95559a;

    /* renamed from: b  reason: collision with root package name */
    private final t f95560b;

    /* renamed from: c  reason: collision with root package name */
    private final m f95561c;

    /* renamed from: d  reason: collision with root package name */
    private o f95562d;

    /* renamed from: e  reason: collision with root package name */
    private z f95563e;

    /* renamed from: f  reason: collision with root package name */
    private r0 f95564f;

    private f0(org.bouncycastle.asn1.f0 f0Var) {
        int i10 = 3;
        if (f0Var.size() < 3 || f0Var.size() > 6) {
            throw new IllegalArgumentException("incorrect sequence size");
        }
        this.f95559a = d.L(f0Var.c0(0));
        this.f95560b = t.Z(f0Var.c0(1));
        this.f95561c = m.J(f0Var.c0(2));
        if (f0Var.size() > 3 && (f0Var.c0(3).o() instanceof o)) {
            this.f95562d = o.d0(f0Var.c0(3));
            i10 = 4;
        }
        if (f0Var.size() > i10 && (f0Var.c0(i10).o() instanceof z)) {
            this.f95563e = z.Z(f0Var.c0(i10));
            i10++;
        }
        if (f0Var.size() > i10 && (f0Var.c0(i10).o() instanceof r0)) {
            this.f95564f = r0.Z(f0Var.c0(i10));
        }
    }

    public f0(d dVar, t tVar, m mVar, o oVar, z zVar, r0 r0Var) {
        this.f95559a = dVar;
        this.f95560b = tVar;
        this.f95561c = mVar;
        this.f95562d = oVar;
        this.f95563e = zVar;
        this.f95564f = r0Var;
    }

    public static f0 L(Object obj) {
        if (obj instanceof f0) {
            return (f0) obj;
        }
        if (obj != null) {
            return new f0(org.bouncycastle.asn1.f0.a0(obj));
        }
        return null;
    }

    public p2 J() {
        r0 r0Var = this.f95564f;
        return (r0Var == null || (r0Var instanceof p2)) ? (p2) r0Var : new p2(this.f95564f.getString());
    }

    public r0 K() {
        return this.f95564f;
    }

    public o Q() {
        return this.f95562d;
    }

    public d S() {
        return this.f95559a;
    }

    public byte[] T() {
        z zVar = this.f95563e;
        if (zVar != null) {
            return a.p(zVar.b0());
        }
        return null;
    }

    public z V() {
        return this.f95563e;
    }

    public m W() {
        return this.f95561c;
    }

    public BigInteger X() {
        return this.f95560b.c0();
    }

    public void Y(r0 r0Var) {
        this.f95564f = r0Var;
    }

    public void Z(o oVar) {
        this.f95562d = oVar;
    }

    public void a0(z zVar) {
        this.f95563e = zVar;
    }

    public c0 o() {
        i iVar = new i(6);
        iVar.a(this.f95559a);
        iVar.a(this.f95560b);
        iVar.a(this.f95561c);
        o oVar = this.f95562d;
        if (oVar != null) {
            iVar.a(oVar);
        }
        z zVar = this.f95563e;
        if (zVar != null) {
            iVar.a(zVar);
        }
        r0 r0Var = this.f95564f;
        if (r0Var != null) {
            iVar.a(r0Var);
        }
        return new j2(iVar);
    }
}
