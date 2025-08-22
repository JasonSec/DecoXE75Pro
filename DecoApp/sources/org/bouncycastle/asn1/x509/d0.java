package org.bouncycastle.asn1.x509;

import java.util.Vector;

public class d0 {

    /* renamed from: a  reason: collision with root package name */
    private Vector f97237a = new Vector();

    public d0 a(b0 b0Var) {
        this.f97237a.addElement(b0Var);
        return this;
    }

    public d0 b(c0 c0Var) {
        b0[] S = c0Var.S();
        for (int i10 = 0; i10 != S.length; i10++) {
            this.f97237a.addElement(S[i10]);
        }
        return this;
    }

    public c0 c() {
        int size = this.f97237a.size();
        b0[] b0VarArr = new b0[size];
        for (int i10 = 0; i10 != size; i10++) {
            b0VarArr[i10] = (b0) this.f97237a.elementAt(i10);
        }
        return new c0(b0VarArr);
    }
}
