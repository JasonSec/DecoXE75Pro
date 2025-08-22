package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;

public class w extends org.bouncycastle.asn1.w {

    /* renamed from: a  reason: collision with root package name */
    private final a f95640a;

    /* renamed from: b  reason: collision with root package name */
    private final f0 f95641b;

    public w(a aVar, f0 f0Var) {
        this.f95640a = aVar;
        this.f95641b = f0Var;
    }

    private w(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f95640a = a.L(f0Var.c0(0));
            this.f95641b = f0.a0(f0Var.c0(1));
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public static w K(Object obj) {
        if (obj instanceof w) {
            return (w) obj;
        }
        if (obj != null) {
            return new w(f0.a0(obj));
        }
        return null;
    }

    public a[] J() {
        a[] aVarArr = new a[this.f95641b.size()];
        for (int i10 = 0; i10 != this.f95641b.size(); i10++) {
            aVarArr[i10] = a.L(this.f95641b.c0(i10));
        }
        return aVarArr;
    }

    public a L() {
        return this.f95640a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f95640a);
        iVar.a(this.f95641b);
        return new j2(iVar);
    }
}
