package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class g extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f95712a;

    /* renamed from: b  reason: collision with root package name */
    private f0 f95713b;

    private g(f0 f0Var) {
        int i10 = 0;
        if (f0Var.size() > 1) {
            this.f95712a = f0.b0((n0) f0Var.c0(0), true);
            i10 = 1;
        }
        this.f95713b = f0.a0(f0Var.c0(i10));
    }

    public g(b[] bVarArr, h[] hVarArr) {
        if (hVarArr != null) {
            if (bVarArr != null) {
                this.f95712a = new j2((h[]) bVarArr);
            }
            this.f95713b = new j2((h[]) hVarArr);
            return;
        }
        throw new IllegalArgumentException("'response' cannot be null");
    }

    public static g K(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(f0.a0(obj));
        }
        return null;
    }

    public b[] J() {
        f0 f0Var = this.f95712a;
        if (f0Var == null) {
            return null;
        }
        int size = f0Var.size();
        b[] bVarArr = new b[size];
        for (int i10 = 0; i10 != size; i10++) {
            bVarArr[i10] = b.J(this.f95712a.c0(i10));
        }
        return bVarArr;
    }

    public h[] L() {
        int size = this.f95713b.size();
        h[] hVarArr = new h[size];
        for (int i10 = 0; i10 != size; i10++) {
            hVarArr[i10] = h.L(this.f95713b.c0(i10));
        }
        return hVarArr;
    }

    public c0 o() {
        i iVar = new i(2);
        f0 f0Var = this.f95712a;
        if (f0Var != null) {
            iVar.a(new n2(true, 1, (h) f0Var));
        }
        iVar.a(this.f95713b);
        return new j2(iVar);
    }
}
