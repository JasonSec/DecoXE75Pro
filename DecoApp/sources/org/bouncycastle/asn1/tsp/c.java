package org.bouncycastle.asn1.tsp;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class c extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f97044a;

    private c(f0 f0Var) {
        i iVar = new i(f0Var.size());
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            iVar.a(b.L(d02.nextElement()));
        }
        this.f97044a = new j2(iVar);
    }

    public c(b bVar) {
        this.f97044a = new j2((h) bVar);
    }

    public c(b[] bVarArr) {
        this.f97044a = new j2((h[]) bVarArr);
    }

    public static c L(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(f0.a0(obj));
        }
        return null;
    }

    public c J(b bVar) {
        i iVar = new i(this.f97044a.size() + 1);
        for (int i10 = 0; i10 != this.f97044a.size(); i10++) {
            iVar.a(this.f97044a.c0(i10));
        }
        iVar.a(bVar);
        return new c((f0) new j2(iVar));
    }

    public b[] K() {
        int size = this.f97044a.size();
        b[] bVarArr = new b[size];
        for (int i10 = 0; i10 != size; i10++) {
            bVarArr[i10] = b.L(this.f97044a.c0(i10));
        }
        return bVarArr;
    }

    public c0 o() {
        return this.f97044a;
    }
}
