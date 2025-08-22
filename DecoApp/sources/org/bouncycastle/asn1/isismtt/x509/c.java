package org.bouncycastle.asn1.isismtt.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b0;

public class c extends w {

    /* renamed from: a  reason: collision with root package name */
    private b0 f96444a;

    /* renamed from: b  reason: collision with root package name */
    private f f96445b;

    /* renamed from: c  reason: collision with root package name */
    private f0 f96446c;

    private c(f0 f0Var) {
        if (f0Var.size() <= 3) {
            Enumeration d02 = f0Var.d0();
            h hVar = (h) d02.nextElement();
            if (hVar instanceof n0) {
                n0 n0Var = (n0) hVar;
                int n10 = n0Var.n();
                if (n10 == 0) {
                    this.f96444a = b0.L(n0Var, true);
                } else if (n10 == 1) {
                    this.f96445b = f.K(n0Var, true);
                } else {
                    throw new IllegalArgumentException("Bad tag number: " + n0Var.n());
                }
                hVar = (h) d02.nextElement();
            }
            if (hVar instanceof n0) {
                n0 n0Var2 = (n0) hVar;
                if (n0Var2.n() == 1) {
                    this.f96445b = f.K(n0Var2, true);
                    hVar = (h) d02.nextElement();
                } else {
                    throw new IllegalArgumentException("Bad tag number: " + n0Var2.n());
                }
            }
            this.f96446c = f0.a0(hVar);
            if (d02.hasMoreElements()) {
                throw new IllegalArgumentException("Bad object encountered: " + d02.nextElement().getClass());
            }
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public c(b0 b0Var, f fVar, h[] hVarArr) {
        this.f96444a = b0Var;
        this.f96445b = fVar;
        this.f96446c = new j2((h[]) hVarArr);
    }

    public static c K(Object obj) {
        if (obj == null || (obj instanceof c)) {
            return (c) obj;
        }
        if (obj instanceof f0) {
            return new c((f0) obj);
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public b0 J() {
        return this.f96444a;
    }

    public f L() {
        return this.f96445b;
    }

    public h[] Q() {
        h[] hVarArr = new h[this.f96446c.size()];
        Enumeration d02 = this.f96446c.d0();
        int i10 = 0;
        while (d02.hasMoreElements()) {
            hVarArr[i10] = h.K(d02.nextElement());
            i10++;
        }
        return hVarArr;
    }

    public c0 o() {
        i iVar = new i(3);
        b0 b0Var = this.f96444a;
        if (b0Var != null) {
            iVar.a(new n2(true, 0, (h) b0Var));
        }
        f fVar = this.f96445b;
        if (fVar != null) {
            iVar.a(new n2(true, 1, (h) fVar));
        }
        iVar.a(this.f96446c);
        return new j2(iVar);
    }
}
