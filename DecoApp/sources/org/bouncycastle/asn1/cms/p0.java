package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class p0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private z f95952a;

    /* renamed from: b  reason: collision with root package name */
    private o f95953b;

    /* renamed from: c  reason: collision with root package name */
    private i0 f95954c;

    private p0(f0 f0Var) {
        this.f95952a = z.Z(f0Var.c0(0));
        int size = f0Var.size();
        if (size != 1) {
            if (size != 2) {
                if (size == 3) {
                    this.f95953b = o.d0(f0Var.c0(1));
                } else {
                    throw new IllegalArgumentException("Invalid RecipientKeyIdentifier");
                }
            } else if (f0Var.c0(1) instanceof o) {
                this.f95953b = o.d0(f0Var.c0(1));
                return;
            }
            this.f95954c = i0.J(f0Var.c0(2));
        }
    }

    public p0(z zVar, o oVar, i0 i0Var) {
        this.f95952a = zVar;
        this.f95953b = oVar;
        this.f95954c = i0Var;
    }

    public p0(byte[] bArr) {
        this(bArr, (o) null, (i0) null);
    }

    public p0(byte[] bArr, o oVar, i0 i0Var) {
        this.f95952a = new f2(bArr);
        this.f95953b = oVar;
        this.f95954c = i0Var;
    }

    public static p0 K(Object obj) {
        if (obj instanceof p0) {
            return (p0) obj;
        }
        if (obj != null) {
            return new p0(f0.a0(obj));
        }
        return null;
    }

    public static p0 L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public o J() {
        return this.f95953b;
    }

    public i0 Q() {
        return this.f95954c;
    }

    public z S() {
        return this.f95952a;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f95952a);
        o oVar = this.f95953b;
        if (oVar != null) {
            iVar.a(oVar);
        }
        i0 i0Var = this.f95954c;
        if (i0Var != null) {
            iVar.a(i0Var);
        }
        return new j2(iVar);
    }
}
