package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class h extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f95716a;

    /* renamed from: b  reason: collision with root package name */
    private b0 f95717b;

    /* renamed from: c  reason: collision with root package name */
    private j f95718c;

    /* renamed from: d  reason: collision with root package name */
    private z f95719d;

    private h(f0 f0Var) {
        org.bouncycastle.asn1.h hVar;
        this.f95716a = t.Z(f0Var.c0(0));
        this.f95717b = b0.K(f0Var.c0(1));
        if (f0Var.size() >= 3) {
            if (f0Var.size() == 3) {
                hVar = f0Var.c0(2);
                if (!(hVar instanceof z)) {
                    this.f95718c = j.K(hVar);
                    return;
                }
            } else {
                this.f95718c = j.K(f0Var.c0(2));
                hVar = f0Var.c0(3);
            }
            this.f95719d = z.Z(hVar);
        }
    }

    public h(t tVar, b0 b0Var) {
        this(tVar, b0Var, (j) null, (z) null);
    }

    public h(t tVar, b0 b0Var, j jVar, z zVar) {
        if (tVar == null) {
            throw new IllegalArgumentException("'certReqId' cannot be null");
        } else if (b0Var != null) {
            this.f95716a = tVar;
            this.f95717b = b0Var;
            this.f95718c = jVar;
            this.f95719d = zVar;
        } else {
            throw new IllegalArgumentException("'status' cannot be null");
        }
    }

    public static h L(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(f0.a0(obj));
        }
        return null;
    }

    public t J() {
        return this.f95716a;
    }

    public j K() {
        return this.f95718c;
    }

    public b0 Q() {
        return this.f95717b;
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f95716a);
        iVar.a(this.f95717b);
        j jVar = this.f95718c;
        if (jVar != null) {
            iVar.a(jVar);
        }
        z zVar = this.f95719d;
        if (zVar != null) {
            iVar.a(zVar);
        }
        return new j2(iVar);
    }
}
