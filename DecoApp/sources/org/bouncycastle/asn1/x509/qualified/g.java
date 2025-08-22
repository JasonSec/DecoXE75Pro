package org.bouncycastle.asn1.x509.qualified;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.y;

public class g extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f97496a;

    /* renamed from: b  reason: collision with root package name */
    private b0[] f97497b;

    private g(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        if (f0Var.size() >= 1) {
            Object nextElement = d02.nextElement();
            if (nextElement instanceof y) {
                this.f97496a = y.e0(nextElement);
                nextElement = d02.hasMoreElements() ? d02.nextElement() : null;
            }
            if (nextElement != null) {
                f0 a02 = f0.a0(nextElement);
                this.f97497b = new b0[a02.size()];
                for (int i10 = 0; i10 < a02.size(); i10++) {
                    this.f97497b[i10] = b0.K(a02.c0(i10));
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("no objects in SemanticsInformation");
    }

    public g(y yVar) {
        this.f97496a = yVar;
        this.f97497b = null;
    }

    public g(y yVar, b0[] b0VarArr) {
        this.f97496a = yVar;
        this.f97497b = J(b0VarArr);
    }

    public g(b0[] b0VarArr) {
        this.f97496a = null;
        this.f97497b = J(b0VarArr);
    }

    private static b0[] J(b0[] b0VarArr) {
        if (b0VarArr == null) {
            return null;
        }
        b0[] b0VarArr2 = new b0[b0VarArr.length];
        System.arraycopy(b0VarArr, 0, b0VarArr2, 0, b0VarArr.length);
        return b0VarArr2;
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

    public b0[] L() {
        return J(this.f97497b);
    }

    public y Q() {
        return this.f97496a;
    }

    public c0 o() {
        i iVar = new i(2);
        y yVar = this.f97496a;
        if (yVar != null) {
            iVar.a(yVar);
        }
        if (this.f97497b != null) {
            iVar.a(new j2((h[]) this.f97497b));
        }
        return new j2(iVar);
    }
}
