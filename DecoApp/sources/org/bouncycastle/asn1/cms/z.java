package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.w;

public class z extends w {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.z f96015a;

    /* renamed from: b  reason: collision with root package name */
    private o f96016b;

    /* renamed from: c  reason: collision with root package name */
    private i0 f96017c;

    private z(f0 f0Var) {
        h c02;
        this.f96015a = (org.bouncycastle.asn1.z) f0Var.c0(0);
        int size = f0Var.size();
        if (size != 1) {
            if (size == 2) {
                boolean z10 = f0Var.c0(1) instanceof o;
                c02 = f0Var.c0(1);
                if (z10) {
                    this.f96016b = (o) c02;
                    return;
                }
            } else if (size == 3) {
                this.f96016b = (o) f0Var.c0(1);
                c02 = f0Var.c0(2);
            } else {
                throw new IllegalArgumentException("Invalid KEKIdentifier");
            }
            this.f96017c = i0.J(c02);
        }
    }

    public z(byte[] bArr, o oVar, i0 i0Var) {
        this.f96015a = new f2(bArr);
        this.f96016b = oVar;
        this.f96017c = i0Var;
    }

    public static z K(Object obj) {
        if (obj == null || (obj instanceof z)) {
            return (z) obj;
        }
        if (obj instanceof f0) {
            return new z((f0) obj);
        }
        throw new IllegalArgumentException("Invalid KEKIdentifier: " + obj.getClass().getName());
    }

    public static z L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public o J() {
        return this.f96016b;
    }

    public org.bouncycastle.asn1.z Q() {
        return this.f96015a;
    }

    public i0 S() {
        return this.f96017c;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f96015a);
        o oVar = this.f96016b;
        if (oVar != null) {
            iVar.a(oVar);
        }
        i0 i0Var = this.f96017c;
        if (i0Var != null) {
            iVar.a(i0Var);
        }
        return new j2(iVar);
    }
}
