package org.bouncycastle.asn1.isismtt.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b0;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    private b0 f96442a;

    /* renamed from: b  reason: collision with root package name */
    private f0 f96443b;

    private b(f0 f0Var) {
        h hVar;
        int size = f0Var.size();
        if (size == 1) {
            hVar = f0Var.c0(0);
        } else if (size == 2) {
            this.f96442a = b0.K(f0Var.c0(0));
            hVar = f0Var.c0(1);
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
        this.f96443b = f0.a0(hVar);
    }

    public b(b0 b0Var, f0 f0Var) {
        this.f96442a = b0Var;
        this.f96443b = f0Var;
    }

    public static b L(Object obj) {
        if (obj == null || (obj instanceof b)) {
            return (b) obj;
        }
        if (obj instanceof f0) {
            return new b((f0) obj);
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public b0 J() {
        return this.f96442a;
    }

    public c[] K() {
        c[] cVarArr = new c[this.f96443b.size()];
        Enumeration d02 = this.f96443b.d0();
        int i10 = 0;
        while (d02.hasMoreElements()) {
            cVarArr[i10] = c.K(d02.nextElement());
            i10++;
        }
        return cVarArr;
    }

    public c0 o() {
        i iVar = new i(2);
        b0 b0Var = this.f96442a;
        if (b0Var != null) {
            iVar.a(b0Var);
        }
        iVar.a(this.f96443b);
        return new j2(iVar);
    }
}
