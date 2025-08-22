package org.bouncycastle.asn1.esf;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.b;

public class y extends w {

    /* renamed from: a  reason: collision with root package name */
    private b f96321a;

    /* renamed from: b  reason: collision with root package name */
    private b f96322b;

    /* renamed from: c  reason: collision with root package name */
    private f0 f96323c;

    private y(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            n0 n0Var = (n0) d02.nextElement();
            int n10 = n0Var.n();
            if (n10 == 0) {
                this.f96321a = b.K(n0Var, true);
            } else if (n10 == 1) {
                this.f96322b = b.K(n0Var, true);
            } else if (n10 == 2) {
                this.f96323c = n0Var.o0() ? f0.b0(n0Var, true) : f0.b0(n0Var, false);
                f0 f0Var2 = this.f96323c;
                if (f0Var2 != null && f0Var2.size() > 6) {
                    throw new IllegalArgumentException("postal address must contain less than 6 strings");
                }
            } else {
                throw new IllegalArgumentException("illegal tag");
            }
        }
    }

    public y(r0 r0Var, r0 r0Var2, f0 f0Var) {
        this(b.J(r0Var), b.J(r0Var2), f0Var);
    }

    private y(b bVar, b bVar2, f0 f0Var) {
        if (f0Var == null || f0Var.size() <= 6) {
            this.f96321a = bVar;
            this.f96322b = bVar2;
            this.f96323c = f0Var;
            return;
        }
        throw new IllegalArgumentException("postal address must contain less than 6 strings");
    }

    public y(b bVar, b bVar2, b[] bVarArr) {
        this(bVar, bVar2, (f0) new j2((h[]) bVarArr));
    }

    public static y L(Object obj) {
        return (obj == null || (obj instanceof y)) ? (y) obj : new y(f0.a0(obj));
    }

    public b J() {
        return this.f96321a;
    }

    public p2 K() {
        if (this.f96321a == null) {
            return null;
        }
        return new p2(J().getString());
    }

    public b Q() {
        return this.f96322b;
    }

    public p2 S() {
        if (this.f96322b == null) {
            return null;
        }
        return new p2(Q().getString());
    }

    public b[] T() {
        f0 f0Var = this.f96323c;
        if (f0Var == null) {
            return null;
        }
        int size = f0Var.size();
        b[] bVarArr = new b[size];
        for (int i10 = 0; i10 != size; i10++) {
            bVarArr[i10] = b.J(this.f96323c.c0(i10));
        }
        return bVarArr;
    }

    public f0 V() {
        return this.f96323c;
    }

    public c0 o() {
        i iVar = new i(3);
        b bVar = this.f96321a;
        if (bVar != null) {
            iVar.a(new n2(true, 0, (h) bVar));
        }
        b bVar2 = this.f96322b;
        if (bVar2 != null) {
            iVar.a(new n2(true, 1, (h) bVar2));
        }
        f0 f0Var = this.f96323c;
        if (f0Var != null) {
            iVar.a(new n2(true, 2, (h) f0Var));
        }
        return new j2(iVar);
    }
}
