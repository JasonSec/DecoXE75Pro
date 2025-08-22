package org.bouncycastle.asn1;

public class w2 extends l {
    public w2(i iVar) {
        this(x2.a(iVar));
    }

    public w2(y yVar, t tVar, c0 c0Var, int i10, c0 c0Var2) {
        super(yVar, tVar, c0Var, i10, c0Var2);
    }

    public w2(y yVar, t tVar, c0 c0Var, n2 n2Var) {
        super(yVar, tVar, c0Var, n2Var);
    }

    public w2(z2 z2Var) {
        super(z2Var);
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return this;
    }

    /* access modifiers changed from: package-private */
    public f0 Y() {
        i iVar = new i(4);
        y yVar = this.f96504a;
        if (yVar != null) {
            iVar.a(yVar);
        }
        t tVar = this.f96505b;
        if (tVar != null) {
            iVar.a(tVar);
        }
        c0 c0Var = this.f96506c;
        if (c0Var != null) {
            iVar.a(c0Var.X());
        }
        int i10 = this.f96507d;
        iVar.a(new d3(i10 == 0, i10, (h) this.f96508e));
        return new z2(iVar);
    }
}
