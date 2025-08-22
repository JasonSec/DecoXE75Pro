package org.bouncycastle.asn1.cmp;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;

public class y extends w {

    /* renamed from: a  reason: collision with root package name */
    private w f95839a;

    /* renamed from: b  reason: collision with root package name */
    private s f95840b;

    /* renamed from: c  reason: collision with root package name */
    private d f95841c;

    /* renamed from: d  reason: collision with root package name */
    private f0 f95842d;

    public y(w wVar, s sVar) {
        this(wVar, sVar, (d) null, (b[]) null);
    }

    public y(w wVar, s sVar, d dVar) {
        this(wVar, sVar, dVar, (b[]) null);
    }

    public y(w wVar, s sVar, d dVar, b[] bVarArr) {
        this.f95839a = wVar;
        this.f95840b = sVar;
        this.f95841c = dVar;
        if (bVarArr != null) {
            this.f95842d = new j2((h[]) bVarArr);
        }
    }

    private y(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f95839a = w.Q(d02.nextElement());
        this.f95840b = s.L(d02.nextElement());
        while (d02.hasMoreElements()) {
            n0 n0Var = (n0) d02.nextElement();
            if (n0Var.n() == 0) {
                this.f95841c = u1.k0(n0Var, true);
            } else {
                this.f95842d = f0.b0(n0Var, true);
            }
        }
    }

    private void J(i iVar, int i10, h hVar) {
        if (hVar != null) {
            iVar.a(new n2(true, i10, hVar));
        }
    }

    public static y S(Object obj) {
        if (obj instanceof y) {
            return (y) obj;
        }
        if (obj != null) {
            return new y(f0.a0(obj));
        }
        return null;
    }

    public s K() {
        return this.f95840b;
    }

    public b[] L() {
        f0 f0Var = this.f95842d;
        if (f0Var == null) {
            return null;
        }
        int size = f0Var.size();
        b[] bVarArr = new b[size];
        for (int i10 = 0; i10 < size; i10++) {
            bVarArr[i10] = b.J(this.f95842d.c0(i10));
        }
        return bVarArr;
    }

    public w Q() {
        return this.f95839a;
    }

    public d T() {
        return this.f95841c;
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f95839a);
        iVar.a(this.f95840b);
        J(iVar, 0, this.f95841c);
        J(iVar, 1, this.f95842d);
        return new j2(iVar);
    }
}
