package org.bouncycastle.asn1.esf;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.ocsp.a;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.p;

public class q extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f96306a;

    /* renamed from: b  reason: collision with root package name */
    private f0 f96307b;

    /* renamed from: c  reason: collision with root package name */
    private p f96308c;

    private q(f0 f0Var) {
        if (f0Var.size() <= 3) {
            Enumeration d02 = f0Var.d0();
            while (d02.hasMoreElements()) {
                n0 n0Var = (n0) d02.nextElement();
                int n10 = n0Var.n();
                if (n10 == 0) {
                    f0 f0Var2 = (f0) n0Var.m0();
                    Enumeration d03 = f0Var2.d0();
                    while (d03.hasMoreElements()) {
                        p.J(d03.nextElement());
                    }
                    this.f96306a = f0Var2;
                } else if (n10 == 1) {
                    f0 f0Var3 = (f0) n0Var.m0();
                    Enumeration d04 = f0Var3.d0();
                    while (d04.hasMoreElements()) {
                        a.K(d04.nextElement());
                    }
                    this.f96307b = f0Var3;
                } else if (n10 == 2) {
                    this.f96308c = p.J(n0Var.m0());
                } else {
                    throw new IllegalArgumentException("invalid tag: " + n0Var.n());
                }
            }
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public q(p[] pVarArr, a[] aVarArr, p pVar) {
        if (pVarArr != null) {
            this.f96306a = new j2((h[]) pVarArr);
        }
        if (aVarArr != null) {
            this.f96307b = new j2((h[]) aVarArr);
        }
        this.f96308c = pVar;
    }

    public static q K(Object obj) {
        if (obj instanceof q) {
            return (q) obj;
        }
        if (obj != null) {
            return new q(f0.a0(obj));
        }
        return null;
    }

    public p[] J() {
        f0 f0Var = this.f96306a;
        if (f0Var == null) {
            return new p[0];
        }
        int size = f0Var.size();
        p[] pVarArr = new p[size];
        for (int i10 = 0; i10 < size; i10++) {
            pVarArr[i10] = p.J(this.f96306a.c0(i10));
        }
        return pVarArr;
    }

    public a[] L() {
        f0 f0Var = this.f96307b;
        if (f0Var == null) {
            return new a[0];
        }
        int size = f0Var.size();
        a[] aVarArr = new a[size];
        for (int i10 = 0; i10 < size; i10++) {
            aVarArr[i10] = a.K(this.f96307b.c0(i10));
        }
        return aVarArr;
    }

    public p Q() {
        return this.f96308c;
    }

    public c0 o() {
        i iVar = new i(3);
        f0 f0Var = this.f96306a;
        if (f0Var != null) {
            iVar.a(new n2(true, 0, (h) f0Var));
        }
        f0 f0Var2 = this.f96307b;
        if (f0Var2 != null) {
            iVar.a(new n2(true, 1, (h) f0Var2));
        }
        p pVar = this.f96308c;
        if (pVar != null) {
            iVar.a(new n2(true, 2, (h) pVar.o()));
        }
        return new j2(iVar);
    }
}
