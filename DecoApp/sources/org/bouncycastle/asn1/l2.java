package org.bouncycastle.asn1;

import java.io.IOException;

public class l2 extends h0 {

    /* renamed from: d  reason: collision with root package name */
    private int f96511d = -1;

    public l2() {
    }

    public l2(h hVar) {
        super(hVar);
    }

    public l2(i iVar) {
        super(iVar, true);
    }

    l2(boolean z10, h[] hVarArr) {
        super(h0(z10), hVarArr);
    }

    public l2(h[] hVarArr) {
        super(hVarArr, true);
    }

    private static boolean h0(boolean z10) {
        if (z10) {
            return z10;
        }
        throw new IllegalStateException("DERSet elements should always be in sorted order");
    }

    public static l2 i0(h0 h0Var) {
        return (l2) h0Var.W();
    }

    private int j0() throws IOException {
        if (this.f96511d < 0) {
            int i10 = 0;
            for (h o10 : this.f96414a) {
                i10 += o10.o().W().Q(true);
            }
            this.f96511d = i10;
        }
        return this.f96511d;
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.v(z10, 49);
        h2 f10 = b0Var.f();
        int length = this.f96414a.length;
        int i10 = 0;
        if (this.f96511d >= 0 || length > 16) {
            b0Var.m(j0());
            while (i10 < length) {
                this.f96414a[i10].o().W().K(f10, true);
                i10++;
            }
            return;
        }
        c0[] c0VarArr = new c0[length];
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            c0 W = this.f96414a[i12].o().W();
            c0VarArr[i12] = W;
            i11 += W.Q(true);
        }
        this.f96511d = i11;
        b0Var.m(i11);
        while (i10 < length) {
            c0VarArr[i10].K(f10, true);
            i10++;
        }
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) throws IOException {
        return b0.i(z10, j0());
    }

    /* access modifiers changed from: package-private */
    public c0 W() {
        return this.f96415b ? this : super.W();
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return this;
    }
}
