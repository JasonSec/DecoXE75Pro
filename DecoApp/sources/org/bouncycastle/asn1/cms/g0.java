package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class g0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private h0 f95899a;

    /* renamed from: b  reason: collision with root package name */
    private h0 f95900b;

    private g0(f0 f0Var) {
        n0 n0Var;
        int size = f0Var.size();
        if (size != 0) {
            if (size == 1) {
                n0Var = (n0) f0Var.c0(0);
                int n10 = n0Var.n();
                if (n10 == 0) {
                    this.f95899a = h0.a0(n0Var, false);
                    return;
                } else if (n10 != 1) {
                    throw new IllegalArgumentException("Bad tag in OriginatorInfo: " + n0Var.n());
                }
            } else if (size == 2) {
                this.f95899a = h0.a0((n0) f0Var.c0(0), false);
                n0Var = (n0) f0Var.c0(1);
            } else {
                throw new IllegalArgumentException("OriginatorInfo too big");
            }
            this.f95900b = h0.a0(n0Var, false);
        }
    }

    public g0(h0 h0Var, h0 h0Var2) {
        this.f95899a = h0Var;
        this.f95900b = h0Var2;
    }

    public static g0 L(Object obj) {
        if (obj instanceof g0) {
            return (g0) obj;
        }
        if (obj != null) {
            return new g0(f0.a0(obj));
        }
        return null;
    }

    public static g0 Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public h0 J() {
        return this.f95900b;
    }

    public h0 K() {
        return this.f95899a;
    }

    public c0 o() {
        i iVar = new i(2);
        h0 h0Var = this.f95899a;
        if (h0Var != null) {
            iVar.a(new n2(false, 0, (h) h0Var));
        }
        h0 h0Var2 = this.f95900b;
        if (h0Var2 != null) {
            iVar.a(new n2(false, 1, (h) h0Var2));
        }
        return new j2(iVar);
    }
}
