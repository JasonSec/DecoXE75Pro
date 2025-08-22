package org.bouncycastle.asn1.cmp;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class p extends w {

    /* renamed from: a  reason: collision with root package name */
    private b0 f95750a;

    /* renamed from: b  reason: collision with root package name */
    private b f95751b;

    /* renamed from: c  reason: collision with root package name */
    private f0 f95752c;

    /* renamed from: d  reason: collision with root package name */
    private f0 f95753d;

    private p(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f95750a = b0.K(d02.nextElement());
        while (d02.hasMoreElements()) {
            n0 k02 = n0.k0(d02.nextElement());
            int n10 = k02.n();
            if (n10 == 0) {
                this.f95751b = b.J(k02.m0());
            } else if (n10 == 1) {
                this.f95752c = f0.a0(k02.m0());
            } else if (n10 == 2) {
                this.f95753d = f0.a0(k02.m0());
            } else {
                throw new IllegalArgumentException("unknown tag number: " + k02.n());
            }
        }
    }

    private void J(i iVar, int i10, h hVar) {
        if (hVar != null) {
            iVar.a(new n2(true, i10, hVar));
        }
    }

    public static p L(Object obj) {
        if (obj instanceof p) {
            return (p) obj;
        }
        if (obj != null) {
            return new p(f0.a0(obj));
        }
        return null;
    }

    public b[] K() {
        f0 f0Var = this.f95752c;
        if (f0Var == null) {
            return null;
        }
        int size = f0Var.size();
        b[] bVarArr = new b[size];
        for (int i10 = 0; i10 != size; i10++) {
            bVarArr[i10] = b.J(this.f95752c.c0(i10));
        }
        return bVarArr;
    }

    public j[] Q() {
        f0 f0Var = this.f95753d;
        if (f0Var == null) {
            return null;
        }
        int size = f0Var.size();
        j[] jVarArr = new j[size];
        for (int i10 = 0; i10 != size; i10++) {
            jVarArr[i10] = j.K(this.f95753d.c0(i10));
        }
        return jVarArr;
    }

    public b S() {
        return this.f95751b;
    }

    public b0 T() {
        return this.f95750a;
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f95750a);
        J(iVar, 0, this.f95751b);
        J(iVar, 1, this.f95752c);
        J(iVar, 2, this.f95753d);
        return new j2(iVar);
    }
}
