package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z2;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    private g[] f96735a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f96736b = true;

    private b(f0 f0Var) {
        this.f96735a = new g[f0Var.size()];
        int i10 = 0;
        while (true) {
            g[] gVarArr = this.f96735a;
            if (i10 != gVarArr.length) {
                gVarArr[i10] = g.L(f0Var.c0(i10));
                i10++;
            } else {
                this.f96736b = f0Var instanceof i1;
                return;
            }
        }
    }

    public b(g[] gVarArr) {
        this.f96735a = J(gVarArr);
    }

    private g[] J(g[] gVarArr) {
        int length = gVarArr.length;
        g[] gVarArr2 = new g[length];
        System.arraycopy(gVarArr, 0, gVarArr2, 0, length);
        return gVarArr2;
    }

    public static b L(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(f0.a0(obj));
        }
        return null;
    }

    public g[] K() {
        return J(this.f96735a);
    }

    public c0 o() {
        return this.f96736b ? new i1((h[]) this.f96735a) : new z2((h[]) this.f96735a);
    }
}
