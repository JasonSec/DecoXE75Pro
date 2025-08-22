package org.bouncycastle.asn1.tsp;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class d extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f97045a;

    private d(f0 f0Var) throws IllegalArgumentException {
        i iVar = new i(f0Var.size());
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            iVar.a(c.L(d02.nextElement()));
        }
        this.f97045a = new j2(iVar);
    }

    public d(c cVar) {
        this.f97045a = new j2((h) cVar);
    }

    public d(c[] cVarArr) {
        this.f97045a = new j2((h[]) cVarArr);
    }

    public static d L(Object obj) {
        if (obj instanceof c) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(f0.a0(obj));
        }
        return null;
    }

    public d J(c cVar) {
        i iVar = new i(this.f97045a.size() + 1);
        for (int i10 = 0; i10 != this.f97045a.size(); i10++) {
            iVar.a(this.f97045a.c0(i10));
        }
        iVar.a(cVar);
        return new d((f0) new j2(iVar));
    }

    public c[] K() {
        int size = this.f97045a.size();
        c[] cVarArr = new c[size];
        for (int i10 = 0; i10 != size; i10++) {
            cVarArr[i10] = c.L(this.f97045a.c0(i10));
        }
        return cVarArr;
    }

    public c0 o() {
        return this.f97045a;
    }

    public int size() {
        return this.f97045a.size();
    }
}
