package org.bouncycastle.asn1.cmp;

import gn.c;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.p;

public class j0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f95733a;

    /* renamed from: b  reason: collision with root package name */
    private f0 f95734b;

    /* renamed from: c  reason: collision with root package name */
    private f0 f95735c;

    private j0(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f95733a = f0.a0(d02.nextElement());
        while (d02.hasMoreElements()) {
            n0 k02 = n0.k0(d02.nextElement());
            int n10 = k02.n();
            f0 b02 = f0.b0(k02, true);
            if (n10 == 0) {
                this.f95734b = b02;
            } else {
                this.f95735c = b02;
            }
        }
    }

    private void J(i iVar, int i10, h hVar) {
        if (hVar != null) {
            iVar.a(new n2(true, i10, hVar));
        }
    }

    public static j0 L(Object obj) {
        if (obj instanceof j0) {
            return (j0) obj;
        }
        if (obj != null) {
            return new j0(f0.a0(obj));
        }
        return null;
    }

    public p[] K() {
        f0 f0Var = this.f95735c;
        if (f0Var == null) {
            return null;
        }
        int size = f0Var.size();
        p[] pVarArr = new p[size];
        for (int i10 = 0; i10 != size; i10++) {
            pVarArr[i10] = p.J(this.f95735c.c0(i10));
        }
        return pVarArr;
    }

    public c[] Q() {
        f0 f0Var = this.f95734b;
        if (f0Var == null) {
            return null;
        }
        int size = f0Var.size();
        c[] cVarArr = new c[size];
        for (int i10 = 0; i10 != size; i10++) {
            cVarArr[i10] = c.J(this.f95734b.c0(i10));
        }
        return cVarArr;
    }

    public b0[] S() {
        int size = this.f95733a.size();
        b0[] b0VarArr = new b0[size];
        for (int i10 = 0; i10 != size; i10++) {
            b0VarArr[i10] = b0.K(this.f95733a.c0(i10));
        }
        return b0VarArr;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f95733a);
        J(iVar, 0, this.f95734b);
        J(iVar, 1, this.f95735c);
        return new j2(iVar);
    }
}
